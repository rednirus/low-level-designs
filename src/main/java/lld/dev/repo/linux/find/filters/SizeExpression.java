package lld.dev.repo.linux.find.filters;

import java.io.File;

public class SizeExpression implements Expression{
    private final int size;

    public SizeExpression(int size) {
        this.size= size;
    }

    @Override
    public boolean evaluate(File file) {

        return file.length() > size;
    }
}
