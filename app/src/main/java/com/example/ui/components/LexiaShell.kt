package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.UserProfile
import com.example.ui.theme.Gold
import com.example.ui.theme.GoldDeep
import com.example.ui.theme.GoldLight
import com.example.ui.theme.GoldWash
import com.example.ui.theme.LexiaSans
import com.example.ui.theme.LexiaSerif
import com.example.ui.theme.Muted
import com.example.ui.theme.Navy800
import com.example.ui.theme.Navy900
import com.example.ui.theme.NavyLine
import com.example.ui.theme.Paper
import com.example.ui.theme.SidebarBg
import com.example.ui.theme.SidebarItem
import com.example.ui.theme.SidebarMuted
import com.example.ui.theme.SidebarText
import com.example.ui.theme.WarmWhite
import com.example.ui.viewmodel.ScreenDestination

private val SidebarWidth = 264.dp
private val WideBreakpoint = 900.dp

private fun destinationIcon(screen: ScreenDestination): ImageVector = when (screen) {
    ScreenDestination.CHAT -> Icons.Default.Chat
    ScreenDestination.LAWS -> Icons.Default.MenuBook
    ScreenDestination.CASES -> Icons.Default.Folder
    ScreenDestination.CALENDAR -> Icons.Default.CalendarMonth
    ScreenDestination.ANALYTICS -> Icons.Default.Analytics
}

private fun initialsOf(label: String): String {
    val clean = label.trim()
    if (clean.isEmpty()) return "LP"
    return clean.split(" ").filter { it.isNotBlank() }.take(2)
        .joinToString("") { it.take(1) }.uppercase()
}

/**
 * Estructura principal de la aplicación: barra lateral fija en pantallas amplias,
 * navegación compacta en móviles y barra superior institucional. El contenido
 * ocupa el resto del viewport sin desplazamiento de página.
 */
@Composable
fun LexiaAppShell(
    currentScreen: ScreenDestination,
    userProfile: UserProfile,
    isDarkTheme: Boolean,
    isVaultUnlocked: Boolean,
    alertsCount: Int,
    searchValue: String,
    onSearchValueChange: (String) -> Unit,
    onSearchSubmit: (String) -> Unit,
    onNavigate: (ScreenDestination) -> Unit,
    onToggleProfile: () -> Unit,
    onToggleDarkTheme: () -> Unit,
    onOpenSecurity: () -> Unit,
    onOpenNotifications: () -> Unit,
    content: @Composable () -> Unit
) {
    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .windowInsetsPadding(WindowInsets.systemBars)
    ) {
        val wide = maxWidth >= WideBreakpoint
        Row(modifier = Modifier.fillMaxSize()) {
            if (wide) {
                LexiaSidebar(
                    currentScreen = currentScreen,
                    isVaultUnlocked = isVaultUnlocked,
                    onNavigate = onNavigate,
                    onOpenSecurity = onOpenSecurity,
                    modifier = Modifier
                        .width(SidebarWidth)
                        .fillMaxHeight()
                )
            }
            Column(modifier = Modifier.fillMaxSize()) {
                LexiaTopBar(
                    wide = wide,
                    currentScreen = currentScreen,
                    userProfile = userProfile,
                    isDarkTheme = isDarkTheme,
                    isVaultUnlocked = isVaultUnlocked,
                    alertsCount = alertsCount,
                    searchValue = searchValue,
                    onSearchValueChange = onSearchValueChange,
                    onSearchSubmit = onSearchSubmit,
                    onToggleProfile = onToggleProfile,
                    onToggleDarkTheme = onToggleDarkTheme,
                    onOpenSecurity = onOpenSecurity,
                    onOpenNotifications = onOpenNotifications
                )
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .clipToBounds()
                        .padding(
                            start = if (wide) 26.dp else 12.dp,
                            end = if (wide) 26.dp else 12.dp,
                            top = if (wide) 4.dp else 2.dp,
                            bottom = if (wide) 18.dp else 8.dp
                        )
                ) {
                    content()
                }
                if (!wide) {
                    LexiaCompactNav(
                        currentScreen = currentScreen,
                        onNavigate = onNavigate
                    )
                }
            }
        }
    }
}

