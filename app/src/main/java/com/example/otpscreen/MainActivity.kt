package com.example.otpscreen

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.dp
import androidx.core.graphics.component2
import com.example.otpscreen.ui.theme.OTPscreenTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

            }
        }


@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Column ( modifier =   Modifier
        .fillMaxSize()
        .padding(50.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        ) {

         Image(painter = painterResource(id = R.drawable.p2), contentDescription = "FAQ")

        Text(
            text = "1. What happens if I enter the wrong OTP during account verification?",
            modifier = modifier.fillMaxWidth(),

            fontSize = 20.sp,
            color = Color.Blue
        )
        Text(
            text = "If you enter the wrong OTP, you will be shown an error message and will have to re-enter the correct code. Please mention the correct OTP that you receive on your registered mobile number via SMS to proceed with the verification process successfully.",
            modifier = modifier.fillMaxWidth(),
            fontSize = 15.sp,

        )
        Text(
            text = "2.Where can I contact if I face any issues while booking a hotel room using the app?",
            modifier = modifier.fillMaxWidth(),
            color = Color.Blue,
            fontSize = 20.sp,
        )
        Text(
            text = "If you face any issues during your booking process you can reach out to our customer support team by at dummy@book_nest.com\n" +
                    " or call us at 9999999999.",
            modifier = modifier.fillMaxWidth(),
            fontSize = 15.sp,
        )
        Text(
            text = "Is my personal information secure when using this app?",
            modifier = modifier.fillMaxWidth(),
            color = Color.Blue,
            fontSize = 20.sp,
        )
        Text(
            text = "yes, we value the trust of our users and prioritise the security of their personal information. All your data, including personal details and booking information is secure with us and protected using encryption protocols to ensure confidentiality.",
            modifier = modifier.fillMaxWidth(),
            fontSize = 15.sp,
        )

    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    OTPscreenTheme {
        Greeting("Android")
    }
}