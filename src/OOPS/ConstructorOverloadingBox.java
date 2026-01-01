package OOPS;

public class ConstructorOverloadingBox {

	double height, depth,width;
	
	ConstructorOverloadingBox(){
		height=depth=width=0;
	}
	
	ConstructorOverloadingBox(double h, double d, double w){
		height=h;
		depth=d;
		width=w;
		
	}
	
	ConstructorOverloadingBox(double length){
		height=depth=width=length;
		
	}
	
	double volume() {
		return (height*depth*width);
	}
}
