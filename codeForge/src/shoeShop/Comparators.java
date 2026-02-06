package shoeShop;

import java.util.Comparator;

class TypeComparatorDecending implements Comparator<Shoe>{

	@Override
	public int compare(Shoe s1, Shoe s2) {
		return s2.compareTo(s1);
	}
}

class TypeComparatorAcending implements Comparator<Shoe>{

	@Override
	public int compare(Shoe s1, Shoe s2) {
		return s1.compareTo(s2);
	}

}


class PriceComparatorAcending implements Comparator<Shoe>{

	@Override
	public int compare(Shoe s1, Shoe s2) {
		return Double.compare(s1.getPrice(), s2.getPrice());
	}

}

class PriceComparatorDecending implements Comparator<Shoe>{

	@Override
	public int compare(Shoe s1, Shoe s2) {
		return Double.compare(s2.getPrice(), s1.getPrice());
	}

}

class SizeComparatorAcending implements Comparator<Shoe>{

	@Override
	public int compare(Shoe s1, Shoe s2) {
		return Integer.compare(s1.getSize(), s2.getSize());
	}
}

class SizeComparatorDecending implements Comparator<Shoe>{

	@Override
	public int compare(Shoe s1, Shoe s2) {
		return Integer.compare(s2.getSize(), s1.getSize());
	}
}
