package com.hdil.SalusChart_samsung_health_sample

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.DirectionsRun
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.platform.LocalDensity
import com.hdil.saluschart.core.chart.chartDraw.ChartDraw
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import com.hdil.saluschart.core.chart.*
import com.hdil.saluschart.ui.compose.charts.*

internal val HealthPink = Color(0xFFE50055)
internal val HealthGray = Color(0xFF858589)
internal val HealthBackground = Color(0xFFF3F3F5)
private val names = listOf("Daily activity", "Energy score", "Sleep", "Heart rate", "Steps", "Stress", "Water", "Body composition")

@Composable
fun SamsungHealthMainScreen(onHeartRateClick: () -> Unit = {}, onSleepClick: () -> Unit = {}, onStepsClick: () -> Unit = {}, onStressClick: () -> Unit = {}) {
    var category by rememberSaveable { mutableIntStateOf(0) }
    var editing by rememberSaveable { mutableStateOf(false) }
    var order by rememberSaveable { mutableStateOf(names.indices.toList()) }
    var wide by rememberSaveable { mutableStateOf(listOf(0,3,6,7)) }
    val groups = listOf(1,0,2,3,1,4,5,5)
    val categories = listOf("All", "Activity", "Sleep", "Vitals", "Mindfulness", "Nutrition")
    val icons = listOf(Icons.Outlined.Widgets, Icons.AutoMirrored.Outlined.DirectionsRun, Icons.Outlined.Bedtime, Icons.Outlined.MonitorHeart, Icons.Outlined.SelfImprovement, Icons.Outlined.Restaurant)
    Box(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFFC8DDF9),Color(0xFFE3E3D7),Color(0xFFF8D99C))))) {
    Column(Modifier.fillMaxSize()) {
        Row(Modifier.fillMaxWidth().statusBarsPadding().padding(start=24.dp,end=8.dp,top=16.dp,bottom=12.dp), verticalAlignment=Alignment.CenterVertically) {
            Text("Samsung Health", fontSize=26.sp,fontWeight=FontWeight.SemiBold,modifier=Modifier.weight(1f))
            Icon(Icons.Default.Person,"Profile",Modifier.size(32.dp).clip(CircleShape).background(Color.White.copy(.6f)).padding(5.dp))
            IconButton(onClick={editing = !editing}) { Icon(if(editing) Icons.Default.Check else Icons.Default.MoreVert,if(editing) "Finish editing" else "Edit home") }
        }
        Row(Modifier.padding(horizontal=16.dp).fillMaxWidth().clip(CircleShape).background(Color.White.copy(.35f))) {
            icons.forEachIndexed { i, icon -> Box(Modifier.weight(1f).height(50.dp).clip(CircleShape).background(if(category==i) Color.White.copy(.85f) else Color.Transparent).clickable {category=i},contentAlignment=Alignment.Center) { Icon(icon,categories[i],Modifier.size(26.dp),tint=Color(0xFF55585D)) } }
        }
        LazyVerticalGrid(columns=GridCells.Fixed(2),modifier=Modifier.weight(1f),contentPadding=PaddingValues(start = 16.dp, top = 16.dp, end = 16.dp, bottom = 104.dp + WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()),horizontalArrangement=Arrangement.spacedBy(12.dp),verticalArrangement=Arrangement.spacedBy(12.dp)) {
            item(span={GridItemSpan(2)}) {
                if(editing) Text("Customize home · resize or move cards",modifier=Modifier.padding(8.dp),fontSize=14.sp)
                else if(category==0) Column(Modifier.clip(RoundedCornerShape(28.dp)).background(Color.White.copy(.35f)).padding(20.dp)) {
                    Text("Great Recovery!",fontSize=24.sp,fontWeight=FontWeight.SemiBold)
                    Spacer(Modifier.height(8.dp))
                    Text("Your sleeping heart rate is back in the ideal range. With an energy score of 91, you're on the right track. Keep up your active time and steps!",color=Color(0xFF5C6064),fontSize=15.sp,lineHeight=22.sp)
                } else Text(categories[category],fontSize=26.sp,modifier=Modifier.padding(8.dp))
            }
            items(order.filter {category==0 || groups[it]==category},key={it},span={GridItemSpan(if(it in wide) 2 else 1)}) { id ->
                val action = when(id) {0,4 -> onStepsClick; 2 -> onSleepClick; 3 -> onHeartRateClick; 5 -> onStressClick; else -> ({})}
                Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(28.dp)).background(Color.White.copy(.9f)).clickable(enabled=id in listOf(0,2,3,4,5),onClick=action).padding(18.dp)) {
                    Text(names[id],fontSize=15.sp)
                    Spacer(Modifier.height(16.dp))
                    when(id) {
                        0 -> ActivityTile(id in wide)
                        1 -> EnergyTile(id in wide)
                        2 -> SleepTile()
                        3 -> { HeartRangePlot(Modifier.fillMaxWidth().height(130.dp),overview=true) }
                        4 -> { Text("7,163",fontSize=34.sp,fontWeight=FontWeight.SemiBold); Text("/ 8,000 steps",color=HealthGray,fontSize=13.sp); MinimalProgressBar(Modifier.fillMaxWidth().height(64.dp),progress=.895f,label="90%",fillColor=Color(0xFF67BF00),barHeight=10.dp) }
                        5 -> {
                            Text("High", color = Color(0xFFFF8245), fontSize = 34.sp)
                            EnergyHistory(Modifier.fillMaxWidth(), stress = true)
                        }
                        6 -> WaterTile(id in wide)
                        7 -> BodyCompositionTile(id in wide)
                    }
                    if(editing) Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween) {
                        TextButton(onClick={wide=if(id in wide) wide-id else wide+id}) { Text(if(id in wide) "Compact" else "Wide") }
                        IconButton(onClick={val i=order.indexOf(id); if(i>0) order=order.toMutableList().apply {removeAt(i); add(i-1,id)}},enabled=order.indexOf(id)>0) {Icon(Icons.Default.ArrowUpward,"Move ${names[id]} earlier")}
                    }
                }
            }
            item(span={GridItemSpan(2)}) { TextButton(onClick={editing = !editing},modifier=Modifier.fillMaxWidth()) {Text(if(editing) "Done" else "Edit home",color=Color.DarkGray)} }
        }
    }
        FloatingHomeNavigation(
            Modifier.align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(horizontal = 20.dp, vertical = 12.dp)
        )
    }
}

