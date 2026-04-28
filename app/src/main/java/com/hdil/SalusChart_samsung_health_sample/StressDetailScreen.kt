package com.hdil.SalusChart_samsung_health_sample

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.requiredWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hdil.saluschart.core.chart.ChartMark
import com.hdil.saluschart.core.chart.ReferenceLineSpec
import com.hdil.saluschart.core.chart.chartDraw.LineStyle
import com.hdil.saluschart.core.chart.chartDraw.ReferenceLineType
import com.hdil.saluschart.ui.compose.charts.MinimalGaugeSegment
import com.hdil.saluschart.ui.compose.charts.MinimalLineChart
import com.hdil.saluschart.ui.compose.charts.MinimalMultiSegmentGauge
import com.hdil.saluschart.ui.compose.charts.LineChart

private val StressBg = Color(0xFFF2F2F4)
private val StressCardBg = Color(0xFFFDFDFE)
private val StressText = Color(0xFF17181C)
private val StressMuted = Color(0xFF85878F)
private val StressAxis = Color(0xFFD9D9DD)
private val StressRelaxed = Color(0xFF15B6E8)
private val StressLow = Color(0xFF6FE128)
private val StressModerate = Color(0xFFFFC928)
private val StressHigh = Color(0xFFFF9228)
private val StressSleepZone = Color(0xFFEDEBFA)

private val stressMonthData = listOf(
    ChartMark(0.0, 47.0, "3/24"),
    ChartMark(1.0, 49.0, "25"),
    ChartMark(2.0, 46.0, "26"),
    ChartMark(3.0, 52.0, "27"),
    ChartMark(4.0, 50.0, "28"),
    ChartMark(5.0, 48.0, "29"),
    ChartMark(6.0, 51.0, "30"),
    ChartMark(7.0, 49.0, "31"),
    ChartMark(8.0, 54.0, "4/1"),
    ChartMark(9.0, 50.0, "2"),
    ChartMark(10.0, 53.0, "3"),
    ChartMark(11.0, 47.0, "4"),
    ChartMark(12.0, 46.0, "5"),
    ChartMark(13.0, 48.0, "6"),
    ChartMark(14.0, 48.0, "7"),
    ChartMark(15.0, 50.0, "10"),
    ChartMark(16.0, 52.0, "11"),
    ChartMark(17.0, 55.0, "12"),
    ChartMark(18.0, 51.0, "4/13"),
    ChartMark(19.0, 50.0, "14"),
    ChartMark(20.0, 53.0, "15")
)

private val stressThroughDayData = listOf(
    ChartMark(0.0, 45.0),
    ChartMark(1.0, 39.0),
    ChartMark(2.0, 48.0),
    ChartMark(3.0, 44.0),
    ChartMark(4.0, 74.0),
    ChartMark(5.0, 56.0),
    ChartMark(6.0, 59.0),
    ChartMark(7.0, 43.0),
    ChartMark(8.0, 64.0),
    ChartMark(9.0, 51.0),
    ChartMark(10.0, 58.0),
    ChartMark(11.0, 54.0),
    ChartMark(12.0, 60.0),
    ChartMark(13.0, 50.0),
    ChartMark(14.0, 61.0),
    ChartMark(15.0, 53.0),
    ChartMark(16.0, 57.0),
    ChartMark(17.0, 47.0)
)

private val stressDailyAverageLine = ReferenceLineSpec(
    type = ReferenceLineType.THRESHOLD,
    y = 50.0,
    color = StressModerate.copy(alpha = 0.65f),
    strokeWidth = 1.dp,
    style = LineStyle.DASHED,
    showLabel = false
)

private val stressYAxisLabels = listOf(
    ReferenceLineSpec(
        type = ReferenceLineType.THRESHOLD,
        y = 100.0,
        color = StressMuted,
        strokeWidth = 0.dp,
        style = LineStyle.SOLID,
        label = "High",
        showLabel = true
    ),
    ReferenceLineSpec(
        type = ReferenceLineType.THRESHOLD,
        y = 0.0,
        color = StressMuted,
        strokeWidth = 0.dp,
        style = LineStyle.SOLID,
        label = "Relaxed",
        showLabel = true
    )
)

