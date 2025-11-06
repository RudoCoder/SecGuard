package com.example.secguard.data.source.remote.nvd

import retrofit2.http.GET
import retrofit2.http.Query
import retrofit2.Response

/**
 * Retrofit interface for interacting with the NVD API.
 * Official docs: https://nvd.nist.gov/developers/vulnerabilities
 */
interface NvdApi {

    /**
     * Fetches vulnerabilities from NVD API.
     *
     * @param keyword optional search keyword (CVE ID, vendor, product, etc.)
     * @param startIndex pagination start index
     * @param resultsPerPage number of results per page (default 20)
     */
    @GET("rest/json/cves/2.0")
    suspend fun getVulnerabilities(
        @Query("keywordSearch") keyword: String? = null,
        @Query("startIndex") startIndex: Int = 0,
        @Query("resultsPerPage") resultsPerPage: Int = 20
    ): Response<NvdResponse>
}
