/*
 * MQLauncher (based on Zalith Launcher 2)
 * Copyright (C) 2025-2026 MovTery <movtery228@qq.com> and contributors
 */

package com.movtery.zalithlauncher.viewmodel

import androidx.compose.runtime.Composable
import androidx.lifecycle.ViewModel
import com.movtery.zalithlauncher.sponsor.MonthlySponsors
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

sealed interface DataOperation {
    data object Loading : DataOperation
    data class Result(val data: MonthlySponsors) : DataOperation
    data class NoSponsors(val data: MonthlySponsors) : DataOperation
    data object Empty : DataOperation
}

sealed interface SponsorsOperation {
    data object None : SponsorsOperation
    data object Show : SponsorsOperation
    data object LastMonth : SponsorsOperation
}

class SponsorsViewModel : ViewModel() {
    private val _data = MutableStateFlow<DataOperation>(DataOperation.Empty)
    val data = _data.asStateFlow()

    private val _ui = MutableStateFlow<SponsorsOperation>(SponsorsOperation.None)
    val ui = _ui.asStateFlow()

    fun loadOnStart(showLastMonth: Boolean) {
        _ui.value = SponsorsOperation.None
    }

    fun refresh() {}

    fun openDialog() {
        _ui.value = SponsorsOperation.None
    }

    fun closeDialog() {
        _ui.value = SponsorsOperation.None
    }

    fun closeLastMonthDialog(settledMonth: String) {
        _ui.value = SponsorsOperation.None
    }
}

@Composable
fun SponsorsDialog(
    viewModel: SponsorsViewModel,
    onSupportClick: () -> Unit
) {
}
