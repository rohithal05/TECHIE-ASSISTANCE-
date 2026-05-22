package com.example.technewshub.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.technewshub.ui.components.GlassCard
import com.example.technewshub.ui.theme.*
import com.github.mikephil.charting.charts.LineChart
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.data.LineData
import com.github.mikephil.charting.data.LineDataSet

@Composable
fun AnalyticsScreen() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(DeepBlack, DarkNavy)))
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        item {
            AnalyticsHeader()
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                StatCard("Total Users", "2.45M", "+12.5%", Modifier.weight(1f))
                StatCard("Total Requests", "18.7M", "+8.3%", Modifier.weight(1f))
            }
            Spacer(modifier = Modifier.height(24.dp))
            ChartSection()
            Spacer(modifier = Modifier.height(24.dp))
            ToolsSection()
            Spacer(modifier = Modifier.height(24.dp))
            FeedbackSection()
        }
    }
}

@Composable
fun AnalyticsHeader() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 24.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text("AI Analytics", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text("Live Data • Updated now", color = NeonGreen, fontSize = 12.sp)
        }
        IconButton(onClick = {}, modifier = Modifier.clip(CircleShape).background(GlassWhite)) {
            Icon(Icons.Default.Refresh, contentDescription = null, tint = TextPrimary)
        }
    }
}

@Composable
fun StatCard(label: String, value: String, growth: String, modifier: Modifier = Modifier) {
    GlassCard(modifier = modifier) {
        Column {
            Text(label, color = TextSecondary, fontSize = 12.sp)
            Text(value, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.ArrowUpward, null, tint = NeonGreen, modifier = Modifier.size(14.dp))
                Text(growth, color = NeonGreen, fontSize = 12.sp)
                Text(" vs last 24h", color = TextSecondary, fontSize = 10.sp)
            }
        }
    }
}

@Composable
fun ChartSection() {
    GlassCard {
        Column {
            Text("AI Usage Trends (Live)", fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(16.dp))
            val accentPurple = AccentPurple.toArgb()
            AndroidView(
                modifier = Modifier.fillMaxWidth().height(200.dp),
                factory = { context ->
                    LineChart(context).apply {
                        description.isEnabled = false
                        legend.isEnabled = false
                        xAxis.isEnabled = false
                        axisLeft.textColor = Color.White.toArgb()
                        axisRight.isEnabled = false
                        setTouchEnabled(false)

                        val entries = listOf(
                            Entry(0f, 10f), Entry(1f, 25f), Entry(2f, 18f),
                            Entry(3f, 45f), Entry(4f, 38f), Entry(5f, 60f), Entry(6f, 55f)
                        )
                        val dataSet = LineDataSet(entries, "").apply {
                            color = accentPurple
                            lineWidth = 3f
                            setDrawCircles(true)
                            setCircleColor(accentPurple)
                            circleRadius = 4f
                            mode = LineDataSet.Mode.CUBIC_BEZIER
                            setDrawFilled(true)
                            fillColor = accentPurple
                            fillAlpha = 50
                            setDrawValues(false)
                        }
                        data = LineData(dataSet)
                        animateX(1000)
                    }
                }
            )
        }
    }
}

@Composable
fun ToolsSection() {
    Text("Top AI Tools (By Usage)", fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 16.dp))
    val tools = listOf(
        ToolStat("ChatGPT", 0.85f, AccentPurple),
        ToolStat("Midjourney", 0.70f, AccentBlue),
        ToolStat("Gemini", 0.60f, AccentCyan),
        ToolStat("Claude", 0.50f, Color.Yellow)
    )
    tools.forEach { tool ->
        ToolRow(tool)
        Spacer(modifier = Modifier.height(12.dp))
    }
}

data class ToolStat(val name: String, val progress: Float, val color: Color)

@Composable
fun ToolRow(tool: ToolStat) {
    Column {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(tool.name, color = TextPrimary, fontSize = 14.sp)
            Text("${(tool.progress * 100).toInt()}%", color = TextSecondary, fontSize = 12.sp)
        }
        Spacer(modifier = Modifier.height(4.dp))
        LinearProgressIndicator(
            progress = tool.progress,
            modifier = Modifier.fillMaxWidth().height(6.dp).clip(CircleShape),
            color = tool.color,
            trackColor = GlassWhite
        )
    }
}

@Composable
fun FeedbackSection() {
    Text("Live Feedback", fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 16.dp))
    val feedbacks = listOf(
        "Arjun Verma" to "ChatGPT is insanely helpful for coding!",
        "Priya Singh" to "Claude gives the best long-form answers."
    )
    feedbacks.forEach { (name, msg) ->
        GlassCard(modifier = Modifier.padding(bottom = 8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.size(40.dp).clip(CircleShape).background(AccentBlue), contentAlignment = Alignment.Center) {
                    Text(name.take(1), color = Color.White)
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(name, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Text(msg, color = TextSecondary, fontSize = 12.sp)
                }
            }
        }
    }
}