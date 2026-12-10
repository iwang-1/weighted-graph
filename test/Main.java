import implementation.*;
import java.util.*;

public class Main {
	static void check(boolean ok, String what) {
		if (!ok) throw new AssertionError(what);
	}

	public static void main(String[] args) {
		Graph<String> g = new Graph<>();
		for (String v : new String[] {"A", "B", "C", "D", "E"}) g.addVertex(v, "data-" + v);
		g.addDirectedEdge("A", "B", 1);
		g.addDirectedEdge("B", "C", 2);
		g.addDirectedEdge("A", "C", 5);
		g.addDirectedEdge("C", "D", 1);

		check(g.getCost("A", "C") == 5 && g.getData("D").equals("data-D"), "cost and data");
		check(g.getAdjacentVerticies("A").size() == 2, "adjacency");

		ArrayList<String> path = new ArrayList<>();
		check(g.doDijkstras("A", "D", path) == 4, "shortest cost");
		check(path.equals(Arrays.asList("A", "B", "C", "D")), "shortest path " + path);

		path = new ArrayList<>();
		check(g.doDijkstras("A", "E", path) == -1 && path.equals(Arrays.asList("None")), "unreachable vertex");

		PrintCallBack<String> dfs = new PrintCallBack<>();
		g.doDepthFirstSearch("A", dfs);
		check(!dfs.getResult().contains("E") && dfs.getResult().contains("D"), "dfs only reaches connected vertices");

		boolean threw = false;
		try { g.addVertex("A", "again"); } catch (IllegalArgumentException e) { threw = true; }
		check(threw, "duplicate vertex rejected");
		System.out.println("graph checks passed");
	}
}
