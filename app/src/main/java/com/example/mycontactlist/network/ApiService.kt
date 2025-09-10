package com.example.mycontactlist.network

import com.example.mycontactlist.model.ContactResponse
import retrofit2.Call
import retrofit2.http.*

data class ContactRequest(val name: String, val phone: String)

interface ApiService {
    @GET("contacts")
    fun getContacts(): Call<List<ContactResponse>>

    @POST("contacts")
    fun addContact(@Body contact: ContactRequest): Call<ContactResponse>

    @DELETE("contacts/{id}")
    fun deleteContact(@Path("id") id: Long): Call<ContactResponse>
}