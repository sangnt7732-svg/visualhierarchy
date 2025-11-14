package com.example.visualhierarchy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFFF5F5F5)) {
                    AppNavigation()
                }
            }
        }
    }
}

data class Product(
    val emoji: String,
    val name: String,
    val price: String,
    val desc: String,
    val bgColor: Color
)

@Composable
fun AppNavigation() {
    var screen by remember { mutableStateOf("welcome") }
    var selectedProduct by remember { mutableStateOf<Product?>(null) }

    Crossfade(targetState = screen, label = "") { target ->
        when (target) {
            "welcome" -> WelcomeScreen(
                onGoodClick = { screen = "good" },
                onBadClick = { screen = "bad" }
            )

            "good" -> GoodShoppingScreen(
                onBack = { screen = "welcome" },
                onSelectProduct = {
                    selectedProduct = it
                    screen = "good_detail"
                }
            )

            "bad" -> BadShoppingScreen(
                onBack = { screen = "welcome" },
                onSelectProduct = {
                    selectedProduct = it
                    screen = "bad_detail"
                }
            )

            "good_detail" -> selectedProduct?.let {
                GoodDetailScreen(it, onBack = { screen = "good" })
            }

            "bad_detail" -> selectedProduct?.let {
                BadDetailScreen(it, onBack = { screen = "bad" })
            }
        }
    }
}

@Composable
fun WelcomeScreen(onGoodClick: () -> Unit, onBadClick: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Xin chào", fontSize = 32.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1E88E5))
        Spacer(Modifier.height(16.dp))
        Text(
            "Chọn một giao diện để xem sự khác biệt về Thứ bậc thị giác",
            color = Color.Gray, textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(32.dp))
        Button(
            onClick = onGoodClick,
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32))
        ) { Text("GoodShoppingScreen", color = Color.White) }

        Spacer(Modifier.height(16.dp))
        Button(
            onClick = onBadClick,
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6A1B9A))
        ) { Text("BadShoppingScreen", color = Color.White) }
    }
}

// Hình tròn emoji
@Composable
fun FruitImage(product: Product) {
    Box(
        modifier = Modifier
            .size(70.dp)
            .clip(CircleShape)
            .background(product.bgColor)
            .border(1.dp, Color.LightGray, CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Text(product.emoji, fontSize = 36.sp)
    }
}

@Composable
fun FruitImageBad(product: Product) {
    Box(
        modifier = Modifier
            .size(110.dp)
            .clip(CircleShape)
            .background(product.bgColor),
        contentAlignment = Alignment.Center
    ) {
        Text(product.emoji, fontSize = 60.sp)
    }
}

@Composable
fun GoodShoppingScreen(onBack: () -> Unit, onSelectProduct: (Product) -> Unit) {
    val products = listOf(
        Product("🥑", "Avocado", "$4.50", "Bơ chín tươi, chứa nhiều vitamin E tốt cho da.", Color(0xFFFFE4E1)),
        Product("🍋", "Lime", "$4.20", "Chanh tươi nhiều vitamin C giúp tăng đề kháng.", Color(0xFFFFF8E1)),
        Product("🍊", "Orange", "$2.50", "Cam ngọt mọng nước, tốt cho sức khỏe.", Color(0xFFE0F7FA))
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 20.dp)
    ) {
        IconButton(
            onClick = onBack,
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(8.dp)
        ) {
            Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.Black)
        }
        Column(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .offset(y = 60.dp)
                .background(Color.White, shape = RoundedCornerShape(24.dp))
                .padding(24.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Shopping cart", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = Color(0xFF1B5E20))
            Spacer(Modifier.height(12.dp))

            products.forEach {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onSelectProduct(it) },
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        FruitImage(it)
                        Spacer(Modifier.width(8.dp))
                        Column {
                            Text(it.name, fontWeight = FontWeight.Bold, color = Color.Black)
                            Text("1 piece", fontSize = 13.sp, color = Color.Gray)
                            Text("Remove", fontSize = 13.sp, color = Color(0xFFE53935))
                        }
                    }
                    Text(it.price, color = Color.Black)
                }
                Divider(Modifier.padding(vertical = 8.dp))
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Total amount", color = Color.Gray)
                Text("$11.20", color = Color(0xFF1B5E20), fontWeight = FontWeight.Bold)
            }

            Spacer(Modifier.height(16.dp))
            Button(
                onClick = {},
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE0E0E0)),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth().height(48.dp)
            ) {
                Text("Continue shopping", color = Color.Black)
            }

            Spacer(Modifier.height(8.dp))
            Button(
                onClick = {},
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32)),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth().height(48.dp)
            ) {
                Text("Checkout", color = Color.White)
            }
        }
    }
}