private val stressGaugeSegments = listOf(
    MinimalGaugeSegment(0.25f, StressRelaxed),
    MinimalGaugeSegment(0.25f, StressLow),
    MinimalGaugeSegment(0.25f, StressModerate),
    MinimalGaugeSegment(0.25f, StressHigh)
)

@Composable
fun StressDetailScreen(onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(StressBg)
            .statusBarsPadding()
    ) {
        StressTopBar(onBack)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            StressMonthChart()
            Spacer(Modifier.height(14.dp))
            StressSummaryCard()
            Spacer(Modifier.height(18.dp))
            StressThroughDayCard()
            Spacer(Modifier.height(18.dp))
            StressHourlyListCard()
            Spacer(Modifier.height(28.dp))
        }
    }
}

@Composable
private fun StressTopBar(onBack: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 4.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onBack) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.Black)
        }
        Text("Stress", fontSize = 30.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
        IconButton(onClick = {}) { Icon(Icons.Default.Share, null, tint = Color.Black) }
        IconButton(onClick = {}) { Icon(Icons.Outlined.BarChart, null, tint = Color.Black) }
        IconButton(onClick = {}) { Icon(Icons.Default.MoreVert, null, tint = Color.Black) }
    }
}

@Composable
private fun StressMonthChart() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(172.dp)
    ) {
        LineChart(
            modifier = Modifier
                .requiredWidth(560.dp)
                .height(148.dp)
                .align(Alignment.TopStart)
                .padding(start = 0.dp, end = 126.dp, top = 4.dp),
            data = stressMonthData,
            lineColor = StressModerate,
            strokeWidth = 2f,
            minY = 0.0,
            maxY = 100.0,
            showTitle = false,
            showYAxis = false,
            showPoint = true,
            pointRadius = Pair(7.dp, 0.dp),
            xLabel = "",
            yLabel = "",
            windowSize = 7,
            xLabelAutoSkip = false,
            referenceLines = stressYAxisLabels,
            contentPadding = PaddingValues(horizontal = 0.dp, vertical = 4.dp)
        )
    }
}

@Composable
private fun StressSummaryCard() {
    StressCardContainer {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
            Icon(Icons.Outlined.Info, contentDescription = null, tint = StressText.copy(alpha = 0.75f), modifier = Modifier.size(28.dp))
        }
        Text("Low", color = StressText, fontSize = 42.sp, fontWeight = FontWeight.Bold, modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center)
        Spacer(Modifier.height(6.dp))
        Text("Latest 12:30", color = StressMuted, fontSize = 17.sp, modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center)
        Spacer(Modifier.height(24.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
        ) {
            MinimalMultiSegmentGauge(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 42.dp),
                segments = stressGaugeSegments,
                markerRatio = 0.42f,
                markerColor = StressLow,
                label = "Low",
                bubbleColor = Color.Transparent,
                bubbleTextColor = Color.Transparent,
                barHeight = 50.dp,
                markerWidth = 46.dp,
                markerHeight = 34.dp
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 42.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(0.42f)
                        .align(Alignment.CenterStart),
                    contentAlignment = Alignment.CenterEnd
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .offset(y = 7.dp)
                            .clip(CircleShape)
                            .background(Color.White),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Bolt, contentDescription = null, tint = StressLow, modifier = Modifier.size(28.dp))
                    }
                }
            }
        }
        Row(
            Modifier
                .fillMaxWidth()
                .padding(horizontal = 42.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Relaxed", color = Color(0xFF1688B5), fontSize = 16.sp)
            Text("Daily avg.", color = Color(0xFF8D7B20), fontSize = 16.sp)
            Text("High", color = Color(0xFFB06013), fontSize = 16.sp)
        }
        Spacer(Modifier.height(28.dp))
    }
}

