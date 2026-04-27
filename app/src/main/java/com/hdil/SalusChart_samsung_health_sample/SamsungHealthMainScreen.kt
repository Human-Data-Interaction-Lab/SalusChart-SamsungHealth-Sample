package com.hdil.SalusChart_samsung_health_sample

import androidx.compose.foundation.clickable
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.DirectionsRun
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.outlined.Air
import androidx.compose.material.icons.outlined.Bedtime
import androidx.compose.material.icons.outlined.Bolt
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.FitnessCenter
import androidx.compose.material.icons.outlined.Flag
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material.icons.outlined.WaterDrop
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hdil.saluschart.core.chart.ChartMark
import com.hdil.saluschart.core.chart.ProgressChartMark
import com.hdil.saluschart.core.chart.RangeChartMark
import com.hdil.saluschart.ui.compose.charts.MiniActivityRings
import com.hdil.saluschart.ui.compose.charts.MinimalBarChart
import com.hdil.saluschart.ui.compose.charts.MinimalGaugeChart
import com.hdil.saluschart.ui.compose.charts.MinimalGaugeSegment
import com.hdil.saluschart.ui.compose.charts.MinimalHorizontalStackedBar
import com.hdil.saluschart.ui.compose.charts.MinimalMultiSegmentGauge
import com.hdil.saluschart.ui.compose.charts.MinimalProgressBar
import com.hdil.saluschart.ui.compose.charts.StackedBarSegment

// ── Theme colors ──────────────────────────────────────────────────────────────

private val SHBg         = Color(0xFFF2F2F7)
private val SHCardBg     = Color.White
private val SHGray       = Color(0xFF8E8E93)
private val SHOrange     = Color(0xFFFF9500)
private val SHDot        = Color(0xFFFF6B35)
private val SHBlue       = Color(0xFF5B8FD6)
private val SHSleepLight = Color(0xFF6B7ACA)

// ── Sample chart data ─────────────────────────────────────────────────────────

private val activityRingData = listOf(
    ProgressChartMark(x = 0.0, current = 2201.0, max = 6000.0, label = "Steps"),
    ProgressChartMark(x = 1.0, current = 19.0,   max = 60.0,   label = "Time"),
    ProgressChartMark(x = 2.0, current = 67.0,   max = 300.0,  label = "Cal")
)
private val activityRingColors = listOf(Color(0xFF34C759), Color(0xFF007AFF), Color(0xFFFF2D55))

private val heartRateGaugeData = RangeChartMark(
    x = 0.0,
    minPoint = ChartMark(x = 0.0, y = 78.0),
    maxPoint = ChartMark(x = 0.0, y = 104.0),
    label = "Heart Rate"
)

private val sleepGaugeData = RangeChartMark(
    x = 0.0,
    minPoint = ChartMark(0.0, 1.0),
    maxPoint = ChartMark(0.0, 7.5)
)

private val weightSegments = listOf(
    StackedBarSegment(value = 24.2f, color = Color(0xFFFF9500)),
    StackedBarSegment(value = 40.1f, color = Color(0xFF34C759)),
    StackedBarSegment(value = 3.2f,  color = Color(0xFF5B8FD6)),
    StackedBarSegment(value = 32.5f, color = Color(0xFFBDBDBD))
)

private val stressGaugeSegments = listOf(
    MinimalGaugeSegment(fraction = 0.2f, color = Color(0xFF5B8FD6)),
    MinimalGaugeSegment(fraction = 0.2f, color = Color(0xFF34C759)),
    MinimalGaugeSegment(fraction = 0.2f, color = Color(0xFFFFCC00)),
    MinimalGaugeSegment(fraction = 0.2f, color = Color(0xFFFF9500))
)

private val glucoseData = listOf(
    ChartMark(0.0, 85.0), ChartMark(1.0, 92.0), ChartMark(2.0, 78.0),
    ChartMark(3.0, 88.0), ChartMark(4.0, 95.0), ChartMark(5.0, 82.0),
    ChartMark(6.0, 90.0)
)

private val bloodOxygenData = listOf(
    ChartMark(0.0, 98.0), ChartMark(1.0, 97.0), ChartMark(2.0, 99.0),
    ChartMark(3.0, 98.0), ChartMark(4.0, 96.0), ChartMark(5.0, 97.0),
    ChartMark(6.0, 98.0)
)

