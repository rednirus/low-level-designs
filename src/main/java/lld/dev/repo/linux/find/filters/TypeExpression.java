package lld.dev.repo.linux.find.filters;

import java.io.File;

public class TypeExpression implements Expression{
    private final char fileType;

    public TypeExpression(char fileType) {
        this.fileType= fileType;
    }

    @Override
    public boolean evaluate(File file) {

        return fileType=='f' ? file.isFile() : file.isDirectory();
    }
}
