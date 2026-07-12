package DesignPattern;

public class PracticeDesignPatter {

    private static PracticeDesignPatter instance;

    private PracticeDesignPatter(){}

    public  PracticeDesignPatter getInstance(){
        if(instance== null){
            instance = new PracticeDesignPatter();
        }
        return instance;
    }




}
