package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {
	

	private static final int INITIAL_CAPACITY = 100;

	private Collectible[] mCollectibles;
	private int mCount;
	//       - an array of Collectibles (it may be larger than the number of items actually stored)
	//       - an int that counts how many items are actually stored

	public NaiveInventory() {
		mCollectibles = new Collectible[INITIAL_CAPACITY];
    mCount = 0;
	}

	@Override
	public void collect(Collectible collectible) {
		if (mCount == mCollectibles.length) {
        Collectible[] bigger = new Collectible[mCollectibles.length * 2];
        for (int i = 0; i < mCount; i++) {
            bigger[i] = mCollectibles[i];
        }
        mCollectibles = bigger;
    }
    mCollectibles[mCount] = collectible;
    mCount++;
	}

	@Override
	public float getTotalWeight() {
		float total = 0.f;
    for (int i = 0; i < mCount; i++) {
        total += mCollectibles[i].getWeight();
    }
    return total;
	}

	@Override
	public int getCurrentCount() {
		return mCount;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return mCollectibles;
	}
}
