import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        //1 task
        ArrayList<String> books1 = new ArrayList<>(List.of("Crime and Punishment", "The Little prince", "Frankenstein", "The Da Vinci Code", "Harry Potter"));
        ArrayList<String> books2 = new ArrayList<>(List.of("The Bible", "The Odyssey", "Harry Potter", "Frankenstein","The Lord Of Rings"));
        books1.addAll(books2);
        ArrayList<String> noDublicatesBooks = new ArrayList<>();
        for (String b : books1) {
            if (!noDublicatesBooks.contains(b)) {
                noDublicatesBooks.add(b);
            }
        }
        System.out.println("ArrayList of books without dublicates: " + noDublicatesBooks);
        //2 task
        ArrayList<String> movies = new ArrayList<>(List.of("The Godfather", " Toy Story ", "The Shawshank Redemption", "Gladiator"));
        String longestMT = " ";
        for (String m : movies) {
            if (m.length() > longestMT.length()) {
                longestMT = m;
            }
        }
        System.out.println("The longest movie title in ArrayLst of movies is " + longestMT);
        //3 task
        ArrayList<String> foods = new ArrayList<>(List.of("pizza", "burger", "pasta", "sushi", "Pizza", "tacos", "pizza"));
        int pizzaCount = 0;
        for (String f : foods) {
            if (f.equalsIgnoreCase("Pizza")) {
                pizzaCount++;
            }
        }
        System.out.println("Pizza apears in ArrayList of food " + pizzaCount + " times");
        //4 task
        ArrayList<String> fruits = new ArrayList<>(List.of("apple", "banana", "orange", "banana", "mango"));
        fruits.removeIf(fr -> fr.equalsIgnoreCase("Banana"));
        System.out.println("Arraylist of fruits without 'banana': " + fruits);
        //5 task
        ArrayList<String> colours = new ArrayList<>(List.of("red", "blue", "green", "red", "yellow"));
        colours.replaceAll(c -> "Black");
        System.out.println("ArrayList of colours: " + colours);
        //6 task
        ArrayList<String> sports = new ArrayList<>(List.of("Football", "Tennis", "Chess"));
        ArrayList<String> sublistS = new ArrayList<>(List.of("Football", "Tennis"));
        if (sports.containsAll(sublistS)) {
            System.out.println("ArrayList " + sports + " contains " + sublistS);
        } else {
            System.out.println("ArrayList " + sports + " do not contain " + sublistS);
        }
        //7 task
        ArrayList<String> flowers = new ArrayList<>(List.of("rose", "lily", "tulip", "rose", "daisy"));
        System.out.println("The first index is " + flowers.indexOf("rose"));
        System.out.println("The last index is " + flowers.lastIndexOf("rose"));
        //8 task
        ArrayList<String> animals = new ArrayList<>(List.of("cat", "dog", "lion", "cat", "tiger", "cat", "dog", "cat"));
        ArrayList<String> noDublicatesAnimals = new ArrayList<>();
        for (String a : animals) {
            if (!noDublicatesAnimals.contains(a)) {
                noDublicatesAnimals.add(a);
            }
        }
        System.out.println("ArrayList of animals without dublicates: " + noDublicatesAnimals);
        //9 task
        ArrayList<String> cities = new ArrayList<>(List.of("Rome", "Paris"));
        String[] arrC = cities.toArray(new String[0]);
        System.out.println("Array of cities: " + Arrays.toString(arrC));
        //10 task
        Integer[] numbers = {1, 2, 3};
        ArrayList<Integer> listN = new ArrayList<>(List.of(numbers));
        System.out.println("ArrayList of numbers: " + listN);
        //11 task
        ArrayList<String> countries1 = new ArrayList<>(List.of("USA", "France", "Italy", "Germany"));
        ArrayList<String> countries2 = new ArrayList<>(List.of("Italy", "Spain", "Germany", "Japan"));
        countries1.retainAll(countries2);
        System.out.println("Common elements of two ArrayLists if countries: " + countries1);
        //12 task
        ArrayList<String> names = new ArrayList<>(List.of("Alice", "Sophia", "Bob", "Charlie", "Diana", "Frank", "Grace", "Hannah", "Ian", "Jack"));
        names.removeIf(n -> n.length() % 2 == 0);
        System.out.println("ArrayList of names without even length names: " + names);
        //13 task
        ArrayList<String> songs = new ArrayList<>(List.of("Bohemian Rhapsody", "Uptown Funk", "Shape of You", "Billie Jean", "Hotel California", "Rolling in the Deep"));
        String shortestS= songs.get(0);
        for (String s:songs) {
            if (s.length()<shortestS.length()) {
                shortestS=s;
            }
        }
        System.out.println("Song with the shortest name is "+ shortestS);
        //14 task
        ArrayList<String> words=new ArrayList<>(List.of("tree", "moon", "river", "computer", "book", "sky"));
        words.replaceAll(word -> word.replaceAll("[aeiou]", "*"));
        System.out.println("Words with vowels replaced to '*':"+words);
        //15 task
        ArrayList<Integer> numbersToS=new ArrayList<>(List.of(1,7, 42, 19, 86, 3, 58, 91, 27, 64, 11));
        ArrayList<Integer> evenN = new ArrayList<>();
        ArrayList<Integer> oddN = new ArrayList<>();
        for (int num : numbersToS) {
            if (num % 2 == 0) {
                evenN.add(num);
            } else oddN.add(num);}
        System.out.println("Even numbers: " + evenN);
        System.out.println("Odd numbers: " + oddN);
        //16 task
        ArrayList<String> daysOfTheWeek = new ArrayList<>(List.of("Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"));
        Collections.rotate(daysOfTheWeek,2);
        System.out.println("Rotated days of the week: "+daysOfTheWeek);
        //17 task
        ArrayList<String> studentsNames= new ArrayList<>(Arrays.asList("Michael", "Nina", null, "Paula", "Quentin",null,  "Rachel",null, "Sam", "Tina",null));
        studentsNames.removeIf(sn->sn==null);
        System.out.println("List of students without null: "+studentsNames);
        //18 task
        String secondLongestMT=" ";
        for (String ms : movies) {
            if (!ms.equals(longestMT)&&ms.length() > secondLongestMT.length()) {
                secondLongestMT = ms;
            }
        }
        System.out.println("The second longest movie title in ArrayLst of movies is " + secondLongestMT);
        //19 task
        fruits.replaceAll(fr -> String.valueOf(fr.length()));
        System.out.println("ArrayList with lengths of fruits: " + fruits);
        //20 task
        ArrayList<ArrayList<String>> departments = new ArrayList<>();
        ArrayList<String> sales = new ArrayList<>(List.of("Jonathan","Sid"));
        ArrayList<String> hr = new ArrayList<>(List.of("Penny","Jacob"));
        ArrayList<String> design = new ArrayList<>(List.of("Aiden","Minnie"));
        departments.add(sales);
        departments.add(hr);
        departments.add(design);
        for (int i = 0; i < departments.size(); i++) {
            System.out.println("Department " + (i + 1) + ": " + departments.get(i));
        }
    }
}

