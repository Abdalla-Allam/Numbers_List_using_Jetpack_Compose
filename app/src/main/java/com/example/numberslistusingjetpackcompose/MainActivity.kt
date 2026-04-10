
package com.example.numberslistusingjetpackcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CheckboxDefaults.colors
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.numberslistusingjetpackcompose.ui.theme.NumbersListUsingJetpackComposeTheme
import org.intellij.lang.annotations.JdkConstants

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NumbersListUsingJetpackComposeTheme {
                @OptIn(ExperimentalMaterial3Api::class)
                Scaffold(modifier = Modifier.fillMaxSize(),
                    topBar = {TopAppBar(title={Text("numbers list",color= Color.Black)},
                        colors= TopAppBarDefaults.topAppBarColors(Color.White)
                    )},
                )
                { innerPadding ->
                    NumbersList(contentPadding = innerPadding)
                }
            }
        }
    }
}

val myList = listOf(
    dataList(R.drawable.number_one, "One", "واحد"),
    dataList(R.drawable.number_two, "Two", "اثنان"),
    dataList(R.drawable.number_three, "Three", "ثلاثة"),
    dataList(R.drawable.number_four, "Four", "أربعة"),
    dataList(R.drawable.number_five, "Five", "خمسة"),
    dataList(R.drawable.number_six, "Six", "ستة"),
    dataList(R.drawable.number_seven, "Seven", "سبعة"),
    dataList(R.drawable.number_eight, "Eight", "ثمانية"),
    dataList(R.drawable.number_nine, "Nine", "تسعة"),
    dataList(R.drawable.number_ten, "Ten", "عشرة")
)

@Composable
fun NumbersList(modifier: Modifier = Modifier,contentPadding: PaddingValues) {
    LazyColumn(Modifier.fillMaxSize(),
        contentPadding=contentPadding) {
        items(myList.size){ index->
            val item=myList[index]
            Card(item.image,item.englishName,item.arabicName)
        }

    }
}

@Composable
fun Card(i: Int, eN: String, aN: String){
    Row(Modifier.fillMaxWidth()) {
        Image(
            painterResource(i),
            contentDescription = null,
            Modifier.size(80.dp)
        )
        Column(Modifier.padding(start = 100.dp)) {
            Text(eN)
            Text(aN)
        }
    }
}
