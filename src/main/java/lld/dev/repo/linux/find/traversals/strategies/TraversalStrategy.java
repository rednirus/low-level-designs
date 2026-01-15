package lld.dev.repo.linux.find.traversals.strategies;

import lld.dev.repo.linux.find.filters.Expression;

import java.io.File;
import java.util.List;

public interface TraversalStrategy {
    //add depth as optimization
    List<File> traverse(File root, Expression filter);
}
