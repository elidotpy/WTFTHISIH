enum class ValueType {
    Wool, // String
    Purr, // Int
    DoublePurr, // Double
    Probably,
    Nothing
}

enum class Keywords {
    print,
    meow,
    box,
    floor,
    cat,
    pet,
    note
}

enum class Operators {
    Add,
    Multiply,
    Divide,
    ForcedDivision,
    Subtract
}

enum class Modifiers {
    no_nl
}

enum class Trileans {
    True, False, Maybe
}

data class TypeToken(val type: ValueType, val nothingAble: Boolean = false) : Token()

data class VariableToken(val value: String) : Token()

data class Variable(val value: LiteralToken, val isNothingable: Boolean)

data class OperatorToken(val value: Operators) : Token()

data class KeywordToken(val value: Keywords) : Token()

data class ModifierToken(val value: Modifiers) : Token()

class Whitespace() : Token()

class TabToken() : Token()

class AssignmentToken() : Token()

class EndOfLineToken() : Token()

data class UnknownToken(val value: String) : Token()

sealed class Token()
sealed class LiteralToken(open val value: Any) : Token()

sealed class NumberToken(override val value: Number) : LiteralToken(value)
data class PurrToken(override val value: Int) : NumberToken(value)
data class DoublePurrToken(override val value: Double) : NumberToken(value)

sealed class TextToken(override val value: String) : LiteralToken(value)
data class WoolToken(override val value: String) : TextToken(value)

class NothingToken(value: Any = Unit) : LiteralToken(value)

data class ProbablyToken(override val value: Trileans) : LiteralToken(value)