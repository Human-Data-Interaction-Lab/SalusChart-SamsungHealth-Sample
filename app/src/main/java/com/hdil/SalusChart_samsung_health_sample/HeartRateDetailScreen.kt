package com.hdil.SalusChart_samsung_health_sample

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hdil.saluschart.core.chart.ChartMark
import com.hdil.saluschart.core.chart.RangeChartMark
import com.hdil.saluschart.core.chart.ReferenceLineSpec
import com.hdil.saluschart.core.chart.chartDraw.ReferenceLineType
import com.hdil.saluschart.ui.compose.charts.RangeBarChart
import com.hdil.saluschart.ui.compose.charts.RangeGaugeChart

// ── Colors ────────────────────────────────────────────────────────────────────

private val HRBg          = Color(0xFFF2F2F7)
private val HRCardBg      = Color.White
private val HROrange      = Color(0xFFFF9500)
private val HRGray        = Color(0xFF8E8E93)
private val HRGreen       = Color(0xFF34C759)
private val HRBlue        = Color(0xFF007AFF)
private val HRRestingZone = Color(0xFFFFCC80)
private val HRSeparator   = Color(0xFFE5E5EA)

// ── Monthly chart data (RangeChartMark with date labels) ──────────────────────

private val monthlyRangeData = listOf(
    RangeChartMark(x = 0.0, minPoint = ChartMark(0.0,  68.0), maxPoint = ChartMark(0.0, 142.0), label = "30"),
    RangeChartMark(x = 1.0, minPoint = ChartMark(1.0,  72.0), maxPoint = ChartMark(1.0, 138.0), label = "31"),
    RangeChartMark(x = 2.0, minPoint = ChartMark(2.0,  70.0), maxPoint = ChartMark(2.0, 120.0), label = "4/1"),
    RangeChartMark(x = 3.0, minPoint = ChartMark(3.0,  65.0), maxPoint = ChartMark(3.0,  67.0), label = "3"),
    RangeChartMark(x = 4.0, minPoint = ChartMark(4.0,  71.0), maxPoint = ChartMark(4.0, 135.0), label = "10"),
    RangeChartMark(x = 5.0, minPoint = ChartMark(5.0,  74.0), maxPoint = ChartMark(5.0, 148.0), label = "11"),
    RangeChartMark(x = 6.0, minPoint = ChartMark(6.0,  70.0), maxPoint = ChartMark(6.0, 140.0), label = "12"),
    RangeChartMark(x = 7.0, minPoint = ChartMark(7.0,  70.0), maxPoint = ChartMark(7.0, 156.0), label = "4/13"),
)

// ── Hourly range data (19 slots, one per hour 0–18) ──────────────────────────
// RangeChartMark per hour: min–max bpm range. Hours with no data use (0,0) → invisible.
// Labels are non-empty only for 0, 6, 12, 18 so only those x-axis ticks appear.

private val hourlyRangeData: List<RangeChartMark> = buildList {
    for (h in 0..18) {
        val lbl = if (h in listOf(0, 6, 12, 18)) h.toString() else ""
        when (h) {
            8  -> add(RangeChartMark(h.toDouble(), ChartMark(h.toDouble(), 70.0), ChartMark(h.toDouble(), 156.0), lbl))
            9  -> add(RangeChartMark(h.toDouble(), ChartMark(h.toDouble(), 73.0), ChartMark(h.toDouble(), 126.0), lbl))
            10 -> add(RangeChartMark(h.toDouble(), ChartMark(h.toDouble(), 70.0), ChartMark(h.toDouble(), 114.0), lbl))
            11 -> add(RangeChartMark(h.toDouble(), ChartMark(h.toDouble(), 74.0), ChartMark(h.toDouble(), 126.0), lbl))
            12 -> add(RangeChartMark(h.toDouble(), ChartMark(h.toDouble(), 71.0), ChartMark(h.toDouble(), 114.0), lbl))
            else -> add(RangeChartMark(h.toDouble(), ChartMark(h.toDouble(), 40.0), ChartMark(h.toDouble(), 40.0), lbl))
        }
    }
}

// ── Hourly breakdown list ─────────────────────────────────────────────────────

