
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

@Composable
fun CardWithIconText(
    modifier: Modifier = Modifier,
    contentColor: Color = Color.Black,
    elevation: Int = 4,
    cornerRadius: Int = 8,
    leftIconResId: Int,
    leftIconContentDescription: String,
    text: String,
    rightIconResId: Int,
    rightIconContentDescription: String,
    onClick: () -> Unit = {}
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(cornerRadius.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 10.dp
        )

    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            // Left icon
            Icon(
                painter = painterResource(id = leftIconResId),
                contentDescription = leftIconContentDescription,
                tint = contentColor
            )

            Spacer(modifier = Modifier.width(8.dp))

            // Text
            Text(
                text = text,
                color = contentColor,
                modifier = Modifier.weight(1f)
            )

            Spacer(modifier = Modifier.width(8.dp))

            // Right icon
            Icon(
                painter = painterResource(id = rightIconResId),
                contentDescription = rightIconContentDescription,
                tint = contentColor
            )
        }
    }
}
