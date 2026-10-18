package jakarta.persistence

annotation class Entity
annotation class Table(val name: String = "")
annotation class Id
annotation class GeneratedValue(val strategy: GenerationType = GenerationType.AUTO)
enum class GenerationType { TABLE, SEQUENCE, IDENTITY, UUID, AUTO }
annotation class Column(val name: String = "", val nullable: Boolean = true, val length: Int = 255)
