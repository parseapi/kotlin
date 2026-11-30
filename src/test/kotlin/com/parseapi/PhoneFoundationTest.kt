package com.parseapi

import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.json.*
import kotlin.test.*

@OptIn(ExperimentalSerializationApi::class)
class PhoneFoundationTest {
 @Test fun phoneFoundation() {
  val codec = Json { ignoreUnknownKeys = true; namingStrategy = JsonNamingStrategy.SnakeCase }
  val data = codec.parseToJsonElement(javaClass.getResource("/phone-foundation.json")!!.readText()).jsonObject
  val carrier = codec.decodeFromJsonElement<Carrier>(data["carrier"]!!)
  val caller = codec.decodeFromJsonElement<Caller>(data["caller"]!!)
  val hlr = codec.decodeFromJsonElement<Hlr>(data["hlr"]!!)
  for (value in listOf(carrier.national, caller.national, hlr.national)) assertEquals("(415) 375-5556", value)
  for (value in listOf(carrier.timezone, caller.timezone, hlr.timezone)) assertEquals("America/Los_Angeles", value)
  assertEquals("California", caller.stateName); assertEquals("California", hlr.stateName)
  assertEquals("mobile", carrier.type); assertEquals("unknown", caller.type)
  assertEquals(false, hlr.live); assertNull(hlr.network)
  val old = codec.decodeFromString<Caller>("""{"valid":false,"caller":null}""")
  assertNull(old.national); assertNull(old.type)
 }
}
