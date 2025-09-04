package thing

sealed class Token {
    abstract val value: Any
}

data class StringToken(override var value: String) : Token()

data class IntToken(override var value: Int) : Token() {
    operator fun plus(other: IntToken): IntToken {
        return IntToken(other.value + value)
    }
}