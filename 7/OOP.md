abstract class Animal {
    public abstract void move(String s);
    public void move(int x){
<<<<<<< HEAD
        System.out.println("teleport to " + x);
=======
       System.out.println("teleport to " + x);
>>>>>>> 703949a7e9a6011182e4aa299a4779ba5752ffe9
    }
}


class Fish extends Animal {
    public void move(String dest) {
        System.out.println("swim to " + dest);
    }
}


class Bird extends Animal {
    public void move(String dest) {
        System.out.println("fly to " + dest);
    }

    public void move(int x, int y) {
        System.out.println("fly to " + x + y);
    }
}


class RoadRunner extends Bird {
    public void move(String dest){
        System.out.println("run to " + dest);
    }
    public void move(int x){
        System.out.println("run faster to " + x);
    }
}

1. what are the outputs here?
 Fish shark = new Fish();
 Bird bird = new RoadRunner();
 Animal animal = new Bird();
 animal.move("the left"); //  fly to the left
 animal = bird; // teleprot to 0
 shark.move(0); //Fish
 bird.move(0); // run faster to 0
 animal.move("the right"); // run to the right

 2. overloading vs overriding for methods.. (class and signature)

 mainly overriding is when a subclass provides a different more specific implementaion to a method that already exists in the parent class...
 the signature has to be identical between the 2 methods
 ....................................

overloading on the other hand is whan a single class has different methods with the same name, but different paramaters, which mean the signature has to be different..



 3. Animal shark = new Fish();
    Animal gnu = new Animal();/* this one don't compile, because animal is an abstract class, and you can't create an instance of an abstract class */
    RoadRunner coyote = new RoadRunner();
    Fish nemo = coyote; /* there is a type mismatch here, coyote is a roadrunner type variable, and a road runner is not a fish*/
