package com.parseapi
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.*
import kotlin.test.*
@OptIn(ExperimentalSerializationApi::class)
class NaturalContractTest {
 @Test fun useragent24DecodesClientAndBothArchitectures() {
  val result = Json.decodeFromString<Useragent>("""{"useragent":"fixture","client":{"name":"Chrome","type":"browser","version":"131","category":null,"vendor":null,"url":null,"engine":{"name":"Blink","version":"131"},"brands":[]},"device":{"type":"desktop","architecture":"arm64","touchscreen":false},"os":{"name":"Linux","platform":"x64","version":null},"bot":false,"mobile":false,"headless":false}""")
  assertEquals("131", result.client?.engine?.version)
  assertEquals("arm64", result.device?.architecture)
  assertEquals("x64", result.os?.platform)
 }
 @Test fun approvedPayloadsDecodeAtNaturalHomes() {
  val codec=Json{ignoreUnknownKeys=true;coerceInputValues=true;namingStrategy=JsonNamingStrategy.SnakeCase}
  val rows=Json.parseToJsonElement(javaClass.getResource("/approved-2.1.json")!!.readText()).jsonArray
  fun field(value:JsonElement,path:String):JsonElement? { var item:JsonElement?=value;for(key in path.split('.'))item=(item as? JsonObject)?.get(key);return item?.takeUnless { it is JsonNull } }
  for(row in rows){val obj=row.jsonObject;val body=obj.getValue("body");val encoded=when(obj.getValue("product").jsonPrimitive.content){
"ip"->codec.encodeToJsonElement(codec.decodeFromJsonElement<Ip>(body))
"country"->codec.encodeToJsonElement(codec.decodeFromJsonElement<Country>(body))
"state"->codec.encodeToJsonElement(codec.decodeFromJsonElement<State>(body))
"postal"->codec.encodeToJsonElement(codec.decodeFromJsonElement<Postal>(body))
"email"->codec.encodeToJsonElement(codec.decodeFromJsonElement<Email>(body))
"carrier"->codec.encodeToJsonElement(codec.decodeFromJsonElement<Carrier>(body))
"hlr"->codec.encodeToJsonElement(codec.decodeFromJsonElement<Hlr>(body))
"useragent"->codec.encodeToJsonElement(codec.decodeFromJsonElement<Useragent>(body))
"weather"->codec.encodeToJsonElement(codec.decodeFromJsonElement<Weather>(body))
else->error("Unknown fixture")}
   assertFalse(encoded.jsonObject.containsKey("deep"))
   for(path in obj.getValue("fields").jsonArray.map{it.jsonPrimitive.content}) {
    // Historical State ISO inputs re-encode using the current canonical key.
    val encodedPath=if(obj.getValue("product").jsonPrimitive.content=="state" && path=="iso_subdivision") "iso_code" else path
    val original=field(body,path);val want=if(path=="asn" && original is JsonPrimitive && original.isString) JsonPrimitive(original.content.removePrefix("AS").toLong()) else original;val got=field(encoded,encodedPath);val message=obj.getValue("id").toString()+":"+path
    if(want is JsonPrimitive && !want.isString && want.doubleOrNull!=null && got is JsonPrimitive && !got.isString)assertEquals(want.doubleOrNull,got.doubleOrNull,message) else assertEquals(want,got,message)
   }
  }
 }
}

class EmailVerifyContractTest {
 @Test fun explicitGetDoesNotAutomaticallyRetry() = kotlinx.coroutines.runBlocking {
  val stub=StubTransport(200,"""{"email":"a+tag@example.com","valid":true,"free":false,"disposable":false,"role":false,"deliverable":false,"catchall":null}""")
  val client=ParseAPI("fixture"){transport=stub};val result=client.emailVerify("a+tag@example.com")
  assertEquals(false,result.deliverable);assertNull(result.catchall)
  val request=stub.requests.single();assertEquals("GET",request.method);assertEquals("https://api.parseapi.com/email/verify?email=a%2Btag%40example.com",request.url)
  assertNull(request.body)
  val failure=StubTransport(503,"""{"code":"service_unavailable","message":"pending"}""")
  val failing=ParseAPI("fixture"){transport=failure}
  try {failing.emailVerify("a@example.com");fail("Expected a service error")} catch (_:Exception) { }
  assertEquals(1,failure.requests.size)
 }
}