@Composable
private fun FloatingHomeNavigation(modifier: Modifier = Modifier) {
    Row(modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
        Surface(
            modifier = Modifier.weight(1f), shape = CircleShape,
            color = Color(0xFFFCFAF7).copy(alpha = .96f), shadowElevation = 6.dp
        ) {
            Row(Modifier.padding(4.dp), verticalAlignment = Alignment.CenterVertically) {
                listOf(
                    Icons.Default.Home to "Home",
                    Icons.Outlined.Flag to "Together",
                    Icons.Outlined.Explore to "Discover",
                    Icons.Outlined.SmartDisplay to "Fitness"
                ).forEachIndexed { index, (icon, label) ->
                    Column(
                        Modifier.weight(1f).height(56.dp).clip(CircleShape)
                            .background(if (index == 0) Color(0xFFE1DEDC) else Color.Transparent),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Box {
                            Icon(icon, contentDescription = null, modifier = Modifier.size(25.dp), tint = Color.Black)
                            if (label == "Discover") {
                                Box(Modifier.align(Alignment.TopEnd).offset(x = 4.dp).size(5.dp).clip(CircleShape).background(Color(0xFFEC641C)))
                            }
                        }
                        Text(label, fontSize = 10.sp, color = Color.Black, fontWeight = if (index == 0) FontWeight.Bold else FontWeight.Normal)
                    }
                }
            }
        }
        Surface(
            modifier = Modifier.size(64.dp), shape = CircleShape,
            color = Color(0xFFFCFAF7).copy(alpha = .96f), shadowElevation = 6.dp
        ) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Icon(Icons.Outlined.CropFree, contentDescription = "Scan", modifier = Modifier.size(28.dp), tint = Color.Black)
                Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(17.dp), tint = Color.Black)
            }
        }
    }
}

@Composable private fun Metric(value:String,unit:String) { Row(verticalAlignment=Alignment.Bottom,modifier=Modifier.padding(vertical=2.dp)) {Text(value,fontSize=28.sp,fontWeight=FontWeight.SemiBold);Text(" $unit",color=HealthGray,fontSize=13.sp,modifier=Modifier.padding(bottom=4.dp))} }

