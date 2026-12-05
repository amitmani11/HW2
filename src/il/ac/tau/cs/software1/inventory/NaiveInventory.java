package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;

	private Collectible[] collArray;
	private int count;

	public NaiveInventory() {
		this.collArray = new Collectible[INITIAL_CAPACITY];
		this.count = 0;
	}

	@Override
	public void collect(Collectible collectible) {
		if (count == collArray.length) {
			Collectible[] doubledArray = new Collectible[collArray.length * 2];
			for (int i = 0; i < count; i++) {
				doubledArray[i] = collArray[i];
			}
			collArray = doubledArray;
		}
		collArray[count] = collectible;
		count++;
	}

	@Override
	public float getTotalWeight() {
		float totalWeight = 0.0f;
		for (int i = 0; i < count; i++) {
			totalWeight += collArray[i].getWeight();
		}
		return totalWeight;
	}

	@Override
	public int getCurrentCount() {
		return count;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return collArray;
	}
}
