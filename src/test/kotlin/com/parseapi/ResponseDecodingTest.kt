package com.parseapi
import kotlin.test.*
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonNamingStrategy

@OptIn(ExperimentalSerializationApi::class)
class ResponseDecodingTest {
 private val json = Json { ignoreUnknownKeys = true; namingStrategy = JsonNamingStrategy.SnakeCase }
 private fun body(profile: String, name: String) = javaClass.getResource("/response-fixtures/$profile-$name.json")!!.readText()
 @Test fun actualHandlerShapesAndGetters() {
  for (profile in listOf("standard","clean")) {
   val zones = json.decodeFromString<TimeZones>(body(profile,"timezones"))
   val time = json.decodeFromString<Timezone>(body(profile,"time"))
   val metadata = json.decodeFromString<EmojiMetadata>(body(profile,"emoji-metadata"))
   val catalog = json.decodeFromString<EmojiCatalog>(body(profile,"emoji-catalog"))
   val company = json.decodeFromString<CompanyProfile>(body(profile,"company-profile"))
   assertTrue(zones.timezones?.isNotEmpty() == true); assertEquals(1791907200L,time.unix)
   assertEquals("US",time.location?.candidates?.first()?.country)
   assertTrue(metadata.notices.isNotEmpty()); assertTrue(catalog.emojis.isNotEmpty())
   assertEquals(12L,company?.employees?.count)
   assertEquals(false,company?.employees?.approximate); assertEquals(if(profile == "standard") "reported" else "",company?.employees?.method)
   if (profile == "standard") {
    assertTrue(zones.timezoneDatabaseVersion.isNotEmpty())
    assertTrue(metadata.sourceVersion.isNotEmpty())
   } else {
    assertEquals("",zones.timezoneDatabaseVersion)
    assertEquals("",metadata.sourceVersion)
    assertNull(time.location?.candidates?.first()?.city); assertNull(time.location?.candidates?.first()?.timezone)
    assertEquals("",time.location?.source)
   }
  }
  val malformed=body("standard","timezones").replace(Regex("\"timezone_database_version\": \"[^\"]*\""),"\"timezone_database_version\": null")
  assertFailsWith<SerializationException> { json.decodeFromString<TimeZones>(malformed) }
 }
 @Test fun oldClientSignaturesAndDefaultHeaders() = runBlocking {
  val sent=mutableListOf<ParseAPIRequest>()
  val stub=ParseAPITransport { req -> sent.add(req); ParseAPIResponse(200,body("standard","timezones"),emptyMap()) }
  val parse=ParseAPI("fixture") { retries=0; transport=stub }
  assertTrue(parse.timeZones().timezones?.isNotEmpty() == true)
  assertEquals(1,sent.size); assertFalse(sent[0].headers.keys.any { it.equals("Parse-Response",ignoreCase=true) })
  assertEquals("2.5.0",sent[0].headers["X-API-Version"])
 }
 @Test fun ordinaryClientDecodesCleanResponse() = runBlocking {
  val sent=mutableListOf<ParseAPIRequest>()
  val stub=ParseAPITransport { req -> sent.add(req); ParseAPIResponse(200,body("clean","timezones"),emptyMap()) }
  val parse=ParseAPI("fixture") { retries=0; transport=stub }
  assertTrue(parse.timeZones().timezones?.isNotEmpty() == true); assertEquals(1,sent.size)
  assertFalse(sent[0].headers.containsKey("Parse-Response")); assertEquals("2.5.0",sent[0].headers["X-API-Version"])
 }

 @Test fun retiredNullMetadataDoesNotChangeMeaningfulUnknowns() = runBlocking {
  val body="""
{"timezones":[],"timezone_database_version":null}
"""
  val client=ParseAPI("fixture") { retries=0; transport=ParseAPITransport {ParseAPIResponse(200,body,emptyMap())} }
  assertEquals("",client.timeZones().timezoneDatabaseVersion)
 }
 @Test fun timeDecodesBothWireTimestampNames() {
  for (key in listOf("at", "datetime")) {
   val input = """
    {"$key":"clock","to":[{"timezone":"UTC","offset":"+00:00","dst":false,"$key":"target"}],
     "next_dst":{"$key":"next","dst":true,"offset":"+01:00","abbreviation":"DST"},
     "season":{"start":{"$key":"change","before":{"$key":"before"},"after":{"$key":"after"}}},
     "resolution":{"alternatives":[{"$key":"alternative"}]}}
   """
   val clock = json.decodeFromString<Timezone>(input)
   assertEquals("clock", clock.datetime)
   assertEquals("target", clock.to?.firstOrNull()?.datetime)
   assertEquals("next", clock.nextDst?.datetime)
   assertEquals("change", clock.season?.start?.datetime)
   assertEquals("before", clock.season?.start?.before?.datetime)
   assertEquals("after", clock.season?.start?.after?.datetime)
   assertEquals("alternative", clock.resolution?.alternatives?.first()?.datetime)
   val zones = json.decodeFromString<TimeZones>("""{"$key":"instant","zones":[]}""")
   assertEquals("instant", zones.datetime)
   assertEquals(emptyList(), zones.zones)
  }
 }

}
