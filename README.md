# Closest pair of points

Compare an exhaustive search with a recursive divide-and-conquer algorithm on the same planar points. The recursive method splits the sorted points, solves each half and checks nearby pairs across the dividing line.

## Run the comparison

```sh
mkdir -p build
javac -d build *.java
java -cp build closestpair.ClosestPairDriver
```

Both methods passed the five-point checks and agreed on the minimum distance in a 10,000-point trial. The course driver also times inputs from 10 to 10,000 points. Timings vary with the random inputs, JIT compilation and machine load. Use repeated runs before drawing performance conclusions.
