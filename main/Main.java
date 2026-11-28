package main;

import java.util.*;

import character.Character;
import items.Car;
import items.Motorbike;
import place.Barn;
import place.Place;
import time.DayTime;
import items.Meal;

public class Main {
    public static void main(String[] args) {
        Character k1 = new Character("Клепка", null);
        Character k2 = new Character("Кубик", null);
        Character n = new Character("Незнайка", null);
        ArrayList<Character> persons = new ArrayList<Character>(List.of(k1, k2, n));
        Character p = new Character("Полицейский", null);

        Car car = new Car("машина");
        Motorbike mb = new Motorbike("мотоцикл");
        
        Place police_place = new Place("милиция", 300);
        Place zoo = new Place("зоопарк", 500);
        Place dining = new Place("столовая", 300, new Meal("еда"));
        Barn barn = new Barn("сарай", 700);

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
        for (Character c : persons) {
            c.go(barn);
        }
        n.see(barn);
        barn.open();
        barn.tell_state();
        n.climb(barn);
        n.see(barn);
    }
}