package lld.dev.repo.linux.find.traversals.strategies;

import lld.dev.repo.linux.find.filters.Expression;

import java.io.File;
import java.util.*;

public class DFSTraversalStrategy implements TraversalStrategy{
    public List<File> traverse(File root, Expression filter){
        List<File> result = new LinkedList<>();
         dfs(root, filter, result);
         return result;
    }

    private void dfs(File file, Expression filter, List<File> result) {
        if(file == null)return;
        if(file.isFile() && filter.evaluate(file)){
            result.add(file);
        }else{
            for(File child: Objects.requireNonNull(file.listFiles())){
                dfs(child, filter, result);
            }
        }
    }
}
