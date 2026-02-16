package com.mecharip.base

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesTo
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.Provides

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
) {
    override fun toString(): String {
        return "Inventory(httpClient=$httpClient)"
    }
}

data class CustomerId(val value: String)
