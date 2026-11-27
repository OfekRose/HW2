package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;
	private Collectible[] coll_arr;
	private int count;

	public NaiveInventory() {
		coll_arr = new Collectible[INITIAL_CAPACITY];
		count = 0;
	}

	@Override
	public void collect(Collectible collectible) {
		if (coll_arr.length == count){
			Collectible[] coll_arr_tmp = new Collectible[count*2];
			for (int i = 0; i < count; i++) {
    		coll_arr_tmp[i] = coll_arr[i];
			}
			coll_arr = coll_arr_tmp;
		}  
		coll_arr[count] = collectible;
		count++;
	}

	@Override
	public float getTotalWeight() {
		float total = 0.0f;
		for (int i = 0; i < count; i++) {
			total += coll_arr[i].getWeight();
		}
		return total;
	}

	@Override
	public int getCurrentCount() {
		return count;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return coll_arr;
	}
}
