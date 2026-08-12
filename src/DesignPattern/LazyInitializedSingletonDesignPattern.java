package DesignPattern;


////This code for LazyInitialization of SingletonPattern
//public class LazyInitializedSingletonDesignPattern {
//
//	//static members
//	private static LazyInitializedSingletonDesignPattern instance;
//
//	//private constructor
//	private LazyInitializedSingletonDesignPattern() {}
//
//	//static Factory method
//	public static LazyInitializedSingletonDesignPattern getInstance() {
//		if(instance == null) {
//			instance = new LazyInitializedSingletonDesignPattern();
//		}
//		return instance;
//	}
//
//}



public class LazyInitializedSingletonDesignPattern {

	private static  LazyInitializedSingletonDesignPattern instance;

	private  LazyInitializedSingletonDesignPattern(){}

	private static LazyInitializedSingletonDesignPattern getInstance(){
		if(instance == null){
			instance = new LazyInitializedSingletonDesignPattern();
		}
		return instance;
	}

}


