# Computer Network Analyzer

This Java program represents a computer network as an undirected graph, where devices are vertices and connections are edges.
It checks if two devices are connected, finds the shortest path between them, and shows which devices lose access when a connection fails.

## Features
- Add and remove devices and connections
- Find the shortest path with BFS
- Compare BFS and DFS paths
- Show connected components and isolated devices
- Simulate a connection failure
- Save and load the network from a file

## Requirements
- Java 17 or newer
- algs4 library (included in `lib/algs4.jar`)

## How to run (macOS / Linux)
Run these commands in the project folder:

```
javac -cp lib/algs4.jar -d out $(find src -name "*.java")
java -cp out:lib/algs4.jar networkanalyzer.app.Main
```

Tests:

```
java -cp out:lib/algs4.jar networkanalyzer.app.NetworkTests
```

Performance measurements:

```
java -cp out:lib/algs4.jar networkanalyzer.app.PerformanceTest
```

## Dataset
`data/network.txt` has 40 devices and 80 connections. It was created by `NetworkGenerator` with seed 42.

## Sources
- The algs4 library: Robert Sedgewick and Kevin Wayne, *Algorithms, 4th Edition*, https://algs4.cs.princeton.edu
- Classes used from algs4: `CC`, `DepthFirstPaths`, `DepthFirstSearch`, `Graph`, `In`, `Out`, `Queue`, `SeparateChainingHashST`, `Stack`
- BFS is not taken from algs4. It is implemented in `MyBreadthFirstPaths`.

## Repository
https://github.com/Tttkkkl/network-analyzer
