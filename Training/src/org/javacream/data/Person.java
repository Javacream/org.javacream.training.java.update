package org.javacream.data;


    public record Person(String lastname, String firstname, double weight) implements Comparable<Person>{
        // private double height;
        private static int peopleCreateCounter;
        public static int peopleCreateCounter(){
            return Person.peopleCreateCounter;
        }
        public Person{
            peopleCreateCounter++;
        }
        public String name(){
            return this.firstname + " " + this.lastname;
        }
        @Override
        public int compareTo(Person o) {
            return this.lastname.compareTo(o.lastname);
        }

        public Person(String lastname, String firstname){
            this(lastname, firstname, 30);
        }
    }




