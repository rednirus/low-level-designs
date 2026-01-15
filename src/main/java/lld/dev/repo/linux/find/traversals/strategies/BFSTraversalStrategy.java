package lld.dev.repo.linux.find.traversals.strategies;

import lld.dev.repo.linux.find.filters.Expression;

import java.io.File;
import java.util.*;

public class BFSTraversalStrategy implements TraversalStrategy{
    public List<File> traverse(File root, Expression filter){
        List<File> result = new LinkedList<>();
         bfs(root, filter, result);
         return result;
    }

    private void bfs(File root, Expression filter, List<File> result) {
        Queue<File> queue = new LinkedList<>();
        queue.add(root);
        while(!queue.isEmpty()){
            File file = queue.poll();
            if(file.isFile() && filter.evaluate(file)){
                result.add(file);
            }else{
                Collections.addAll(queue, Objects.requireNonNull(file.listFiles()));
            }
        }

    }
}
