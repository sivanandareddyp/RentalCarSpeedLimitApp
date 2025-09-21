package com.example.rentalcarspeedlimitapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.rentalcarspeedlimitapp.communication.CommunicationChannelType
import com.example.rentalcarspeedlimitapp.data.Customer
import com.example.rentalcarspeedlimitapp.domain.SpeedMonitor

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val monitor = SpeedMonitor(this)

        val customerA = Customer("CUSTOMER001", "Siva", 80, CommunicationChannelType.FIREBASE)
        val customerB = Customer("CUSTOMER002", "Andy", 100, CommunicationChannelType.AWS)

        monitor.checkSpeed(customerA, 75)
        monitor.checkSpeed(customerA, 100)
        monitor.checkSpeed(customerB, 130)
    }
}
