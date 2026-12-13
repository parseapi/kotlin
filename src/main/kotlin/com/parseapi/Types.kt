@file:OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)

package com.parseapi

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.builtins.serializer
import kotlinx.serialization.json.*

// Response types for the ParseAPI public API. Nullable fields default to null.
// Optional 2.2 detail belongs to its owning resource. Missing and null remain unknown.

@Serializable
class IpDeep private constructor(
	/** Approximate range location; ASN type is the origin network category. */
	val stateName: String? = null,
	val postal: String? = null,
	val latitude: Double? = null,
	val longitude: Double? = null,
	val timezone: String? = null,
	val network: String? = null,
	val asnType: String? = null,
	val proxy: Boolean? = null,
	val state: String? = null,
	val city: String? = null,
	val registry: String? = null,
	val datacenter: Boolean? = null,
	val relay: Boolean? = null,
	val tor: Boolean? = null,
	val vpn: Boolean? = null,
	val provider: String? = null,
	/** Present only when supported. County is qualified by the response country. */
	@kotlinx.serialization.json.JsonNames("district")
	val county: String? = null,
	@kotlinx.serialization.json.JsonNames("district_name","districtName")
	val countyName: String? = null,
	val censusDivision: String? = null,
	val censusRegion: String? = null,
) {
    @Deprecated("Use county")
    val district: String? get() = county
    @Deprecated("Use countyName")
    val districtName: String? get() = countyName
}

@Serializable
class Ip private constructor(
	val map: String? = null,
	val cityName: String? = null,
	val stateName: String? = null,
	val postal: String? = null,
	val latitude: Double? = null,
	val longitude: Double? = null,
	val timezone: String? = null,
	val network: String? = null,
	val asnType: String? = null,
	val proxy: Boolean? = null,
	val ip: String,
	val country: String? = null,
	val countryName: String? = null,
	val continent: String? = null,
	@Serializable(with = IPAsnSerializer::class)
	val asn: Long? = null,
	val asnName: String? = null,
	val state: String? = null,
	val city: String? = null,
	val registry: String? = null,
	val datacenter: Boolean? = null,
	val relay: Boolean? = null,
	val tor: Boolean? = null,
	val vpn: Boolean? = null,
	val provider: String? = null,
	@kotlinx.serialization.json.JsonNames("district")
	val county: String? = null,
	@kotlinx.serialization.json.JsonNames("district_name","districtName")
	val countyName: String? = null,
	val censusDivision: String? = null,
	val censusRegion: String? = null,
) {
    @Deprecated("Use county")
    val district: String? get() = county
    @Deprecated("Use countyName")
    val districtName: String? get() = countyName
}

@Serializable
class Continent private constructor(
	val continent: String,
	val name: String? = null,
	val region: String? = null,
	val subregion: String? = null,
	val population: Long? = null,
	@Deprecated("No longer returned; retained for source compatibility")
	@kotlinx.serialization.Transient
	val populationPeriod: String? = null,
	val area: Double? = null,
	val emoji: String? = null,
)


private fun isoWireShape(element:kotlinx.serialization.json.JsonElement, canonical:String, vararg legacy:String):kotlinx.serialization.json.JsonElement {
 val record=(element as? kotlinx.serialization.json.JsonObject)?.toMutableMap() ?: return element
 if(!record.containsKey(canonical)) {
  for(key in legacy) { if(record.containsKey(key)) { record[canonical]=record.getValue(key); break } }
 }
 for(key in legacy)record.remove(key)
 return kotlinx.serialization.json.JsonObject(record)
}

private fun countryFlagShape(element:kotlinx.serialization.json.JsonElement):kotlinx.serialization.json.JsonElement {
 val record=(element as? kotlinx.serialization.json.JsonObject)?.toMutableMap() ?: return element
 if(!record.containsKey("flag") && record.containsKey("emoji"))record["flag"]=record.getValue("emoji")
 record.remove("emoji")
 return kotlinx.serialization.json.JsonObject(record)
}
@OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)
@Serializable
class CountryCapital private constructor(
	val city: String? = null,
 @kotlinx.serialization.EncodeDefault val name:String? = null,
 @kotlinx.serialization.EncodeDefault @kotlinx.serialization.json.JsonNames("lat") val latitude:Double? = null,
 @kotlinx.serialization.EncodeDefault @kotlinx.serialization.json.JsonNames("lon") val longitude:Double? = null,
)
@OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)
@Serializable
class CountryTax private constructor(
 @kotlinx.serialization.EncodeDefault val name:String? = null,
 /** Standard national reference percentage, not calculated tax due. */
 @kotlinx.serialization.EncodeDefault val rate:Double? = null,
)

@OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)
@kotlinx.serialization.KeepGeneratedSerializer
@Serializable(with = CountryItemWireSerializer::class)
class ContinentCountryItem private constructor(
 val country:String? = null,
 val name:String? = null,
 val flag:String? = null,
 val callingCode:String? = null,
) { val emoji:String? get() = flag }
@OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)
private object CountryItemWireSerializer:kotlinx.serialization.json.JsonTransformingSerializer<ContinentCountryItem>(ContinentCountryItem.generatedSerializer()) {
 override fun transformDeserialize(element:kotlinx.serialization.json.JsonElement):kotlinx.serialization.json.JsonElement = countryFlagShape(element)
}

@Serializable
class ContinentCountries private constructor(
	val continent: String,
	val countries: List<ContinentCountryItem> = emptyList(),
)

@OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)
@kotlinx.serialization.KeepGeneratedSerializer
@Serializable(with = CountryWireSerializer::class)
class Country private constructor(
	val country: String,
	val name: String? = null,
	val nameLocal: String? = null,
	val continent: String? = null,
	val currency: String? = null,
	val currencyName: String? = null,
	val currencySymbol: String? = null,
	val callingCode: String? = null,
	val flag: String? = null,
	val languages: List<String>? = null,

	val timezones: List<String>? = null,
	@SerialName("iso_alpha3")
	val iso3: String? = null,
	@SerialName("iso_numeric")
	val numeric: Int? = null,
	@SerialName("name_full")
	@kotlinx.serialization.json.JsonNames("full_name")
	val nameFull: String? = null,
	val demonym: String? = null,
	val region: String? = null,
	val subregion: String? = null,
	val capital: CountryCapital? = null,
	val borders: List<String>? = null,
	val blocs: List<String>? = null,
	val gdp: Double? = null,
	val gdpPerCapita: Double? = null,
	val populationGrowth: Double? = null,
	val urbanPopulation: Double? = null,
	val internetUsers: Double? = null,
	val population: Long? = null,
	val populationPeriod: String? = null,
	val area: Double? = null,
	val landArea: Double? = null,
	val waterArea: Double? = null,
	val coastline: Double? = null,
	val elevation: Double? = null,
	val lowestPoint: CountryElevationPoint? = null,
	val highestPoint: CountryElevationPoint? = null,
	val tld: String? = null,
	val tax: CountryTax? = null,
	val taxIdFormat: String? = null,
	val taxIdRegex: String? = null,
	val weekStart: String? = null,
	val units: String? = null,
	val drivingSide: String? = null,
	val plugs: List<String>? = null,
	val voltage: Int? = null,
	val frequency: Int? = null,
	val emergency: CountryEmergency? = null,
	val postalFormat: String? = null,
	val postalRegex: String? = null,
	val ioc: String? = null,
	val fifa: String? = null,
	val plate: String? = null,
	val gdpUsd: Double? = null,
	val gdpPerCapitaUsd: Double? = null,
	val populationGrowthPercent: Double? = null,
	val urbanPopulationPercent: Double? = null,
	val internetUsersPercent: Double? = null,
	val elevationAverage: Double? = null,
) {
	/** Legacy source getter; JSON contains only name_full. */
	val fullName: String? get() = nameFull
	val emoji: String? get() = flag
	val capitalLat: Double? get() = capital?.latitude
	val capitalLon: Double? get() = capital?.longitude
}

@OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)
private object CountryWireSerializer : kotlinx.serialization.json.JsonTransformingSerializer<Country>(Country.generatedSerializer()) {
 override fun transformDeserialize(element:kotlinx.serialization.json.JsonElement):kotlinx.serialization.json.JsonElement {
  val record=(countryFlagShape(isoWireShape(isoWireShape(element,"iso_alpha3","iso3"),"iso_numeric","numeric")) as? kotlinx.serialization.json.JsonObject)?.toMutableMap() ?: return element
  if(record.containsKey("name_full"))record.remove("full_name")
  val capital=record["capital"]
  if(capital is kotlinx.serialization.json.JsonObject) record["capital"]=isoWireShape(isoWireShape(capital,"latitude","lat"),"longitude","lon")
  if(capital !is kotlinx.serialization.json.JsonObject && (capital is kotlinx.serialization.json.JsonPrimitive && capital.isString || record.containsKey("capital_lat") || record.containsKey("capital_lon"))) {
   record["capital"]=kotlinx.serialization.json.buildJsonObject {
    put("name",capital ?: kotlinx.serialization.json.JsonNull)
    put("latitude",record["capital_lat"] ?: kotlinx.serialization.json.JsonNull)
    put("longitude",record["capital_lon"] ?: kotlinx.serialization.json.JsonNull)
   }
  }
  record.remove("capital_lat");record.remove("capital_lon")
  return kotlinx.serialization.json.JsonObject(record)
 }
}

