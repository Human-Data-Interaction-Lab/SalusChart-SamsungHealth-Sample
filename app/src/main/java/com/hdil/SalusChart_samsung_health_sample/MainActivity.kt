package com.hdil.SalusChart_samsung_health_sample

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.hdil.SalusChart_samsung_health_sample.ui.theme.SalusChartsamsunghealthsampleTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { App() }
    }
}

@Composable
private fun App() {
    var showHeartRateDetail by remember { mutableStateOf(false) }
    var showSleepDetail by remember { mutableStateOf(false) }
    var showStepsDetail by remember { mutableStateOf(false) }
    var showStressDetail by remember { mutableStateOf(false) }
    MaterialTheme {
        Surface(Modifier.fillMaxSize()) {
            when {
                showHeartRateDetail -> HeartRateDetailScreen(onBack = { showHeartRateDetail = false })
                showSleepDetail -> SleepDetailScreen(onBack = { showSleepDetail = false })
                showStepsDetail -> StepsDetailScreen(onBack = { showStepsDetail = false })
                showStressDetail -> StressDetailScreen(onBack = { showStressDetail = false })
                else -> SamsungHealthMainScreen(
                    onHeartRateClick = { showHeartRateDetail = true },
                    onSleepClick = { showSleepDetail = true },
                    onStepsClick = { showStepsDetail = true },
                    onStressClick = { showStressDetail = true }
                )
            }
        }
    }
}
