/** A main class for the Closest Pair algorithms
 *  Programming assignment for
 *  CSI403 Algorithms and Data Structures
 *  University at Albany - SUNY
 *  
 * Instructions: Implement methods: 
 * 1) getCPBruteForce()
 * 2) getCPDivideAndConquer()
 * As discussed in class and in the assignment part (a)
 */
package closestpair;
import java.util.HashSet;

public class ClosestPair {
	
	/** TODO: IMPLEMENT 
	 *  A brute force method for the closest pair
	 *  @returns an array of exactly the two closest points
	 *  IMPORTANT: DO NOT CHANGE THIS METHOD SIGNATURE,
	 *  ONLY THE BODY WILL BE CONSIDERED FOR GRADING
	 */
	public static Point[] getCPBruteForce (Point[] pts)  {
	    // Brute-force closest pair in O(n^2)
	    if (pts == null || pts.length < 2) {
	        return null;
	    }

	    double bestDist = Double.POSITIVE_INFINITY;
	    Point pBest = null;
	    Point qBest = null;

	    for (int i = 0; i < pts.length - 1; i++) {
	        for (int j = i + 1; j < pts.length; j++) {
	            double d = pts[i].dist(pts[j]);
	            if (d < bestDist) {
	                bestDist = d;
	                pBest = pts[i];
	                qBest = pts[j];
	            }
	        }
	    }

	    return new Point[] { pBest, qBest };
	}

	
	/** A driver for the Divide-And-Conquer method for the closest pair
	 *  takes unsorted array of points, sorts them and invokes 
	 *  the recursive method you are required to implement
	 *  
	 *  @returns an array of exactly the two closest points
	 *  IMPORTANT: DO NOT CHANGE THIS METHOD
	 */
	public static Point[] getCPDivideAndConquer(Point[] pts) {
		Point[] ptsX = Point.sortByX(pts); 
		Point[] ptsY = Point.sortByY(pts);
		return getCPDivideAndConquer(ptsX, ptsY);
	}
	
	/** TODO: IMPLEMENT 
	 *  A Divide-And-Conquer method for the closest pair
	 *  takes as input the points sorted by increasing x
	 *  and y coordinates in ptsX and ptsY respectively
	 *  @returns an array of exactly the two closest points.
	 *  IMPORTANT: DO NOT CHANGE THIS METHOD SIGNATURE,
	 *  ONLY THE BODY WILL BE CONSIDERED FOR GRADING
	 */
	public static Point[] getCPDivideAndConquer(Point[] ptsX, Point[] ptsY) {
	    // Divide-and-conquer closest pair in O(n log n)
	    if (ptsX == null || ptsY == null || ptsX.length != ptsY.length || ptsX.length < 2) {
	        return null;
	    }
	    return getCPDivideAndConquerRec(ptsX, ptsY);
	}

	/**
	 * Recursive helper for divide-and-conquer closest pair.
	 * Assumes ptsX is sorted by increasing x and ptsY by increasing y.
	 */
	private static Point[] getCPDivideAndConquerRec(Point[] ptsX, Point[] ptsY) {
	    int n = ptsX.length;

	    // Base case: small n → brute force
	    if (n <= 3) {
	        return getCPBruteForce(ptsX);
	    }

	    int mid = n / 2;
	    Point midPoint = ptsX[mid];
	    double midX = midPoint.x;

	    // Split ptsX into left and right halves
	    Point[] leftX = new Point[mid];
	    Point[] rightX = new Point[n - mid];

	    for (int i = 0; i < mid; i++) {
	        leftX[i] = ptsX[i];
	    }
	    for (int i = mid; i < n; i++) {
	        rightX[i - mid] = ptsX[i];
	    }

	    // Use a set to partition ptsY consistently with ptsX
	    HashSet<Point> leftSet = new HashSet<Point>();
	    for (int i = 0; i < mid; i++) {
	        leftSet.add(ptsX[i]);
	    }

	    Point[] leftY = new Point[mid];
	    Point[] rightY = new Point[n - mid];
	    int li = 0, ri = 0;

	    for (int i = 0; i < n; i++) {
	        Point p = ptsY[i];
	        if (leftSet.contains(p)) {
	            leftY[li++] = p;
	        } else {
	            rightY[ri++] = p;
	        }
	    }

	    // Recurse on left and right
	    Point[] pairLeft = getCPDivideAndConquerRec(leftX, leftY);
	    Point[] pairRight = getCPDivideAndConquerRec(rightX, rightY);

	    double distLeft = pairLeft[0].dist(pairLeft[1]);
	    double distRight = pairRight[0].dist(pairRight[1]);

	    double d;
	    Point[] bestPair;

	    if (distLeft <= distRight) {
	        d = distLeft;
	        bestPair = pairLeft;
	    } else {
	        d = distRight;
	        bestPair = pairRight;
	    }

	    // Build strip of points within distance d from the vertical line x = midX
	    Point[] strip = new Point[n];
	    int stripSize = 0;
	    for (int i = 0; i < n; i++) {
	        if (Math.abs(ptsY[i].x - midX) < d) {
	            strip[stripSize++] = ptsY[i];
	        }
	    }

	    // Check at most the next 7 neighbors in strip for each point (sorted by y)
	    for (int i = 0; i < stripSize; i++) {
	        for (int j = i + 1; j < stripSize && j <= i + 7; j++) {
	            double dist = strip[i].dist(strip[j]);
	            if (dist < d) {
	                d = dist;
	                bestPair = new Point[] { strip[i], strip[j] };
	            }
	        }
	    }

	    return bestPair;
	}

}
