package interpreter.model.stmt;

import interpreter.exceptions.MyException;
import interpreter.exceptions.StatementException;
import interpreter.model.PrgState;

import java.util.Optional;

public interface IStmt {
    Optional<PrgState> execute(PrgState state) throws MyException;
}