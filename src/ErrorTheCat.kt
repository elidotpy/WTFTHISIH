import kotlin.system.exitProcess

enum class ErrorCodes(val num: Int) {
    TokenizerError(1),
    PythError(2),
    KotliError(3)
}

fun VariableNotFound(line: Int, variable: String, who: String, what: String, errorCode: ErrorCodes) {
    println("$who - VariableNotFoundError")
    println(":      On line ${line + 1}, the variable with the identifier '$variable' was not found. $who is not able to $what a non-existent variable.")
    println(":      Suggestion: Verify if the name of the variable is correct and if it was created.")
    println(":      Meow.")
    exitProcess(errorCode.num)
}

fun PythVariableNotFound(line: Int, variable: String) {
    VariableNotFound(
        line,
        variable,
        "Pyth",
        "do math with",
        ErrorCodes.PythError
    )
}

fun KotliVariableNotFoundMeow(line: Int, variable: String) {
    VariableNotFound(
        line,
        variable,
        "Kotli",
        "ask Cli to meow the value of",
        ErrorCodes.KotliError
    )
}

fun KotliVariableNotFoundPrint(line: Int, variable: String) {
    VariableNotFound(
        line,
        variable,
        "Kotli",
        "ask Cli to print the value of",
        ErrorCodes.KotliError
    )
}


fun PythAddingWool(line: Int,) {
    println("Pyth - AddingWoolError")
    println(":      On line ${line + 1}, you were trying to perform a mathematical operation to a `wool`. Pyth is illiterate, and therefore cannot process your request.")
    println(":      Suggestion: Make sure to only use numbers in operations.")
    println(":      Meow.")
    exitProcess(ErrorCodes.PythError.num)
}

fun InvalidSyntaxError(line: Int, message: String) {
    println("Rusty - InvalidStructureError")
    println(":      On line ${line + 1}, ${message}")
    println(":      Suggestion: Verify the syntax.")
    println(":      Meow.")
    exitProcess(ErrorCodes.PythError.num)
}

fun InvalidTypeAssignmentError(line: Int, message: String) {
    println("Rusty - InvalidTypeAssignmentError")
    println(":      On line ${line + 1}, ${message}")
    println(":      Suggestion: Verify the syntax.")
    println(":      Meow.")
    exitProcess(ErrorCodes.PythError.num)
}

fun main() {
    KotliVariableNotFoundPrint(0, "lol")
    KotliVariableNotFoundMeow(0, "lol")
}