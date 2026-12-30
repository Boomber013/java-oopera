package ru.yandex.practicum.theatre;

import java.util.ArrayList;
import java.util.Objects;

public class Show {
    private final String title;
    private final int duration;
    private final Director director;
    private final ArrayList<Actor> listOfActors;

    public Show(String title, int duration, Director director, ArrayList<Actor> listOfActors) {
        this.title = title;
        this.duration = duration;
        this.director = director;
        this.listOfActors = new ArrayList<>();
        for (Actor actor : listOfActors) {
            addActorToList(actor);
        }
    }

    public String getTitle() {
        return title;
    }

    public int getDuration() {
        return duration;
    }

    public Director getDirector() {
        return director;
    }

    public ArrayList<Actor> getListOfActors() {
        return new ArrayList<>(listOfActors);
    }

    public void printDirector() {
        System.out.println(director);
    }

    public void printActors() {
        System.out.println("Актёры спектакля «" + title + "»:");
        for (Actor actor : listOfActors) {
            System.out.println(actor);
        }
    }

    public void addActor(Actor actor) {
        addActorToList(actor);
    }

    private void addActorToList(Actor actor) {
        if (actor == null) {
            System.out.println("Нельзя добавить актёра: данные не указаны.");
            return;
        }
        if (listOfActors.contains(actor)) {
            System.out.println("Актёр " + actor + " уже участвует в спектакле «" + title + "».");
            return;
        }
        listOfActors.add(actor);
    }

    public void replaceActor(Actor newActor, String surname) {
        for (int i = 0; i < listOfActors.size(); i++) {
            if (Objects.equals(listOfActors.get(i).getSurname(), surname)) {
                if (newActor == null) {
                    System.out.println("Нельзя заменить актёра: данные нового актёра не указаны.");
                    return;
                }
                int existingIndex = listOfActors.indexOf(newActor);
                if (existingIndex >= 0 && existingIndex != i) {
                    System.out.println("Актёр " + newActor + " уже участвует в спектакле «" + title + "».");
                    return;
                }
                listOfActors.set(i, newActor);
                return;
            }
        }
        System.out.println("Актёр с фамилией «" + surname + "» не найден в спектакле «" + title + "».");
    }
}