@Composable
fun BadShoppingScreen(onBack: () -> Unit, onSelectProduct: (Product) -> Unit) {
    val products = listOf(
        Product("🥑", "Avocado", "$4.50", "Bơ chín tươi, chứa nhiều vitamin E tốt cho da.", Color(0xFFE1BEE7)),
        Product("🍋", "Lime", "$4.20", "Chanh tươi nhiều vitamin C giúp tăng đề kháng.", Color(0xFFFFE0B2)),
        Product("🍊", "Orange", "$2.50", "Cam ngọt mọng nước, tốt cho sức khỏe.", Color(0xFFC8E6C9))
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 20.dp)
    ) {
        IconButton(
            onClick = onBack,
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(8.dp)
        ) {
            Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.Black)
        }

        Column(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .offset(y = 60.dp)
                .background(Color.White, shape = RoundedCornerShape(24.dp))
                .padding(24.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Shopping cart", fontWeight = FontWeight.Bold, fontSize = 20.sp)
            Spacer(Modifier.height(12.dp))

            products.forEach {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onSelectProduct(it) },
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        FruitImageBad(it)
                        Spacer(Modifier.width(12.dp))
                        Column {

                            Text(
                                it.name,
                                fontSize = 16.sp,
                                color = Color.Black

                            )

                            Text(
                                "1 piece",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF3E0066)
                            )

                            Button(
                                onClick = {},
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3E0066)),
                                shape = RoundedCornerShape(6.dp),
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 2.dp),
                                modifier = Modifier.height(26.dp).padding(top = 4.dp)
                            ) {
                                Text("Remove", color = Color.White, fontSize = 12.sp)
                            }
                        }
                    }
                    Text(it.price)
                }
                Divider(Modifier.padding(vertical = 8.dp))
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Total amount", color = Color.Gray)
                Text("$11.20", color = Color(0xFF2E7D32), fontWeight = FontWeight.Bold)
            }

            Spacer(Modifier.height(16.dp))
            Button(
                onClick = {},
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3E0066)),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth().height(48.dp)
            ) {
                Text("Continue shopping", color = Color.White)
            }

            Spacer(Modifier.height(8.dp))
            Button(
                onClick = {},
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3E0066)),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth().height(48.dp)
            ) {
                Text("Checkout", color = Color.White)
            }
        }
    }
}



@Composable
fun GoodDetailScreen(product: Product, onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        BackButton(onBack)
        Spacer(Modifier.height(16.dp))

        // CARD kiểu đẹp
        Card(
            shape = RoundedCornerShape(24.dp),
            elevation = CardDefaults.cardElevation(8.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(20.dp)) {

                // Hình trái cây
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(product.bgColor)
                        .padding(vertical = 24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(product.emoji, fontSize = 64.sp)
                }

                Spacer(Modifier.height(16.dp))
                Text(product.price,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1E88E5)
                )
                Text(product.name,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF2E7D32)
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = "Còn hàng: 120 trái",
                    fontSize = 15.sp,
                    color = Color.Gray
                )
                Divider(Modifier.padding(vertical = 12.dp))
                Text(
                    text = product.desc,
                    fontSize = 15.sp,
                    color = Color.DarkGray
                )

                Spacer(Modifier.height(16.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Khối lượng: 250g", color = Color.Gray)
                    Text("Vitamin C+", color = Color.Gray)
                }

                Spacer(Modifier.height(20.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("👩 Jennifer Bloom", color = Color(0xFF2E7D32))
                    }
                    Text("+44 235 123 321", color = Color.Gray, fontSize = 13.sp)
                }

                Spacer(Modifier.height(24.dp))
                Button(
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32)),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("🛒 Mua ngay", color = Color.White, fontSize = 16.sp)
                }
            }
        }
    }
}

@Composable
fun BadDetailScreen(product: Product, onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        BackButton(onBack)
        Spacer(Modifier.height(8.dp))

        // CARD kiểu xấu
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFFFE4E1), RoundedCornerShape(16.dp))
                .padding(16.dp)
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp)
                        .background(product.bgColor),
                    contentAlignment = Alignment.Center
                ) {
                    Text(product.emoji, fontSize = 48.sp)
                }

                Spacer(Modifier.height(8.dp))
                Text(
                    text = product.name,
                    fontSize = 18.sp,
                    color = Color.Red,
                    fontWeight = FontWeight.Medium
                )
                Text(
                    text = product.price,
                    fontSize = 18.sp,
                    color = Color(0xFF3E0066)
                )
                Text(
                    text = "Còn hàng: 120 trái",
                    fontSize = 14.sp,
                    color = Color.Black
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = product.desc,
                    fontSize = 13.sp,
                    color = Color.DarkGray,
                    textAlign = TextAlign.Center
                )

                Spacer(Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Khối lượng: 250g", fontSize = 12.sp)
                    Text("Vitamin C+", fontSize = 12.sp)
                }

                Spacer(Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Jennifer Bloom", fontSize = 13.sp)
                    Text("+44 235 123 321", fontSize = 13.sp)
                }

                Spacer(Modifier.height(16.dp))
                Button(
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Magenta),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(6.dp)
                ) {
                    Text("Mua ngay", color = Color.White)
                }
            }
        }
    }
}


@Composable
fun BackButton(onBack: () -> Unit) {
    Row(modifier = Modifier.fillMaxWidth()) {
        IconButton(onClick = onBack) {
            Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.Black)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewApp() {
    MaterialTheme {
        AppNavigation()
    }
}
