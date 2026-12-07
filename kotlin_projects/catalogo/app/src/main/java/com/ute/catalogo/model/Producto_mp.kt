package com.ute.catalogo.model

// Moto local — usado en los pasos 1 al 4
data class Producto_mp(
    val id:        Int,
    val nombre:    String,
    val precio:    Double,
    val categoria: String,
    val stock:     Int,
    val activo:    Boolean = true
)

// Moto de la API — mapea el JSON de los pasos 5 y 6
data class ProductoApi_mp(
    val id:            Int,
    val name:          String,
    val slug:          String,
    val price:         String,
    val stock:         Int,
    val is_active:     Boolean,
    val url_image:     String,
    val category_name: String
)

data class PaginatedResponse_mp(
    val count:    Int,
    val next:     String?,
    val previous: String?,
    val results:  List<ProductoApi_mp>
)

// Datos locales de muestra para los primeros pasos — venta de motos
val productosDeMuestra_mp = listOf(
    Producto_mp(1, "Yamaha MT-03",        89999.00,   "Naked",        5),
    Producto_mp(2, "Honda CB190R",        45999.00,   "Naked",        8),
    Producto_mp(3, "Kawasaki Ninja 400",  129999.00,  "Deportiva",    3, activo = false),
    Producto_mp(4, "Bajaj Pulsar NS200",  38999.00,   "Naked",       12),
    Producto_mp(5, "Yamaha NMAX 160",     62999.00,   "Scooter",      7),
    Producto_mp(6, "Honda PCX 160",       68999.00,   "Scooter",      6),
    Producto_mp(7, "Suzuki Gixxer 250",   57999.00,   "Deportiva",    9),
    Producto_mp(8, "Yamaha YXZ 1000R",    249999.00,  "Todo terreno", 2),
)
