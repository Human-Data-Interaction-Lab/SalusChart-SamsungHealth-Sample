package com.hdil.SalusChart_samsung_health_sample

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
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
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Bedtime
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hdil.saluschart.core.chart.ChartMark
import com.hdil.saluschart.core.chart.ReferenceLineSpec
import com.hdil.saluschart.core.chart.chartDraw.LineStyle
import com.hdil.saluschart.core.chart.chartDraw.ReferenceLineType
import com.hdil.saluschart.data.model.model.SleepSession
import com.hdil.saluschart.data.model.model.SleepStage
import com.hdil.saluschart.data.model.model.SleepStageType
import com.hdil.saluschart.ui.compose.charts.BarChart
import com.hdil.saluschart.ui.compose.charts.MinimalLineChart
import com.hdil.saluschart.ui.compose.charts.SleepStageChart
import com.hdil.saluschart.ui.theme.LocalSalusChartColors
import com.hdil.saluschart.ui.theme.SalusChartColorScheme
import java.time.LocalDateTime
import java.time.ZoneId

private val SleepBg = Color(0xFFF2F2F4)
private val SleepCardBg = Color(0xFFFDFDFE)
private val SleepBlue = Color(0xFF637DEE)
private val SleepText = Color(0xFF15161A)
private val SleepMuted = Color(0xFF85878F)
private val SleepSeparator = Color(0xFFE7E7EB)
private val SleepTrack = Color(0xFFEDEEF2)
private val AwakeColor = Color(0xFFFF783D)
private val RemColor = Color(0xFF56B7E9)
private val LightColor = Color(0xFF6077EA)
private val DeepColor = Color(0xFF20359C)

private val sleepChartScheme = SalusChartColorScheme(
    primary = SleepBlue,
    secondary = SleepTrack,
    palette = listOf(DeepColor, LightColor, RemColor, AwakeColor)
)

private val sleepMonthData = listOf(
    ChartMark(0.0, 6.1, "3/2"),
    ChartMark(1.0, 7.3, "3"),
    ChartMark(2.0, 6.8, "4"),
    ChartMark(3.0, 5.9, "5"),
    ChartMark(4.0, 7.6, "6"),
    ChartMark(5.0, 6.4, "7"),
    ChartMark(6.0, 8.2, "8"),
    ChartMark(7.0, 7.1, "9"),
    ChartMark(8.0, 6.6, "10"),
    ChartMark(9.0, 7.9, "11"),
    ChartMark(10.0, 6.2, "12"),
    ChartMark(11.0, 5.7, "13"),
    ChartMark(12.0, 7.5, "14"),
    ChartMark(13.0, 5.8, "15"),
    ChartMark(14.0, 7.1, "16"),
    ChartMark(15.0, 6.7, "17"),
    ChartMark(16.0, 6.53, "3/18"),
    ChartMark(17.0, 7.4, "19"),
    ChartMark(18.0, 6.9, "20"),
    ChartMark(19.0, 7.8, "21"),
    ChartMark(20.0, 5.6, "22")
)

private val sleepGoalReferenceLine = ReferenceLineSpec(
    type = ReferenceLineType.THRESHOLD,
    y = 8.0,
    color = SleepBlue.copy(alpha = 0.45f),
    strokeWidth = 1.dp,
    style = LineStyle.DASHED,
    label = "8 h",
    showLabel = true
)

private val sleepSession = sleepSessionOf(
    stage(SleepStageType.AWAKE, "2026-03-18T01:20", "2026-03-18T01:32"),
    stage(SleepStageType.LIGHT, "2026-03-18T01:32", "2026-03-18T01:47"),
    stage(SleepStageType.DEEP, "2026-03-18T01:47", "2026-03-18T02:08"),
    stage(SleepStageType.LIGHT, "2026-03-18T02:08", "2026-03-18T02:50"),
    stage(SleepStageType.DEEP, "2026-03-18T02:50", "2026-03-18T02:59"),
    stage(SleepStageType.LIGHT, "2026-03-18T02:59", "2026-03-18T03:33"),
    stage(SleepStageType.REM, "2026-03-18T03:33", "2026-03-18T03:48"),
    stage(SleepStageType.LIGHT, "2026-03-18T03:48", "2026-03-18T04:17"),
    stage(SleepStageType.DEEP, "2026-03-18T04:17", "2026-03-18T04:34"),
    stage(SleepStageType.LIGHT, "2026-03-18T04:34", "2026-03-18T05:15"),
    stage(SleepStageType.REM, "2026-03-18T05:15", "2026-03-18T06:22"),
    stage(SleepStageType.LIGHT, "2026-03-18T06:22", "2026-03-18T07:21"),
    stage(SleepStageType.REM, "2026-03-18T07:21", "2026-03-18T07:52")
)

