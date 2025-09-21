package com.example.rentalcarspeedlimitapp.data

import com.example.rentalcarspeedlimitapp.communication.CommunicationChannelType

data class Customer(
    val id: String,
    val name: String,
    val maxSpeedLimit: Int,
    val channelType: CommunicationChannelType
)
