package com.mecharip.metrodemo

import android.content.Context
import android.util.Log
import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.SingleIn
import com.mecharip.base.HttpClient
import com.mecharip.base.QualifierFor

interface FooRepository {
    fun foo()
}

@Inject
@SingleIn(AppScope::class)
@ContributesBinding(AppScope::class)
class FooRepositoryImpl(
    private val context: Context,
    @param:QualifierFor(AppScope::class) private val httpClient: HttpClient
) : FooRepository {

    override fun foo() {
        val x = context.getString(R.string.app_name)
        Log.d("Default", "x=$x, httpClient=$httpClient")
    }
}