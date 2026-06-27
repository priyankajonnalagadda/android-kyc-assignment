package com.example.android_kyc_assignment.data

import retrofit2.http.GET

interface ApiService {

    @GET("users")
    suspend fun getCustomers(): CustomerResponse
}

data class CustomerResponse(
    val users: List<Customer>
)