@Serializable
class CountryStateItem private constructor(
	val state: String? = null,
	val name: String? = null,
	val type: String? = null,
)







@Serializable
class CountryStates private constructor(
	val country: String,
	val states: List<CountryStateItem> = emptyList(),
)

@OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)
@Serializable
class StateCapital private constructor(
	val city: String? = null,
	val name: String? = null,
	@kotlinx.serialization.json.JsonNames("lat") val latitude: Double? = null,
	@kotlinx.serialization.json.JsonNames("lon") val longitude: Double? = null,
)

@OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)
@kotlinx.serialization.KeepGeneratedSerializer
@Serializable(with = StateISOWireSerializer::class)
class State private constructor(
	val state: String,
	val name: String? = null,
	val nameLocal: String? = null,
	val type: String? = null,
	val country: String? = null,
	val countryName: String? = null,
	val latitude: Double? = null,
	val longitude: Double? = null,
	val timezones: List<String>? = null,
	@SerialName("iso_code")
	val isoCode: String? = null,
	val fips: String? = null,
	val areaCodes: List<String>? = null,
	val capital: StateCapital? = null,
	val population: Long? = null,
	val populationPeriod: String? = null,
	val area: Double? = null,
	val tax: StateTax? = null,
) {
 @Deprecated("Use isoCode") val iso:String? get()=isoCode
 @Deprecated("Use isoCode") val iso31662:String? get()=isoCode
}
@OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)
private object StateISOWireSerializer:kotlinx.serialization.json.JsonTransformingSerializer<State>(State.generatedSerializer()) {
 override fun transformDeserialize(element:kotlinx.serialization.json.JsonElement):kotlinx.serialization.json.JsonElement {
  val record=(isoWireShape(element,"iso_code","iso_subdivision","iso","iso_3166_2") as? kotlinx.serialization.json.JsonObject)?.toMutableMap() ?: return element
  val capital=record["capital"]
  if(capital is kotlinx.serialization.json.JsonObject) record["capital"]=isoWireShape(isoWireShape(capital,"latitude","lat"),"longitude","lon")
  return kotlinx.serialization.json.JsonObject(record)
 }
}


@Serializable
class StateCountyItem private constructor(
	@kotlinx.serialization.json.JsonNames("district")
	val county: String? = null,
	val isoCode: String? = null,
	val name: String? = null,
	val type: String? = null,
	val population: Long? = null,
	val populationPeriod: String? = null,
) {
    @Deprecated("Use county")
    val district: String? get() = county
}

@Serializable
class StateCounties private constructor(
	val state: String,
	val stateName: String? = null,
	val country: String? = null,
	val countryName: String? = null,
	@kotlinx.serialization.json.JsonNames("districts")
	val counties: List<StateCountyItem> = emptyList(),
) {
    @Deprecated("Use counties")
    val districts: List<StateCountyItem> get() = counties
}

@Serializable
class County private constructor(
	@kotlinx.serialization.json.JsonNames("district")
	val county: String? = null,
	val isoCode: String? = null,
	val name: String? = null,
	val type: String? = null,
	val state: String? = null,
	val stateName: String? = null,
	val country: String? = null,
	val countryName: String? = null,
	val latitude: Double? = null,
	val longitude: Double? = null,
	val timezones: List<String>? = null,
	val population: Long? = null,
	val populationPeriod: String? = null,
	val area: Double? = null,
	val landArea: Double? = null,
	val waterArea: Double? = null,
	@Serializable(with = CountySeatReader::class)
	val seat: CountySeat? = null,
	val propertyTax: PropertyTax? = null,
) {
    @Deprecated("Use county")
    val district: String? get() = county
}

@Serializable
class City private constructor(
	val map: String? = null,
	@JsonNames("id")
	val city: String? = null,
	val nameRomanized: String? = null,
	val romanizationLanguage: String? = null,
	val match: CityMatch? = null,
	val name: String? = null,
	val nameLocal: String? = null,
	val type: String? = null,
	val state: String? = null,
	val stateName: String? = null,
	@kotlinx.serialization.json.JsonNames("district")
	val county: String? = null,
	@kotlinx.serialization.json.JsonNames("district_name","districtName")
	val countyName: String? = null,
	val country: String? = null,
	val countryName: String? = null,
	val latitude: Double? = null,
	val longitude: Double? = null,
	val timezone: String? = null,

	val grain: String? = null,
	val parent: CityParent? = null,
	val capitalOf: String? = null,
	val elevation: Double? = null,
	val elevationFt: Double? = null,
	val population: Long? = null,
	val populationPeriod: String? = null,
	val populationObservedOn: String? = null,
	val populationBasis: String? = null,
	val area: Double? = null,
	val landArea: Double? = null,
	val waterArea: Double? = null,
	val level: String? = null,
) {
    @Deprecated("Use county")
    val district: String? get() = county
    @Deprecated("Use countyName")
    val districtName: String? get() = countyName
}

/** Nearest-city lookups add the distance from the query point. */
@Serializable
class CityNearest private constructor(
	val map: String? = null,
	@JsonNames("id")
	val city: String? = null,
	val nameRomanized: String? = null,
	val romanizationLanguage: String? = null,
	val name: String? = null,
	val nameLocal: String? = null,
	val type: String? = null,
	val state: String? = null,
	val stateName: String? = null,
	@kotlinx.serialization.json.JsonNames("district")
	val county: String? = null,
	@kotlinx.serialization.json.JsonNames("district_name","districtName")
	val countyName: String? = null,
	val country: String? = null,
	val countryName: String? = null,
	val latitude: Double? = null,
	val longitude: Double? = null,
	val timezone: String? = null,
	val distance: Double,
	val distanceMi: Double,

	val grain: String? = null,
	val parent: CityParent? = null,
	val capitalOf: String? = null,
	val elevation: Double? = null,
	val elevationFt: Double? = null,
	val population: Long? = null,
	val populationPeriod: String? = null,
	val populationObservedOn: String? = null,
	val populationBasis: String? = null,
	val area: Double? = null,
	val landArea: Double? = null,
	val waterArea: Double? = null,
	val level: String? = null,
) {
    @Deprecated("Use county")
    val district: String? get() = county
    @Deprecated("Use countyName")
    val districtName: String? get() = countyName
}

@Serializable
class CitySearch private constructor(
	val q: String,
	val match: String? = null,
	val country: String? = null,
	val state: String? = null,
	val cities: List<City> = emptyList(),
	val type: String? = null,
	val grain: String? = null,
	val aliases: Boolean? = null,
	@SerialName("next_cursor") val nextCursor: String? = null,
	val next: String? = null,
	val level: String? = null,
)

@Serializable
class CityNearby private constructor(
	val cityName: String? = null,
	val city: String? = null,
	val state: String? = null,
	val country: String? = null,
	val radius: Double,
	val unit: String,
	val nearby: List<CityNearest> = emptyList(),
	@SerialName("next_cursor") val nextCursor: String? = null,
	val next: String? = null,
)

@Serializable
class PostalMetro private constructor(
	val code: String,
	val name: String,
	val type: String,
	/** Fraction of ZIP addresses; category shares are measured independently. */
	val share: Double? = null,
	val residentialShare: Double? = null,
	val businessShare: Double? = null,
	val otherShare: Double? = null,
	val sharePercent: Double? = null,
)

@Serializable
class PostalLocality private constructor(
	val city: String? = null,
	val cityName: String? = null,
	val state: String,
	val stateName: String,
)

@Serializable
class Postal private constructor(
	val map: String? = null,
	val postal: String,
	val city: String? = null,
	val cityName: String? = null,
	@kotlinx.serialization.json.JsonNames("city_local", "cityLocal")
	val cityNameLocal: String? = null,
	/** Null is unknown. An empty list has no eligible choices. One choice does not imply city. */
	val localities: List<PostalLocality>? = null,
	@kotlinx.serialization.json.JsonNames("district")
	val county: String? = null,
	@kotlinx.serialization.json.JsonNames("district_name","districtName")
	val countyName: String? = null,
	@kotlinx.serialization.json.JsonNames("district_name_local","districtNameLocal")
	val countyNameLocal: String? = null,
	val state: String? = null,
	val stateName: String? = null,
	val stateNameLocal: String? = null,
	val country: String,
	val countryName: String? = null,
	val latitude: Double? = null,
	val longitude: Double? = null,
	val timezone: String? = null,

	/** Open ZIP type, including future values. Null is unknown or absent. */
	val type: String? = null,
	val elevation: Double? = null,
	val elevationFt: Double? = null,
	val population: Long? = null,
	val populationPeriod: String? = null,
	val area: Double? = null,
	val landArea: Double? = null,
	val waterArea: Double? = null,
	val currency: String? = null,
	val neighbors: List<String>? = null,
	val metros: List<PostalMetro>? = null,
	val propertyTax: PostalPropertyTax? = null,
	val tax: PostalTax? = null,
) {
    @Deprecated("Use county")
    val district: String? get() = county
    @Deprecated("Use countyName")
    val districtName: String? get() = countyName
    @Deprecated("Use countyNameLocal")
    val districtNameLocal: String? get() = countyNameLocal
}

