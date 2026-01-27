package com.oladahl.splitta.common.util

import android.content.Context
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import androidx.core.content.getSystemService
import com.oladahl.splitta.util.AppLogger
import com.oladahl.splitta.util.ConnectivityObserver
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

class AndroidConnectivityObserver(context: Context) : ConnectivityObserver {
    private val connectivityManager = context.getSystemService<ConnectivityManager>()!!

    override val isConnected: Flow<Boolean>
        get() = callbackFlow {
            val callback = object : ConnectivityManager.NetworkCallback() {
                override fun onCapabilitiesChanged(
                    network: Network,
                    networkCapabilities: NetworkCapabilities
                ) {
                    super.onCapabilitiesChanged(network, networkCapabilities)
                    AppLogger.testHej("On capabilities changed")
                    val connected = networkCapabilities.hasCapability(
                        NetworkCapabilities.NET_CAPABILITY_VALIDATED
                    )
                    trySend(connected)
                }

                override fun onUnavailable() {
                    super.onUnavailable()
                    AppLogger.testHej("On Unavailable")
                    trySend(false)
                }

                override fun onLost(network: Network) {
                    super.onLost(network)
                    AppLogger.testHej("On lost")
                    trySend(false)
                }

                override fun onAvailable(network: Network) {
                    super.onAvailable(network)
                    AppLogger.testHej("On available")
                    trySend(true)
                }
            }

            connectivityManager.registerDefaultNetworkCallback(callback)
            trySend(false) // Send initial value as false

            awaitClose {
                connectivityManager.unregisterNetworkCallback(callback)
            }
        }
}