@Composable
fun LexiaSidebar(
    currentScreen: ScreenDestination,
    isVaultUnlocked: Boolean,
    onNavigate: (ScreenDestination) -> Unit,
    onOpenSecurity: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .background(SidebarBg)
            .padding(horizontal = 15.dp, vertical = 18.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(Brush.linearGradient(listOf(Navy800, Navy900)))
                    .border(1.dp, NavyLine, RoundedCornerShape(10.dp)),
                contentAlignment = Alignment.Center
            ) {
                LexiaBrandMark(size = 22.dp)
            }
            Spacer(modifier = Modifier.width(11.dp))
            Column {
                Text(
                    text = "LexiaPy",
                    fontFamily = LexiaSerif,
                    fontSize = 18.5.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = WarmWhite,
                    maxLines = 1
                )
                Text(
                    text = "PARAGUAY",
                    fontSize = 9.sp,
                    letterSpacing = 1.6.sp,
                    fontWeight = FontWeight.Bold,
                    color = GoldLight
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(Color.White.copy(alpha = 0.07f))
        )
        Spacer(modifier = Modifier.height(12.dp))

        SidebarGroupLabel("Plataforma")
        ScreenDestination.entries.forEach { screen ->
            SidebarNavItem(
                label = screen.title,
                icon = destinationIcon(screen),
                selected = currentScreen == screen,
                onClick = { onNavigate(screen) }
            )
        }

        Spacer(modifier = Modifier.height(10.dp))
        SidebarGroupLabel("Seguridad")
        SidebarNavItem(
            label = "Bóveda de seguridad",
            icon = if (isVaultUnlocked) Icons.Default.LockOpen else Icons.Default.Lock,
            selected = false,
            accent = if (isVaultUnlocked) Color(0xFF10B981) else null,
            onClick = onOpenSecurity
        )

        Spacer(modifier = Modifier.weight(1f))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(13.dp))
                .background(Brush.linearGradient(listOf(Color(0xFF142A4E), Navy900)))
                .border(1.dp, NavyLine, RoundedCornerShape(13.dp))
                .padding(14.dp)
        ) {
            Text(
                text = "LexiaPy",
                fontFamily = LexiaSerif,
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
                color = WarmWhite
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Asistente Jurídico Paraguayo con IA, leyes, jurisprudencia y gestión de expedientes",
                fontSize = 11.5.sp,
                lineHeight = 16.sp,
                color = Color(0xFFB7B0A0)
            )
            Spacer(modifier = Modifier.height(9.dp))
            Text(
                text = "www.lexiapy.com",
                fontSize = 11.5.sp,
                fontWeight = FontWeight.Bold,
                color = GoldLight
            )
        }
    }
}

@Composable
private fun SidebarGroupLabel(text: String) {
    Text(
        text = text.uppercase(),
        fontSize = 10.sp,
        letterSpacing = 2.4.sp,
        fontWeight = FontWeight.Bold,
        color = SidebarMuted,
        modifier = Modifier.padding(start = 10.dp, top = 8.dp, bottom = 5.dp)
    )
}