@Composable
private fun StressThroughDayCard() {
    StressCardContainer {
        Text("Stress through the day", color = Color.Black, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(28.dp))
        Box(Modifier.fillMaxWidth().height(230.dp)) {
            Canvas(Modifier.matchParentSize()) {
                drawRect(StressSleepZone, topLeft = Offset(0f, 0f), size = androidx.compose.ui.geometry.Size(size.width * 0.27f, size.height - 34f))
                drawRect(StressSleepZone, topLeft = Offset(size.width * 0.54f, 0f), size = androidx.compose.ui.geometry.Size(size.width * 0.09f, size.height - 34f))
                val axisY = size.height - 34f
                drawLine(StressAxis, Offset(0f, 0f), Offset(size.width, 0f), 1.4f)
                drawLine(StressAxis, Offset(0f, axisY), Offset(size.width, axisY), 1.4f)
                listOf(0f, size.width / 4f, size.width / 2f, size.width * 3f / 4f, size.width).forEach { x ->
                    drawLine(StressAxis.copy(alpha = 0.55f), Offset(x, 0f), Offset(x, axisY), 1.2f)
                }
                drawLine(StressModerate.copy(alpha = 0.45f), Offset(0f, axisY * 0.48f), Offset(size.width, axisY * 0.48f), 1.4f)
            }
            MinimalLineChart(
                modifier = Modifier
                    .width(124.dp)
                    .height(136.dp)
                    .align(Alignment.TopCenter)
                    .padding(top = 18.dp),
                data = stressThroughDayData,
                color = StressModerate,
                strokeWidth = 3.5f,
                padding = 0f,
                showPoints = false
            )
            Row(
                modifier = Modifier.align(Alignment.BottomCenter).fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                listOf("0", "6", "12", "18", "(h)").forEach {
                    Text(it, color = StressMuted, fontSize = 15.sp)
                }
            }
        }
        Spacer(Modifier.height(18.dp))
        StressLegendRow {
            LegendDash(StressModerate)
            Text("Daily avg.", color = StressMuted, fontSize = 16.sp)
            Spacer(Modifier.width(16.dp))
            Box(Modifier.size(16.dp).background(StressSleepZone))
            Text("Sleep, Exercise", color = StressMuted, fontSize = 16.sp)
        }
        Spacer(Modifier.height(26.dp))
        StressDistribution("High 7%", StressHigh, 0.07f)
        StressDistribution("Moderate 75%", StressModerate, 0.75f)
        StressDistribution("Low 14%", StressLow, 0.14f)
        StressDistribution("Relaxed 4%", StressRelaxed, 0.04f)
    }
}

@Composable
private fun StressHourlyListCard() {
    StressCardContainer {
        StressHourRow("Moderate", "12:00 - 12:59")
        DividerLine()
        StressHourRow("Moderate", "11:00 - 11:59")
        DividerLine()
        StressHourRow("Moderate", "10:00 - 10:59")
    }
}

@Composable
private fun StressCardContainer(content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier = Modifier
            .padding(horizontal = 14.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .background(StressCardBg)
            .padding(24.dp),
        content = content
    )
}

@Composable
private fun StressLegendRow(content: @Composable RowScope.() -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp), content = content)
}

@Composable
private fun LegendDash(color: Color) {
    Text("...", color = color, fontSize = 22.sp, fontWeight = FontWeight.Bold)
}

@Composable
private fun StressDistribution(label: String, color: Color, widthRatio: Float) {
    Row(Modifier.fillMaxWidth().padding(vertical = 11.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .width((260 * widthRatio.coerceAtLeast(0.08f)).dp)
                .height(26.dp)
                .clip(RoundedCornerShape(13.dp))
                .background(color)
        )
        Spacer(Modifier.width(16.dp))
        Text(label, color = StressText, fontSize = 17.sp)
    }
}

@Composable
private fun StressHourRow(label: String, time: String) {
    Row(Modifier.fillMaxWidth().padding(vertical = 16.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(label, color = StressText, fontSize = 22.sp, modifier = Modifier.weight(1f))
        Text(time, color = StressMuted, fontSize = 17.sp)
    }
}

@Composable
private fun DividerLine() {
    Box(Modifier.fillMaxWidth().height(1.dp).background(Color(0xFFE4E4E8)))
}