private val hourlyBreakdown = listOf(
    Triple("71-114 bpm", "12:00", "12:59"),
    Triple("74-126 bpm", "11:00", "11:59"),
    Triple("70-114 bpm", "10:00", "10:59"),
    Triple("74-126 bpm", "9:00",  "9:59"),
    Triple("70-156 bpm", "8:00",  "8:59"),
)

// ── Screen ────────────────────────────────────────────────────────────────────

@Composable
fun HeartRateDetailScreen(onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(HRBg)
            .statusBarsPadding()
    ) {
        HRTopBar(onBack)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            MonthlyHRChart()
            Spacer(Modifier.height(10.dp))
            DailyRangeCard()
            Spacer(Modifier.height(10.dp))
            HourlyChartCard()
            Spacer(Modifier.height(10.dp))
            HourlyBreakdownCard()
            Spacer(Modifier.height(32.dp))
        }
    }
}

// ── Top Bar ───────────────────────────────────────────────────────────────────

@Composable
private fun HRTopBar(onBack: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 4.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onBack) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.Black)
        }
        Text(
            "Heart rate",
            fontSize   = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier   = Modifier.weight(1f)
        )
        IconButton(onClick = {}) { Icon(Icons.Default.Share,     null, tint = Color.Black) }
        IconButton(onClick = {}) { Icon(Icons.Outlined.BarChart, null, tint = Color.Black) }
        IconButton(onClick = {}) { Icon(Icons.Default.MoreVert,  null, tint = Color.Black) }
    }
}

// ── Monthly Overview — RangeBarChart, windowSize=7, custom Y labels (no border) ─

@Composable
private fun MonthlyHRChart() {
    // Library paddingY=40f, paddingBottom=20f from RangeBarChartMath (hardcoded).
    // Outer Box = 240dp; chartAreaHeight = 220dp; contentPadding.top = 4dp.
    // These offsets align the label Column with the actual chart drawing bounds.
    val density = LocalDensity.current
    val chartTopPad    = 4.dp + with(density) { 40f.toDp() }
    val chartBottomPad = 16.dp + with(density) { 20f.toDp() }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp)
            .background(HRBg)
    ) {
        RangeBarChart(
            modifier                = Modifier.fillMaxSize(),
            data                    = monthlyRangeData,
            barColor                = HROrange,
            showTitle               = false,
            showYAxis               = false,
            windowSize              = 7,
            barWidthRatio           = 0.35f,
            barCornerRadiusFraction = 0.5f,
            roundTopOnly            = false,
            unit                    = "bpm",
            yTickStep               = 40.0,
            xLabelAutoSkip          = false,
            showLegend              = false,
            contentPadding          = PaddingValues(horizontal = 8.dp, vertical = 4.dp)
        )
        // Y-axis labels float on the right — no vertical border line
        Column(
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .fillMaxHeight()
                .padding(end = 6.dp, top = chartTopPad, bottom = chartBottomPad),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text("160", fontSize = 11.sp, color = HRGray)
            Text("40",  fontSize = 11.sp, color = HRGray)
        }
    }
}

// ── Daily Range Card — RangeGaugeChart ────────────────────────────────────────

@Composable
private fun DailyRangeCard() {
    RangeGaugeChart(
        modifier      = Modifier.padding(horizontal = 12.dp).fillMaxWidth(),
        minValue      = 40f,
        maxValue      = 220f,
        rangeStart    = 70f,
        rangeEnd      = 156f,
        recentValue   = 78f,
        unit          = "bpm",
        rangeColor    = HROrange,
        trackColor    = Color(0xFFE5E5EA),
        textGray      = HRGray,
        barHeight     = 26.dp,
        titleFontSize = 28,
    )
}

// ── Hourly Chart Card ─────────────────────────────────────────────────────────

