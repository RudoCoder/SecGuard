package com.example.secguard.data.source.remote.threatintel

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

/**
 * Retrofit interface for fetching threat intelligence blocklists.
 */
interface BlocklistApi {

    /**
     * Fetches a list of malicious IPs/domains from the threat intelligence provider.
     *
     * @param type Type of threat feed (e.g., "ip", "domain")
     * @param limit Maximum number of results to fetch
     */
    @GET("api/v1/blocklist")
    suspend fun getBlocklist(
        @Query("type") type: String = "ip",
        @Query("limit") limit: Int = 100
    ): Response<BlocklistResponse>
}
