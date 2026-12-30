package ru.yandex.practicum.theatre;

import java.util.ArrayList;

public class Theatre {
    public static void main(String[] args) {
        Actor anna = new Actor("Анна", "Миронова", Gender.FEMALE, 168);
        Actor ivan = new Actor("Иван", "Лебедев", Gender.MALE, 182);
        Actor maria = new Actor("Мария", "Соколова", Gender.FEMALE, 173);
        Director firstDirector = new Director("Олег", "Орлов", Gender.MALE, 12);
        Director secondDirector = new Director("Елена", "Волкова", Gender.FEMALE, 18);
        Person musicAuthor = new Person("Андрей", "Романов", Gender.MALE);
        Person choreographer = new Person("Ирина", "Белова", Gender.FEMALE);

        Show drama = new Show("Последний трамвай", 100, firstDirector, new ArrayList<>());
        Opera opera = new Opera("Город у моря", 150, secondDirector, new ArrayList<>(),
                musicAuthor, "Молодой смотритель маяка возвращается домой и помогает городу пережить шторм.", 24);
        Ballet ballet = new Ballet("Первый снег", 90, secondDirector, new ArrayList<>(),
                musicAuthor, "Путники встречаются на заснеженной площади и вместе находят дорогу к дому.",
                choreographer);

        drama.addActor(anna);
        drama.addActor(ivan);
        opera.addActor(ivan);
        opera.addActor(maria);
        ballet.addActor(anna);
        ballet.addActor(maria);

        System.out.println("Режиссёр спектакля «" + drama.getTitle() + "»:");
        drama.printDirector();
        System.out.println("Режиссёр оперы «" + opera.getTitle() + "»:");
        opera.printDirector();
        System.out.println("Режиссёр балета «" + ballet.getTitle() + "»:");
        ballet.printDirector();
        System.out.println();

        drama.printActors();
        opera.printActors();
        ballet.printActors();

        System.out.println("\nПробуем повторно добавить актёра:");
        drama.addActor(new Actor("Анна", "Миронова", Gender.FEMALE, 168));

        System.out.println("\nЗаменяем Ивана Лебедева на Марию Соколову в обычном спектакле:");
        drama.replaceActor(maria, "Лебедев");
        drama.printActors();

        System.out.println("\nПробуем заменить отсутствующего актёра в опере:");
        opera.replaceActor(anna, "Петров");

        System.out.println();
        opera.printLibretto();
        ballet.printLibretto();
    }
}
