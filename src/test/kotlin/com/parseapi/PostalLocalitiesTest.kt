package com.parseapi

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlinx.coroutines.runBlocking

class PostalLocalitiesTest {
	@Test
	fun selectedLocalityOpensCityWhenPostcodeHasNoSingleCity() = runBlocking {
		val key = "city_m5mkmd9jmsa6"
		val postalStub = StubTransport(200, """{"postal":"0828","country":"AU","city":null,"localities":[
			{"city":"$key","city_name":"BERRIMAH","state":"NT","state_name":"Northern Territory"},
			{"city":"city_xbbevq7rp3rp","city_name":"KNUCKEY LAGOON","state":"NT","state_name":"Northern Territory"}]}""")
		val postcode = ParseAPI("test") { transport = postalStub }.postal("0828") { country = "AU" }
		assertNull(postcode.city)
		val berrimah = requireNotNull(postcode.localities).single { it.cityName == "BERRIMAH" }
		val cityStub = StubTransport(200, """{"city":"$key","name":"Berrimah","country":"AU"}""")
		val place = ParseAPI("test") { transport = cityStub }.city(requireNotNull(berrimah.city))
		assertEquals(key, place.city)
		assertEquals("Berrimah", place.name)
		assertEquals("/city/$key", java.net.URI(cityStub.requests.single().url).path)
	}

	@Test
	fun choicesPreserveObservationWithoutInferringCity() = runBlocking {
		val choice = """
{"city":null,"city_name":"SYDNEY","state":"NSW","state_name":"New South Wales","future":true}
"""
		val other = """
{"city":null,"city_name":"HAYMARKET","state":"NSW","state_name":"New South Wales"}
"""
		val fields = listOf("", """, "localities":null""", """, "localities":[]""", """, "localities":[$choice]""", """, "localities":[$choice,$other]""")
		for ((index, field) in fields.withIndex()) {
			val client = ParseAPI("test") { transport = StubTransport(200, """{"postal":"2000","country":"AU","city":null$field}""") }
			val result = client.postal("2000") { country = "AU" }
			assertNull(result.city)
			assertEquals(if (index < 2) null else index - 2, result.localities?.size)
			result.localities?.firstOrNull()?.let {
				assertNull(it.city)
				assertEquals("SYDNEY", it.cityName)
				assertEquals("NSW", it.state)
				assertEquals("New South Wales", it.stateName)
			}
		}
	}
}
