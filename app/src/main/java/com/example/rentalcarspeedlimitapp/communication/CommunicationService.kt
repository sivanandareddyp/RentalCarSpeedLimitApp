package com.example.rentalcarspeedlimitapp.communication

import com.example.rentalcarspeedlimitapp.data.Customer


interface CommunicationService {
    fun notifyCompany(customer: Customer, currentSpeed: Int)
    fun alertUser(customer: Customer, currentSpeed: Int)
}
