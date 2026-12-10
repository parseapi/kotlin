@file:OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)
package com.parseapi

import kotlinx.serialization.json.*
import kotlin.test.Test
import kotlin.test.assertEquals

class Models24ValidationTest {
    @Test fun responseModels24() {
        val json = Json {
            ignoreUnknownKeys = true
            coerceInputValues = true
            encodeDefaults = true
            namingStrategy = JsonNamingStrategy.SnakeCase
        }
        val rows = json.parseToJsonElement(javaClass.getResource("/models24-cases.json")!!.readText()).jsonArray
        for (row in rows) {
            val test = row.jsonObject
            val name = test.getValue("model").jsonPrimitive.content
            val body = test.getValue("body")
            val encoded = when (name) {
                "Industry" -> json.encodeToJsonElement(json.decodeFromJsonElement<NAICS>(body))
                "IndustrySearch" -> json.encodeToJsonElement(json.decodeFromJsonElement<NAICSSearch>(body))
                "Asn" -> json.encodeToJsonElement(json.decodeFromJsonElement<Asn>(body))
                "Ip" -> json.encodeToJsonElement(json.decodeFromJsonElement<Ip>(body))
                "Continent" -> json.encodeToJsonElement(json.decodeFromJsonElement<Continent>(body))
                "ContinentCountries" -> json.encodeToJsonElement(json.decodeFromJsonElement<ContinentCountries>(body))
                "Country" -> json.encodeToJsonElement(json.decodeFromJsonElement<Country>(body))
                "CountryStates" -> json.encodeToJsonElement(json.decodeFromJsonElement<CountryStates>(body))
                "State" -> json.encodeToJsonElement(json.decodeFromJsonElement<State>(body))
                "StateCounties" -> json.encodeToJsonElement(json.decodeFromJsonElement<StateCounties>(body))
                "County" -> json.encodeToJsonElement(json.decodeFromJsonElement<County>(body))
                "City" -> json.encodeToJsonElement(json.decodeFromJsonElement<City>(body))
                "CitySearch" -> json.encodeToJsonElement(json.decodeFromJsonElement<CitySearch>(body))
                "CityNearest" -> json.encodeToJsonElement(json.decodeFromJsonElement<CityNearest>(body))
                "CityList" -> json.encodeToJsonElement(json.decodeFromJsonElement<CityList>(body))
                "CityNearbyCoords" -> json.encodeToJsonElement(json.decodeFromJsonElement<CityNearbyCoordinates>(body))
                "CityNearby" -> json.encodeToJsonElement(json.decodeFromJsonElement<CityNearby>(body))
                "Postal" -> json.encodeToJsonElement(json.decodeFromJsonElement<Postal>(body))
                "PostalNearby" -> json.encodeToJsonElement(json.decodeFromJsonElement<PostalNearby>(body))
                "PostalDistance" -> json.encodeToJsonElement(json.decodeFromJsonElement<PostalDistance>(body))
                "Address" -> json.encodeToJsonElement(json.decodeFromJsonElement<Address>(body))
                "AddressSearch" -> json.encodeToJsonElement(json.decodeFromJsonElement<AddressSearch>(body))
                "Email" -> json.encodeToJsonElement(json.decodeFromJsonElement<Email>(body))
                "Card" -> json.encodeToJsonElement(json.decodeFromJsonElement<Card>(body))
                "Phone" -> json.encodeToJsonElement(json.decodeFromJsonElement<Phone>(body))
                "Carrier" -> json.encodeToJsonElement(json.decodeFromJsonElement<Carrier>(body))
                "Caller" -> json.encodeToJsonElement(json.decodeFromJsonElement<Caller>(body))
                "Hlr" -> json.encodeToJsonElement(json.decodeFromJsonElement<Hlr>(body))
                "CompanySearch" -> json.encodeToJsonElement(json.decodeFromJsonElement<CompanySearch>(body))
                "CompanyProfile" -> json.encodeToJsonElement(json.decodeFromJsonElement<CompanyProfile>(body))
                "Domain" -> {
                    val domain = json.decodeFromJsonElement<Domain>(body)
                    val alternate = json.decodeFromJsonElement<DomainResult>(body)
                    assertEquals(domain.registered, alternate.registered)
                    json.encodeToJsonElement(domain)
                }
                "Dns" -> json.encodeToJsonElement(json.decodeFromJsonElement<Dns>(body))
                "Mx" -> json.encodeToJsonElement(json.decodeFromJsonElement<Mx>(body))
                "Useragent" -> json.encodeToJsonElement(json.decodeFromJsonElement<Useragent>(body))
                "Currency" -> json.encodeToJsonElement(json.decodeFromJsonElement<Currency>(body))
                "CurrencyRate" -> json.encodeToJsonElement(json.decodeFromJsonElement<CurrencyRate>(body))
                "Language" -> json.encodeToJsonElement(json.decodeFromJsonElement<Language>(body))
                "TimeZones" -> json.encodeToJsonElement(json.decodeFromJsonElement<TimeZones>(body))
                "Time" -> json.encodeToJsonElement(json.decodeFromJsonElement<Timezone>(body))
                "Timezone" -> json.encodeToJsonElement(json.decodeFromJsonElement<Timezone>(body))
                "DateInfo" -> json.encodeToJsonElement(json.decodeFromJsonElement<DateInfo>(body))
                "Elevation" -> json.encodeToJsonElement(json.decodeFromJsonElement<Elevation>(body))
                "Point" -> json.encodeToJsonElement(json.decodeFromJsonElement<Point>(body))
                "Weather" -> json.encodeToJsonElement(json.decodeFromJsonElement<Weather>(body))
                "Emoji" -> json.encodeToJsonElement(json.decodeFromJsonElement<Emoji>(body))
                "EmojiSearch" -> json.encodeToJsonElement(json.decodeFromJsonElement<EmojiSearch>(body))
                "EmojiBrowse" -> json.encodeToJsonElement(json.decodeFromJsonElement<EmojiBrowse>(body))
                "EmojiCategories" -> json.encodeToJsonElement(json.decodeFromJsonElement<EmojiCategories>(body))
                "EmojiCatalog" -> json.encodeToJsonElement(json.decodeFromJsonElement<EmojiCatalog>(body))
                "EmojiConversion" -> json.encodeToJsonElement(json.decodeFromJsonElement<EmojiConversion>(body))
                "EmojiParse" -> json.encodeToJsonElement(json.decodeFromJsonElement<EmojiParse>(body))
                "HolidayYear" -> json.encodeToJsonElement(json.decodeFromJsonElement<HolidayYear>(body))
                "HolidayDate" -> json.encodeToJsonElement(json.decodeFromJsonElement<HolidayDate>(body))
                "CityRelations" -> json.encodeToJsonElement(json.decodeFromJsonElement<CityRelations>(body))
                "CityDistance" -> json.encodeToJsonElement(json.decodeFromJsonElement<CityDistance>(body))
                "Name" -> json.encodeToJsonElement(json.decodeFromJsonElement<Name>(body))
                "Stack" -> json.encodeToJsonElement(json.decodeFromJsonElement<Stack>(body))
                "Company" -> json.encodeToJsonElement(json.decodeFromJsonElement<Company>(body))
                else -> error("Unknown response model $name")
            }
            for ((key, expected) in test.getValue("checks").jsonObject) {
                assertEquals(expected, encoded.jsonObject[key] ?: JsonNull, "$name/${test["mode"]}/$key")
            }
        }
    }
}
