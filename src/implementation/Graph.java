package implementation;

import java.util.*;
import java.util.Map.Entry;

public class Graph<E> {
	
	private HashMap<String, HashMap<String, Integer>> adjacencyMap;
	private HashMap<String, E> dataMap;

	public Graph() {
		adjacencyMap=new HashMap<String, HashMap<String, Integer>>();
		dataMap=new HashMap<String, E>();
	}

	public void addVertex(String vertexName,E data) {
		if(adjacencyMap.containsKey(vertexName)) {
			throw new IllegalArgumentException();
		}
		adjacencyMap.put(vertexName,new HashMap<String,Integer>());
		dataMap.put(vertexName, data);
	}
	
	public void addDirectedEdge(String startVertexName,String endVertexName,int cost) {
		if(!adjacencyMap.containsKey(startVertexName)||!adjacencyMap.containsKey(endVertexName)) {
			throw new IllegalArgumentException();
		}
		adjacencyMap.get(startVertexName).put(endVertexName,cost);
	}
	
	public String toString() {
		String toReturn="Vertices: [";
		TreeMap<String, Map<String, Integer>> temp=new TreeMap<String, Map<String, Integer>>(adjacencyMap);

		boolean moreVal=false;
		
		for(Entry<String, Map<String, Integer>> val:temp.entrySet()) {
			
			moreVal=true;
			
			Map<String, Integer> connection = new TreeMap<String, Integer>(val.getValue());
	
			temp.put(val.getKey(), connection);
			
			toReturn+=val.getKey()+", ";
		}
		
		if(moreVal) {
			toReturn=toReturn.substring(0,toReturn.length()-2);
		}
		moreVal=false;
		toReturn+="]\nEdges:\n";
		
		for(Entry<String, Map<String, Integer>> val:temp.entrySet()) {
			moreVal=true;
			toReturn+="Vertex("+val.getKey()+")--->"+val.getValue()+"\n";
		}
		
		return toReturn;
		
	}
	
	public Map<String,Integer> getAdjacentVerticies(String vertexName){
		return adjacencyMap.get(vertexName);
	}
	
	public int getCost(String startVertexName,String endVertexName) {
		return adjacencyMap.get(startVertexName).get(endVertexName);
	}
	
	public Set<String> getVertices(){
		Set<String> toReturn=new TreeSet<String>();
		for(Entry<String, E> val:dataMap.entrySet()) {
			toReturn.add(val.getKey());
		}
		return toReturn;
	}
	
	public E getData(String vertex) {
		if(!adjacencyMap.containsKey(vertex)) {
			throw new IllegalArgumentException();
		}
		return dataMap.get(vertex);
	}
	
	public void doDepthFirstSearch(String startVertexName,CallBack<E> callback) {
		
		Set seen=new HashSet<String>();
		Stack toVist=new Stack<String>();
		if(!adjacencyMap.containsKey(startVertexName)) {
			throw new IllegalArgumentException();
		}
		toVist.add(startVertexName);
		while(!toVist.isEmpty()) {
			String popped=(String) toVist.pop();
			if(!seen.contains(popped)) {
				seen.add(popped);
				HashMap<String,Integer>temp=adjacencyMap.get(popped);
				callback.processVertex(popped, dataMap.get(popped));
				for(Entry<String, Integer> val:temp.entrySet()) {
					toVist.add(val.getKey());					
				}
			}

		}
	}
	
	public void doBreadthFirstSearch(String startVertexName,CallBack<E> callback) {
		Set seen=new HashSet<String>();
		Queue toVist=new PriorityQueue();
		if(!adjacencyMap.containsKey(startVertexName)) {
			throw new IllegalArgumentException();
		}
		toVist.add(startVertexName);
		while(!toVist.isEmpty()) {
			String popped=(String) toVist.remove();
			if(!seen.contains(popped)) {
				seen.add(popped);
				HashMap<String,Integer>temp=adjacencyMap.get(popped);
				callback.processVertex(popped, dataMap.get(popped));
				for(Entry<String, Integer> val:temp.entrySet()) {
					toVist.add(val.getKey());					
				}
			}

		}
	}
	
	public class Node {
		
		private int c;
		private String k;
		
		public Node(int c,String k) {
			this.c=c;
			this.k=k;
		}

	}
	
	public int doDijkstras(String startVertexName,String endVertexName,ArrayList<String> shortestPath) {
		if(!adjacencyMap.containsKey(startVertexName)||!adjacencyMap.containsKey(endVertexName)) {
			throw new IllegalArgumentException();
		}
		
		Set seen=new TreeSet<String>();
		HashMap<String, Node> nodes=new HashMap<String,Node>();
		
		for(Entry<String, E> val:dataMap.entrySet()) {
			nodes.put(val.getKey(), new Node(10000,"None"));
		}
		
		((Node)nodes.get(startVertexName)).c=0;
		
		boolean changeC=true;
		
		while(changeC) {
			changeC=false;
			Set temp=nodes.entrySet();
			int min=10000;
			String toAdd="";
			for(Entry<String,Node> val:nodes.entrySet()) {
				if(!seen.contains(val.getKey())&&val.getValue().c<min) {
					min=val.getValue().c;
					toAdd=val.getKey();
				}
			}
			seen.add(toAdd);
			Map<String,Integer> cur=this.getAdjacentVerticies(toAdd);
			for(Entry<String,Integer> val:cur.entrySet()) {

				if(!seen.contains(val.getKey())&&adjacencyMap.get(toAdd).get(val.getKey())!=null) {
					
					int cost=adjacencyMap.get(toAdd).get(val.getKey())+nodes.get(toAdd).c;
					if(cost<nodes.get(val.getKey()).c) {
						changeC=true;
						nodes.get(val.getKey()).c=cost;
						nodes.get(val.getKey()).k=toAdd;
					}
				}
			}
			
		}
		ArrayList<String> temp=new ArrayList<String>();
		String pre=nodes.get(endVertexName).k;
		while(!pre.equals("None")) {
			temp.add(pre);
			pre=nodes.get(pre).k;
		}
		
		for(int i=temp.size()-1;i>=0;i--) {
			shortestPath.add(temp.get(i));
			
		}

		int toReturn=nodes.get(endVertexName).c;
		if(toReturn==10000) {
			toReturn= -1;
			shortestPath.add("None");
		}
		else {
			shortestPath.add(endVertexName);
		}
		return toReturn;
	}
	
}
