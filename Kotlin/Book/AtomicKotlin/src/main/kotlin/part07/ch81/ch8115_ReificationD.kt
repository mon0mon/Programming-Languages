package part07.ch81

inline fun <reified T: Any> d() = a(T::class)

val kd = d<K>()
