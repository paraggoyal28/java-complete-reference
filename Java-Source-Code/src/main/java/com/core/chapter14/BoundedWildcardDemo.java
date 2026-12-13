package com.core.chapter14;

public class BoundedWildcardDemo {
  static class TwoD {
    int x, y;

    TwoD(int x, int y) {
      this.x = x;
      this.y = y;
    }
  }

  static class ThreeD extends TwoD {
    int z;

    ThreeD(int x, int y, int z) {
      super(x, y);
      this.z = z;
    }
  }

  static class FourD extends ThreeD {
    int t;

    FourD(int x, int y, int z, int t) {
      super(x, y, z);
      this.t = t;
    }
  }

  static class Coords<T extends TwoD> {
    T[] coords;

    Coords(T[] o) {
      this.coords = o;
    }
  }

  static void showXY(Coords<?> c) {
    System.out.println("XY coordinates");
    for (int i = 0; i < c.coords.length; ++i) {
      System.out.print(c.coords[i].x + " " + c.coords[i].y);
    }
	System.out.println();
  }

  static void showXYZ(Coords<? extends ThreeD> c) {
	  System.out.println("X Y Z Coordinates");
	  for (int i = 0; i < c.coords.length; ++i) {
		  System.out.println(c.coords[i].x + " " +
				    		c.coords[i].y + " " +
				  			c.coords[i].z);
	  }
	  System.out.println();
  }

  static void showAll(Coords<? extends FourD> c) {
	  System.out.println("X Y Z T coordinates: ");
	  for (int i = 0; i < c.coords.length; ++i) {
		  System.out.println(c.coords[i].x + " " +
				  			c.coords[i].y + " " +
		                    c.coords[i].z + " " +
		  					c.coords[i].t);
	  }
	  System.out.println();
  }

  public static void main(String[] args){
	  TwoD td[] = {
			  new TwoD(0, 0),
			  new TwoD(7, 8),
			  new TwoD(10, -2),
			  new TwoD(-1, -23)
	  };

	  Coords<TwoD> tdlocks = new Coords<TwoD>(td);

	  System.out.println("Contents of tdlocks: ");
	  showXY(tdlocks);
	  //showXYZ(tdlocks);

	  FourD fd[] = {
			  new FourD(1, 2, 3, 4),
			  new FourD(6, 8, 10, 23),
			  new FourD(22, 34, 2, 9),
			  new FourD(3, -2,  -23, 19)
	  };
	  Coords<FourD> fdlocs = new Coords<FourD>(fd);
	  System.out.println("Contents of fdlocs");
	  // These are all ok
	  showXY(fdlocs);
	  showXYZ(fdlocs);
	  showAll(fdlocs);
  }
}