@Composable
private fun HourlyChartCard() {
    Column(
        modifier = Modifier
            .padding(horizontal = 12.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(HRCardBg)
    ) {
        Text(
            "Min/max heart rate per hour",
            fontSize   = 15.sp,
            fontWeight = FontWeight.SemiBold,
            modifier   = Modifier.padding(horizontal = 16.dp, vertical = 14.dp)
        )
        Box(Modifier.fillMaxWidth().height(0.5.dp).background(HRSeparator))

        HourlyBarChart()

        Box(Modifier.fillMaxWidth().height(0.5.dp).background(HRSeparator))

        Column(
            modifier            = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            HourlyLegend()
        }
    }
}

// ── Hourly Bar Chart — RangeBarChart ─────────────────────────────────────────

@Composable
private fun HourlyBarChart() {
    val density = LocalDensity.current

    Box(Modifier.fillMaxWidth().height(220.dp)) {
        RangeBarChart(
            modifier                = Modifier.fillMaxSize(),
            data                    = hourlyRangeData,
            barColor                = HROrange,
            showTitle               = false,
            showYAxis               = true,
            barWidthRatio           = 0.5f,
            barCornerRadiusFraction = 0.5f,
            roundTopOnly            = false,
            unit                    = "bpm",
            yTickStep               = 40.0,
            xLabelAutoSkip          = false,
            referenceLines          = listOf(
                ReferenceLineSpec(
                    type      = ReferenceLineType.ZONE,
                    y         = 61.0,
                    yEnd      = 76.0,
                    color     = HRRestingZone,
                    showLabel = false
                )
            ),
            showLegend     = false,
            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp)
        )

        // Canvas overlay draws the blue resting-HR dot on top of the bars.
        // Mirrors library's internal coordinate math:
        //   inner canvas starts at offX=(contentPad 8dp + marginHorizontal 16dp)=24dp,
        //                          offY=(contentPad 4dp + showYAxis spacer 4dp)=8dp.
        //   Library paddingX=30f px, paddingY=40f px; niceMin=40, niceMax=160.
        Canvas(Modifier.matchParentSize()) {
            val offX    = with(density) { 24.dp.toPx() }
            val offY    = with(density) { 8.dp.toPx() }
            val libPadX = 30f
            val libPadY = 40f
            val canvasH = with(density) { 220.dp.toPx() }
            val chartW  = size.width - 2f * offX - 2f * libPadX
            val chartH  = canvasH - libPadY

            val slotCx = offX + libPadX + (chartW / 19f) * 8.5f
            val dotY   = offY + libPadY + chartH * ((160f - 80f) / (160f - 40f))

            drawCircle(HRBlue, with(density) { 5.dp.toPx() }, Offset(slotCx, dotY))
        }
    }
}

// ── Hourly Legend ─────────────────────────────────────────────────────────────

@Composable
private fun HourlyLegend() {
    LegendRow(
        indicator = {
            Box(
                modifier = Modifier
                    .size(width = 10.dp, height = 22.dp)
                    .clip(RoundedCornerShape(5.dp))
                    .background(HROrange)
            )
        },
        label = "Heart rate range"
    )
    LegendRow(
        indicator = {
            Box(
                modifier = Modifier
                    .size(width = 14.dp, height = 10.dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(Color(0xFFFFCCAA))
            )
        },
        label = "Average resting range",
        value = "61-76 bpm"
    )
    LegendRow(indicator = { LegendDot(HRBlue) }, label = "Resting heart rate", value = "80 bpm")
}

@Composable
private fun LegendDot(color: Color) {
    Box(modifier = Modifier.size(10.dp).clip(CircleShape).background(color))
}

@Composable
private fun LegendRow(
    indicator: @Composable () -> Unit,
    label: String,
    value: String = ""
) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        indicator()
        Spacer(Modifier.width(8.dp))
        Text(label, fontSize = 13.sp, color = HRGray, modifier = Modifier.weight(1f))
        if (value.isNotEmpty()) {
            Text(value, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
        }
    }
}

// ── Hourly Breakdown List ─────────────────────────────────────────────────────

@Composable
private fun HourlyBreakdownCard() {
    Column(
        modifier = Modifier
            .padding(horizontal = 12.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(HRCardBg)
    ) {
        hourlyBreakdown.forEachIndexed { index, (bpm, start, end) ->
            Row(
                modifier              = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment     = Alignment.CenterVertically
            ) {
                Text(bpm, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
                Text("$start - $end", fontSize = 13.sp, color = HRGray)
            }
            if (index < hourlyBreakdown.size - 1) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .height(0.5.dp)
                        .background(HRSeparator)
                )
            }
        }
    }
}
