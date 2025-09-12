fun validateStructure(tokens: List<Token>) {
    when (val opcode = tokens[0]) {
        is TypeToken -> {
            // validate structure

            // example:
            // purr $hello = 31

            if (tokens[1] !is VariableToken) {
                InvalidSyntaxError(line, "the syntax is not valid. A variable name was expected after the variable type.")
            }

            if (tokens[2] !is AssignmentToken) {
                InvalidSyntaxError(line, "the syntax is not valid. An assignment ('=') was expected after the name of the variable.")
            }

            val value = getValue(tokens.drop(3))

            when (opcode.type) {
                ValueType.Purr -> {
                    when (value) {
                        is DoublePurrToken -> {
                            InvalidTypeAssignmentError(
                                line,
                                "the assignment is not valid. You were trying to assign a DoublePurr to a Purr variable."
                            )
                        }

                        is WoolToken -> {
                            InvalidTypeAssignmentError(
                                line,
                                "the assignment is not valid. You were trying to assign a Wool to a Purr variable."
                            )
                        }

                        is ProbablyToken -> {
                            InvalidTypeAssignmentError(
                                line,
                                "the assignment is not valid. You were trying to assign a Probably to a Purr variable."
                            )
                        }

                        is NothingToken -> {
                            if (opcode.nothingAble) {
                                return
                            }
                            InvalidTypeAssignmentError(
                                line,
                                "the assignment is not valid. You were trying to assign nothing to a Purr variable."
                            )
                        }

                        else -> {}
                    }
                }
                ValueType.DoublePurr -> {
                    when (value) {
                        is WoolToken -> {
                            InvalidTypeAssignmentError(
                                line,
                                "the assignment is not valid. You were trying to assign a Wool to a DoublePurr variable."
                            )
                        }

                        is ProbablyToken -> {
                            InvalidTypeAssignmentError(
                                line,
                                "the assignment is not valid. You were trying to assign a Probably to a DoublePurr variable."
                            )
                        }

                        is NothingToken -> {
                            if (opcode.nothingAble) {
                                return
                            }
                            InvalidTypeAssignmentError(
                                line,
                                "the assignment is not valid. You were trying to assign nothing to a DoublePurr variable."
                            )
                        }

                        else -> {

                        }
                    }
                }
                ValueType.Wool -> {
                    when (value) {
                        is PurrToken -> {
                            InvalidTypeAssignmentError(
                                line,
                                "the assignment is not valid. You were trying to assign a Purr to a Wool variable."
                            )
                        }

                        is DoublePurrToken -> {
                            InvalidTypeAssignmentError(
                                line,
                                "the assignment is not valid. You were trying to assign a DoublePurr to a Wool variable."
                            )
                        }

                        is ProbablyToken -> {
                            InvalidTypeAssignmentError(
                                line,
                                "the assignment is not valid. You were trying to assign a Probably to a Wool variable."
                            )
                        }

                        is NothingToken -> {
                            if (opcode.nothingAble) {
                                return
                            }
                            InvalidTypeAssignmentError(
                                line,
                                "the assignment is not valid. You were trying to assign nothing to a Wool variable."
                            )
                        }

                        else -> {}
                    }
                }
                ValueType.Probably -> {
                    when (value) {
                        is PurrToken -> {
                            InvalidTypeAssignmentError(
                                line,
                                "the assignment is not valid. You were trying to assign a Purr to a Probably variable."
                            )
                        }

                        is DoublePurrToken -> {
                            InvalidTypeAssignmentError(
                                line,
                                "the assignment is not valid. You were trying to assign a DoublePurr to a Probably variable."
                            )
                        }

                        is WoolToken -> {
                            InvalidTypeAssignmentError(
                                line,
                                "the assignment is not valid. You were trying to assign a Wool to a Probably variable."
                            )
                        }

                        is NothingToken -> {
                            if (opcode.nothingAble) {
                                return
                            }
                            InvalidTypeAssignmentError(
                                line,
                                "the assignment is not valid. You were trying to assign nothing to a Probably variable."
                            )
                        }

                        else -> {}
                    }
                }

                else -> {}
            }
        }
        is VariableToken -> {
            // validate structure

            // example:
            // $hello = 31


            if (tokens[1] !is AssignmentToken) {
                InvalidSyntaxError(line, "the assignment is not valid. An assignment ('=') was expected after the name of the variable.")
            }

            if (!box.contains(opcode.value)) {
                InvalidSyntaxError(line, "the reassignment is not valid. You can only reassign already existing variables.")
            }

            val value = getValue(tokens.drop(2))

            val variable = box[opcode.value]!!
            when (variable.value) {
                is PurrToken -> {
                    when (value) {
                        is DoublePurrToken -> {
                            InvalidTypeAssignmentError(
                                line,
                                "the assignment is not valid. You were trying to assign a DoublePurr to a Purr variable."
                            )
                        }

                        is WoolToken -> {
                            InvalidTypeAssignmentError(
                                line,
                                "the assignment is not valid. You were trying to assign a Wool to a Purr variable."
                            )
                        }

                        is ProbablyToken -> {
                            InvalidTypeAssignmentError(
                                line,
                                "the assignment is not valid. You were trying to assign a Probably to a Purr variable."
                            )
                        }

                        is NothingToken -> {
                            if (variable.isNothingable) {
                                return
                            }
                            InvalidTypeAssignmentError(
                                line,
                                "the assignment is not valid. You were trying to assign nothing to a Purr variable."
                            )
                        }

                        else -> {}
                    }
                }
                is DoublePurrToken -> {
                    when (value) {
                        is WoolToken -> {
                            InvalidTypeAssignmentError(
                                line,
                                "the assignment is not valid. You were trying to assign a Wool to a DoublePurr variable."
                            )
                        }

                        is ProbablyToken -> {
                            InvalidTypeAssignmentError(
                                line,
                                "the assignment is not valid. You were trying to assign a Probably to a DoublePurr variable."
                            )
                        }

                        is NothingToken -> {
                            if (variable.isNothingable) {
                                return
                            }
                            InvalidTypeAssignmentError(
                                line,
                                "the assignment is not valid. You were trying to assign nothing to a DoublePurr variable."
                            )
                        }
                        else -> {

                        }
                    }
                }
                is WoolToken -> {
                    when (value) {
                        is PurrToken -> {
                            InvalidTypeAssignmentError(
                                line,
                                "the assignment is not valid. You were trying to assign a Purr to a Wool variable."
                            )
                        }

                        is DoublePurrToken -> {
                            InvalidTypeAssignmentError(
                                line,
                                "the assignment is not valid. You were trying to assign a DoublePurr to a Wool variable."
                            )
                        }

                        is ProbablyToken -> {
                            InvalidTypeAssignmentError(
                                line,
                                "the assignment is not valid. You were trying to assign a Probably to a Wool variable."
                            )
                        }

                        is NothingToken -> {
                            if (variable.isNothingable) {
                                return
                            }
                            InvalidTypeAssignmentError(
                                line,
                                "the assignment is not valid. You were trying to assign nothing to a Wool variable."
                            )
                        }

                        else -> {}
                    }
                }
                is ProbablyToken -> {
                    when (value) {
                        is PurrToken -> {
                            InvalidTypeAssignmentError(
                                line,
                                "the assignment is not valid. You were trying to assign a Purr to a Probably variable."
                            )
                        }

                        is DoublePurrToken -> {
                            InvalidTypeAssignmentError(
                                line,
                                "the assignment is not valid. You were trying to assign a DoublePurr to a Probably variable."
                            )
                        }

                        is WoolToken -> {
                            InvalidTypeAssignmentError(
                                line,
                                "the assignment is not valid. You were trying to assign a Wool to a Probably variable."
                            )
                        }

                        is NothingToken -> {
                            if (variable.isNothingable) {
                                return
                            }
                            InvalidTypeAssignmentError(
                                line,
                                "the assignment is not valid. You were trying to assign nothing to a Probably variable."
                            )
                        }

                        else -> {}
                    }
                }

                else -> {}
            }
        }
        else -> {

        }
    }
}