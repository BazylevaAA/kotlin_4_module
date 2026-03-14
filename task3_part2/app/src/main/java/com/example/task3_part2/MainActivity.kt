package com.example.task3_part2

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {

    companion object {
        private const val TAG = "MainActivityLog"
    }

    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate")

        setContent {

            // Определяем ширину окна (Compact / Medium / Expanded)
            val w = calculateWindowSizeClass(this).widthSizeClass

            val nav = rememberNavController()

            Surface(color = MaterialTheme.colorScheme.background) {
                AppRoot(nav = nav, width = w)
            }
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy")
    }
}

@Composable
fun AppRoot(nav: NavHostController, width: WindowWidthSizeClass) {
    NavHost(navController = nav, startDestination = "home") {
        composable("home") {
            val vm: CounterViewModel = viewModel()
            CounterScreen(vm = vm, nav = nav, width = width)
        }
        composable("details") {
            DetailsScreen()
        }
    }
}

@Composable
fun CounterScreen(vm: CounterViewModel, nav: NavController, width: WindowWidthSizeClass) {
    val value by vm.n

    when (width) {
        //обычный телефон
        WindowWidthSizeClass.Compact -> {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {

                    Text(
                        text = "Счётчик",
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Text(
                        text = "$value",
                        fontSize = 55.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Button(onClick = { vm.add() }) {
                        Text("Увеличить", fontSize = 20.sp)
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Button(onClick = { nav.navigate("details") }) {
                        Text("Перейти к Чичилаки")
                    }
                }
            }
        }

        //планшет или широкое окно
        WindowWidthSizeClass.Medium,
        WindowWidthSizeClass.Expanded -> {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp)
            ) {
                // Левая колонка
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {

                        Text(
                            text = "Счётчик",
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        Text(
                            text = "$value",
                            fontSize = 55.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        Button(onClick = { vm.add() }) {
                            Text("Увеличить", fontSize = 20.sp)
                        }
                    }
                }

                // Правая колонка
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    contentAlignment = Alignment.Center
                ) {
                    Spacer(modifier = Modifier.height(20.dp))

                    Button(onClick = { nav.navigate("details") }) {
                        Text("Перейти к Чичилаки")
                    }
                }
            }
        }
    }
}

@Composable
fun DetailsScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Чичилаки — традиционная грузинская рождественская ёлка. " +
                    "Её делают из стружек орешника, собирая в пушистый пучок. " +
                    "Символизирует солнце, обновление и приносит удачу в новом году.",
            fontSize = 18.sp
        )
    }
}
