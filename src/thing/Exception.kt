package thing

class ToyNotFoundException(override val message: String) : Exception()

class IncorrectTypeException(override val message: String) : Exception()