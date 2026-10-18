package jakarta.validation.constraints

annotation class NotBlank(val message: String = "")
annotation class Size(val min: Int = 0, val max: Int = Int.MAX_VALUE, val message: String = "")
annotation class NotNull(val message: String = "")
