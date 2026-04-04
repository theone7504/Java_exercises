// --- Interface ---

interface Pet {
    // Interface for pet behaviors
}

// --- Abstract Roots ---

abstract class Robot {
    // Base class for all robots
}

abstract class Animal {
    // Base class for all animals
}

// --- Animal Sub-classifications (Abstract) ---

abstract class Feliformia extends Animal {
    // "Cat-like" carnivores
}

abstract class Caniformia extends Animal {
    // "Dog-like" carnivores (includes dogs, bears, etc.)
}

// --- Concrete Robot Classes ---

class Agent extends Robot {
    // Concrete implementation of a generic Robot
}

class RoboDog extends Robot implements Pet {
    // A Robot that acts as a Pet
}

// --- Concrete Animal Classes ---

// 1. Feliformia Branch
class Cat extends Feliformia implements Pet {
    // Domestic Cat
}

class Lion extends Feliformia {
    // Wild Cat
}

class Leopard extends Feliformia {
    // Wild Cat
}

// 2. Caniformia Branch
class Dog extends Caniformia implements Pet {
    // Domestic Dog
}

class Panda extends Caniformia {
    // Pandas belong to the bear family, which is part of Caniformia
}

// 3. General Animal Branch
class Elephant extends Animal {
    // Elephants are neither Feliformia nor Caniformia, so they extend Animal directly
}