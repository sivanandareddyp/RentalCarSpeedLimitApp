package com.example.rentalcarspeedlimitapp.domain

import android.car.Car
import android.car.hardware.property.CarPropertyManager
import android.content.Context
import android.util.Log
import com.example.rentalcarspeedlimitapp.communication.CommunicationServiceFactory
import com.example.rentalcarspeedlimitapp.data.Customer


class SpeedMonitor(private val context: Context) {

    private var car: Car? = null
    private var carPropertyManager: CarPropertyManager? = null

    fun startMonitoring(customer: Customer) {
        try {
            car = Car.createCar(context)
            carPropertyManager = car?.getCarManager(Car.PROPERTY_SERVICE) as CarPropertyManager

            // Registering listener for getting vehicle speed
            carPropertyManager?.registerCallback(
                object : CarPropertyManager.CarPropertyEventCallback {
                    override fun onChangeEvent(value: CarPropertyValue<*>) {
                        if (value.propertyId == VehiclePropertyIds.PERF_VEHICLE_SPEED) {
                            val speed = (value.value as? Float)?.toInt() ?: 0
                            checkSpeed(customer, speed)
                        }
                    }

                    override fun onErrorEvent(propId: Int, zone: Int) {
                        Log.e("SpeedMonitor", "Error reading vehicle property: $propId")
                    }
                },
                VehiclePropertyIds.PERF_VEHICLE_SPEED,
                CarPropertyManager.SENSOR_RATE_ONCHANGE
            )

            Log.d("SpeedMonitor", "Started monitoring speed for ${customer.name}")

        } catch (e: Exception) {
            Log.e("SpeedMonitor", "CarPropertyManager not available: ${e.message}")
        }
    }

    fun checkSpeed(customer: Customer, currentSpeed: Int) {
        if (currentSpeed > customer.maxSpeedLimit) {
            val service = CommunicationServiceFactory.getService(customer.channelType, context)
            service.notifyCompany(customer, currentSpeed)
            service.alertUser(customer, currentSpeed)
        } else {
            println("✅ Customer ${customer.name} is within speed limit. Current: $currentSpeed")
        }
    }

    fun stopMonitoring() {
        carPropertyManager?.unregisterCallback(object : CarPropertyManager.CarPropertyEventCallback {
            override fun onChangeEvent(value: CarPropertyValue<*>) {}
            override fun onErrorEvent(propId: Int, zone: Int) {}
        })
        car?.disconnect()
        Log.d("SpeedMonitor", "Stopped monitoring speed")
    }
}
