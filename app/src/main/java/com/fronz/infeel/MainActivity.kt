package com.fronz.infeel

import android.content.res.Configuration
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.EmojiEmotions
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.fronz.infeel.ui.HistoryScreen
import com.fronz.infeel.ui.ProvideLanguage
import com.fronz.infeel.ui.SettingsScreen
import com.fronz.infeel.ui.StatsScreen
import com.fronz.infeel.ui.WheelScreen
import com.fronz.infeel.ui.resolveLanguage
import com.fronz.infeel.ui.t
import com.fronz.infeel.R
import com.fronz.infeel.ui.theme.InfeelAppTheme
import com.fronz.infeel.vm.AppViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val vm: AppViewModel = viewModel()
            val autoBackupMsg = t("auto_backup_saved")
            val ctx = LocalContext.current
            LaunchedEffect(Unit) {
                if (vm.maybeAutoBackup()) {
                    Toast.makeText(ctx, autoBackupMsg, Toast.LENGTH_SHORT).show()
                }
            }
            val themeMode by vm.themeMode.collectAsState()
            val languagePref by vm.language.collectAsState()
            val lang = resolveLanguage(languagePref)
            val isLandscape = LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE

            ProvideLanguage(lang) {
                InfeelAppTheme(themeMode) {
                    val nav = rememberNavController()
                    val backStack by nav.currentBackStackEntryAsState()
                    val currentRoute = backStack?.destination?.route

                    val tabs = listOf(
                        Triple("wheel", Icons.Outlined.EmojiEmotions, "wheel"),
                        Triple("history", Icons.Outlined.History, "history"),
                        Triple("stats", Icons.Outlined.BarChart, "stats"),
                        Triple("settings", Icons.Outlined.Settings, "settings"),
                    )

                    Scaffold(
                        bottomBar = {
                            NavigationBar {
                                tabs.forEach { (route, icon, key) ->
                                    NavigationBarItem(
                                        selected = currentRoute == route,
                                        onClick = {
                                            nav.navigate(route) {
                                                launchSingleTop = true
                                                popUpTo(nav.graph.startDestinationRoute ?: "wheel") {
                                                    saveState = true
                                                }
                                                restoreState = true
                                            }
                                        },
                                        icon = { Icon(icon, contentDescription = t(key)) },
                                        label = { Text(t(key)) },
                                    )
                                }
                            }
                        },
                    ) { padding ->
                        Column(Modifier.padding(padding)) {
                            Text(
                                stringResource(R.string.app_name),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = if (isLandscape) 2.dp else 12.dp),
                                textAlign = TextAlign.Center,
                                style = if (isLandscape) MaterialTheme.typography.titleLarge
                                else MaterialTheme.typography.displayMedium,
                                fontFamily = FontFamily.Serif,
                                color = Color(0xFFE2493B),
                            )
                            NavHost(
                                nav,
                                startDestination = "wheel",
                                modifier = Modifier.weight(1f),
                            ) {
                                composable("wheel") { WheelScreen(vm) }
                                composable("history") { HistoryScreen(vm) }
                                composable("stats") { StatsScreen(vm) }
                                composable("settings") { SettingsScreen(vm) }
                            }
                        }
                    }
                }
            }
        }
    }
}
