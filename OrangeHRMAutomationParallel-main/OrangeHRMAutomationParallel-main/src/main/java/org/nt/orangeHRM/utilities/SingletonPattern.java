package org.nt.orangeHRM.utilities;

public class SingletonPattern {
    private static volatile SingletonPattern obj;
    private SingletonPattern(){}
    public static SingletonPattern getInstance(){
        if (obj == null) {
            synchronized (SingletonPattern.class){
                if(obj==null){
                    obj = new SingletonPattern();
                }
            }
                   }
        return obj;
    }
    public void show(){
        System.out.println("Hello World!!!");
    }
}