@Composable
private fun ActivityTile(wide: Boolean) {
    val rings = listOf(
        ProgressChartMark(0.0, 7163.0, 8000.0),
        ProgressChartMark(1.0, 161.0, 180.0),
        ProgressChartMark(2.0, 1580.0, 2000.0)
    )
    val colors = listOf(Color(0xFFA1F843), Color(0xFF19CDE5), Color(0xFFA455F3))
    if (wide) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Metric("7,163", "steps")
                Metric("161", "mins")
                Metric("1,580", "Cal")
            }
            MiniActivityRings(Modifier.size(112.dp), rings = rings, colors = colors, strokeWidth = 13f)
        }
    } else {
        Metric("7,163", "steps")
        Spacer(Modifier.height(8.dp))
        MiniActivityRings(Modifier.size(96.dp).fillMaxWidth(), rings = rings, colors = colors, strokeWidth = 13f)
    }
}


// The screenshot uses score dots on neutral tracks, rather than bars from zero.
// Tracks and dots are both rendered by SalusChart; Compose supplies the tile layout.
@Composable
private fun EnergyTile(wide: Boolean) {
    if (wide) {
        Row(verticalAlignment = Alignment.Bottom) {
            Column(Modifier.weight(1f)) { EnergyValue() }
            EnergyHistory(Modifier.weight(1.15f))
        }
    } else {
        EnergyValue()
        Spacer(Modifier.height(12.dp))
        EnergyHistory(Modifier.fillMaxWidth())
    }
}

@Composable
private fun EnergyValue() {
    Text("91", fontSize = 48.sp, fontWeight = FontWeight.SemiBold)
    Text("Excellent  ▲ 21", color = Color(0xFF3585DD), fontSize = 14.sp)
}

@Composable
private fun EnergyHistory(modifier: Modifier, stress: Boolean = false) {
    val scores = if (stress) listOf(42.0, 42.0, 43.0, 53.0, 42.0, 62.0, 85.0) else listOf(84.0, 88.0, 69.0, 72.0, 63.0, 74.0, 91.0)
    val colors = listOf(Color(0xFF42B500), Color(0xFF42A0F3), Color(0xFFF4B900), Color(0xFFF4B900), Color(0xFFFF8245), Color(0xFFF4B900), Color(0xFF42A0F3))
    Column(modifier) {
        BoxWithConstraints(Modifier.fillMaxWidth().height(if (stress) 64.dp else 72.dp)) {
            MinimalBarChart(
                Modifier.fillMaxSize(), data = scores.indices.map { ChartMark(it.toDouble(), 100.0) },
                color = Color(0xFFEDEDEF), padding = 0f, barWidthRatio = .62f,
                barCornerRadiusFraction = .5f, roundTopOnly = false
            )
            val density = LocalDensity.current
            val width = with(density) { maxWidth.toPx() }
            val height = with(density) { maxHeight.toPx() }
            scores.forEachIndexed { i, score ->
                ChartDraw.Scatter.PointMarker(
                    data = listOf(ChartMark(i.toDouble(), score)),
                    points = listOf(Offset(width * (i + .5f) / 7f, height * (1f - score.toFloat() / 120f))),
                    values = listOf(score), color = if (stress) { if (i == 6) Color(0xFFFF8245) else Color(0xFFF4B900) } else colors[i], pointRadius = 6.dp, innerRadius = 0.dp,
                    chartType = ChartType.SCATTERPLOT, canvasSize = Size(width, height)
                )
            }
        }
        HistoryDates()
    }
}

@Composable
private fun HistoryDates() {
    Row(Modifier.fillMaxWidth()) {
        (10..16).forEach { day ->
            Box(Modifier.weight(1f), contentAlignment = Alignment.Center) {
                Text("$day", fontSize = 10.sp, color = if (day == 14) Color(0xFFC66055) else HealthGray)
            }
        }
    }
}

@Composable
private fun WaterTile(wide: Boolean) {
    var water by rememberSaveable { mutableIntStateOf(1000) }
    val values = listOf(1400, 1650, 1900, 2150, 1150, 1150, water)
    val valueContent: @Composable () -> Unit = {
        Text("%,d".format(water), fontSize = 34.sp, fontWeight = FontWeight.SemiBold)
        Text("2,000 ml", color = HealthGray, fontSize = 14.sp)
        OutlinedButton(onClick = { water += 250 }, contentPadding = PaddingValues(horizontal = 14.dp)) {
            Text("+ 250 ml", color = Color.Black)
        }
    }
    val historyContent: @Composable () -> Unit = {
        Column {
            Row(Modifier.fillMaxWidth().height(84.dp), verticalAlignment = Alignment.Bottom) {
                values.forEachIndexed { i, value ->
                    Box(Modifier.weight(1f).fillMaxHeight(), contentAlignment = Alignment.BottomCenter) {
                        MinimalBarChart(
                            Modifier.fillMaxWidth().height((value / 2500f * 80).coerceIn(4f, 80f).dp),
                            data = listOf(ChartMark(i.toDouble(), 100.0)),
                            color = if (value >= 1800) Color(0xFF42A0F3) else Color(0xFF42B500),
                            padding = 0f, barWidthRatio = .62f,
                            barCornerRadiusFraction = .5f, roundTopOnly = false
                        )
                    }
                }
            }
            HistoryDates()
        }
    }
    if (wide) {
        Row(verticalAlignment = Alignment.Bottom, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Column(Modifier.weight(1f)) { valueContent() }
            Box(Modifier.weight(1.15f)) { historyContent() }
        }
    } else {
        valueContent()
        Spacer(Modifier.height(8.dp))
        historyContent()
    }
}

