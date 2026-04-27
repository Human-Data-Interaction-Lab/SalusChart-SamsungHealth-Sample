package com.hdil.SalusChart_samsung_health_sample

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.outlined.BarChart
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
import com.hdil.saluschart.ui.compose.charts.BarChart

private val StepsBg = Color(0xFFF2F2F4)
private val StepsCardBg = Color(0xFFFDFDFE)
private val StepsGreen = Color(0xFF15C972)
private val StepsText = Color(0xFF17181C)
private val StepsMuted = Color(0xFF85878F)
private val StepsAxis = Color(0xFFD5D6DA)
private val StepsOff = Color(0xFFC9CACE)

private val stepsDayData = listOf(
    ChartMark(0.0, 3500.0, "3/24"),
    ChartMark(1.0, 5200.0, "25"),
    ChartMark(2.0, 4800.0, "26"),
    ChartMark(3.0, 6100.0, "27"),
    ChartMark(4.0, 7300.0, "28"),
    ChartMark(5.0, 4200.0, "29"),
    ChartMark(6.0, 6700.0, "30"),
    ChartMark(7.0, 5800.0, "31"),
    ChartMark(8.0, 7600.0, "4/1"),
    ChartMark(9.0, 4500.0, "2"),
    ChartMark(10.0, 8200.0, "3"),
    ChartMark(11.0, 3900.0, "4"),
    ChartMark(12.0, 5400.0, "5"),
    ChartMark(13.0, 2100.0, "6"),
    ChartMark(14.0, 2800.0, "7"),
    ChartMark(15.0, 3600.0, "8"),
    ChartMark(16.0, 3100.0, "9"),
    ChartMark(17.0, 7600.0, "10"),
    ChartMark(18.0, 6900.0, "11"),
    ChartMark(19.0, 8300.0, "12"),
    ChartMark(20.0, 4234.0, "4/13")
)

private val stepsGoalLine = ReferenceLineSpec(
    type = ReferenceLineType.THRESHOLD,
    y = 6000.0,
    color = StepsGreen.copy(alpha = 0.55f),
    strokeWidth = 1.dp,
    style = LineStyle.DASHED,
    label = "6,000",
    showLabel = true
)

private val stepsHourlyData = listOf(
    ChartMark(0.0, 0.0, "0"),
    ChartMark(1.0, 0.0, ""),
    ChartMark(2.0, 0.0, ""),
    ChartMark(3.0, 0.0, ""),
    ChartMark(4.0, 0.0, ""),
    ChartMark(5.0, 0.0, ""),
    ChartMark(6.0, 0.0, "6"),
    ChartMark(7.0, 0.0, ""),
    ChartMark(8.0, 1620.0, ""),
    ChartMark(8.5, 2460.0, ""),
    ChartMark(9.0, 220.0, ""),
    ChartMark(10.0, 0.0, ""),
    ChartMark(11.0, 250.0, ""),
    ChartMark(11.5, 1840.0, ""),
    ChartMark(12.0, 920.0, "12"),
    ChartMark(12.4, 2060.0, ""),
    ChartMark(13.0, 0.0, ""),
    ChartMark(14.0, 0.0, ""),
    ChartMark(15.0, 0.0, ""),
    ChartMark(16.0, 0.0, ""),
    ChartMark(17.0, 0.0, ""),
    ChartMark(18.0, 1720.0, "18"),
    ChartMark(18.5, 950.0, ""),
    ChartMark(19.5, 180.0, ""),
    ChartMark(20.5, 280.0, ""),
    ChartMark(21.0, 1690.0, ""),
    ChartMark(21.5, 2380.0, ""),
    ChartMark(22.0, 3050.0, ""),
    ChartMark(22.5, 150.0, ""),
    ChartMark(23.0, 0.0, "(h)")
)

@Composable
fun StepsDetailScreen(onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(StepsBg)
            .statusBarsPadding()
    ) {
        StepsTopBar(onBack)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            StepsMonthChart()
            Spacer(Modifier.height(14.dp))
            StepsSummaryCard()
            Spacer(Modifier.height(18.dp))
            StepsByTimeCard()
            Text(
                "All steps, Updated 09:16",
                color = StepsMuted,
                fontSize = 17.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 32.dp, vertical = 22.dp),
                textAlign = TextAlign.End
            )
        }
    }
}

