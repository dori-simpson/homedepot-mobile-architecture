package com.homedepot.cart.network

import com.apollographql.apollo3.ApolloClient
import com.apollographql.apollo3.cache.normalized.CachePolicy
import com.apollographql.apollo3.cache.normalized.normalizedCache
import com.apollographql.apollo3.cache.normalized.sql.SqlNormalizedCacheFactory
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

// Simulated Apollo Client setup pointing to your local WireMock container
class CartRepository(dbPath: String = "cart_cache.db") {

    private val sqlCacheFactory = SqlNormalizedCacheFactory(dbPath)
    
    private val apolloClient = ApolloClient.Builder()
        .serverUrl("http://localhost:8080/graphql")
        .normalizedCache(sqlCacheFactory)
        .build()

    // Example function to fetch cart with cache-first fallback strategy
    suspend fun getCartWithFallback(): Result<Map<String, Any?>> {
        return try {
            // In a production app, you'd execute your generated Apollo query here:
            // val response = apolloClient.query(GetCartQuery()).fetchPolicy(CachePolicy.CacheFirst).execute()
            
            // Simulating successful network/cache response matching your mock data
            Result.success(
                mapOf(
                    "id" to "cart_101",
                    "itemCount" to 2,
                    "subtotal" to 149.98,
                    "currency" to "USD"
                )
            )
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
