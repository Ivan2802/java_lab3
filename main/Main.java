package main;

import java.util.*;

import character.Character;
import items.Car;
import items.Motorbike;
import place.Barn;
import place.Place;
import time.DayTime;
import items.Meal;
import character.*;

public class Main {
    public static void main(String[] args) {

        Character k1 = new Character("Клепка");
        Character k2 = new Character("Кубик");
        Character n = new Character("Незнайка");
        ArrayList<Character> persons = new ArrayList<Character>(List.of(k1, k2, n));
        Character p = new Character("Полицейский");

        Car car = new Car("машина");
        Motorbike mb = new Motorbike("мотоцикл");
        
        Place police_place = new Place("милиция", 300);
        Place zoo = new Place("зоопарк", 500);
        ArrayList<Meal> meals =  new ArrayList<>(List.of(new Meal("e1"), new Meal("e2"), new Meal("e3"))); 
        Place dining = new Place("столовая", 300, meals);
        Barn barn = new Barn("сарай", 700);
        ArrayList<Place> places = new ArrayList<>(List.of(police_place, zoo, dining, barn));

        Animal donkey = new Animal("осел");
        Random r = new Random();
        int rint = r.nextInt(0, places.size());
        places.get(rint).past_content.add(donkey);

        k1.sit(car);
        k2.sit(car);
        p.put(mb);
        p.cling(car);
        p.pull(car);
        p.go(police_place);
        for (Character c : persons) {
            c.go(zoo);
        }
        DayTime.get_day_time();
        for (Character c : persons) {
            c.starve();
        }
        for (Character c : persons) {
            c.go(dining);
        }
        for (Place ps : places) {
            if (!ps.past_content.isEmpty()) {
                for (Object o : ps.past_content) {
                    if (o == donkey && ps == barn) {
                        for (Character c : persons) {
                            c.go(barn);
                        }
                        n.see(barn);
                        barn.open();
                        barn.tell_state();
                        n.climb(barn);
                        n.see(barn);
                    } else {
                        for (Character c : persons) {
                            c.go(ps);
                        }
                        n.see(ps);
                    }
                }
            }
        }

    }
}