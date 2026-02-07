package com.mecharip.base

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesTo
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.Provides
import dev.zacsweers.metro.SingleIn

@ContributesTo(AppScope::class)
interface HttpClientProvider {
    @QualifierFor(AppScope::class)
    @Provides
    fun provideAppHttpClient(): HttpClient {
        return HttpClient(name = "App")
    }
}

@ContributesTo(UserScope::class)
interface UserHttpClientProvider {
    @QualifierFor(UserScope::class)
    @Provides
    fun provideUserHttpClient(): HttpClient {
        return HttpClient(name = "User")
    }
}

class HttpClient(
    private val name: String
) {
    override fun toString(): String {
        return "HttpClient($name)"
    }
}

@Inject
class Inventory(
    @param:QualifierFor(UserScope::class) private val httpClient: HttpClient,
    private val paymentTier: PaymentTier?,
    private val customerId: CustomerId?
) {
    override fun toString(): String {
        return "Inventory(httpClient=$httpClient, paymentTier=$paymentTier, customerId=$customerId)"
    }
}

@SingleIn(PayingCustomerScope::class)
@Inject
class PaymentTier

data class CustomerId(val value: String)
