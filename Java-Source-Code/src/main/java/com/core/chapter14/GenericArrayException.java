package com.core.chapter14;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

class Chooser<T> {
	private final List<T> choiceArray;

	public Chooser(Collection<T> choices) {
		choiceArray = new ArrayList<>(choices);
	}

	public Object choose() {
		Random random = ThreadLocalRandom.current();
		return choiceArray.get(random.nextInt(choiceArray.size()));
	}

	public <T> T[] toArray(T[] a) {
		@SuppressWarnings("unchecked")
		T[] res =  (T[]) Arrays.copyOf(a, a.length, a.getClass());
		return res;
	}
}

public class GenericArrayException {
	public static void main(String[] args){
//		List<String>[] stringLists = new List[1];
//		List<Integer> intList = List.of(432);
//		Object[] objects = stringLists;
//		objects[0] = intList;
//		String s = stringLists[0].get(0);
//		System.out.println(s);

		//Object[] objectArray = new Long[1];
		//objectArray[0] = "I don't fit in";

//		ArrayList<Long> o1 = new ArrayList<Long>();
//		o1.add("I don't fit in");
//		System.out.println(o1.get(0));
		Chooser<String> myChooser = new Chooser<>(List.of("Hello", "C++", "Java", "Programming"));
		String myChoice = (String) myChooser.choose();
		System.out.println(myChoice);
	}
}
