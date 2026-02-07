package com.mecharip.base

import dev.zacsweers.metro.Qualifier
import kotlin.reflect.KClass

abstract class UserScope private constructor()
abstract class PayingCustomerScope private constructor()

@Qualifier
annotation class QualifierFor(val scope: KClass<*>)
