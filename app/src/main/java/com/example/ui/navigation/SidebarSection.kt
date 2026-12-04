package com.example.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ShowChart
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector

enum class SidebarGroup(val label: String) {
    OVERVIEW("Command"),
    INTELLIGENCE("Intelligence"),
    CREATION("Studio & Factory"),
    STOREFRONT("Etsy Operations"),
    GROWTH("Finance & Growth"),
    GOVERNANCE("Governance")
}

enum class SidebarSection(
    val number: Int,
    val routeId: String,
    val title: String,
    val group: SidebarGroup,
    val icon: ImageVector
) {
    DASHBOARD(1, "dashboard", "Dashboard", SidebarGroup.OVERVIEW, Icons.Filled.Dashboard),
    CEO_COMMAND_CENTER(2, "ceo_command_center", "CEO Command Center", SidebarGroup.OVERVIEW, Icons.Filled.AutoAwesome),
    AI_EMPLOYEES(3, "ai_employees", "AI Employees", SidebarGroup.OVERVIEW, Icons.Filled.SmartToy),

    MARKET_RESEARCH(4, "market_research", "Market Research", SidebarGroup.INTELLIGENCE, Icons.Filled.TravelExplore),
    COMPETITOR_RESEARCH(5, "competitor_research", "Competitor Research", SidebarGroup.INTELLIGENCE, Icons.Filled.Groups),
    PRODUCT_IDEAS(6, "product_ideas", "Product Ideas", SidebarGroup.INTELLIGENCE, Icons.Filled.Lightbulb),

    PRODUCT_FACTORY(7, "product_factory", "Product Factory", SidebarGroup.CREATION, Icons.Filled.Inventory2),
    EBOOK_STUDIO(8, "ebook_studio", "eBook Studio", SidebarGroup.CREATION, Icons.Filled.MenuBook),
    DESIGN_STUDIO(9, "design_studio", "Design Studio", SidebarGroup.CREATION, Icons.Filled.Palette),

    SEO_MANAGER(10, "seo_manager", "SEO Manager", SidebarGroup.STOREFRONT, Icons.Filled.Tag),
    LISTING_MANAGER(11, "listing_manager", "Listing Manager", SidebarGroup.STOREFRONT, Icons.Filled.ViewList),
    ETSY_STORE(12, "etsy_store", "Etsy Store", SidebarGroup.STOREFRONT, Icons.Filled.Storefront),
    ORDERS(13, "orders", "Orders", SidebarGroup.STOREFRONT, Icons.Filled.LocalShipping),
    CUSTOMER_MESSAGES(14, "customer_messages", "Customer Messages", SidebarGroup.STOREFRONT, Icons.Filled.Forum),

    SALES_ANALYTICS(15, "sales_analytics", "Sales Analytics", SidebarGroup.GROWTH, Icons.AutoMirrored.Filled.ShowChart),
    PROFIT_CALCULATOR(16, "profit_calculator", "Profit Calculator", SidebarGroup.GROWTH, Icons.Filled.Calculate),
    MARKETING_CENTER(17, "marketing_center", "Marketing Center", SidebarGroup.GROWTH, Icons.Filled.Campaign),

    REPORTS(18, "reports", "Reports", SidebarGroup.GOVERNANCE, Icons.Filled.Assessment),
    APPROVAL_CENTER(19, "approval_center", "Approval Center", SidebarGroup.GOVERNANCE, Icons.Filled.VerifiedUser),
    SETTINGS(20, "settings", "Settings", SidebarGroup.GOVERNANCE, Icons.Filled.Settings)
}
