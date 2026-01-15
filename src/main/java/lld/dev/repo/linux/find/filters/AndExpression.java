package lld.dev.repo.linux.find.filters;

import java.io.File;
import java.util.List;

public class AndExpression implements Expression{
    private List<Expression> filters;

    public AndExpression(List<Expression> filters) {
        this.filters = filters;
    }

    @Override
    public boolean evaluate(File file) {
        for(Expression ex: filters){
            if(!ex.evaluate(file))return false;
        }
        return true;
    }
}
