
private const val hoursInMillis = 60 * 60 * 1000

//internal fun millisInHours(hours: Int) = hours * hoursInMillis

fun Int.millisInHours() = this * hoursInMillis