@Composable
private fun BodyCompositionTile(wide: Boolean) {
    val green = Color(0xFF42B500)
    val orange = Color(0xFFFF8245)
    val rows = listOf(
        Triple("75.8 kg", "+0.4", Icons.Outlined.MonitorWeight),
        Triple("24.0 kg", "0.0", Icons.Outlined.FitnessCenter),
        Triple("22.6 %", "−0.4", Icons.Outlined.Grain)
    )
    rows.forEachIndexed { i, (value, change, icon) ->
        val segments = listOf(
            StackedBarSegment(33f, Color(0xFF94D83F)),
            StackedBarSegment(listOf(34f, 8f, 26f)[i], green),
            StackedBarSegment(if (i == 0) 4f else 0f, orange),
            StackedBarSegment(listOf(29f, 59f, 41f)[i], Color(0xFFEDEEEF))
        )
        val metric: @Composable () -> Unit = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(24.dp).clip(CircleShape).background(if (i == 0) orange else green), contentAlignment = Alignment.Center) {
                    Icon(icon, listOf("Weight", "Skeletal muscle", "Body fat")[i], Modifier.size(15.dp), tint = Color.White)
                }
                Spacer(Modifier.width(6.dp))
                Text(value, fontSize = if (wide) 19.sp else 17.sp, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.width(8.dp))
                Text(change, color = HealthGray, fontSize = 12.sp)
            }
        }
        val bar: @Composable () -> Unit = {
            MinimalHorizontalStackedBar(
                Modifier.fillMaxWidth().height(14.dp), segments = segments,
                label = "", barHeight = 12.dp, bubbleColor = Color.Transparent,
                bubblePaddingH = 0.dp, bubblePaddingV = 0.dp, bubbleCornerRadius = 0.dp,
                pointerWidth = 0.dp, pointerHeight = 0.dp, bubbleGapFromBar = 0.dp
            )
        }
        if (wide) {
            Row(Modifier.fillMaxWidth().padding(vertical = 7.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Box(Modifier.weight(1.35f)) { metric() }
                Box(Modifier.weight(1f)) { bar() }
            }
        } else {
            metric()
            Spacer(Modifier.height(5.dp))
            bar()
            Spacer(Modifier.height(10.dp))
        }
    }
}


@Composable
private fun SleepTile() {
    val session = remember {
        val start = java.time.Instant.parse("2026-09-09T23:31:00Z")
        val types = listOf(
            com.hdil.saluschart.data.model.model.SleepStageType.LIGHT,
            com.hdil.saluschart.data.model.model.SleepStageType.DEEP,
            com.hdil.saluschart.data.model.model.SleepStageType.LIGHT,
            com.hdil.saluschart.data.model.model.SleepStageType.REM
        )
        val pattern = listOf(0,1,0,1,0,2,0,1,0,3,0,1,0,2,0,3,0,2,0,3)
        val stages = pattern.mapIndexed { i, type ->
            com.hdil.saluschart.data.model.model.SleepStage(
                startTime = start.plusSeconds(i * 1662L),
                endTime = start.plusSeconds((i + 1) * 1662L), stage = types[type]
            )
        }
        com.hdil.saluschart.data.model.model.SleepSession(
            startTime = start, endTime = stages.last().endTime, stages = stages
        )
    }
    Text("96", fontSize = 48.sp, fontWeight = FontWeight.SemiBold)
    Text("Excellent", color = Color(0xFF3585DD))
    Spacer(Modifier.height(12.dp))
    MinimalSleepStageChart(Modifier.fillMaxWidth().height(72.dp), sleepSession = session)
    Spacer(Modifier.height(6.dp))
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text("11:31 PM", fontSize = 10.sp, color = HealthGray)
        Text("8:45 AM", fontSize = 10.sp, color = HealthGray)
    }
}
