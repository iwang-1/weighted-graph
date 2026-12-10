# weighted-graph

A generic weighted directed graph in Java with named vertices that carry data.

```bash
javac -d out $(find . -name '*.java')
java -cp out Main
```

Adjacency maps hold the edges. It offers depth-first and queue-based traversals driven by a callback, and Dijkstra's shortest path that returns the cost and fills in the path, or returns -1 with `None` when the target is unreachable. The queue traversal uses a priority queue, so vertices come out in name order. `test/Main.java` checks costs, paths, the unreachable case and duplicate-vertex handling.
