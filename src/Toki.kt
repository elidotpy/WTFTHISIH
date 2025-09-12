import kotlin.math.roundToInt

fun categorizeToken(token: String): Token {
    return when {
        token.isEmpty() -> Whitespace()
        token.startsWith("$") -> VariableToken(token.drop(1))

        token.startsWith("\"") && token.endsWith("\"") ->
            WoolToken(token.drop(1).dropLast(1))

        // enums

        ValueType.entries.any {it.name.equals(token, ignoreCase = true)} ->
            TypeToken(ValueType.entries.find { it.name.equals(token, ignoreCase = true) }!!)
        Keywords.entries.any {it.name.equals(token, ignoreCase = true)} ->
            KeywordToken(Keywords.entries.find { it.name.equals(token, ignoreCase = true) }!!)
        Modifiers.entries.any {it.name.equals(token, ignoreCase = true)} ->
            ModifierToken(Modifiers.entries.find { it.name.equals(token, ignoreCase = true) }!!)
        Trileans.entries.any {it.name.equals(token, ignoreCase = true)} ->
            ProbablyToken(Trileans.entries.find { it.name.equals(token, ignoreCase = true) }!!)

        ValueType.entries.any {it.name.equals(token.dropLast(1), ignoreCase = true)} ->{
            if (token.endsWith("?")) {
                TypeToken(ValueType.entries.find { it.name.equals(token.dropLast(1), ignoreCase = true) }!!, true)
            } else {
                TypeToken(ValueType.entries.find { it.name.equals(token.dropLast(1), ignoreCase = true) }!!)
            }
        }

        token == "=" -> AssignmentToken()
        token == ":" -> TabToken()
        token == "+" -> OperatorToken(Operators.Add)
        token == "-" -> OperatorToken(Operators.Subtract)
        token == "*" -> OperatorToken(Operators.Multiply)
        token == "/" -> OperatorToken(Operators.Divide)
        token == "//" -> OperatorToken(Operators.ForcedDivision)
        else -> {
            try {
                if (token.toDouble() == token.toDouble().roundToInt().toDouble()) {
                    PurrToken(token.toInt())
                } else {
                    DoublePurrToken(token.toDouble())
                }
            } catch (e: Exception) {
                UnknownToken(token)
            }
        }
    }
}

fun tokenize(string: String): List<List<Token>> {
    val tokens = mutableListOf<MutableList<Token>>()
    var isCollectingWool = false

    string.lines().forEach { it ->
        val tokenList = mutableListOf<Token>()
        val currentToken = StringBuilder()

        for (char in it.trim()) {
            if (char.isWhitespace()) {
                if (isCollectingWool) {
                    currentToken.append(char)
                    continue
                }

                tokenList.add(categorizeToken(currentToken.toString()))
                currentToken.clear()
                continue
            }

            if (char == '"') {
                isCollectingWool = !isCollectingWool
            }

            currentToken.append(char)
        }

        tokenList.add(categorizeToken(currentToken.toString()))
        // tokenList.add(EndOfLineToken())
        tokens.add(optimize(tokenList))
    }
    return tokens
}