@Serializable
class PostalNearbyItem private constructor(
	val map: String? = null,
	val postal: String,
	val city: String? = null,
	val cityName: String? = null,
	val state: String? = null,
	val country: String,
	val distance: Double,
	val distanceMi: Double,
	val metros: List<PostalMetro>? = null,
)

@Serializable
class PostalNearby private constructor(
	val postal: String,
	val country: String,
	val radius: Double,
	val unit: String,
	val nearby: List<PostalNearbyItem> = emptyList(),
	val metros: List<PostalMetro>? = null,
)

@Serializable
class PostalDistanceEnd private constructor(
	val postal: String,
	val city: String? = null,
	val cityName: String? = null,
	val metros: List<PostalMetro>? = null,
)

@Serializable
class PostalDistance private constructor(
	val country: String,
	val from: PostalDistanceEnd,
	val to: PostalDistanceEnd,
	val distance: Double,
	val distanceMi: Double,
)

@Serializable
class EmailDeep private constructor(
	/** Suggested first name. Not a verified identity. */
	val firstName: String? = null,
	val noReply: Boolean? = null,
	val tag: String? = null,
	val mailProvider: String? = null,
	val deliverable: Boolean? = null,
	val catchall: Boolean? = null,
	/** Mailbox status: deliverable, undeliverable or risky. Null when unavailable. */
	val status: String? = null,
	/** Why the address received this result, such as mailbox_full or mailbox_not_found. Null when unavailable. */
	val reason: String? = null,
)

@Serializable
class Email private constructor(
	val email: String,
	/** Suggested full address when the host is a known misspelling. Never a guess. */
	val didyoumean: String? = null,
	val valid: Boolean,
	val free: Boolean = false,
	val domain: String? = null,
	val domainType: String? = null,
	val domainValid: Boolean? = null,
	val role: Boolean,
	val disposable: Boolean,
	val firstName: String? = null,
	val noReply: Boolean? = null,
	val tag: String? = null,
	val mailProvider: String? = null,
	val deliverable: Boolean? = null,
	val catchall: Boolean? = null,
	val status: String? = null,
	val reason: String? = null,
)







/** Network identity. Null brand means unknown or ambiguous. */
@Serializable
class Card private constructor(
	val bin: String,
	val brand: String? = null,
	val brandName: String? = null,
	val logo: String,
	val prefix: String? = null,
	val issuer: String? = null,
	val country: String? = null,
	val type: String? = null,
	val prepaid: Boolean? = null,
)

/** Optional recorded issuer details; null fields mean unknown. */
@Serializable
class CardDeep private constructor(
	val prefix: String? = null,
	val issuer: String? = null,
	val country: String? = null,
	val type: String? = null,
	val prepaid: Boolean? = null,
)





















































/** Always empty. The metered proves are their own endpoints: carrier, caller, hlr. */
@Serializable
class PhoneDeep private constructor(
	/** NPA-derived state code (US/CA). */
	val state: String? = null,
	val stateName: String? = null,
	/** Numbering-plan IANA zone. Null when the prefix covers more than one zone. */
	val timezone: String? = null,
)

@Serializable
class Phone private constructor(
	val phone: String? = null,
	val valid: Boolean,
	val country: String? = null,
	/**
	 * What the numbering plan can see: mobile, landline, toll_free, unknown.
	 * Never voip (that is the carrier field's word). Null when invalid.
	 */
	val type: String? = null,
	val national: String? = null,
	val international: String? = null,
	val state: String? = null,
	val stateName: String? = null,
	val timezone: String? = null,
)

@Serializable
class Carrier private constructor(
	val cityName: String? = null,
	val phone: String? = null,
	val valid: Boolean,
	val country: String? = null,
	/** The network's word, including voip. Null when invalid. */
	val type: String? = null,
	/** Current carrier display name. Null when the probe had no answer. */
	val carrier: String? = null,
	val national: String? = null,
	val international: String? = null,
	val timezone: String? = null,
	/** Carrier is a known burner number app. Null when carrier is unknown. */
	val burner: Boolean? = null,
	val city: String? = null,
	val state: String? = null,
	val stateName: String? = null,
)

@Serializable
class Caller private constructor(
	val phone: String? = null,
	val valid: Boolean,
	val country: String? = null,
	val type: String? = null,
	val national: String? = null,
	val international: String? = null,
	val state: String? = null,
	val stateName: String? = null,
	val timezone: String? = null,
	/**
	 * CNAM record verbatim (all-caps telco artifact). Null when no record,
	 * outside NANP, or invalid.
	 */
	val caller: String? = null,
)

@Serializable
class Hlr private constructor(
	val phone: String? = null,
	val valid: Boolean,
	val country: String? = null,
	val type: String? = null,
	val national: String? = null,
	val international: String? = null,
	val state: String? = null,
	val stateName: String? = null,
	val timezone: String? = null,
	/** Assigned to a subscriber at the last check. Null means unconfirmed. */
	val live: Boolean? = null,
	/** Handset reachable at the last check. Null means unconfirmed, never no. */
	val connected: Boolean? = null,
	val roaming: Boolean? = null,
	val roamingNetwork: String? = null,
	val roamingCountry: String? = null,
	val network: String? = null,
	val originalNetwork: String? = null,
	val mcc: String? = null,
	val mnc: String? = null,
	val assigned: Boolean? = null,
	val reachable: Boolean? = null,
)

@Serializable
class MxRecord private constructor(
	val priority: Int,
	val host: String,
)

@Serializable
class StackTechnology private constructor(
	val technology: String,
	val name: String,
	val version: String? = null,
)

@Serializable
class StackDeep private constructor()

@Serializable
class Stack private constructor(
	val domain: String,
	val url: String,
	val checkedAt: String? = null,
	val cms: List<StackTechnology>? = null,
	val servers: List<StackTechnology>? = null,
	val frameworks: List<StackTechnology>? = null,
	val ecommerce: List<StackTechnology>? = null,
	val analytics: List<StackTechnology>? = null,
	val chat: List<StackTechnology>? = null,
	val payments: List<StackTechnology>? = null,
	val hosting: List<StackTechnology>? = null,
	
)

@Serializable
class DomainRegistration private constructor(
	val created: String? = null,
	val updated: String? = null,
	val expires: String? = null,
	val registrar: String? = null,
	val status: List<String>? = null,
	val dnssec: Boolean? = null,
)

@Serializable
class DomainDeep private constructor(
	val registration: DomainRegistration? = null,
)

@Serializable
class Domain private constructor(
	val domain: String,
	/** True means unregistered, false means registered, null means unknown. */
	val available: Boolean? = null,
	val registration: DomainRegistration? = null,
	val registered: Boolean? = null,
)

/** Domain availability with null for an unknown registration result. */
@Serializable
class DomainResult private constructor(
	val domain: String,
	val registered: Boolean? = null,
	val available: Boolean? = null,
	val registration: DomainRegistration? = null,
)

@Serializable
class Asn private constructor(
	val asn: Long,
	val name: String? = null,
	val country: String? = null,
	val countryName: String? = null,
)



/** A published DNS record. Value retains DNS presentation syntax, including TXT quoting. */
@Serializable
class DnsRecord private constructor(
	val name: String,
	val type: String,
	val ttl: Long,
	val value: String,
)

@Serializable
class Dns private constructor(
	val domain: String,
	val records: List<DnsRecord> = emptyList(),
)

@Serializable
class Mx private constructor(
	val domain: String,
	val mx: List<MxRecord> = emptyList(),
)

@Serializable
class UseragentClient private constructor(
	val icon: String? = null,
	val name: String? = null,
	val type: String? = null,
	val version: String? = null,
	val category: String? = null,
	val vendor: String? = null,
	val url: String? = null,
	val engine: UseragentEngineDeep? = null,
	val brands: List<UseragentBrowserBrand> = emptyList(),
)

@Serializable
class UseragentDeviceDeep private constructor(
	val brandIcon: String? = null,
	val icon: String? = null,
	val architecture: String? = null,
	val type: String? = null,
	val brand: String? = null,
	val model: String? = null,
	val cpu: String? = null,
	val touchscreen: Boolean? = null,
)

@Serializable
class UseragentOsDeep private constructor(
	val icon: String? = null,
	val name: String? = null,
	val version: String? = null,
	val platform: String? = null,
)

@Serializable
class UseragentBrowserBrand private constructor(
	val brand: String,
	val version: String,
)

@Serializable
class UseragentBrowserDeep private constructor(
	val name: String? = null,
	val version: String? = null,
	val type: String? = null,
	val brands: List<UseragentBrowserBrand>? = null,
)

@Serializable
class UseragentEngineDeep private constructor(
	val icon: String? = null,
	val name: String? = null,
	val version: String? = null,
)

@Serializable
class UseragentBot private constructor(
	val name: String? = null,
	val category: String? = null,
	val vendor: String? = null,
	val url: String? = null,
)

@Serializable
class UseragentDeep private constructor(
	val device: UseragentDeviceDeep? = null,
	val os: UseragentOsDeep? = null,
	val browser: UseragentBrowserDeep? = null,
	val engine: UseragentEngineDeep? = null,
	val headless: Boolean? = null,
	val bot: UseragentBot? = null,
	val ai: Boolean? = null,
)

