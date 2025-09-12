fun optimize(tokens: MutableList<Token>): MutableList<Token> {
    if (tokens[0] !is TypeToken) {
        return tokens
    }

    val assignment = tokens.dropLastWhile { it !is AssignmentToken }.toMutableList()

    val toDoMath = tokens.dropWhile { it !is AssignmentToken }.drop(1).toMutableList()

    val currentTokens = mutableListOf<Token>()

    if (toDoMath.size == 1) {
        return tokens
    }

    for ((index, token) in toDoMath.withIndex()) {
        if (token !is VariableToken) {
            currentTokens.add(token)
            continue
        }

        val result = getValue(currentTokens.dropWhile { it is OperatorToken })

        currentTokens.clear()

        if (result is NumberToken) {
            assignment.add(OperatorToken(Operators.Add))
            assignment.add(result)
            assignment.add(toDoMath[index - 1])
            assignment.add(token)
        }
        continue
    }

    val result = getValue(currentTokens.dropWhile { it is OperatorToken })

    currentTokens.clear()

    assignment.add(OperatorToken(Operators.Add))
    assignment.add(result)

    return assignment.dropWhile { it is OperatorToken }.toMutableList()
}