// ── Main Screen ───────────────────────────────────────────────────────────────

@Composable
fun SamsungHealthMainScreen(
    onHeartRateClick: () -> Unit = {},
    onSleepClick: () -> Unit = {},
    onStepsClick: () -> Unit = {},
    onStressClick: () -> Unit = {}
) {
    Column(Modifier.fillMaxSize().background(SHBg)) {
        TopBar()
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Spacer(Modifier.height(4.dp))
            ActivityCard()
            HeartRateCard(onClick = onHeartRateClick)
            SleepCard(onClick = onSleepClick)
            StepsCard(onClick = onStepsClick)
            WeightCard()
            StressCard(onClick = onStressClick)
            Spacer(Modifier.height(8.dp))
        }
        BottomNav()
    }
}

// ── Top Bar ───────────────────────────────────────────────────────────────────

@Composable
private fun TopBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(SHBg)
            .statusBarsPadding()
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            "Samsung Health",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.weight(1f)
        )
        Icon(Icons.Outlined.Star, null, Modifier.size(24.dp), tint = Color.Black)
        Spacer(Modifier.width(16.dp))
        Box {
            Icon(Icons.Default.MoreVert, null, Modifier.size(24.dp), tint = Color.Black)
            OrangeDot(Modifier.align(Alignment.TopEnd).offset(x = 2.dp, y = (-2).dp))
        }
    }
}

// ── Card shell ────────────────────────────────────────────────────────────────

@Composable
private fun SHCard(content: @Composable BoxScope.() -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(SHCardBg),
        content = content
    )
}

// Unified layout: icon + value + unit / description / (bubble +) chart
@Composable
private fun SHCardDetailed(
    icon: ImageVector,
    value: String,
    unit: String,
    description: String,
    showDot: Boolean = false,
    onClick: (() -> Unit)? = null,
    chart: @Composable () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(SHCardBg)
            .then(if (onClick != null) Modifier.clickable { onClick() } else Modifier)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    GrayIcon(icon)
                    Spacer(Modifier.width(8.dp))
                    Text(value, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                    if (unit.isNotEmpty()) {
                        Spacer(Modifier.width(4.dp))
                        Text(unit, fontSize = 14.sp, color = SHGray,
                            modifier = Modifier.padding(bottom = 2.dp))
                    }
                }
                Spacer(Modifier.height(6.dp))
                Text(description, fontSize = 13.sp, color = SHGray)
            }
            chart()
        }
        if (showDot) OrangeDot(Modifier.align(Alignment.TopEnd).offset(x = (-12).dp, y = 12.dp))
    }
}

@Composable
private fun OrangeDot(modifier: Modifier = Modifier) {
    Box(modifier.size(8.dp).clip(CircleShape).background(SHDot))
}

@Composable
private fun GrayIcon(icon: ImageVector) {
    Box(
        modifier = Modifier.size(30.dp).clip(CircleShape).background(Color(0xFFBDBDBD)),
        contentAlignment = Alignment.Center
    ) {
        Icon(icon, contentDescription = null, modifier = Modifier.size(16.dp), tint = Color.White)
    }
}

// ── Cards ─────────────────────────────────────────────────────────────────────

@Composable
private fun ActivityCard() {
    SHCardDetailed(
        icon = Icons.AutoMirrored.Outlined.DirectionsRun,
        value = "2,201",
        unit = "steps",
        description = "Activity"
    ) {
        MiniActivityRings(
            modifier = Modifier.size(88.dp),
            rings = activityRingData,
            colors = activityRingColors,
            strokeWidth = 12f
        )
    }
}

@Composable
private fun HeartRateCard(onClick: () -> Unit) {
    SHCardDetailed(
        icon = Icons.Default.Favorite,
        value = "78",
        unit = "bpm",
        description = "Heart rate",
        showDot = true,
        onClick = onClick
    ) {
        MinimalGaugeChart(
            modifier = Modifier.width(130.dp).height(80.dp),
            data = heartRateGaugeData,
            containerMin = 60.0,
            containerMax = 120.0,
            containerColor = Color(0xFFEDEDED),
            rangeColor = SHOrange,
            label = "High",
            showRangeText = false,
            gaugeBarHeight = 12.dp

        )
    }
}

