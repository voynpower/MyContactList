package com.example.mycontactlist

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mycontactlist.adapter.ContactAdapter
import com.example.mycontactlist.databinding.ActivityMainBinding
import com.example.mycontactlist.model.ContactResponse
import com.example.mycontactlist.viewmodel.ContactViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: ContactViewModel by viewModels()
    private lateinit var adapter: ContactAdapter
    private val contacts = mutableListOf<ContactResponse>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = ContactAdapter(contacts) { contact ->
            Toast.makeText(this, "Clicked: ${contact.name}", Toast.LENGTH_SHORT).show()
        }
        binding.recycleView.layoutManager = LinearLayoutManager(this)
        binding.recycleView.adapter = adapter

        binding.addButton.setOnClickListener {
            val name = binding.editName.text.toString().trim()
            val phone = binding.editPhone.text.toString().trim()
            if (name.isNotEmpty() && phone.isNotEmpty()) {
                val newContact = ContactResponse(id = System.currentTimeMillis(), name = name, phone = phone)
                contacts.add(newContact)
                adapter.notifyItemInserted(contacts.size - 1)
                viewModel.addContact(name, phone)
                binding.editName.text.clear()
                binding.editPhone.text.clear()
            } else {
                Toast.makeText(this, "Ism va telefon kiriting!", Toast.LENGTH_SHORT).show()
            }
        }

        // Swipe to delete
        val itemTouchHelper = ItemTouchHelper(object : ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT or ItemTouchHelper.RIGHT) {
            override fun onMove(rv: RecyclerView, vh: RecyclerView.ViewHolder, target: RecyclerView.ViewHolder) = false
            override fun onSwiped(vh: RecyclerView.ViewHolder, dir: Int) {
                val pos = vh.adapterPosition
                if (contacts.isNotEmpty() && pos >= 0 && pos < contacts.size) {
                    val contact = contacts[pos]
                    viewModel.deleteContact(contact.id)
                    adapter.removeAt(pos)
                    Toast.makeText(this@MainActivity, "${contact.name} o‘chirildi", Toast.LENGTH_SHORT).show()
                }
            }

        })
        itemTouchHelper.attachToRecyclerView(binding.recycleView)

        viewModel.contactsLiveData.observe(this) { list ->
            list?.let {
                adapter.replaceAll(it)
            }
        }

        viewModel.fetchContacts()
    }
}

