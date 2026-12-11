# weighted-graph

[![CI](https://github.com/iwang-1/weighted-graph/actions/workflows/ci.yml/badge.svg)](https://github.com/iwang-1/weighted-graph/actions/workflows/ci.yml)
[![License: MIT](https://img.shields.io/badge/license-MIT-green.svg)](LICENSE)

A generic weighted directed graph in Java with named vertices that carry data.

```bash
javac -d out $(find . -name '*.java')
java -cp out Main
```

Adjacency maps hold the edges. It offers depth-first and queue-based traversals driven by a callback, and Dijkstra's shortest path that returns the cost and fills in the path, or returns -1 with `None` when the target is unreachable. The queue traversal uses a priority queue, so vertices come out in name order. `test/Main.java` checks costs, paths, the unreachable case and duplicate-vertex handling.
