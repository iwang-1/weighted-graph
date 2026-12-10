package implementation;

public class PrintCallBack<E> implements CallBack<E> {
	private String result = "";
	
	public void processVertex(String vertex, E vertexData) {
		result += "Vertex: " + vertex + ", Vertex Data: " + vertexData + "\n";
	}
	
	public String getResult() {
		return result;
	}
	
	public void clear() {
		result = "";
	}
}
