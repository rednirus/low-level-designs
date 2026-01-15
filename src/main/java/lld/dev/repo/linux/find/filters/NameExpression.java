package lld.dev.repo.linux.find.filters;

import java.io.File;
import java.nio.file.FileSystems;
import java.nio.file.PathMatcher;

public class NameExpression implements Expression{
    private final PathMatcher pathMatcher;

    public NameExpression(String pattern) {
        this.pathMatcher = FileSystems.getDefault().getPathMatcher("glob:"+ pattern);
    }

    @Override
    public boolean evaluate(File file) {
        return pathMatcher.matches(file.toPath().getFileName());
    }
}