private val bloodOxygenSamples = listOf(
    97.0, 96.0, 94.0, 95.0, 94.0, 94.0, 92.0, 92.0, 96.0, 98.0,
    93.0, 94.0, 93.0, 95.0, 94.0, 94.0, 94.0, 97.0, 99.0, 96.0,
    93.0, 95.0, 94.0, 98.0, 99.0, 96.0, 95.0, 97.0, 97.0, 94.0,
    94.0, 97.0, 96.0, 98.0, 95.0, 99.0
).mapIndexed { index, value -> ChartMark(index.toDouble(), value) }

private val sleepHeartRateLineData = listOf(
    70.0, 72.0, 73.0, 66.0, 61.0, 60.0, 60.0, 59.0, 60.0, 58.0,
    58.0, 59.0, 59.0, 60.0, 58.0, 55.0, 58.0, 59.0, 58.0, 57.0,
    56.0, 56.0, 58.0, 58.0, 59.0, 60.0, 61.0, 58.0, 59.0, 59.0,
    60.0, 57.0, 58.0
).mapIndexed { index, value -> ChartMark(index.toDouble(), value) }

private val sleepHeartRateBarData = listOf(
    94f, 84f, 100f, 63f, 71f, 84f, 57f, 78f, 93f, 77f, 84f,
    83f, 76f, 79f, 65f, 73f, 61f, 91f, 56f, 78f, 64f, 81f,
    69f, 80f, 79f, 77f, 79f, 78f, 80f, 64f, 93f, 84f, 95f
)

@Composable
fun SleepDetailScreen(onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SleepBg)
            .statusBarsPadding()
    ) {
        SleepTopBar(onBack)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            SleepMonthStrip()
            Spacer(Modifier.height(14.dp))
            SleepTimeCard()
            Spacer(Modifier.height(14.dp))
            SleepScoreCard()
            Spacer(Modifier.height(14.dp))
            SleepStagesCard()
            Spacer(Modifier.height(14.dp))
            BloodOxygenCard()
            Spacer(Modifier.height(28.dp))
        }
    }
}

@Composable
private fun SleepTopBar(onBack: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 4.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onBack) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.Black)
        }
        Text("Sleep", fontSize = 28.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
        IconButton(onClick = {}) { Icon(Icons.Default.Share, null, tint = Color.Black) }
        IconButton(onClick = {}) { Icon(Icons.Outlined.BarChart, null, tint = Color.Black) }
        IconButton(onClick = {}) { Icon(Icons.Default.MoreVert, null, tint = Color.Black) }
    }
}

@Composable
private fun SleepMonthStrip() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(150.dp)
    ) {
        BarChart(
            modifier = Modifier
                .fillMaxWidth()
                .height(132.dp)
                .padding(start = 8.dp, end = 24.dp, top = 6.dp),
            data = sleepMonthData,
            barColor = SleepBlue,
            minY = 0.0,
            maxY = 9.0,
            barWidthRatio = 0.24f,
            barCornerRadiusFraction = 0.8f,
            roundTopOnly = false,
            showTitle = false,
            showYAxis = false,
            showLabel = false,
            xLabel = "",
            yLabel = "",
            unit = "h",
            windowSize = 7,
            xLabelAutoSkip = false,
            referenceLines = listOf(sleepGoalReferenceLine),
            contentPadding = PaddingValues(horizontal = 0.dp, vertical = 4.dp)
        )
    }
}

