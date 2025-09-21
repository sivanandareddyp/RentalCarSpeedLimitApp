package com.example.rentalcarspeedlimitapp.communication

import android.content.Context

object CommunicationServiceFactory {
    fun getService(channelType: CommunicationChannelType, context: Context): CommunicationService {
        return when (channelType) {
            CommunicationChannelType.FIREBASE -> FirebaseCommunicationService(context)
            CommunicationChannelType.AWS -> AwsCommunicationService(context)
        }
    }
}
