package com.mecharip.metrodemo

import dev.zacsweers.metro.AppScope
import dev.zacsweers.metro.ContributesIntoSet
import dev.zacsweers.metro.Inject

@Inject
//@ContributesIntoSet(AppScope::class, binding = binding<ViewModel<*, *>>())
@ContributesIntoSet(AppScope::class)
class MainViewModel : BaseViewModel<String, Nothing>("")
