package lld.dev.repo.linux.find.filters;

import java.io.File;

public interface Expression {
    public boolean evaluate(File file);
}
