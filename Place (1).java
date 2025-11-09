package src.com.tourist.model;

public class Place {
	private int id;
	private String name;
	private String state;
	private String category;

	public Place(int id, String name, String state, String category) {
		this.id = id;
		this.name = name;
		this.state = state;
		this.category = category;
	}

	public Place(String name, String state, String category) {
		this.name = name;
		this.state = state;
		this.category = category;
	}

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getState() {
		return state;
	}

	public String getCategory() {
		return category;
	}

	@Override
	public String toString() {
	    return String.format(
	        "+---------------------------------------------+\n" +
	        "| ID       : %-10s                     |\n" +
	        "| Name     : %-25s |\n" +
	        "| State    : %-20s     |\n" +
	        "| Category : %-20s     |\n" +
	        "+---------------------------------------------+",
	        id, name, state, category
	    );
	}

}
