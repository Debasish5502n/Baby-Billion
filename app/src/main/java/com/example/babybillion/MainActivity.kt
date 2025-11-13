package com.example.babybillion

import android.os.Bundle
import android.view.View
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.content.ContextCompat
import com.example.babybillion.graph.RootNavGraph
import com.example.babybillion.ui.theme.BabyBillionTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.setStatusBarColor(
            ContextCompat.getColor(
                this@MainActivity,
                R.color.white
            )
        );
        getWindow().getDecorView()
            .setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR)

        setContent {
            BabyBillionTheme {
                RootNavGraph()

            }
        }
    }
}