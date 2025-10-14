package com.gideon.calorie_tracker

import com.gideon.core.domain.model.ActivityLevel
import com.gideon.core.domain.model.Gender
import com.gideon.core.domain.model.GoalType
import com.gideon.core.domain.model.UserInfo
import com.gideon.core.domain.preferences.Preferences

class PreferencesFake : Preferences {
    private var userInfo = UserInfo(
        gender = Gender.Male,
        age = 20,
        weight = 80f,
        height = 180,
        activityLevel = ActivityLevel.Medium,
        goalType = GoalType.KeepWeight,
        carbRatio = 0.4f,
        proteinRatio = 0.3f,
        fatRatio = 0.3f
    )

    override fun saveShouldShowOnboarding(shouldShow: Boolean) {
        // No-op for test
    }

    override fun loadShouldShowOnboarding(): Boolean = false

    override fun saveGender(gender: Gender) {
        userInfo = userInfo.copy(gender = gender)
    }

    override fun saveAge(age: Int) {
        userInfo = userInfo.copy(age = age)
    }

    override fun saveWeight(weight: Float) {
        userInfo = userInfo.copy(weight = weight)
    }

    override fun saveHeight(height: Int) {
        userInfo = userInfo.copy(height = height)
    }

    override fun saveActivityLevel(level: ActivityLevel) {
        userInfo = userInfo.copy(activityLevel = level)
    }

    override fun saveGoalType(type: GoalType) {
        userInfo = userInfo.copy(goalType = type)
    }

    override fun saveCarbRatio(ratio: Float) {
        userInfo = userInfo.copy(carbRatio = ratio)
    }

    override fun saveProteinRatio(ratio: Float) {
        userInfo = userInfo.copy(proteinRatio = ratio)
    }

    override fun saveFatRatio(ratio: Float) {
        userInfo = userInfo.copy(fatRatio = ratio)
    }

    override fun loadUserInfo(): UserInfo = userInfo
}