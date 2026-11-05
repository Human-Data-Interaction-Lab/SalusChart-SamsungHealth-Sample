package com.hdil.SalusChart_samsung_health_sample

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.outlined.DirectionsRun
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.platform.LocalDensity
import com.hdil.saluschart.core.chart.chartDraw.ChartDraw
import com.hdil.saluschart.core.chart.chartMath.ChartMath
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hdil.saluschart.core.chart.*
import com.hdil.saluschart.core.chart.chartDraw.YAxisPosition
import com.hdil.saluschart.ui.compose.charts.RangeBarChart

@Composable
fun HeartRateDetailScreen(onBack: () -> Unit) {
    BackHandler(onBack=onBack)
    var period by rememberSaveable {mutableIntStateOf(0)}
    var zoom by rememberSaveable {mutableStateOf(false)}
    Column(Modifier.fillMaxSize().background(HealthBackground).statusBarsPadding()) {
        Row(Modifier.fillMaxWidth().padding(12.dp),verticalAlignment=Alignment.CenterVertically) {
            IconButton(onClick=onBack) {Icon(Icons.AutoMirrored.Filled.ArrowBack,"Back")}
            Text("Heart rate",fontSize=24.sp,fontWeight=FontWeight.Bold,modifier=Modifier.weight(1f))
        }
        Row(Modifier.fillMaxWidth().padding(horizontal=24.dp,vertical=10.dp)) {
            listOf("Time","Day","Week","Month").forEachIndexed {i,name -> TextButton(onClick={period=i},modifier=Modifier.weight(1f).height(44.dp),colors=ButtonDefaults.textButtonColors(containerColor=if(period==i) Color(0xFFE7E7EA) else Color.Transparent)) {Text(name,color=if(period==i) Color.Black else HealthGray,fontWeight=if(period==i) FontWeight.Bold else FontWeight.Normal,fontSize=15.sp)} }
        }
        Column(Modifier.weight(1f).verticalScroll(rememberScrollState()).navigationBarsPadding().padding(horizontal=12.dp),verticalArrangement=Arrangement.spacedBy(20.dp)) {
            Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(30.dp)).background(Color.White).padding(if (period == 2) 24.dp else 18.dp)) {
                Row(Modifier.fillMaxWidth(),verticalAlignment=Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(when(period) {0,1 -> "Sep 10 (Thu)";2 -> "Sep 4 – 10";else -> "September 2026"},color=HealthGray,fontSize=16.sp)
                        Spacer(Modifier.height(if (period == 2) 16.dp else 36.dp))
                        Row(verticalAlignment=Alignment.Bottom) {Text(if(period==0) "99–136" else "58–148",fontSize=40.sp,fontWeight=FontWeight.Bold,modifier=if (period == 2) Modifier.alignByBaseline() else Modifier);Text(" bpm",color=Color(0xFF66666B),fontSize=20.sp,modifier=if (period == 2) Modifier.alignByBaseline() else Modifier.padding(bottom=6.dp))}
                    }
                    Box(Modifier.size(64.dp).clip(CircleShape).background(Color(0xFFF1EDF7)),contentAlignment=Alignment.Center) {Icon(Icons.Default.Favorite,null,Modifier.size(44.dp),tint=HealthPink)}
                }
                Spacer(Modifier.height(if (period == 2) 32.dp else 100.dp))
                Column(Modifier.fillMaxWidth()) {
                    HeartRangePlot(Modifier.fillMaxWidth().height(if(zoom) 340.dp else 240.dp),period=period)
                    FilledTonalIconButton(onClick={zoom = !zoom},modifier=Modifier.align(Alignment.End), colors=IconButtonDefaults.filledTonalIconButtonColors(containerColor=Color(0xFFF0F0F2))) {Icon(if(zoom) Icons.Default.ZoomOut else Icons.Default.ZoomIn,if(zoom) "Zoom out" else "Zoom in")}
                }
                Spacer(Modifier.height(8.dp))
            }
            Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(28.dp)).background(Color.White).padding(20.dp),verticalAlignment=Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {Text(if(period==0) "114 bpm" else "Resting heart rate  62 bpm",fontSize=22.sp);Text(if(period==0) "9:43 AM – 9:56 AM" else "Average for this period",color=HealthGray,fontSize=14.sp)}
                Icon(Icons.AutoMirrored.Outlined.DirectionsRun,"Walking",tint=HealthGray)
            }
            Text("Other data from this period",color=HealthGray,fontWeight=FontWeight.SemiBold,fontSize=15.sp,modifier=Modifier.padding(start=16.dp))
            Row(Modifier.horizontalScroll(rememberScrollState()),horizontalArrangement=Arrangement.spacedBy(10.dp)) {
                listOf(Icons.Default.Bolt to "Stress",Icons.Outlined.GraphicEq to "Vitals",Icons.AutoMirrored.Outlined.DirectionsRun to "Exercise",Icons.Outlined.WbSunny to "Energy score").forEach {(icon,label) -> Column(Modifier.width(112.dp).height(112.dp).clip(RoundedCornerShape(24.dp)).background(Color(0xFFE8E8EB)),horizontalAlignment=Alignment.CenterHorizontally,verticalArrangement=Arrangement.Center) {Icon(icon,null,Modifier.size(32.dp),tint=HealthGray);Spacer(Modifier.height(12.dp));Text(label,fontSize=13.sp,color=Color(0xFF69696D))} }
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}

