package com.example.dlscontroller

import kotlin.math.max
import kotlin.math.min

enum class TacticalMode {
    NORMAL,
    FAST_PASS,
    ATTACK,
    DEFENCE
}

data class PlayerState(
    val x: Float,
    val y: Float,
    val distance: Float,
    val isTeammate: Boolean
)

data class TacticalDecision(
    val mode: TacticalMode,
    val passPower: Float,
    val attackPower: Float,
    val continuousPass: Boolean,
    val message: String
)

class TacticalEngine {

    private var currentMode = TacticalMode.NORMAL
    private var continuousPassEnabled = true

    fun setMode(mode: TacticalMode) {
        currentMode = mode
    }

    fun enableContinuousPass(enabled: Boolean) {
        continuousPassEnabled = enabled
    }

    fun analyze(players: List<PlayerState>): TacticalDecision {

        val teammates = players.filter { it.isTeammate }

        val nearest = teammates.minByOrNull {
            it.distance
        }

        val passPower = when (currentMode) {
            TacticalMode.NORMAL -> 0.55f
            TacticalMode.FAST_PASS -> 0.85f
            TacticalMode.ATTACK -> 0.75f
            TacticalMode.DEFENCE -> 0.35f
        }

        val attackPower = when (currentMode) {
            TacticalMode.ATTACK -> 1.0f
            TacticalMode.FAST_PASS -> 0.65f
            TacticalMode.DEFENCE -> 0.25f
            TacticalMode.NORMAL -> 0.5f
        }

        val message = when {
            teammates.isEmpty() -> "Teammate not detected"
            nearest != null -> "Best teammate detected"
            else -> "Analyzing field"
        }

        return TacticalDecision(
            mode = currentMode,
            passPower = min(1f, max(0f, passPower)),
            attackPower = min(1f, max(0f, attackPower)),
            continuousPass = continuousPassEnabled,
            message = message
        )
    }

    fun getMode(): TacticalMode = currentMode
}
