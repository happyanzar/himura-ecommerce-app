package com.anzar.ecommerce
import androidx.test.core.app.ActivityScenario
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.shadows.ShadowLooper
import java.util.concurrent.TimeUnit

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class MainActivityLaunchTest {
    @Test fun mainActivityLaunchesPastSplash() {
        ActivityScenario.launch(MainActivity::class.java).use { scenario ->
            ShadowLooper.idleMainLooper(2, TimeUnit.SECONDS)
            scenario.onActivity { activity ->
                check(!activity.isFinishing) { "MainActivity finished during launch" }
            }
        }
    }
}
