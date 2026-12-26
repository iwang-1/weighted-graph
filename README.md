# weighted-graph

[![CI](https://github.com/iwang-1/weighted-graph/actions/workflows/ci.yml/badge.svg)](https://github.com/iwang-1/weighted-graph/actions/workflows/ci.yml)
[![License: MIT](https://img.shields.io/badge/license-MIT-green.svg)](LICENSE)

A generic weighted directed graph in Java with named vertices that carry data.

```bash
javac -d out $(find . -name '*.java')
java -cp out Main
```

Adjacency maps hold the edges. It offers depth-first and queue-based traversals driven by a callback, and Dijkstra's shortest path that returns the cost and fills in the path, or returns -1 with `None` when the target is unreachable. The queue traversal (`doBreadthFirstSearch`) uses a priority queue, so it visits the alphabetically first pending vertex next rather than going level by level. The graph also returns edge costs, vertex data, adjacent vertices and the vertex set, prints itself in sorted order, and rejects duplicate vertices and edges to unknown ones. `PrintCallBack` collects visited vertices into a string.

Known limitations of the shortest path: the search stops as soon as one step improves no distance, so on some graphs it returns -1 or a longer path for a reachable target; costs of 10000 or more count as unreachable.

`test/Main.java` checks costs, paths, the unreachable case and duplicate-vertex handling.
