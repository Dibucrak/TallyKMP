package com.tallykmp.app.platform

import platform.UIKit.UIImpactFeedbackGenerator
import platform.UIKit.UIImpactFeedbackStyle
import platform.UIKit.UINotificationFeedbackGenerator
import platform.UIKit.UINotificationFeedbackType

private class IosTallyHaptics : TallyHaptics {
    private val impactGenerator = UIImpactFeedbackGenerator(UIImpactFeedbackStyle.UIImpactFeedbackStyleLight)
    private val notificationGenerator = UINotificationFeedbackGenerator()

    override fun performTap() {
        impactGenerator.prepare()
        impactGenerator.impactOccurred()
    }

    override fun performGoalReached() {
        notificationGenerator.prepare()
        notificationGenerator.notificationOccurred(UINotificationFeedbackType.UINotificationFeedbackTypeSuccess)
    }
}

actual fun createPlatformHaptics(): TallyHaptics = IosTallyHaptics()