@Composable
private fun SidebarNavItem(
    label: String,
    icon: ImageVector,
    selected: Boolean,
    onClick: () -> Unit,
    accent: Color? = null
) {
    val shape = RoundedCornerShape(10.dp)
    val contentColor = when {
        selected -> WarmWhite
        accent != null -> accent
        else -> SidebarText
    }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(if (selected) Gold.copy(alpha = 0.13f) else Color.Transparent)
            .clickable(onClick = onClick)
            .drawBehind {
                if (selected) {
                    drawRect(
                        color = Gold,
                        size = Size(2.dp.toPx(), size.height)
                    )
                }
            }
            .padding(horizontal = 12.dp, vertical = 9.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = if (selected) GoldLight else (accent ?: SidebarText),
            modifier = Modifier.size(17.dp)
        )
        Spacer(modifier = Modifier.width(11.dp))
        Text(
            text = label,
            fontSize = 13.5.sp,
            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium,
            color = contentColor,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun LexiaTopBar(
    wide: Boolean,
    currentScreen: ScreenDestination,
    userProfile: UserProfile,
    isDarkTheme: Boolean,
    isVaultUnlocked: Boolean,
    alertsCount: Int,
    searchValue: String,
    onSearchValueChange: (String) -> Unit,
    onSearchSubmit: (String) -> Unit,
    onToggleProfile: () -> Unit,
    onToggleDarkTheme: () -> Unit,
    onOpenSecurity: () -> Unit,
    onOpenNotifications: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = if (wide) 26.dp else 14.dp, vertical = if (wide) 16.dp else 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (wide) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "LexIAParaguay",
                    fontSize = 12.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "  /  ",
                    fontSize = 12.5.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = currentScreen.title,
                    fontSize = 12.5.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        } else {
            Row(verticalAlignment = Alignment.CenterVertically) {
                LexiaBrandMark(size = 24.dp, tint = GoldDeep)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "LexiaPy",
                    fontFamily = LexiaSerif,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onBackground,
                    maxLines = 1
                )
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        if (wide) {
            LexiaSearchInput(
                value = searchValue,
                onValueChange = onSearchValueChange,
                placeholder = "Buscar norma, ley o artículo…",
                onSubmit = onSearchSubmit
            )
            Spacer(modifier = Modifier.width(12.dp))
        }

        TopBarIconButton(
            icon = Icons.Default.Notifications,
            contentDescription = "Notificaciones y plazos",
            badge = alertsCount,
            onClick = onOpenNotifications
        )
        Spacer(modifier = Modifier.width(8.dp))
        TopBarIconButton(
            icon = if (isDarkTheme) Icons.Default.LightMode else Icons.Default.DarkMode,
            contentDescription = "Cambiar Tema",
            testTag = "theme_toggle_button",
            onClick = onToggleDarkTheme
        )
        Spacer(modifier = Modifier.width(8.dp))
        TopBarIconButton(
            icon = if (isVaultUnlocked) Icons.Default.LockOpen else Icons.Default.Lock,
            contentDescription = "Bóveda de Seguridad",
            testTag = "security_button",
            tint = if (isVaultUnlocked) Color(0xFF10B981) else Color(0xFFEF4444),
            onClick = onOpenSecurity
        )
        Spacer(modifier = Modifier.width(10.dp))

        Row(
            modifier = Modifier
                .clip(RoundedCornerShape(12.dp))
                .background(MaterialTheme.colorScheme.surface)
                .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(12.dp))
                .clickable(onClick = onToggleProfile)
                .padding(start = 7.dp, end = 12.dp, top = 5.dp, bottom = 5.dp)
                .testTag("toggle_profile_button"),
            verticalAlignment = Alignment.CenterVertically
        ) {
            LexiaAvatar(initials = initialsOf(userProfile.label), size = 30.dp)
            if (wide) {
                Spacer(modifier = Modifier.width(9.dp))
                Column {
                    Text(
                        text = userProfile.label,
                        fontSize = 12.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1
                    )
                    Text(
                        text = "Cambiar Perfil",
                        fontSize = 10.5.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1
                    )
                }
            }
        }
    }
}

@Composable
private fun TopBarIconButton(
    icon: ImageVector,
    contentDescription: String,
    onClick: () -> Unit,
    badge: Int = 0,
    tint: Color? = null,
    testTag: String? = null
) {
    Box(
        modifier = Modifier
            .size(36.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(MaterialTheme.colorScheme.surface)
            .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(10.dp))
            .clickable(onClick = onClick)
            .then(if (testTag != null) Modifier.testTag(testTag) else Modifier),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = contentDescription,
            tint = tint ?: MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(16.dp)
        )
        if (badge > 0) {
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 5.dp, end = 5.dp)
                    .size(14.dp)
                    .clip(CircleShape)
                    .background(Gold),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (badge > 9) "9+" else badge.toString(),
                    fontSize = 8.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF1A1408)
                )
            }
        }
    }
}

@Composable
private fun LexiaCompactNav(
    currentScreen: ScreenDestination,
    onNavigate: (ScreenDestination) -> Unit
) {
    NavigationBar(
        containerColor = SidebarBg,
        tonalElevation = 0.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        ScreenDestination.entries.forEach { screen ->
            val selected = currentScreen == screen
            NavigationBarItem(
                selected = selected,
                onClick = { onNavigate(screen) },
                icon = {
                    Icon(
                        imageVector = destinationIcon(screen),
                        contentDescription = screen.title,
                        modifier = Modifier.size(20.dp)
                    )
                },
                label = {
                    Text(
                        text = screen.title,
                        fontSize = 9.5.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = GoldLight,
                    selectedTextColor = GoldLight,
                    indicatorColor = Gold.copy(alpha = 0.16f),
                    unselectedIconColor = SidebarText,
                    unselectedTextColor = SidebarText
                )
            )
        }
    }
}

/** Altura del banner institucional según el espacio disponible. */
fun lexiaHeroHeight(availableHeight: Dp, wide: Boolean): Dp = when {
    availableHeight < 500.dp -> 118.dp
    availableHeight < 620.dp -> 132.dp
    availableHeight < 760.dp -> if (wide) 152.dp else 140.dp
    else -> if (wide) 176.dp else 148.dp
}
