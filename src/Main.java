public class Main {
    public static void main(String[] args) {
        Human Maksim = new Human("", 19,"Казань2","Сбербанк");
        Human Anna = new Human("Анна", -4,"Москва","Лайвкодинг");
        Human Artem = new Human("Артем" ,26,"Уфа","ВТБ");

        Maksim.setName("Ростик");

        Maksim.Print();
        Anna.Print();
        Artem.Print();

    }
}