@Serializable
class Useragent private constructor(
	val client: UseragentClient? = null,
	val useragent: String,
	val device: UseragentDeviceDeep? = null,
	val os: UseragentOsDeep? = null,
	val browser: UseragentBrowserDeep? = null,
	val bot: Boolean,
	val mobile: Boolean,
	val engine: UseragentEngineDeep? = null,
	val headless: Boolean? = null,
	val ai: Boolean? = null,
	val botDetails: UseragentBot? = null,
)


/** One language by BCP 47 shortest code (en) or ISO 639-3 (eng). Codes are lowercase. */
@OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)
@kotlinx.serialization.KeepGeneratedSerializer
@Serializable(with = LanguageISOWireSerializer::class)
class Language private constructor(
	val language: String,
	val name: String? = null,
	val nameLocal: String? = null,
	val script: String? = null,
	val direction: String,

	@SerialName("iso_alpha3")
	val iso3: String? = null,
	val countries: List<String>? = null,
	
)
@OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)
private object LanguageISOWireSerializer:kotlinx.serialization.json.JsonTransformingSerializer<Language>(Language.generatedSerializer()) {
 override fun transformDeserialize(element:kotlinx.serialization.json.JsonElement):kotlinx.serialization.json.JsonElement = isoWireShape(element,"iso_alpha3","iso3")
}


/**
 * A parsed person name. Junk input returns valid false, never an error.
 * Gender comes from dictionary data and is null when the data does not decide.
 */
@Serializable
class Name private constructor(
	val name: String,
	val valid: Boolean,
	val prefix: String? = null,
	val first: String? = null,
	val middle: String? = null,
	val last: String? = null,
	val suffix: String? = null,
	val gender: String? = null,
	val salutation: String? = null,
	val short: String? = null,
	val directory: String? = null,
	val initials: String? = null,
)


@Serializable
class TimezoneNextDst private constructor(
	@kotlinx.serialization.json.JsonNames("at")
	val datetime: String,
	val dst: Boolean,
	val offset: String,
	val abbreviation: String? = null,
)

typealias Time = Timezone

/** Serving timezone IDs and their pinned rule edition. */
@Serializable
class TimeZones private constructor(
	val timezoneDatabaseVersion: String = "",
	val timezones: List<String>? = null,
	@kotlinx.serialization.json.JsonNames("at")
	val datetime: String? = null,
	val zones: List<TimeZoneEntry>? = null,
)

@Serializable
class Timezone private constructor(
	val location: TimeLocation? = null,
	/** Echoed on coordinate lookups only. */
	val latitude: Double? = null,
	val longitude: Double? = null,
	val timezone: String? = null,
	val abbreviation: String? = null,
	val offset: String? = null,
	val dst: Boolean? = null,
	@kotlinx.serialization.json.JsonNames("at")
	val datetime: String? = null,
	val unix: Long? = null,
	@Serializable(with = TimeDestinationsSerializer::class)
	val to: List<TimezoneConversionTarget>? = null,
	val targets: List<TimezoneConversionTarget>? = null,
	val standardOffset: String? = null,
	val standardOffsetSeconds: Int? = null,
	val dstOffsetSeconds: Int? = null,
	val season: TimeSeason? = null,
	val timezoneDatabaseVersion: String? = null,
	val resolution: TimeResolution? = null,
	val name: String? = null,
	val offsetSeconds: Int? = null,
	val offsetMinutes: Int? = null,
	val nextDst: TimezoneNextDst? = null,
)

/** Calendar facts. Invalid or ambiguous input has valid false and null calendar fields. */
@Serializable
class DateInfo private constructor(
	val date: String,
	val valid: Boolean,
	/** Unix time at midnight UTC, in seconds. */
	val unix: Long? = null,
	val to: String? = null,
	val days: Int? = null,
	val year: Int? = null,
	val month: Int? = null,
	val monthName: String? = null,
	val day: Int? = null,
	val weekday: Int? = null,
	val weekdayName: String? = null,
	val week: Int? = null,
	val weekYear: Int? = null,
	val dayOfYear: Int? = null,
	val quarter: Int? = null,
	val leap: Boolean? = null,
	val daysInMonth: Int? = null,
)

@Serializable
class Holiday private constructor(
	val date: String,
	val name: String,
	val nameLocal: String? = null,
	/** public for an official day off, observance for cultural days. */
	val type: String,
	val regions: List<String>? = null,
	val substitute: Boolean,
)

@Serializable
class HolidayYear private constructor(
	val country: String,
	val year: Int,
	val holidays: List<Holiday> = emptyList(),
	val month: Int? = null,
)

@Serializable
class HolidayDate private constructor(
	val country: String,
	val date: String,
	val holiday: Holiday? = null,
	val holidays: List<Holiday> = emptyList(),
	val completeness: String? = null,
)

@Serializable
class Elevation private constructor(
	val latitude: Double,
	val longitude: Double,
	val elevation: Double? = null,
	val elevationFt: Double? = null,
	val resolution: Double? = null,
)

/** Electoral district at the requested coordinates. Codes preserve leading zeros. */
@Serializable
class PointElectoral private constructor(
	val code: String,
	val name: String? = null,
	val congress: Int? = null,
)

@Serializable
class PointDeep private constructor(
	@JsonNames("city")
	val nearest: PointCity? = null,
	val elevation: Double? = null,
	val elevationFt: Double? = null,
	val resolution: Double? = null,
	val electoral: PointElectoral? = null,
)

@Serializable
class Point private constructor(
	@JsonNames("city")
	val nearest: PointCity? = null,
	val latitude: Double,
	val longitude: Double,
	val country: String? = null,
	val countryName: String? = null,
	val state: String? = null,
	val stateName: String? = null,
	@kotlinx.serialization.json.JsonNames("district")
	val county: String? = null,
	@kotlinx.serialization.json.JsonNames("district_name","districtName")
	val countyName: String? = null,

	val timezone: String? = null,
	val elevation: Double? = null,
	val elevationFt: Double? = null,
	val resolution: Double? = null,
	val electoral: PointElectoral? = null,
) {
    @Deprecated("Use county")
    val district: String? get() = county
    @Deprecated("Use countyName")
    val districtName: String? get() = countyName
}

@Serializable
class WeatherForecastPeriod private constructor(
	val name: String,
	val start: String? = null,
	val end: String? = null,
	val daytime: Boolean? = null,
	val temperature: Double? = null,
	val temperatureF: Double? = null,
	val precipitationChance: Double? = null,
	val windSpeed: Double? = null,
	val windSpeedMph: Double? = null,
	val windDirection: Double? = null,
	val condition: String? = null,
	val conditionName: String? = null,
	val conditionEmoji: String? = null,
)

@Serializable
class WeatherAlert private constructor(
	val event: String,
	val severity: String? = null,
	val urgency: String? = null,
	val headline: String? = null,
	val onset: String? = null,
	val expires: String? = null,
)

@Serializable
class WeatherHour private constructor(
	val at: String? = null,
	val daytime: Boolean? = null,
	val temperature: Double? = null,
	val temperatureF: Double? = null,
	val humidity: Double? = null,
	val precipitationChance: Double? = null,
	val windSpeed: Double? = null,
	val windSpeedMph: Double? = null,
	val windDirection: Double? = null,
	val condition: String? = null,
	val conditionName: String? = null,
	val conditionEmoji: String? = null,
	val feelsLike: Double? = null,
	val feelsLikeF: Double? = null,
	val windGust: Double? = null,
	val windGustMph: Double? = null,
)

@Serializable
class WeatherDeep private constructor(
	val forecast: List<WeatherForecastPeriod>? = null,
	val alerts: List<WeatherAlert>? = null,
	val hours: List<WeatherHour>? = null,
	val minutes: List<WeatherMinute>? = null,
	val days: List<WeatherDay>? = null,
	val air: WeatherAir? = null,
	val history: WeatherHistory? = null,
	val current: WeatherCurrentDeep? = null,
)

@Serializable
class WeatherCurrent private constructor(
	val temperature: Double? = null,
	val temperatureF: Double? = null,
	val feelsLike: Double? = null,
	val feelsLikeF: Double? = null,
	val humidity: Double? = null,
	val windSpeed: Double? = null,
	val windSpeedMph: Double? = null,
	val windDirection: Double? = null,
	val condition: String? = null,
	val conditionName: String? = null,
	val conditionEmoji: String? = null,
	val observedAt: String? = null,
	val dewpoint: Double? = null,
	val dewpointF: Double? = null,
	val windGust: Double? = null,
	val windGustMph: Double? = null,
	val pressure: Double? = null,
	val pressureInhg: Double? = null,
	val visibility: Double? = null,
	val visibilityMi: Double? = null,
)

@Serializable
class WeatherStation private constructor(
	val id: String,
	val name: String? = null,
	val distance: Double? = null,
	val distanceMi: Double? = null,
)

@Serializable
class Weather private constructor(
	val latitude: Double,
	val longitude: Double,
	val current: WeatherCurrent,
	val station: WeatherStation? = null,
	val forecast: List<WeatherForecastPeriod>? = null,
	val alerts: List<WeatherAlert>? = null,
	val hours: List<WeatherHour>? = null,
	val minutes: List<WeatherMinute>? = null,
	val days: List<WeatherDay>? = null,
	val air: WeatherAir? = null,
	val history: WeatherHistory? = null,
)