@Composable
private fun SleepCard(onClick: () -> Unit) {
    SHCardDetailed(
        icon = Icons.Outlined.Bedtime,
        value = "6h 30m",
        unit = "",
        description = "Sleep",
        onClick = onClick
    ) {
        MinimalGaugeChart(
            modifier = Modifier.width(130.dp).height(80.dp),
            data = sleepGaugeData,
            containerMin = 0.0,
            containerMax = 10.0,
            containerColor = Color(0xFFEDEDED),
            rangeColor = SHSleepLight,
            showRangeText = false,
            gaugeBarHeight = 12.dp,
            label = "23:00~05:30"
        )
    }
}

@Composable
private fun StepsCard(onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(SHCardBg)
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
                Text("4,680", fontSize = 32.sp, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(2.dp))
                Text("/ 6,000 steps", fontSize = 14.sp, color = SHGray)
            }
            Box(
                modifier = Modifier.width(150.dp).height(52.dp),
                contentAlignment = Alignment.BottomEnd
            ) {
                MinimalProgressBar(
                    modifier = Modifier.fillMaxSize(),
                    progress = 0.78f,
                    label = "78%",
                    trackColor = Color(0xFFEDEDED),
                    fillColor = Color(0xFF00C853),
                    bubbleColor = Color(0xFFD6F5DF),
                    bubbleTextColor = Color(0xFF0A7A32),
                    barHeight = 12.dp
                )
            }
        }
    }
}

@Composable
private fun WeightCard() {
    SHCardDetailed(
        icon = Icons.Outlined.FitnessCenter,
        value = "72.1",
        unit = "kg",
        description = "Weight"
    ) {
        MinimalHorizontalStackedBar(
            modifier = Modifier.width(130.dp).height(52.dp),
            segments = weightSegments,
            selectedSegmentIndex = 1,
            label = "Normal",
            trackColor = Color(0xFFEDEDED),
            bubbleColor = Color(0xFFD6F5DF),
            bubbleTextColor = Color(0xFF0A7A32),
            barHeight = 12.dp
        )
    }
}


@Composable
private fun StressCard(onClick: () -> Unit) {
    SHCardDetailed(
        icon = Icons.Outlined.Bolt,
        value = "Low",
        unit = "",
        description = "Stress",
        onClick = onClick
    ) {
        MinimalMultiSegmentGauge(
            modifier = Modifier.width(130.dp).height(52.dp),
            segments = stressGaugeSegments,
            markerRatio = 0.35f,
            markerColor = Color(0xFF34C759),
            label = "Low",
            barHeight = 12.dp,
            markerWidth = 36.dp,
            markerHeight = 20.dp,
        )
    }
}

// ── Bottom Navigation ─────────────────────────────────────────────────────────

@Composable
private fun BottomNav() {
    Column(Modifier.fillMaxWidth()) {
        Box(Modifier.fillMaxWidth().height(0.5.dp).background(Color(0xFFD1D1D6)))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(SHCardBg)
                .navigationBarsPadding()
                .padding(vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            NavIconItem(Icons.Default.Home,           "Home",     selected = true,  dotVisible = false)
            NavIconItem(Icons.Outlined.Flag,          "Together", selected = false, dotVisible = false)
            NavIconItem(Icons.Outlined.Explore,       "Discover", selected = false, dotVisible = true)
            NavIconItem(Icons.Outlined.FitnessCenter, "Fitness",  selected = false, dotVisible = true)
            NavIconItem(Icons.Default.Person,         "My page",  selected = false, dotVisible = false)
        }
    }
}

@Composable
private fun NavIconItem(icon: ImageVector, label: String, selected: Boolean, dotVisible: Boolean) {
    val tint = if (selected) Color.Black else SHGray
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box {
            Icon(icon, null, Modifier.size(24.dp), tint = tint)
            if (dotVisible) {
                OrangeDot(Modifier.align(Alignment.TopEnd).offset(x = 2.dp, y = (-2).dp))
            }
        }
        Text(label, fontSize = 10.sp, color = tint)
    }
}