@Composable
private fun StepsTopBar(onBack: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 4.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onBack) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.Black)
        }
        Text("Steps", fontSize = 30.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
        IconButton(onClick = {}) { Icon(Icons.Default.Share, null, tint = Color.Black) }
        IconButton(onClick = {}) { Icon(Icons.Outlined.BarChart, null, tint = Color.Black) }
        IconButton(onClick = {}) { Icon(Icons.Default.MoreVert, null, tint = Color.Black) }
    }
}

@Composable
private fun StepsMonthChart() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(142.dp)
    ) {
        BarChart(
            modifier = Modifier
                .fillMaxWidth()
                .height(136.dp)
                .align(Alignment.TopCenter)
                .padding(start = 0.dp, end = 18.dp, top = 2.dp),
            data = stepsDayData,
            barColor = StepsGreen,
            minY = 0.0,
            maxY = 11000.0,
            barWidthRatio = 0.24f,
            barCornerRadiusFraction = 1f,
            roundTopOnly = false,
            showTitle = false,
            showYAxis = false,
            showLabel = false,
            xLabel = "",
            yLabel = "",
            unit = "steps",
            windowSize = 7,
            xLabelAutoSkip = false,
            referenceLines = listOf(stepsGoalLine),
            contentPadding = PaddingValues(horizontal = 0.dp, vertical = 4.dp)
        )
    }
}

@Composable
private fun StepsSummaryCard() {
    StepsCardContainer {
        Spacer(Modifier.height(40.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.Bottom
        ) {
            Text("4,234", color = StepsText, fontSize = 40.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.width(12.dp))
            Text("steps", color = StepsText, fontSize = 24.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 6.dp))
        }
        Spacer(Modifier.height(46.dp))
        StepsGoalProgress(
            modifier = Modifier
                .fillMaxWidth()
                .height(58.dp)
                .padding(horizontal = 28.dp),
            progress = 4234f / 6000f
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 46.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("0", color = StepsMuted, fontSize = 18.sp)
            Text("Target: 6,000", color = StepsMuted, fontSize = 18.sp)
        }
        Spacer(Modifier.height(54.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            StepMetric("7.81", "km")
            VerticalDivider()
            StepMetric("308", "Cal")
            VerticalDivider()
            StepMetric("4", "floors")
        }
        Spacer(Modifier.height(34.dp))
    }
}

@Composable
private fun StepsGoalProgress(modifier: Modifier = Modifier, progress: Float) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(29.dp))
            .background(Color(0xFFEAECEF))
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(progress.coerceIn(0f, 1f))
                .height(58.dp)
                .clip(RoundedCornerShape(29.dp))
                .background(StepsGreen)
        )
    }
}

@Composable
private fun StepsByTimeCard() {
    StepsCardContainer {
        Text("Steps by time of day", color = Color.Black, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(42.dp))
        Box(Modifier.fillMaxWidth().height(140.dp)) {
            BarChart(
                modifier = Modifier.fillMaxSize(),
                data = stepsHourlyData,
                barColor = StepsGreen,
                minY = 0.0,
                maxY = 3200.0,
                barWidthRatio = 0.34f,
                barCornerRadiusFraction = 1f,
                roundTopOnly = false,
                showTitle = false,
                showYAxis = false,
                showLabel = false,
                xLabel = "",
                yLabel = "",
                xLabelAutoSkip = false,
                contentPadding = PaddingValues(horizontal = 0.dp, vertical = 0.dp)
            )
            Canvas(Modifier.matchParentSize()) {
                val axisY = size.height - 45f
                drawLine(StepsAxis, Offset(0f, axisY), Offset(size.width, axisY), 1.8f)
                listOf(0f, size.width / 4f, size.width / 2f, size.width * 3f / 4f, size.width).forEach { x ->
                    drawLine(StepsAxis, Offset(x, axisY - 10f), Offset(x, axisY + 10f), 1.5f)
                }
            }
        }
    }
}

@Composable
private fun StepsCardContainer(content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier = Modifier
            .padding(horizontal = 14.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .background(StepsCardBg)
            .padding(24.dp),
        content = content
    )
}

@Composable
private fun StepMetric(value: String, unit: String) {
    Row(verticalAlignment = Alignment.Bottom) {
        Text(value, color = StepsText, fontSize = 27.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.width(6.dp))
        Text(unit, color = StepsText, fontSize = 20.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 3.dp))
    }
}

@Composable
private fun VerticalDivider() {
    Box(
        modifier = Modifier
            .width(1.dp)
            .height(34.dp)
            .background(Color(0xFFE0E1E5))
    )
}
