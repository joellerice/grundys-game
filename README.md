# Grundy's Game

I developed this project during Virginia Governor's School for Mathematics, Science, and Technology, building upon a graph data structure I created in my junior-year Data Structures class.

## Overview

Grundy's Game is a variation of Nim in which players take turns splitting a pile of counters into two unequal, nonempty piles. The game ends when no legal moves remain.

## Implementation

My program recursively generates all reachable game states, using a HashMap to cache and reuse identical states. Rather than constructing the entire game tree, it represents it as a directed acyclic graph (DAG) in which multiple branches can share the same node.

The program also caches the number of nodes beneath each game state, allowing it to calculate the full tree's size without generating every repeated branch.

## Sample Results

| Starting Counters | Unique Nodes Stored | Fully Expanded Tree Size |
|:---:|---:|---:|
| 10 | 39 | 364 |
| 20 | 622 | 151,034,870 |
| 40 | 37,331 | 116,112,077,588,004,690,286,867 |

The program has been tested with up to 40 counters, taking approximately 10 seconds on my computer. At 40 counters, only 37,331 unique nodes need to be stored instead of over 116 sextillion nodes in the fully expanded tree.

## Running the Program

Install a JDK, then run these commands from the project root.

Compile:

```sh
javac -d out src/*.java
```

Run:

```sh
java -cp out Driver
```

Enter a positive integer representing the starting number of counters.
