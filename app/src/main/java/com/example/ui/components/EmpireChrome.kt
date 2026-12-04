package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.SaleEntity
import com.example.ui.navigation.SidebarGroup
import com.example.ui.navigation.SidebarSection
import com.example.ui.theme.*
import kotlin.math.roundToInt

@Composable
fun EmpireCard(
    modifier: Modifier = Modifier,
    borderColor: Color = NavyCardBorder,
    containerColor: Color = NavySurface,
    content: @Composable ColumnScope.() -> Unit
) {
    Surface(
        modifier = modifier,
        shape = MaterialTheme.shapes.medium,
        color = containerColor,
        border = BorderStroke(1.dp, borderColor),
        tonalElevation = 2.dp
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            content = content
        )
    }
}

@Composable
fun StatusBadge(
    text: String,
    containerColor: Color,
    contentColor: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(999.dp),
        color = containerColor,
        border = BorderStroke(1.dp, contentColor.copy(alpha = 0.35f))
    ) {
        Text(
            text = text,
            color = contentColor,
            style = MaterialTheme.typography.labelSmall,
            modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
fun DemoModeBanner(
    visible: Boolean,
    modifier: Modifier = Modifier
) {
    if (!visible) return
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        color = EmpireGoldTint,
        border = BorderStroke(1.dp, EmpireGold.copy(alpha = 0.45f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Icon(
                imageVector = Icons.Filled.Science,
                contentDescription = "Demo mode indicator",
                tint = EmpireGold,
                modifier = Modifier.size(18.dp)
            )
            Text(
                text = "DEMO DATA ACTIVE — Simulated storefront metrics until Etsy OAuth2 & an AI provider are connected.",
                style = MaterialTheme.typography.bodySmall,
                color = EmpireGold,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun KpiMetricCard(
    title: String,
    value: String,
    subtitle: String,
    badgeText: String,
    icon: ImageVector,
    accentColor: Color,
    modifier: Modifier = Modifier
) {
    EmpireCard(
        modifier = modifier,
        borderColor = accentColor.copy(alpha = 0.32f)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(accentColor.copy(alpha = 0.16f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = accentColor,
                    modifier = Modifier.size(20.dp)
                )
            }
            StatusBadge(
                text = badgeText,
                containerColor = accentColor.copy(alpha = 0.14f),
                contentColor = accentColor
            )
        }
        Spacer(modifier = Modifier.height(14.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.bodySmall,
            color = TextSecondary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.headlineMedium,
            color = TextPrimary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = subtitle,
            style = MaterialTheme.typography.labelSmall,
            color = TextMuted,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
fun RevenueAreaChart(
    sales: List<SaleEntity>,
    modifier: Modifier = Modifier
) {
    if (sales.isEmpty()) {
        Box(
            modifier = modifier.height(210.dp),
            contentAlignment = Alignment.Center
        ) {
            Text("No sales points recorded in SQLite.", color = TextMuted)
        }
        return
    }

    var selectedIndex by remember(sales) { mutableStateOf(sales.lastIndex) }
    val selected = sales.getOrElse(selectedIndex) { sales.last() }

    Column(modifier = modifier) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "${selected.dateLabel} (Demo)",
                    style = MaterialTheme.typography.labelMedium,
                    color = EmpireGold
                )
                Text(
                    text = "Gross \$${"%.2f".format(selected.grossRevenueUsd)}  •  Net \$${"%.2f".format(selected.netProfitUsd)}  •  ${selected.ordersCount} orders",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                LegendDot("Revenue", EmpirePurpleBright)
                LegendDot("Net Profit", EmpireGold)
            }
        }
        Spacer(modifier = Modifier.height(14.dp))
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(176.dp)
        ) {
            val maxVal = (sales.maxOfOrNull { it.grossRevenueUsd } ?: 100.0).coerceAtLeast(10.0)
            val padLeft = 12f
            val padRight = 12f
            val padTop = 16f
            val padBottom = 18f
            val chartW = (size.width - padLeft - padRight).coerceAtLeast(1f)
            val chartH = (size.height - padTop - padBottom).coerceAtLeast(1f)

            // Horizontal grid lines
            for (i in 0..3) {
                val y = padTop + (chartH / 3f) * i
                drawLine(
                    color = NavyCardBorder.copy(alpha = 0.65f),
                    start = Offset(padLeft, y),
                    end = Offset(size.width - padRight, y),
                    strokeWidth = 1.dp.toPx()
                )
            }

            val stepX = if (sales.size > 1) chartW / (sales.size - 1) else chartW
            val revPoints = sales.mapIndexed { idx, s ->
                val x = padLeft + idx * stepX
                val y = padTop + chartH * (1f - (s.grossRevenueUsd / maxVal).toFloat())
                Offset(x, y)
            }
            val profitPoints = sales.mapIndexed { idx, s ->
                val x = padLeft + idx * stepX
                val y = padTop + chartH * (1f - (s.netProfitUsd / maxVal).toFloat())
                Offset(x, y)
            }

            // Area fill under revenue
            val areaPath = Path().apply {
                moveTo(revPoints.first().x, padTop + chartH)
                revPoints.forEach { lineTo(it.x, it.y) }
                lineTo(revPoints.last().x, padTop + chartH)
                close()
            }
            drawPath(
                path = areaPath,
                brush = Brush.verticalGradient(
                    colors = listOf(EmpirePurple.copy(alpha = 0.38f), Color.Transparent),
                    startY = padTop,
                    endY = padTop + chartH
                )
            )

            // Revenue stroke
            val revPath = Path().apply {
                revPoints.forEachIndexed { idx, pt ->
                    if (idx == 0) moveTo(pt.x, pt.y) else lineTo(pt.x, pt.y)
                }
            }
            drawPath(
                path = revPath,
                color = EmpirePurpleBright,
                style = Stroke(width = 2.5.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
            )

            // Profit stroke
            val profitPath = Path().apply {
                profitPoints.forEachIndexed { idx, pt ->
                    if (idx == 0) moveTo(pt.x, pt.y) else lineTo(pt.x, pt.y)
                }
            }
            drawPath(
                path = profitPath,
                color = EmpireGold,
                style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
            )

            // Data point nodes
            revPoints.forEachIndexed { idx, pt ->
                val isSelected = idx == selectedIndex
                drawCircle(
                    color = if (isSelected) EmpireGold else EmpirePurpleBright,
                    radius = if (isSelected) 5.5.dp.toPx() else 3.dp.toPx(),
                    center = pt
                )
            }
        }
        Spacer(modifier = Modifier.height(6.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            val step = (sales.size / 4).coerceAtLeast(1)
            sales.forEachIndexed { index, sale ->
                if (index == 0 || index == sales.lastIndex || index % step == 0) {
                    Text(
                        text = sale.dateLabel,
                        style = MaterialTheme.typography.labelSmall,
                        color = if (index == selectedIndex) EmpireGold else TextMuted,
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .clickable { selectedIndex = index }
                            .padding(horizontal = 4.dp, vertical = 4.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun LegendDot(label: String, color: Color) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(5.dp)) {
        Box(modifier = Modifier.size(8.dp).clip(CircleShape).background(color))
        Text(label, style = MaterialTheme.typography.labelSmall, color = TextSecondary)
    }
}

@Composable
fun HealthGaugeBar(
    label: String,
    scorePct: Int,
    detail: String,
    barColor: Color,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(label, style = MaterialTheme.typography.titleSmall, color = TextPrimary)
            Text("${scorePct.coerceIn(0, 100)}%", style = MaterialTheme.typography.labelMedium, color = barColor)
        }
        Spacer(modifier = Modifier.height(6.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(99.dp))
                .background(NavyElevated)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth((scorePct.coerceIn(0, 100) / 100f))
                    .fillMaxHeight()
                    .clip(RoundedCornerShape(99.dp))
                    .background(
                        Brush.horizontalGradient(listOf(barColor.copy(alpha = 0.75f), barColor))
                    )
            )
        }
        Spacer(modifier = Modifier.height(3.dp))
        Text(detail, style = MaterialTheme.typography.bodySmall, color = TextMuted)
    }
}

@Composable
fun EmpireSidebarContent(
    currentSection: SidebarSection,
    pendingApprovalsCount: Int,
    onSelectSection: (SidebarSection) -> Unit,
    modifier: Modifier = Modifier
) {
    var filterQuery by remember { mutableStateOf("") }
    val filteredSections = remember(filterQuery) {
        if (filterQuery.isBlank()) SidebarSection.entries
        else SidebarSection.entries.filter {
            it.title.contains(filterQuery, ignoreCase = true) ||
                it.group.label.contains(filterQuery, ignoreCase = true)
        }
    }
    val grouped = remember(filteredSections) {
        filteredSections.groupBy { it.group }
    }

    Column(
        modifier = modifier
            .fillMaxHeight()
            .background(NavyDeep)
            .padding(horizontal = 12.dp, vertical = 14.dp)
    ) {
        // Brand Header
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 4.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(
                        Brush.linearGradient(listOf(EmpirePurpleDeep, EmpirePurple))
                    )
                    .border(1.dp, EmpireGold.copy(alpha = 0.6f), RoundedCornerShape(10.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.AutoAwesome,
                    contentDescription = "Etsy Empire AI",
                    tint = EmpireGold,
                    modifier = Modifier.size(20.dp)
                )
            }
            Column {
                Text(
                    text = "ETSY EMPIRE AI",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary,
                    letterSpacing = 0.8.sp
                )
                Text(
                    text = "DEMO • SQLITE FOUNDATION",
                    style = MaterialTheme.typography.labelSmall,
                    color = EmpireGold
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = filterQuery,
            onValueChange = { filterQuery = it },
            placeholder = { Text("Jump to module...", style = MaterialTheme.typography.bodySmall) },
            leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null, modifier = Modifier.size(16.dp)) },
            singleLine = true,
            shape = RoundedCornerShape(10.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = EmpirePurple,
                unfocusedBorderColor = NavyCardBorder,
                focusedContainerColor = NavySurface,
                unfocusedContainerColor = NavySurface
            ),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("sidebar_search_input")
        )

        Spacer(modifier = Modifier.height(10.dp))

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            SidebarGroup.entries.forEach { group ->
                val itemsInGroup = grouped[group].orEmpty()
                if (itemsInGroup.isNotEmpty()) {
                    item(key = "hdr_${group.name}") {
                        Text(
                            text = group.label.uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            color = TextMuted,
                            modifier = Modifier.padding(start = 10.dp, top = 10.dp, bottom = 4.dp)
                        )
                    }
                    items(itemsInGroup, key = { it.routeId }) { section ->
                        val isSelected = section == currentSection
                        val bg = if (isSelected) EmpirePurpleGlow else Color.Transparent
                        val border = if (isSelected) EmpirePurple.copy(alpha = 0.6f) else Color.Transparent

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .minimumInteractiveComponentSize()
                                .clip(RoundedCornerShape(10.dp))
                                .background(bg)
                                .border(1.dp, border, RoundedCornerShape(10.dp))
                                .clickable { onSelectSection(section) }
                                .testTag("nav_${section.routeId}")
                                .padding(horizontal = 10.dp, vertical = 9.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = section.icon,
                                contentDescription = section.title,
                                tint = if (isSelected) EmpireGold else TextSecondary,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = "${section.number}. ${section.title}",
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                                color = if (isSelected) TextPrimary else TextSecondary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f)
                            )
                            if (section == SidebarSection.APPROVAL_CENTER && pendingApprovalsCount > 0) {
                                StatusBadge(
                                    text = "$pendingApprovalsCount",
                                    containerColor = EmpireGoldTint,
                                    contentColor = EmpireGold
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
        Surface(
            shape = RoundedCornerShape(10.dp),
            color = NavySurface,
            border = BorderStroke(1.dp, NavyCardBorder),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(10.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Box(modifier = Modifier.size(8.dp).clip(CircleShape).background(EmpireAmber))
                    Text("Etsy & AI: Disconnected", style = MaterialTheme.typography.labelSmall, color = TextPrimary)
                }
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    "SQLite local foundation • Approval gates active",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextMuted
                )
            }
        }
    }
}

fun formatUsd(amount: Double): String = "\$${"%,.2f".format(amount)}"
fun roundPct(numerator: Double, denominator: Double): Int =
    if (denominator <= 0.0) 0 else ((numerator / denominator) * 100.0).roundToInt()
