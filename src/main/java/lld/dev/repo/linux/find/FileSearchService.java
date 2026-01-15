package lld.dev.repo.linux.find;

import lld.dev.repo.linux.find.filters.Expression;
import lld.dev.repo.linux.find.traversals.strategies.TraversalStrategy;

import java.io.File;
import java.util.List;

public class FileSearchService {
    private Expression expression;
    private TraversalStrategy traversalStrategy;

    public FileSearchService(Expression expression, TraversalStrategy traversalStrategy) {
        this.expression = expression;
        this.traversalStrategy = traversalStrategy;
    }

    public List<File> search(File file){
        return traversalStrategy.traverse(file, expression);
    }
}
