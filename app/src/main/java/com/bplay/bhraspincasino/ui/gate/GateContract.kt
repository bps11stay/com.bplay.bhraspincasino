package com.bplay.bhraspincasino.ui.gate

enum class GateStage { Splash, Page, Offline }

data class GateState(val stage: GateStage = GateStage.Splash)

sealed interface GateIntent {
    data object ColdStart : GateIntent
    data object Restored : GateIntent
    data class PageReady(val url: String?) : GateIntent
    data object PageUnavailable : GateIntent
    data object NetworkBack : GateIntent
}

sealed interface GateCommand {
    data class Load(val url: String) : GateCommand
    data object Reload : GateCommand
}
