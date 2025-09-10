package com.example.mycontactlist.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.mycontactlist.databinding.ContactListItemBinding
import com.example.mycontactlist.model.ContactResponse

class ContactAdapter(
    val contacts: MutableList<ContactResponse>,
    private val listener: (ContactResponse) -> Unit
) : RecyclerView.Adapter<ContactAdapter.ContactViewHolder>() {

    inner class ContactViewHolder(val binding: ContactListItemBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(contact: ContactResponse) {
            binding.tvName.text = contact.name
            binding.tvPhone.text = contact.phone
            binding.root.setOnClickListener { listener(contact) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ContactViewHolder {
        val binding = ContactListItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ContactViewHolder(binding)
    }

    override fun getItemCount(): Int = contacts.size

    override fun onBindViewHolder(holder: ContactViewHolder, position: Int) {
        if (position < contacts.size) {
            val contact = contacts[position]
            holder.bind(contact)
        }
    }

    fun removeAt(position: Int) {
        contacts.removeAt(position)
        notifyItemRemoved(position)
    }

    fun replaceAll(list: List<ContactResponse>) {
        contacts.clear()
        contacts.addAll(list)
        notifyDataSetChanged()
    }
}