/** Shared SalusChart range-bar rendering for the home tile and detail periods. */
@Composable
internal fun HeartRangePlot(modifier: Modifier = Modifier, overview: Boolean = false, period: Int = 0) {
    val data = remember(overview,period) {
        if(overview) (0..23).map {h ->
            val low = listOf(62,60,58,61,60,59,57,58,61,64,70,76,74,72,68,66,71,67,65,64,63,62,61,62)[h].toDouble()
            val high = low + if(h==4) 65 else 15 + h%5*4
            RangeChartMark(h.toDouble(),ChartMark(h.toDouble(),low),ChartMark(h.toDouble(),high),when(h) {0 -> "12 AM";6 -> "6 AM";12 -> "12 PM";18 -> "6 PM";else -> ""})
        } else if(period==0) (0..23).map {h -> RangeChartMark(h.toDouble(),ChartMark(h.toDouble(),if(h==9) 99.0 else 50.0),ChartMark(h.toDouble(),if(h==9) 136.0 else 50.0),when(h) {0 -> "12 AM";6 -> "6 AM";12 -> "12 PM";18 -> "6 PM";else -> ""})}
        else {
            val count = when(period) {1 -> 24;2 -> 7;else -> 30}
            (0 until count).map {i -> val x=i.toDouble();RangeChartMark(x,ChartMark(x,58.0+i%7),ChartMark(x,110.0+(i*13)%39),when(period) {1 -> if(i%6==0) "$i" else "";2 -> listOf("F","S","S","M","T","W","T")[i];else -> if(i%7==0) "${i+1}" else ""})}
        }
    }
    if (!overview && period == 2) {
        WeeklyRangePlot(modifier, data)
        return
    }
    RangeBarChart(modifier=modifier,data=data,barColor=HealthPink,showTitle=false,showLegend=false,showYAxis=!overview,yAxisPosition=YAxisPosition.RIGHT,yTickStep=50.0,barWidthRatio=if(overview) .55f else .3f,barCornerRadiusFraction=.5f,roundTopOnly=false,xLabelAutoSkip=false,unit="bpm",contentPadding=PaddingValues(0.dp))
}


/** Use SalusChart's core renderer to control insets without the full chart's axis gutters. */
@Composable
private fun WeeklyRangePlot(modifier: Modifier, data: List<RangeChartMark>) {
    val density = LocalDensity.current
    BoxWithConstraints(modifier) {
        val width = with(density) { maxWidth.toPx() }
        val height = with(density) { maxHeight.toPx() }
        val metrics = remember(width, height, density, data) {
            ChartMath.computeMetrics(
                size = Size(width - with(density) { 28.dp.toPx() }, height),
                values = data.flatMap { listOf(it.minPoint.y, it.maxPoint.y) },
                chartType = ChartType.RANGE_BAR,
                includeYAxisPadding = false,
                paddingY = with(density) { 12.dp.toPx() },
                paddingBottom = with(density) { 28.dp.toPx() },
                minY = 50.0, maxY = 150.0, fixedTickStep = 50.0
            )
        }
        Canvas(Modifier.fillMaxSize()) {
            ChartDraw.drawGrid(
                drawScope = this, size = size, metrics = metrics,
                yAxisPosition = YAxisPosition.RIGHT, drawLabels = true
            )
            ChartDraw.Bar.drawBarXAxisLabels(
                ctx = drawContext, labels = data.map { it.label.orEmpty() }, metrics = metrics,
                xLabelAutoSkip = false, labelYOffset = with(density) { 17.dp.toPx() }
            )
        }
        ChartDraw.Bar.BarMarker(
            data = data, minValues = data.map { it.minPoint.y },
            maxValues = data.map { it.maxPoint.y }, metrics = metrics,
            color = HealthPink, chartType = ChartType.RANGE_BAR,
            barWidthRatio = .24f, barCornerRadiusFraction = .5f,
            roundTopOnly = false, interactive = true, unit = "bpm"
        )
    }
}
