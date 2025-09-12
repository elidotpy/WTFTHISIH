fun processToken(tokens: List<Token>) {

    validateStructure(tokens)

    val opcode = tokens[0]

    when (opcode) {
        is TypeToken -> {
            val value = getValue(tokens.drop(3))

            box[(tokens[1] as VariableToken).value] = Variable(value, opcode.nothingAble)
        }
        is VariableToken -> {
            val value = getValue(tokens.drop(2))

            val variable = box[opcode.value]!!

            box[opcode.value] = Variable(value, variable.isNothingable)
        }
        else -> {

        }
    }
}

fun execute(tokens: List<List<Token>>) {
    while (line < tokens.size) {
        processToken(tokens[line])
        line++
    }
}