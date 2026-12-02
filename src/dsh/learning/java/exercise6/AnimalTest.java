package dsh.learning.java.exercise6;

public class AnimalTest {
    public static void main(String[] args) {
       Animal c = new Cat();
       Animal d = new Dog();//可以不用写构造器吗，我所有都没写。
              AnimalTest b = new AnimalTest();
                    b.makeItSpeak(c);
                    b.makeItSpeak(d);
        }
    public void makeItSpeak(Animal a){
        a.speak();
    }
}
