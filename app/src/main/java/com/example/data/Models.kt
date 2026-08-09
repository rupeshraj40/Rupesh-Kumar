package com.example.data

data class Product(
    val id: String,
    val name: String,
    val price: Double,
    val originalPrice: Double,
    val imageUrl: String,
    val rating: Double,
    val reviews: Int
)

data class Order(
    val orderId: String,
    val product: Product,
    val orderDate: String,
    val estimatedDelivery: String,
    val status: OrderStatus,
    val trackingSteps: List<TrackingStep>
)

enum class OrderStatus {
    CONFIRMED, SHIPPED, OUT_FOR_DELIVERY, DELIVERED
}

data class TrackingStep(
    val status: String,
    val location: String,
    val date: String,
    val time: String,
    val isCompleted: Boolean
)

val mockProducts = listOf(
    Product(
        id = "1",
        name = "Google Pixel 8 Pro",
        price = 999.00,
        originalPrice = 1099.00,
        imageUrl = "https://images.unsplash.com/photo-1598327105666-5b89351cb315?ixlib=rb-4.0.3&auto=format&fit=crop&w=500&q=60",
        rating = 4.8,
        reviews = 1245
    ),
    Product(
        id = "2",
        name = "Sony WH-1000XM5",
        price = 348.00,
        originalPrice = 398.00,
        imageUrl = "https://images.unsplash.com/photo-1618366712010-f4ae9c647dcb?ixlib=rb-4.0.3&auto=format&fit=crop&w=500&q=60",
        rating = 4.7,
        reviews = 890
    ),
    Product(
        id = "3",
        name = "MacBook Air M2",
        price = 1099.00,
        originalPrice = 1199.00,
        imageUrl = "https://images.unsplash.com/photo-1517336714731-489689fd1ca8?ixlib=rb-4.0.3&auto=format&fit=crop&w=500&q=60",
        rating = 4.9,
        reviews = 3420
    ),
    Product(
        id = "4",
        name = "Samsung Galaxy Watch 6",
        price = 299.00,
        originalPrice = 349.00,
        imageUrl = "https://images.unsplash.com/photo-1579586337278-3befd40fd17a?ixlib=rb-4.0.3&auto=format&fit=crop&w=500&q=60",
        rating = 4.6,
        reviews = 560
    )
)

val mockOrder = Order(
    orderId = "OD1234567890",
    product = mockProducts[1],
    orderDate = "Oct 24, 2023",
    estimatedDelivery = "Oct 28, 2023",
    status = OrderStatus.SHIPPED,
    trackingSteps = listOf(
        TrackingStep(
            status = "Order Confirmed",
            location = "Your order has been placed.",
            date = "Oct 24",
            time = "10:30 AM",
            isCompleted = true
        ),
        TrackingStep(
            status = "Shipped",
            location = "Facility in Bangalore",
            date = "Oct 25",
            time = "02:15 PM",
            isCompleted = true
        ),
        TrackingStep(
            status = "Out for Delivery",
            location = "Expected today",
            date = "Oct 28",
            time = "Pending",
            isCompleted = false
        ),
        TrackingStep(
            status = "Delivered",
            location = "To your address",
            date = "Oct 28",
            time = "Pending",
            isCompleted = false
        )
    )
)
