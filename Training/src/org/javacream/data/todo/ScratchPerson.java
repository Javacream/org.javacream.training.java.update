package org.javacream.data.todo;

interface Demo{
    public ScratchPerson updateLastname(String lastname);
}

public record ScratchPerson(String lastname, String firstname, Integer height) implements Demo, Comparable<ScratchPerson>{//{
    private static Integer numberOfEyes;

    public static void main(String[] args) {
        var p1 = new ScratchPerson("Sawitzki", "Rainer", 183);
        var p2 = new ScratchPerson("Muster", "Hannah", 177);
        System.out.println(p1.equals(p2));
        Object o = p1;
    }

    public ScratchPerson updateLastname(String lastname){
        return new ScratchPerson(lastname, this.firstname, this.height);
    }
    @Override
    public boolean equals(Object obj) {
        return true;
    }

    @Override
    public int compareTo(ScratchPerson o) {
        return 0;
    }

    public ScratchPerson(){
        this("Al", "Eg", 199);
        //lastname = lastname.toUpperCase();
    }

    public ScratchPerson{
        System.out.println("*******************");
    }
}

