package com.example.android_kyc_assignment

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import com.example.android_kyc_assignment.ui.screens.HomeScreen
import com.example.android_kyc_assignment.ui.theme.AndroidkycassignmentTheme
import com.example.android_kyc_assignment.ui.viewmodel.CustomerViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val viewModel = CustomerViewModel()

        setContent {

            AndroidkycassignmentTheme {

                Surface(
                    color = MaterialTheme.colorScheme.background
                ) {

                    HomeScreen(viewModel)

                }
            }
        }
    }
}