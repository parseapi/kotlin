package com.parseapi

import kotlinx.serialization.json.*
import kotlin.test.*

@OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)
class Relations25Test {
    @Test fun relations25() {
        val json = Json { ignoreUnknownKeys = true; namingStrategy = JsonNamingStrategy.SnakeCase }
        val profile = json.decodeFromString<CompanyProfile>("""{"company":"co_23456789abc4","name":"Example Subsidiary","country":"US","website":null,"listings":[],"address":null,"parent":{"company":"co_23456789abc5"}}""")
        assertEquals("co_23456789abc5", profile.parent?.company)
        val point = json.decodeFromString<Point>("""{"latitude":39.77,"longitude":-104.9,"county":"08031","county_name":"Denver","state":"CO","state_name":"Colorado","country":"US","country_name":"United States","timezone":"America/Denver","elevation":1610,"elevation_ft":5282,"nearest":{"name":"Denver","name_local":null,"type":"city","state":"CO","state_name":"Colorado","country":"US","country_name":"United States","latitude":39.76185,"longitude":-104.881105,"distance":1.85,"distance_mi":1.15,"city":"city_ccvrzq54e65m"},"electoral":{"code":"0801","name":"Congressional District 1","congress":119}}""")
        assertEquals("city_ccvrzq54e65m", point.nearest?.city)
        val location = json.decodeFromString<TimeLocation>("""{"city":"city_ccvrzq54e65m","status":"resolved","name":"Denver","state":"CO","country":"US","latitude":39.76185,"longitude":-104.881105}""")
        assertEquals("city_ccvrzq54e65m", location.city)
        val carrier = json.decodeFromString<Carrier>("""{"phone":"+14153755556","valid":true,"country":"US","national":null,"international":null,"type":"mobile","carrier":"T-Mobile US","burner":false,"city":"city_4zmfcrw4prz6","state":"CA","state_name":"California","city_name":"San Francisco"}""")
        assertEquals("San Francisco", carrier.cityName)

        val legacy = json.decodeFromString<CompanyProfile>("""{"id":"co_23456789abc4","name":"Legacy","listings":[],"parent":"co_23456789abc5"}""")
        assertEquals("co_23456789abc4", legacy.company)
        assertEquals("co_23456789abc5", legacy.parent?.company)
        val page = json.decodeFromString<CityRelations>("""{"city_id":"city_ccvrzq54e65m","parent_id":"city_4zmfcrw4prz6","relationship":"siblings","coverage":"partial","cities":[]}""")
        assertEquals("city_ccvrzq54e65m", page.city)
        assertEquals("city_4zmfcrw4prz6", page.parent?.city)
    }
}