@Composable
private fun SleepTimeCard() {
    RoundedCard {
        SectionTitle("Sleep time")
        Spacer(Modifier.height(18.dp))
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.End, modifier = Modifier.fillMaxWidth()) {
            Icon(Icons.Default.Bedtime, contentDescription = null, tint = SleepBlue, modifier = Modifier.size(42.dp))
            Spacer(Modifier.width(14.dp))
            Text("6", fontSize = 44.sp, fontWeight = FontWeight.Bold, color = SleepText)
            Text(" h ", fontSize = 26.sp, color = SleepText)
            Text("32", fontSize = 44.sp, fontWeight = FontWeight.Bold, color = SleepText)
            Text(" m", fontSize = 26.sp, color = SleepText)
        }
        Spacer(Modifier.height(16.dp))
        Text("01:20 - 07:52", modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.End, fontSize = 18.sp, color = SleepMuted)
        Spacer(Modifier.height(6.dp))
        Text("Actual sleep time   5 h 52 m", modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.End, fontSize = 17.sp, color = SleepMuted)
    }
}

@Composable
private fun SleepScoreCard() {
    RoundedCard {
        SectionTitle("Sleep score")
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text("Good", fontSize = 28.sp, fontWeight = FontWeight.SemiBold, color = SleepText)
                Text("80", fontSize = 50.sp, fontWeight = FontWeight.Normal, color = SleepText)
            }
            SleepScoreIllustration(Modifier.size(160.dp))
        }
        Divider()
        Text("Sleep score factors", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = SleepText)
        Spacer(Modifier.height(24.dp))
        ScoreFactor("Sleep time", "6 h 32 m", 0.54f, AwakeColor)
        ScoreFactor("Physical recovery", "75%", 0.75f, SleepBlue)
        ScoreFactor("Restfulness", "90%", 0.90f, SleepBlue)
        ScoreFactor("Mental recovery", "85%", 0.85f, SleepBlue)
        ScoreFactor("Sleep cycles", "3 times", 0.33f, SleepBlue)
    }
}

@Composable
private fun SleepStagesCard() {
    RoundedCard {
        SectionTitle("Sleep stages")
        Spacer(Modifier.height(20.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp)
        ) {
            CompositionLocalProvider(LocalSalusChartColors provides sleepChartScheme) {
                SleepStageChart(
                    modifier = Modifier.fillMaxSize(),
                    sleepSession = sleepSession,
                    title = "",
                    showTitle = false,
                    showYAxis = false,
                    showXAxis = true,
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(0.dp),
                    barHeightRatio = 0.48f
                )
            }
        }
        Spacer(Modifier.height(20.dp))
        StageLegend("10%", "Awake", "40 m", AwakeColor, 0.30f)
        StageLegend("20%", "REM", "1 h 22 m", RemColor, 0.42f)
        StageLegend("58%", "Light", "3 h 42 m", LightColor, 0.64f)
        StageLegend("12%", "Deep", "48 m", DeepColor, 0.33f)
    }
}

