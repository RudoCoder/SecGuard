package com.example.secguard.data.source.remote.nvd

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

/**
 * Data models for parsing NVD CVE responses
 * Based on NVD API v2.0 response structure
 */

@JsonClass(generateAdapter = true)
data class NvdResponse(
    @Json(name = "vulnerabilities") val vulnerabilities: List<NvdVulnerability>
)

@JsonClass(generateAdapter = true)
data class NvdVulnerability(
    @Json(name = "cve") val cve: NvdCve
)

@JsonClass(generateAdapter = true)
data class NvdCve(
    @Json(name = "id") val id: String,
    @Json(name = "sourceIdentifier") val sourceIdentifier: String?,
    @Json(name = "published") val published: String?,
    @Json(name = "lastModified") val lastModified: String?,
    @Json(name = "vulnStatus") val vulnStatus: String?,
    @Json(name = "descriptions") val descriptions: List<NvdDescription>?,
    @Json(name = "metrics") val metrics: NvdMetrics?
)

@JsonClass(generateAdapter = true)
data class NvdDescription(
    @Json(name = "lang") val lang: String,
    @Json(name = "value") val value: String
)

@JsonClass(generateAdapter = true)
data class NvdMetrics(
    @Json(name = "cvssMetricV31") val cvssV31: List<NvdCvss>?
)

@JsonClass(generateAdapter = true)
data class NvdCvss(
    @Json(name = "cvssData") val data: CvssData,
    @Json(name = "baseSeverity") val baseSeverity: String
)

@JsonClass(generateAdapter = true)
data class CvssData(
    @Json(name = "version") val version: String,
    @Json(name = "vectorString") val vectorString: String,
    @Json(name = "baseScore") val baseScore: Double,
    @Json(name = "baseSeverity") val baseSeverity: String
)
