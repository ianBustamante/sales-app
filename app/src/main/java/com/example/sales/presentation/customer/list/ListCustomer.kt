import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.sales.domain.model.Customer
import com.example.sales.presentation.customer.list.CustomerItem

@Composable
fun ListCustomer(
    customers: List<Customer>,
    onDeleteCustomer: (Customer) -> Unit,
    onEditCustomer: (String) -> Unit // 👈 Recibimos la función de edición
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(customers) { customer ->
            CustomerItem(
                customer = customer,
                onDeleteCustomer = onDeleteCustomer,
                onEditCustomer = {
                    // Cuando se pulsa editar en el item,
                    // mandamos el código del cliente hacia arriba
                    onEditCustomer(customer.code)
                }
            )
        }
    }
}