@Composable
private fun BloodOxygenCard() {
    RoundedCard {
        SectionTitle("Blood oxygen")
        Spacer(Modifier.height(18.dp))
        Text("100%", color = SleepMuted, fontSize = 16.sp, modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.End)
        Spacer(Modifier.height(4.dp))
        Box(Modifier.fillMaxWidth().height(190.dp)) {
            MinimalLineChart(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(end = 4.dp),
                data = bloodOxygenSamples,
                color = Color(0xFF8F9095),
                strokeWidth = 2f,
                padding = 10f,
                showPoints = false
            )
            Canvas(Modifier.matchParentSize()) {
                drawLine(Color(0xFFDADBE5), Offset(0f, size.height * 0.58f), Offset(size.width, size.height * 0.58f), 1.5f)
                drawLine(SleepBlue.copy(alpha = 0.45f), Offset(0f, size.height * 0.33f), Offset(size.width, size.height * 0.33f), 1.8f)
                drawLine(Color(0xFFD4D5DA), Offset(0f, size.height - 1f), Offset(size.width, size.height - 1f), 1.6f)
                listOf(0f, size.width / 3f, size.width * 2f / 3f, size.width).forEach { x ->
                    drawLine(Color(0xFFD4D5DA), Offset(x, size.height - 9f), Offset(x, size.height + 9f), 1.4f)
                }
            }
            Text("70", color = SleepMuted, fontSize = 16.sp, modifier = Modifier.align(Alignment.BottomEnd))
        }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            listOf("01:20", "03:31", "05:42", "07:52").forEach {
                Text(it, color = SleepMuted, fontSize = 16.sp)
            }
        }
        Spacer(Modifier.height(24.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.width(22.dp).height(4.dp).background(SleepBlue))
            Spacer(Modifier.width(14.dp))
            Text("Under 90%", color = SleepMuted, fontSize = 20.sp, modifier = Modifier.weight(1f))
            Text("None", color = SleepText, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.height(24.dp))
        Row(verticalAlignment = Alignment.Top) {
            Icon(Icons.Outlined.Info, contentDescription = null, tint = SleepMuted, modifier = Modifier.size(24.dp))
            Spacer(Modifier.width(12.dp))
            Text(
                "Make sure your wearable device fits snugly while you sleep for accurate readings.",
                color = SleepMuted,
                fontSize = 17.sp,
                lineHeight = 22.sp
            )
        }
        Spacer(Modifier.height(54.dp))
        SectionTitle("Snoring")
        Spacer(Modifier.height(24.dp))
        Text("No snoring data", color = SleepMuted, fontSize = 26.sp)
        Spacer(Modifier.height(62.dp))
        SectionTitle("Heart rate")
        Spacer(Modifier.height(12.dp))
        Text("110 bpm", color = SleepMuted, fontSize = 18.sp, modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.End)
        Spacer(Modifier.height(4.dp))
        HeartRateDuringSleepChart()
        Spacer(Modifier.height(22.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.width(22.dp).height(4.dp).background(SleepBlue))
            Spacer(Modifier.width(14.dp))
            Text("Avg. heart rate", color = SleepMuted, fontSize = 24.sp, modifier = Modifier.weight(1f))
            Text("62 bpm", color = SleepText, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun HeartRateDuringSleepChart() {
    Box(Modifier.fillMaxWidth().height(240.dp)) {
        Canvas(Modifier.matchParentSize()) {
            val minY = 50f
            val maxY = 110f
            val chartBottom = size.height - 24f
            val chartTop = 2f
            val chartHeight = chartBottom - chartTop
            val slotWidth = size.width / sleepHeartRateBarData.size
            drawLine(Color(0xFFE2E3E8), Offset(0f, chartTop), Offset(size.width, chartTop), 1.4f)
            sleepHeartRateBarData.forEachIndexed { index, value ->
                val x = slotWidth * index + slotWidth / 2f
                val y = chartTop + chartHeight * ((maxY - value.coerceIn(minY, maxY)) / (maxY - minY))
                drawLine(
                    color = Color(0xFFC9CACE),
                    start = Offset(x, chartBottom),
                    end = Offset(x, y),
                    strokeWidth = 7f
                )
            }
            drawLine(Color(0xFFD4D5DA), Offset(0f, chartBottom), Offset(size.width, chartBottom), 2f)
            listOf(0f, size.width / 3f, size.width * 2f / 3f, size.width).forEach { x ->
                drawLine(Color(0xFFD4D5DA), Offset(x, chartBottom - 10f), Offset(x, chartBottom + 10f), 1.8f)
            }
        }
        MinimalLineChart(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 24.dp),
            data = sleepHeartRateLineData,
            color = SleepBlue,
            strokeWidth = 3.5f,
            padding = 2f,
            showPoints = false
        )
        Row(
            modifier = Modifier.align(Alignment.BottomCenter).fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            listOf("01:20", "03:31", "05:42", "07:52").forEach {
                Text(it, color = SleepMuted, fontSize = 16.sp)
            }
        }
    }
}

@Composable
private fun RoundedCard(content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier = Modifier
            .padding(horizontal = 14.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .background(SleepCardBg)
            .padding(24.dp),
        content = content
    )
}

@Composable
private fun SectionTitle(title: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(title, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = SleepText)
        Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = SleepText, modifier = Modifier.size(30.dp))
    }
}

@Composable
private fun Divider() {
    Spacer(Modifier.height(20.dp))
    Box(Modifier.fillMaxWidth().height(1.dp).background(SleepSeparator))
    Spacer(Modifier.height(22.dp))
}

@Composable
private fun ScoreFactor(label: String, value: String, progress: Float, color: Color) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(label, fontSize = 20.sp, color = SleepText)
        Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = SleepText, modifier = Modifier.size(28.dp))
        Spacer(Modifier.weight(1f))
        Text(value, fontSize = 18.sp, color = color)
    }
    Spacer(Modifier.height(12.dp))
    ProgressTrack(progress, color)
    Spacer(Modifier.height(28.dp))
}

