package commands;

import java.util.function.Supplier;

public enum CommandType {
    ECHO(Echo::new),
    EXIT(Exit::new),
    TYPE(Type::new),;

    private final Supplier<Command> constructor;

    CommandType(Supplier<Command> constructor){
        this.constructor = constructor;
    }

    public Command create(){
        return constructor.get();
    }

}
