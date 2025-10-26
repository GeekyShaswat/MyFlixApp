package com.myflix.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.myflix.app.R

@Composable
fun BottomNavBar(selectedTab: Int, onTabSelected: (Int) -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surface,
        shadowElevation = 8.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            BottomNavItem(
                icon = painterResource(R.drawable.tvshow_icon),
                label = "TV Series",
                selected = selectedTab == 0,
                onClick = { onTabSelected(0) }
            )

            BottomNavItem(
                icon = painterResource(R.drawable.home_icon),
                label = "Home",
                selected = selectedTab == 1,
                onClick = { onTabSelected(1) }
            )

            BottomNavItem(
                icon = painterResource(R.drawable.movie_icon),
                label = "Movies",
                selected = selectedTab == 2,
                onClick = { onTabSelected(2) }
            )
        }
    }
}

@Composable
fun BottomNavItem(
    icon: Painter,
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    val color = if (selected) {
        MaterialTheme.colorScheme.primary
    } else {
        MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable(onClick = onClick)
    ) {
        Icon(
            painter = icon,
            contentDescription = label,
            tint = color,
            modifier = Modifier.size(28.dp)
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = label,
            fontSize = 12.sp,
            color = color,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal
        )

        if (selected) {
            Spacer(modifier = Modifier.height(4.dp))
            Box(
                modifier = Modifier
                    .width(32.dp)
                    .height(3.dp)
                    .background(
                        color = MaterialTheme.colorScheme.primary,
                        shape = MaterialTheme.shapes.small
                    )
            )
        }
    }
}

//@Composable
//fun BottomNavBar(
//    selectedTab: Int,
//    onTabSelected: (Int) -> Unit
//) {
//    Surface(
//        modifier = Modifier.fillMaxWidth(),
//        color = MaterialTheme.colorScheme.surface,
//        shadowElevation = 8.dp
//    ) {
//        Row(
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(vertical = 12.dp),
//            horizontalArrangement = Arrangement.SpaceEvenly
//        ) {
//            BottomNavItem(
//                icon = painterResource(R.drawable.tvshow_icon),
//                label = "TV Series",
//                selected = selectedTab == 0,
//                onClick = { onTabSelected(0) }
//            )
//
//            BottomNavItem(
//                icon = painterResource(R.drawable.home_icon),
//                label = "Home",
//                selected = selectedTab == 1,
//                onClick = { onTabSelected(1) }
//            )
//
//            BottomNavItem(
//                icon = painterResource(R.drawable.movie_icon),
//                label = "Movies",
//                selected = selectedTab == 2,
//                onClick = { onTabSelected(2) }
//            )
//        }
//    }
//}
//
//@Composable
//fun BottomNavItem(
//    icon: Painter,
//    label: String,
//    selected: Boolean,
//    onClick: () -> Unit
//) {
//    val color = if (selected) {
//        MaterialTheme.colorScheme.primary
//    } else {
//        MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
//    }
//
//    Column(
//        horizontalAlignment = Alignment.CenterHorizontally,
//        modifier = Modifier
//            .padding(horizontal = 16.dp)
//            .then(
//                if (selected) Modifier else Modifier
//            )
//    ) {
//        IconButton(onClick = onClick) {
//            Icon(
//                painter = icon,
//                contentDescription = label,
//                tint = color,
//                modifier = Modifier.size(28.dp)
//            )
//        }
//
//        Text(
//            text = label,
//            fontSize = 12.sp,
//            color = color,
//            fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal
//        )
//
//        if (selected) {
//            Spacer(modifier = Modifier.height(4.dp))
//            Box(
//                modifier = Modifier
//                    .width(32.dp)
//                    .height(3.dp)
//                    .then(
//                        Modifier.background(
//                            MaterialTheme.colorScheme.primary,
//                            shape = MaterialTheme.shapes.small
//                        )
//                    )
//            )
//        }
//    }
//}