package interpreter.model.stmt;

import interpreter.exceptions.StatementException;
import interpreter.model.PrgState;

import java.util.Optional;

public record NopStmt() implements IStmt {
    @Override
    public Optional<PrgState> execute(PrgState state) throws StatementException {
        return Optional.empty();
    }

    @Override
    public String toString() {
        return "nop";
    }
}