package com.mecharip.sharedkit

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesBinding
import dev.zacsweers.metro.Inject
import dev.zacsweers.metro.binding

@Inject
@ContributesBinding(AppScope::class, binding<com.mecharip.sharedkit.Foo>())
@ContributesBinding(AppScope::class, binding<com.mecharip.base.Foo>())
class FooImpl constructor() : Foo {
    override fun bar() {
    }

    override fun foo() {
    }
}
