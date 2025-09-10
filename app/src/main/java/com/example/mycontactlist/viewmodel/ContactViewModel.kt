package com.example.mycontactlist.viewmodel

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.mycontactlist.model.ContactResponse
import com.example.mycontactlist.network.ContactRequest
import com.example.mycontactlist.network.RetrofitInstance
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ContactViewModel : ViewModel() {
    val contactsLiveData = MutableLiveData<List<ContactResponse>>()

    fun fetchContacts() {
        RetrofitInstance.api.getContacts().enqueue(object : Callback<List<ContactResponse>> {
            override fun onResponse(call: Call<List<ContactResponse>>, response: Response<List<ContactResponse>>) {
                if (response.isSuccessful) {
                    contactsLiveData.value = response.body()
                }
            }
            override fun onFailure(call: Call<List<ContactResponse>>, t: Throwable) {
                Log.e("RetrofitError", "Add contact failed: ${t.message}")
            }
        })
    }

    fun addContact(name: String, phone: String) {
        RetrofitInstance.api.addContact(ContactRequest(name, phone)).enqueue(object : Callback<ContactResponse> {
            override fun onResponse(call: Call<ContactResponse>, response: Response<ContactResponse>) {
                fetchContacts()
            }
            override fun onFailure(call: Call<ContactResponse>, t: Throwable) {}
        })
    }

    fun deleteContact(id: Long) {
        RetrofitInstance.api.deleteContact(id).enqueue(object : Callback<ContactResponse> {
            override fun onResponse(call: Call<ContactResponse>, response: Response<ContactResponse>) {
                fetchContacts()
            }
            override fun onFailure(call: Call<ContactResponse>, t: Throwable) {}
        })
    }
}
