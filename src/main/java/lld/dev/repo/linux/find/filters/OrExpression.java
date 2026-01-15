package lld.dev.repo.linux.find.filters;

import java.io.File;

public class OrExpression implements Expression{
    private final Expression filter1;
    private final Expression filter2;

    public OrExpression(Expression filter1, Expression filter2) {
        this.filter1 = filter1;
        this.filter2 = filter2;
    }

    @Override
    public boolean evaluate(File file) {
        return filter1.evaluate(file) || filter2.evaluate(file);
    }
}