@Serializable
class EmojiSkin private constructor(
	val emoji: String,
	val tone: String,
	val unicode: String? = null,
	val hex: String? = null,
)

@Serializable
class Emoji private constructor(
	val emoji: String,
	val name: String? = null,
	val shortcodes: List<String> = emptyList(),
	val category: String? = null,
	val artwork: Map<String, EmojiArtwork>? = null,
	val subcategory: String? = null,
	val base: String? = null,
	val variants: List<EmojiVariant>? = null,
	val codepoints: List<String>? = null,
	val hex: String? = null,
	val status: String? = null,
	val version: String? = null,
	val keywords: List<String>? = null,
	val skins: List<EmojiSkin>? = null,
)

@Serializable
class EmojiSearch private constructor(
	val total: Int? = null,
	val nextOffset: Int? = null,
	val q: String? = null,
	val emojis: List<Emoji> = emptyList(),
	val next: String? = null,
)

@OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)
@kotlinx.serialization.KeepGeneratedSerializer
@Serializable(with = WeatherMinuteWireSerializer::class)
class WeatherMinute private constructor(
	val at: String? = null,
	/** Instantaneous precipitation rate in mm/hour. */
	val precipitationRate: Double? = null,
	/** Instantaneous precipitation rate in inches/hour. */
	val precipitationRateIn: Double? = null,
	val type: String? = null,
)

@OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)
private object WeatherMinuteWireSerializer : kotlinx.serialization.json.JsonTransformingSerializer<WeatherMinute>(WeatherMinute.generatedSerializer()) {
	override fun transformDeserialize(element: kotlinx.serialization.json.JsonElement): kotlinx.serialization.json.JsonElement =
		isoWireShape(isoWireShape(element, "precipitation_rate", "precipitation"), "precipitation_rate_in", "precipitation_in")
}

@Serializable
class WeatherDay private constructor(
	val date: String? = null,
	val high: Double? = null,
	val highF: Double? = null,
	val low: Double? = null,
	val lowF: Double? = null,
	val precipitationChance: Double? = null,
	val condition: String? = null,
	val conditionName: String? = null,
	val conditionEmoji: String? = null,
	val sunrise: String? = null,
	val sunset: String? = null,
	val moonPhase: String? = null,
	val moonPhaseName: String? = null,
	val moonPhaseEmoji: String? = null,
)

@Serializable
class WeatherAir private constructor(
	val aqi: Double? = null,
	val aqiName: String? = null,
	@SerialName("pm2_5") val pm25: Double? = null,
	val pm10: Double? = null,
)

@Serializable
class WeatherHistory private constructor(
	val date: String? = null,
	val high: Double? = null,
	val highF: Double? = null,
	val low: Double? = null,
	val lowF: Double? = null,
	val precipitation: Double? = null,
	val precipitationIn: Double? = null,
	val windMax: Double? = null,
	val windMaxMph: Double? = null,
	val sunrise: String? = null,
	val sunset: String? = null,
	val moonPhase: String? = null,
	val moonPhaseName: String? = null,
	val moonPhaseEmoji: String? = null,
)

@Serializable
class TimezoneConversionTarget private constructor(
	val timezone: String,
	val abbreviation: String? = null,
	val offset: String,
	val dst: Boolean,
	@kotlinx.serialization.json.JsonNames("at")
	val datetime: String,
	val unix: Long? = null,
	val name: String? = null,
	val offsetSeconds: Int? = null,
	val offsetMinutes: Int? = null,
)

@Serializable
class Address private constructor(
	val cityName: String? = null,
	val address: String? = null,
	val valid: Boolean,
	val registered: Boolean? = null,
	val number: String? = null,
	val street: String? = null,
	val unit: String? = null,
	val city: String? = null,
	@kotlinx.serialization.json.JsonNames("district")
	val county: String? = null,
	@kotlinx.serialization.json.JsonNames("district_name","districtName")
	val countyName: String? = null,
	val state: String? = null,
	val stateName: String? = null,
	val postal: String? = null,
	val country: String? = null,
	val countryName: String? = null,
	val latitude: Double? = null,
	val longitude: Double? = null,
	
	val electoral: PointElectoral? = null,
) {
    @Deprecated("Use county")
    val district: String? get() = county
    @Deprecated("Use countyName")
    val districtName: String? get() = countyName
}

@Serializable
class AddressSuggestion private constructor(
	val cityName: String? = null,
	val address: String,
	val number: String? = null,
	val street: String? = null,
	val unit: String? = null,
	val city: String? = null,
	val state: String? = null,
	val postal: String? = null,
	val latitude: Double? = null,
	val longitude: Double? = null,
)

@Serializable
class AddressSearch private constructor(
	val cityName: String? = null,
	val q: String,
	val postal: String? = null,
	val city: String? = null,
	val state: String? = null,
	val country: String? = null,
	val addresses: List<AddressSuggestion> = emptyList(),
	/** Why suggestions are empty: more_input, missing_context or no_matches. Null with suggestions. Open to future values. Operational failures are errors. */
	val reason: String? = null,
)

@Serializable
class CompanyCountry private constructor(
	val name: String? = null,
	val blocs: List<String> = emptyList(),
	/** Levy name, such as VAT, GST or sales tax. Null when unknown or not applicable. */
	val tax: String? = null,
)

@Serializable
class CompanyDeep private constructor(
	val activity: String? = null,
	val stateName: String? = null,
	val countryName: String? = null,
	val vat: String? = null,
	val gst: Boolean? = null,
	val acn: String? = null,
	val siren: String? = null,
	val siege: Boolean? = null,
	val kind: String? = null,
	val invoice: String? = null,
)

@Serializable
class Company private constructor(
	val company: String? = null,
	val valid: Boolean,
	val registered: Boolean? = null,
	val country: String? = null,
	val type: String? = null,
	val name: String? = null,
	val active: Boolean? = null,
	val address: String? = null,
	val city: String? = null,
	val state: String? = null,
	val postal: String? = null,
	val activity: String? = null,
	val stateName: String? = null,
	val countryName: String? = null,
	val vat: String? = null,
	val gst: Boolean? = null,
	val acn: String? = null,
	val siren: String? = null,
	val siege: Boolean? = null,
	val kind: String? = null,
	val invoice: String? = null,
)

@Serializable
class AddressDeep private constructor(
	val electoral: PointElectoral? = null,
)


@Serializable
class NAICSChild private constructor(
	val naics: String,
	val name: String,
)

/** A classification exclusion. Generic exclusions can have no linked codes. */
@Serializable
class NAICSExclusion private constructor(
	val description: String,
	val codes: List<NAICSChild> = emptyList(),
)

/** A query token corrected only during typo fallback. */
@Serializable
class NAICSCorrection private constructor(
	val from: String,
	val to: String,
)

/** The actual title, activity term or code that matched a search. */
@Serializable
class NAICSMatch private constructor(
	/** Currently name, term or naics. Future fields remain decodable. */
	val field: String,
	val text: String,
	/** Empty for exact, plural and prefix matches. */
	val corrections: List<NAICSCorrection> = emptyList(),
)

@Serializable
class NAICS private constructor(
	val naics: String,
	val name: String,
	val level: Int,
	val parent: String? = null,
	val parentName: String? = null,
	/** Search evidence, absent on direct lookup and older responses. */
	val match: NAICSMatch? = null,
	val year: Int,
	val country: String,
	val description: String? = null,
	val children: List<NAICSChild>? = null,
	val exclusions: List<NAICSExclusion>? = null,
)

@Serializable
class NAICSSearch private constructor(
	val q: String,
	val year: Int,
	val country: String,
	val results: List<NAICSSearchResult> = emptyList(),
	val industries: List<NAICSSearchResult> = emptyList(),
)


@OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)
@kotlinx.serialization.KeepGeneratedSerializer
@Serializable(with = CountryDeepWireSerializer::class)
class CountryDeep private constructor(
	/** Latest available GDP and GDP per person in current US dollars. */
	val gdp: Double? = null,
	val gdpPerCapita: Double? = null,
	/** Annual percent change; negative values indicate decline. */
	val populationGrowth: Double? = null,
	/** Shares of population, from 0 to 100. */
	val urbanPopulation: Double? = null,
	val internetUsers: Double? = null,
	@SerialName("iso_alpha3")
	val iso3: String? = null,
	@SerialName("iso_numeric")
	val numeric: Int? = null,
	val fullName: String? = null,
	val demonym: String? = null,
	val capital: String? = null,
	val capitalLat: Double? = null,
	val capitalLon: Double? = null,
	val region: String? = null,
	val subregion: String? = null,
	val population: Long? = null,
	@Deprecated("No longer returned; retained for source compatibility")
	@kotlinx.serialization.Transient
	val populationPeriod: String? = null,
	val area: Double? = null,
	/** Land area in km2. */
	val landArea: Double? = null,
	/** Water area in km2. */
	val waterArea: Double? = null,
	/** Coastline length in km. Zero is a known landlocked coastline. */
	val coastline: Double? = null,
	/** Mean elevation in metres above sea level. */
	val elevation: Double? = null,
	val lowestPoint: CountryElevationPoint? = null,
	val highestPoint: CountryElevationPoint? = null,
	val tld: String? = null,
	val borders: List<String>? = null,
	val blocs: List<String>? = null,
	/** Country tax reference; individual unknown facts remain null. */
	val tax: CountryTax? = null,
	/** Historical flat payload only; omitted from current encoding. */
	val taxIdFormat: String? = null,
	val taxIdRegex: String? = null,
	val weekStart: String? = null,
	val units: String? = null,
	val drivingSide: String? = null,
	val plugs: List<String>? = null,
	val voltage: Int? = null,
	val frequency: Int? = null,
	val emergency: CountryEmergency? = null,
	val postalFormat: String? = null,
	val postalRegex: String? = null,
	val ioc: String? = null,
	val fifa: String? = null,
	val plate: String? = null,
	val gdpUsd: Double? = null,
	val gdpPerCapitaUsd: Double? = null,
	val populationGrowthPercent: Double? = null,
	val urbanPopulationPercent: Double? = null,
	val internetUsersPercent: Double? = null,
	/** Average terrain elevation in meters above sea level. */
	val elevationAverage: Double? = null,
) {
 val taxRate:Double? get() = tax?.rate
}
@OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)
private object CountryDeepWireSerializer:kotlinx.serialization.json.JsonTransformingSerializer<CountryDeep>(CountryDeep.generatedSerializer()) {
 override fun transformDeserialize(element:kotlinx.serialization.json.JsonElement):kotlinx.serialization.json.JsonElement {
  val record=(isoWireShape(isoWireShape(element,"iso_alpha3","iso3"),"iso_numeric","numeric") as? kotlinx.serialization.json.JsonObject)?.toMutableMap() ?: return element
  val tax=record["tax"]
  if(tax !is kotlinx.serialization.json.JsonObject && (tax is kotlinx.serialization.json.JsonPrimitive && tax.isString || listOf("tax_rate","tax_id_format","tax_id_regex").any(record::containsKey))) {
   record["tax"]=kotlinx.serialization.json.buildJsonObject {
    put("name",tax ?: kotlinx.serialization.json.JsonNull)
    put("rate",record["tax_rate"] ?: kotlinx.serialization.json.JsonNull)
   }
  }
  record.remove("tax_rate")
  if(tax is kotlinx.serialization.json.JsonObject){record.remove("tax_id_format");record.remove("tax_id_regex")}
  return kotlinx.serialization.json.JsonObject(record)
 }
 override fun transformSerialize(element:kotlinx.serialization.json.JsonElement):kotlinx.serialization.json.JsonElement {
  val record=(isoWireShape(isoWireShape(element,"iso_alpha3","iso3"),"iso_numeric","numeric") as? kotlinx.serialization.json.JsonObject)?.toMutableMap() ?: return element
  for(key in listOf("tax_id_format","tax_id_regex","taxIdFormat","taxIdRegex"))record.remove(key)
  return kotlinx.serialization.json.JsonObject(record)
 }
}

@Serializable
class CountryElevationPoint private constructor(
	val name: String? = null,
	/** Elevation in metres above sea level. Values below sea level are negative. */
	val elevation: Double,
)


@Serializable
class StateTax private constructor(
	val name: String? = null,
	/** Reference rate in percent. */
	val rate: Double? = null,
)

@Serializable
class PostalTax private constructor(
	val name: String? = null,
	/** Combined ZIP rate and its components, in percent. */
	val rate: Double? = null,
	val rateState: Double? = null,
	val rateCounty: Double? = null,
	val rateCity: Double? = null,
	val rateSpecial: Double? = null,
)

@OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)
@kotlinx.serialization.KeepGeneratedSerializer
@Serializable(with=StateDeepWireSerializer::class)
class StateDeep private constructor(
	val population: Long? = null,
	@Deprecated("No longer returned; retained for source compatibility")
	@kotlinx.serialization.Transient
	val populationPeriod: String? = null,
	val area: Double? = null,
	val tax: StateTax? = null,
 /** Historical Deep read members retained for existing source consumers. */
 val fips:String? = null,
 val capital:String? = null,
 val areaCodes:List<String>? = null,
) { val taxRate:Double? get() = tax?.rate }
@OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)
private object StateDeepWireSerializer:kotlinx.serialization.json.JsonTransformingSerializer<StateDeep>(StateDeep.generatedSerializer()) {
 override fun transformDeserialize(element:kotlinx.serialization.json.JsonElement):kotlinx.serialization.json.JsonElement {
  val record=(element as? kotlinx.serialization.json.JsonObject)?.toMutableMap() ?: return element
  val tax=record["tax"]
  if(tax !is kotlinx.serialization.json.JsonObject && (tax is kotlinx.serialization.json.JsonPrimitive && tax.isString || record.containsKey("tax_rate"))) {
   record["tax"]=kotlinx.serialization.json.buildJsonObject {
    put("name",tax ?: kotlinx.serialization.json.JsonNull)
    put("rate",record["tax_rate"] ?: kotlinx.serialization.json.JsonNull)
   }
  }
  record.remove("tax_rate")
  return kotlinx.serialization.json.JsonObject(record)
 }
 override fun transformSerialize(element:kotlinx.serialization.json.JsonElement):kotlinx.serialization.json.JsonElement {
  val record=(element as? kotlinx.serialization.json.JsonObject)?.toMutableMap() ?: return element
  listOf("fips","capital","area_codes").forEach(record::remove)
  return kotlinx.serialization.json.JsonObject(record)
 }
}


@Serializable
class CountyDeep private constructor(
	val population: Long? = null,
	@Deprecated("No longer returned; retained for source compatibility")
	@kotlinx.serialization.Transient
	val populationPeriod: String? = null,
	/** Total area in km2 (land + water, or the official total). */
	val area: Double? = null,
	/** Land area in km2. Null when the source publishes total only. */
	val landArea: Double? = null,
	/** Water area in km2. Null when the source publishes total only. */
	val waterArea: Double? = null,
	@Serializable(with = CountySeatReader::class)
	val seat: CountySeat? = null,
	/** Median annual property tax payable on owner-occupied homes in this statistical area. Null when unsupported, missing or censored. */
	val propertyTax: PropertyTax? = null,
)


@Serializable
class CityDeep private constructor(
	val capitalOf: String? = null,
	val elevation: Double? = null,
	val elevationFt: Double? = null,
	val population: Long? = null,
	@Deprecated("No longer returned; retained for source compatibility")
	@kotlinx.serialization.Transient
	val populationPeriod: String? = null,
	/** Exact date and counting basis only when a reviewed dated observation was admitted. */
	val populationObservedOn: String? = null,
	val populationBasis: String? = null,
	val area: Double? = null,
	val landArea: Double? = null,
	val waterArea: Double? = null,
)


/** Postal-area property-tax estimate. Currency belongs to the surrounding Postal profile. */
@Serializable
class PostalPropertyTax private constructor(
	/** Median annual tax payable, not a rate or an individual property bill. */
	val annualMedian: Double,
	/** Present only in older richer responses. Current Postal currency is in the surrounding profile. */
	val currency: String? = null,
	/** Present only when an older response supplies its reporting period. */
	val period: String? = null,
)

@Serializable
class PostalDeep private constructor(
	val elevation: Double? = null,
	val elevationFt: Double? = null,
	val population: Long? = null,
	@Deprecated("No longer returned; retained for source compatibility")
	@kotlinx.serialization.Transient
	val populationPeriod: String? = null,
	/** Total area in km2. Null when the source has no water split. */
	val area: Double? = null,
	/** Land area in km2, where the source has it. */
	val landArea: Double? = null,
	/** Water area in km2, where the source has it. */
	val waterArea: Double? = null,
	val currency: String? = null,
	/** Same-country postal codes, preserving leading zeros and source order. */
	val neighbors: List<String>? = null,
	/** Null is unknown; an empty list is observed outside all covered areas. */
	val metros: List<PostalMetro>? = null,
	val tax: PostalTax? = null,
	/** Median annual property tax payable on owner-occupied homes in this statistical area. Null when unsupported, missing or censored. */
	val propertyTax: PostalPropertyTax? = null,
)





@Serializable
class CarrierDeep private constructor(
	/** Issuing rate-center city. */
	val city: String? = null,
	val state: String? = null,
	val stateName: String? = null,
)


@Serializable
class HlrDeep private constructor(
	/** Network diagnostics available from the last check. Null when unconfirmed. */
	val roaming: Boolean? = null,
	val roamingNetwork: String? = null,
	/** ISO2, uppercase. */
	val roamingCountry: String? = null,
	/** Serving network name at the last check. */
	val network: String? = null,
	val originalNetwork: String? = null,
	val mcc: String? = null,
	val mnc: String? = null,
)


@Serializable
class NAICSDeep private constructor(
	val description: String? = null,
	val children: List<NAICSChild>? = null,
	/** Classification exclusions. Null for omitted/null older responses. */
	val exclusions: List<NAICSExclusion>? = null,
)


@OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)
@kotlinx.serialization.KeepGeneratedSerializer
@Serializable(with=LanguageDeepWireSerializer::class)
class LanguageDeep private constructor(
 /** Historical Deep read members; current canonical responses keep these facts in Core. */
 @SerialName("iso_alpha3") val iso3:String? = null,
 val countries:List<String>? = null,
)
@OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)
private object LanguageDeepWireSerializer:kotlinx.serialization.json.JsonTransformingSerializer<LanguageDeep>(LanguageDeep.generatedSerializer()) {
 override fun transformDeserialize(element:kotlinx.serialization.json.JsonElement):kotlinx.serialization.json.JsonElement = isoWireShape(element,"iso_alpha3","iso3")
 override fun transformSerialize(element:kotlinx.serialization.json.JsonElement):kotlinx.serialization.json.JsonElement = kotlinx.serialization.json.JsonObject(emptyMap())
}


@Serializable
class NameDeep private constructor(
	val gender: String? = null,
	val short: String? = null,
	val directory: String? = null,
	val initials: String? = null,
)


@Serializable
class TimezoneDeep private constructor(
	val standardOffset: String? = null,
	val standardOffsetSeconds: Int? = null,
	val dstOffsetSeconds: Int? = null,
	val season: TimeSeason? = null,
	val timezoneDatabaseVersion: String? = null,
	val resolution: TimeResolution? = null,
	val name: String? = null,
	val offsetSeconds: Int? = null,
	val offsetMinutes: Int? = null,
	val nextDst: TimezoneNextDst? = null,
)


@Serializable
class TimezoneConversionTargetDeep private constructor(
	val name: String? = null,
	val offsetSeconds: Int? = null,
	val offsetMinutes: Int? = null,
)


@Serializable
class DateInfoDeep private constructor(
	val year: Int? = null,
	val month: Int? = null,
	val monthName: String? = null,
	val day: Int? = null,
	/** ISO weekday, Monday 1 through Sunday 7. */
	val weekday: Int? = null,
	val weekdayName: String? = null,
	val week: Int? = null,
	val weekYear: Int? = null,
	val dayOfYear: Int? = null,
	val quarter: Int? = null,
	val leap: Boolean? = null,
	val daysInMonth: Int? = null,
)


@Serializable
class EmojiDeep private constructor(
	val artwork: Map<String, EmojiArtwork>? = null,
	val subcategory: String? = null,
	val base: String? = null,
	val variants: List<EmojiVariant>? = null,
	val codepoints: List<String>? = null,
	val hex: String? = null,
	val status: String? = null,
	val version: String? = null,
	val keywords: List<String>? = null,
	val skins: List<EmojiSkin>? = null,
)


@Serializable
class WeatherCurrentDeep private constructor(
	val dewpoint: Double? = null,
	val dewpointF: Double? = null,
	val windGust: Double? = null,
	val windGustMph: Double? = null,
	val pressure: Double? = null,
	val pressureInhg: Double? = null,
	val visibility: Double? = null,
	val visibilityMi: Double? = null,
)


@Serializable
class PointCity private constructor(
	@JsonNames("id")
	val city: String? = null,
	val name: String? = null,
	val nameLocal: String? = null,
	val type: String? = null,
	val state: String? = null,
	val stateName: String? = null,
	val country: String? = null,
	val countryName: String? = null,
	val latitude: Double? = null,
	val longitude: Double? = null,
	val distance: Double? = null,
	val distanceMi: Double? = null,
)


@Serializable
class PostalMetroDeep private constructor(
	val metros: List<PostalMetro>? = null,
)


@Serializable
class StateCountyItemDeep private constructor(
	val population: Long? = null,
	@Deprecated("No longer returned; retained for source compatibility")
	@kotlinx.serialization.Transient
	val populationPeriod: String? = null,

)


@Serializable
class CountryEmergency private constructor(
	val police: String? = null,
	val ambulance: String? = null,
	val fire: String? = null,
)


@Serializable
class NAICSSearchResult private constructor(
	val naics: String,
	val name: String,
	val level: Int,
	val parent: String? = null,
	val parentName: String? = null,
	/** Search evidence, absent on direct lookup and older responses. */
	val match: NAICSMatch? = null,
	val description: String? = null,
	val children: List<NAICSChild>? = null,
	val exclusions: List<NAICSExclusion>? = null,
)

/** Property-tax estimate for an area, not a specific property. */
@Serializable
class PropertyTax private constructor(
	/** Median annual tax payable, in currency units adjusted to the final year of period. Not a tax rate or an individual property bill. */
	val annualMedian: Double,
	/** ISO 4217 currency code, currently USD. */
	val currency: String,
	/** Reporting period, YYYY-YYYY. Monetary amounts use the final year of this period. */
	val period: String,
)

@Serializable
class TimeResolution private constructor(
	val kind: String? = null,
	val policy: String? = null,
	val adjustmentSeconds: Int? = null,
	val alternatives: List<TimeResolutionAlternative>? = null,
)

@Serializable
class TimeResolutionAlternative private constructor(
	@kotlinx.serialization.json.JsonNames("at")
	val datetime: String? = null,
	val unix: Long? = null,
	val offset: String? = null,
)

@Serializable
class TimeZoneEntry private constructor(
	val timezone: String,
	val countries: List<String>,
	val area: String? = null,
	val abbreviation: String? = null,
	val offset: String,
	val offsetSeconds: Int,
	val dst: Boolean,
	val observesDst: Boolean,
)
@Serializable
class TimeTransitionState private constructor(
	@kotlinx.serialization.json.JsonNames("at")
	val datetime: String? = null,
	val offset: String? = null,
	val offsetSeconds: Int? = null,
	val abbreviation: String? = null,
	val dst: Boolean? = null,
)
@Serializable
class TimeTransition private constructor(
	@kotlinx.serialization.json.JsonNames("at")
	val datetime: String? = null,
	val before: TimeTransitionState? = null,
	val after: TimeTransitionState? = null,
	val changeSeconds: Int? = null,
)
@Serializable
class TimeSeason private constructor(
	val start: TimeTransition? = null,
	val end: TimeTransition? = null,
)

@Serializable
class TimeLocationInput private constructor(
	val type: String,
	val value: String,
)
@Serializable
class TimeLocationCandidate private constructor(
	@JsonNames("id")
	val city: String? = null,
	val name: String? = null,
	val country: String? = null,
	val state: String? = null,
	val timezone: String? = null,
	val latitude: Double? = null,
	val longitude: Double? = null,
)
@Serializable
class TimeLocation private constructor(
	@JsonNames("id")
	val city: String? = null,
	val input: TimeLocationInput? = null,
	val status: String? = null,
	val candidates: List<TimeLocationCandidate> = emptyList(),
	val truncated: Boolean = false,
	val source: String = "",
	val name: String? = null,
	val country: String? = null,
	val state: String? = null,
	val latitude: Double? = null,
	val longitude: Double? = null,
)

// Industry names for the existing US NAICS response contract.
typealias Industry = NAICS
typealias IndustryChild = NAICSChild
typealias IndustryCorrection = NAICSCorrection
typealias IndustryDeep = NAICSDeep
typealias IndustryExclusion = NAICSExclusion
typealias IndustryMatch = NAICSMatch
typealias IndustrySearch = NAICSSearch
typealias IndustrySearchResult = NAICSSearchResult


// Published compatibility declarations.












@Serializable
class EmojiBrowse private constructor(
	val emojis: List<Emoji> = emptyList(),
	val total: Int,
	val nextOffset: Int? = null,
	val next: String? = null,
)
@Serializable
class EmojiVariant private constructor(
	val emoji: String,
	val tones: List<String> = emptyList(),
	val unicode: String? = null,
	val hex: String? = null,
)
@Serializable
class EmojiCategory private constructor(val category: String, val subcategories: List<String> = emptyList())
@Serializable
class EmojiCategories private constructor(val categories: List<EmojiCategory> = emptyList())
/** UTF-16 code-unit positions. End is exclusive. */
@Serializable
class EmojiPosition private constructor(val start: Int, val end: Int)
@Serializable
class EmojiParseItem private constructor(val emoji: String, val name: String?, val shortcodes: List<String> = emptyList(), val category: String? = null, val artwork: Map<String, EmojiArtwork>? = null,
	val subcategory: String? = null,
	val base: String? = null,
	val variants: List<EmojiVariant>? = null,
	val codepoints: List<String>? = null,
	val hex: String? = null,
	val status: String? = null,
	val version: String? = null,
	val keywords: List<String>? = null,
	val skins: List<EmojiSkin>? = null, val positions: List<EmojiPosition> = emptyList())
@Serializable
class EmojiParse private constructor(val emojis: List<EmojiParseItem> = emptyList())

@Serializable
class EmojiArtwork private constructor(
	val license: String? = null,
	val licenseUrl: String? = null,
	val attribution: String? = null,
	val svg: String? = null,
	val png: Map<String, String> = emptyMap(),
)

@Serializable
class EmojiCompleteness private constructor(
 val complete: Boolean? = null,
)

@Serializable
class EmojiSource private constructor(
	val id: String,
	val version: String? = null,
	val sourceUrl: String,
	val license: String,
	val licenseUrl: String,
)

@Serializable
class EmojiNotice private constructor(
	val id: String,
	val license: String,
	val notice: String,
)