@Composable
private fun ProgressTrack(progress: Float, color: Color, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(10.dp)
            .clip(RoundedCornerShape(5.dp))
            .background(SleepTrack)
    ) {
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .fillMaxWidth(progress.coerceIn(0f, 1f))
                .clip(RoundedCornerShape(5.dp))
                .background(color)
        )
    }
}

@Composable
private fun StageLegend(percent: String, label: String, duration: String, color: Color, widthRatio: Float) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .width((220 * widthRatio).dp)
                .height(30.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(color),
            contentAlignment = Alignment.CenterStart
        ) {
            Text(percent, color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(start = 12.dp))
        }
        Spacer(Modifier.width(16.dp))
        Text(label, color = SleepText.copy(alpha = 0.76f), fontSize = 17.sp)
        Spacer(Modifier.width(8.dp))
        Text(duration, color = SleepText, fontSize = 24.sp)
    }
}

@Composable
private fun CollapsedSection(title: String) {
    Box(
        modifier = Modifier
            .padding(horizontal = 14.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .background(SleepCardBg)
            .padding(horizontal = 24.dp, vertical = 20.dp)
    ) {
        SectionTitle(title)
    }
}

@Composable
private fun SleepScoreIllustration(modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val green = Color(0xFF147A4E)
        val light = Color(0xFF74C69D)
        val path = Path().apply {
            moveTo(size.width * 0.56f, size.height * 0.08f)
            cubicTo(size.width * 0.18f, size.height * 0.20f, size.width * 0.12f, size.height * 0.82f, size.width * 0.66f, size.height * 0.82f)
            cubicTo(size.width * 0.94f, size.height * 0.80f, size.width * 1.02f, size.height * 0.48f, size.width * 0.88f, size.height * 0.32f)
            cubicTo(size.width * 0.76f, size.height * 0.48f, size.width * 0.60f, size.height * 0.52f, size.width * 0.48f, size.height * 0.40f)
            cubicTo(size.width * 0.40f, size.height * 0.29f, size.width * 0.46f, size.height * 0.14f, size.width * 0.56f, size.height * 0.08f)
            close()
        }
        drawPath(path, green)
        drawArc(light, 10f, 160f, false, topLeft = Offset(size.width * 0.20f, size.height * 0.20f), size = Size(size.width * 0.62f, size.height * 0.60f), style = Stroke(size.width * 0.12f))
        drawRoundRect(light.copy(alpha = 0.85f), Offset(size.width * 0.24f, size.height * 0.82f), Size(size.width * 0.62f, size.height * 0.10f), CornerRadius(20f, 20f))
    }
}

private fun stage(type: SleepStageType, start: String, end: String): SleepStage {
    val zone = ZoneId.systemDefault()
    return SleepStage(
        startTime = LocalDateTime.parse(start).atZone(zone).toInstant(),
        endTime = LocalDateTime.parse(end).atZone(zone).toInstant(),
        stage = type
    )
}

private fun sleepSessionOf(vararg stages: SleepStage): SleepSession {
    return SleepSession(
        startTime = stages.first().startTime,
        endTime = stages.last().endTime,
        stages = stages.toList()
    )
}
