import Operators.*

fun getValue(token: Token): LiteralToken {
    return when (token) {
        is VariableToken -> {
            if (!box.contains(token.value)) {
                PythVariableNotFound(line, token.value)
            }
            box[token.value]!!.value
        }

        is LiteralToken -> {
            token
        }
        else -> {
            NothingToken()
        }
    }
}

fun getValue(tokens: List<Token>): LiteralToken {
    val tokens = tokens.toMutableList()

    if (tokens.isEmpty()) {
        return NothingToken()
    }

    if (tokens.size == 1) {
        return getValue(tokens[0])
    }

    var result: NumberToken? = null

    while (tokens.size >= 3) {
        val chunk = tokens.slice(0..2).toList()

        var added = chunk[0]
        val operator = chunk[1]
        var adding = chunk[2]

        if (added is VariableToken) {
            added = getValue(added)
        }

        if (adding is VariableToken) {
            adding = getValue(adding)
        }

        if (operator !is OperatorToken) {
            return NothingToken()
        }

        if (added !is NumberToken || adding !is NumberToken) {
            PythAddingWool(line)
            return NothingToken()
        }

        val areBothDoublePurr = added is DoublePurrToken || adding is DoublePurrToken

        result = when (operator.value) {
            Add -> if (areBothDoublePurr) {
                DoublePurrToken(added.value.toDouble() + adding.value.toDouble())
            } else {
                PurrToken(added.value.toInt() + adding.value.toInt())
            }

            Subtract -> if (areBothDoublePurr) {
                DoublePurrToken(added.value.toDouble() - adding.value.toDouble())
            } else {
                PurrToken(added.value.toInt() - adding.value.toInt())
            }

            Multiply -> if (areBothDoublePurr) {
                DoublePurrToken(added.value.toDouble() * adding.value.toDouble())
            } else {
                PurrToken(added.value.toInt() * adding.value.toInt())
            }

            Divide -> if (areBothDoublePurr) {
                DoublePurrToken(added.value.toDouble() / adding.value.toDouble())
            } else {
                PurrToken(added.value.toInt() / adding.value.toInt())
            }

            ForcedDivision -> {
                DoublePurrToken(added.value.toDouble() / adding.value.toDouble())
            }
        }

        for (i in 1..3) {
            tokens.removeAt(0)
        }
        tokens.addFirst(result)
    }

    return result ?: NothingToken()
}