@Serializable
class EmojiArtworkCoverage private constructor(
	val svg: Int,
	val png: Int,
)

@Serializable
class EmojiFlagLicense private constructor(
	val license: String? = null,
	val licenseUrl: String? = null,
	val description: String? = null,
)

@Serializable
class EmojiArtworkSource private constructor(
	val style: String,
	val version: String? = null,
	val unicodeVersion: String? = null,
	val sourceUrl: String,
	val license: String,
	val licenseUrl: String,
	val attribution: String,
	val loadedCoverage: EmojiArtworkCoverage? = null,
	val flagLicense: EmojiFlagLicense? = null,
	val notices: List<String>,
)

@Serializable
class EmojiMetadata private constructor(
	val edition: String,
	val maxVersion: String? = null,
	val sourceVersion: String = "",
	val total: Int,
	val completeness: EmojiCompleteness,
	val sources: List<EmojiSource>,
	val artworkSources: List<EmojiArtworkSource>,
	val notices: List<EmojiNotice>,
)

@Serializable
class EmojiCatalog private constructor(
 val localization: EmojiCatalogLocalization? = null,
	val scope: EmojiCatalogScope? = null,
	val search: EmojiCatalogSearchFacts? = null,
	val metadata: EmojiMetadata,
	val total: Int,
	val emojis: List<Emoji>,
	val forms: Map<String, String>,
	val shortcodes: Map<String, Map<String, List<String>>>,
	val legacy: Map<String, String>,
)

@Serializable
class EmojiCatalogScope private constructor(
	val filters: Map<String,String>,
	val completeInventory: Boolean,
)

@Serializable
class EmojiNativeSearchFacts private constructor(
 val order: Int? = null,
	val name: String? = null,
	val keywords: List<String>,
)

@Serializable
class EmojiCatalogSearchFacts private constructor(
 val localizedKeywords: List<String>? = null,
	val native: Map<String,EmojiNativeSearchFacts>,
)

@Serializable
class EmojiUnresolved private constructor(
	val emoji: String? = null,
	val shortcode: String? = null,
	val start: Int,
	val end: Int,
	val reason: String,
)

@Serializable
class EmojiConversion private constructor(
	val text: String,
	val unresolved: List<EmojiUnresolved>,
)

@Serializable
class EmojiCatalogLocalization private constructor(
 val requestedLocale: String? = null, val resolvedLocale: String? = null, val translatedNames: Int, val translatedKeywords: Int, val fallbackNames: Int, val fallbackKeywords: Int,
)

@Serializable
class EmojiShortcodeSourceMetadata private constructor(
 val records: Int, val missingRecords: Int, val ambiguousAliases: Int,
)


@Serializable
class CityParent private constructor(
	@JsonNames("id")
	val city: String? = null,
	val name: String? = null,
	val nameLocal: String? = null,
	val country: String,
	val state: String? = null,
	val type: String? = null,
	val grain: String? = null,
	val level: String? = null,
)

@Serializable
class CityMatch private constructor(
	val type: String, val source: String = "", val value: String, val language: String? = null, val editDistance: Int? = null,
)

@Serializable
class CityResource private constructor(
	@JsonNames("id")
	val city: String? = null,
	val nameRomanized: String? = null,
	val romanizationLanguage: String? = null,
	val match: CityMatch? = null,
    val `object`: String? = null,
    val name: String? = null,
    val nameLocal: String? = null,
    val country: String? = null,
    val countryName: String? = null,
    val state: String? = null,
    val stateName: String? = null,
    @kotlinx.serialization.json.JsonNames("district")
    val county: String? = null,
    @kotlinx.serialization.json.JsonNames("district_name","districtName")
    val countyName: String? = null,
    val type: String? = null,
    val grain: String? = null,
    val latitude: Double? = null,
    val longitude: Double? = null,
    val timezone: String? = null,
    val distance: Double? = null,
    val distanceMi: Double? = null,
    val parent: CityParent? = null,
	val capitalOf: String? = null,
	val elevation: Double? = null,
	val elevationFt: Double? = null,
	val population: Long? = null,
	val populationPeriod: String? = null,
	val populationObservedOn: String? = null,
	val populationBasis: String? = null,
	val area: Double? = null,
	val landArea: Double? = null,
	val waterArea: Double? = null,
	val level: String? = null,
) {
    @Deprecated("Use county")
    val district: String? get() = county
    @Deprecated("Use countyName")
    val districtName: String? get() = countyName
}

@Serializable
class CityList private constructor(

    val cities: List<City>,


    val nextCursor: String? = null,
    val q: String? = null,
    val country: String? = null,
    val state: String? = null,
    val type: String? = null,
    val grain: String? = null,
	val next: String? = null,
	val level: String? = null,
)

@Serializable
class CityAmbiguityCandidate private constructor(
    val id: String,
    val `object`: String,
    val name: String? = null,
    val nameLocal: String? = null,
    val country: String? = null,
    val countryName: String? = null,
    val state: String? = null,
    val stateName: String? = null,
    val type: String? = null,
)

@Serializable
class CityRelations private constructor(
	@JsonNames("parent_id")
	@Serializable(with = CityReferenceReader::class)
	val parent: CityReference? = null,
	@JsonNames("city_id")
	val city: String? = null,
    val `object`: String? = null,
    val data: List<CityResource> = emptyList(),
    val hasMore: Boolean? = null,
    val url: String? = null,
    val nextCursor: String? = null,
    val relationship: String,
    val coverage: String,
	val next: String? = null,
	val cities: List<City> = emptyList(),
)

@Serializable
class CityDistance private constructor(
    val `object`: String? = null,
    val from: String,
    val to: String,
    val distance: Double? = null,
    val distanceMi: Double? = null,
    val method: String,
)

@Serializable
class CityNearbyCoordinates private constructor(

    val nearby: List<CityNearest>,


    val nextCursor: String? = null,
    val latitude: Double,
    val longitude: Double,
    val radius: Double,
    val unit: String,
	val next: String? = null,
)


@OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)
@kotlinx.serialization.KeepGeneratedSerializer
@Serializable(with = CurrencyISOWireSerializer::class)
class Currency private constructor(
	val currency: String? = null,
	val isoNumeric: Int? = null,
	val name: String? = null,
	val namePlural: String? = null,
	val symbol: String? = null,
	val symbolNative: String? = null,
	val digits: Int? = null,
	val countries: List<String>? = null,
	
)
@OptIn(kotlinx.serialization.ExperimentalSerializationApi::class)
private object CurrencyISOWireSerializer:kotlinx.serialization.json.JsonTransformingSerializer<Currency>(Currency.generatedSerializer()) {
 override fun transformDeserialize(element:kotlinx.serialization.json.JsonElement):kotlinx.serialization.json.JsonElement = isoWireShape(element,"iso_numeric","numeric")
}


@Serializable
class CurrencyRate private constructor(
	val base: String,
	val quote: String,
	val rate: Double,
	val date: String? = null,
	val amount: Double? = null,
	val converted: Double? = null,
	val source: String? = null,
)

@Serializable
class CurrencyDeep private constructor()



/** Legacy type spelling; use StateCountyItem. */
typealias StateDistrictItem = StateCountyItem

/** Legacy type spelling; use StateCounties. */
typealias StateDistricts = StateCounties

/** Legacy type spelling; use County. */
typealias District = County

/** Legacy type spelling; use CountyDeep. */
typealias DistrictDeep = CountyDeep

/** Legacy type spelling; use StateCountyItemDeep. */
typealias StateDistrictItemDeep = StateCountyItemDeep

private object IPAsnSerializer : JsonTransformingSerializer<Long>(Long.serializer()) {
    override fun transformDeserialize(element: JsonElement): JsonElement {
        val number = element.jsonPrimitive.content.removePrefix("AS").toLong()
        require(number in 0..4294967295L) { "Invalid AS number" }
        return JsonPrimitive(number)
    }
}
private object TimeDestinationsSerializer : JsonTransformingSerializer<List<TimezoneConversionTarget>>(ListSerializer(TimezoneConversionTarget.serializer())) {
    override fun transformDeserialize(element: JsonElement): JsonElement =
        if (element is JsonObject) JsonArray(listOf(element)) else element
}

@Serializable
class CityReference private constructor(val city: String)
@Serializable
class CompanyReference private constructor(val company: String)
@Serializable
class CountySeat private constructor(val city: String? = null, val name: String)

internal object CountySeatReader : JsonTransformingSerializer<CountySeat>(CountySeat.serializer()) {
    override fun transformDeserialize(element: JsonElement): JsonElement =
        if (element is JsonPrimitive && element.isString) buildJsonObject { put("name", element) } else element
}
internal object CompanyReferenceReader : JsonTransformingSerializer<CompanyReference>(CompanyReference.serializer()) {
    override fun transformDeserialize(element: JsonElement): JsonElement =
        if (element is JsonPrimitive && element.isString) buildJsonObject { put("company", element) } else element
}

internal object CityReferenceReader : JsonTransformingSerializer<CityReference>(CityReference.serializer()) {
    override fun transformDeserialize(element: JsonElement): JsonElement =
        if (element is JsonPrimitive && element.isString) buildJsonObject { put("city", element) } else element
}
