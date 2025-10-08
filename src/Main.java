//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    int a = 2300000;
    byte b = 100;
    short c = 20000;
    long d = 1000000000L;
    float f = 23.13f;
    double e = 23.44444444;

    System.out.println("Значение переменной а с типом int = " + a);
    System.out.println("Занчение переменной b  с типом byte = " + b);
    System.out.println("Значение переменной с с типом short =" +c);
    System.out.println("Значение переменной d с типом long = " + d);
    System.out.println("Значение переменной f с типом  float = " + f);
    System.out.println("Значение переменной e c типом double = " + e);

    float flo = 27.12f;
    long lon = 987678965549L;
    float floTwo = 2.786f; // В задании дана запятая, но должна быть точка.
    short shorty = 569;
    short shortyTwo = -159;
    int in = 27897; // Можно было использовать Short,  но Short был в прошлой строке
    byte byti = 67;

    byte ludmilaPavlovna = 23;
    byte annaSerheevna = 27;
    byte ekaterinaAndreevna = 30;
    int totalStudent = (ludmilaPavlovna + annaSerheevna + ekaterinaAndreevna);
    short paper = 480;
    float paperStudent = paper / totalStudent;
    System.out.println("На каждого ученика рассчитано по " + paperStudent + " листов бумаги");


    byte for2Minute = 16;
    int for1Minute = for2Minute / 2;
    int for20Minute = for1Minute * 20;
    int forHour = for1Minute * 60;
    int forDay = forHour * 24;
    int for3Day = forDay * 3;
    int forMonth = forDay * 30;
    System.out.println("За 20 минут машина произвела " +for20Minute + " штук бутылок.");
    System.out.println("За сутки машина произвела " + forDay + " штук бутылок.");
    System.out.println("За 3 дня машина произвела " + forDay + " штук бутылок.");
    System.out.println("За месяц машина произвела " + forMonth + " штук бутылок.");

    byte potPaint = 120;
    byte potWhite = 2;
    byte potBraun = 4;
    int pot1Class = potBraun + potWhite;
    int totalClass = potPaint /  pot1Class;
    int totalPotWhite = totalClass * potWhite;
    int totalPotBraun = totalClass *  potBraun;
    System.out.println("В школе где " + totalClass + " классов, нужно " + totalPotWhite + " банок белой краски и " + totalPotBraun + " банок коричневой.");


    byte bananas = 5;
    byte weight1banana = 80;
    short milk = 200;
    int milkPorcion = milk / 100;
    byte weightMilk = 105;
    byte  iceCream = 2;
    byte weightIceCrem = 100;
    byte egg = 4;
    byte weightEgg = 70;
    int totalWeightBanana = bananas * weight1banana;
    int totalWeightMilk = milkPorcion * weightMilk;
    int totalWeightIceCrema = iceCream * weightIceCrem;
    int totalWeightEgg = egg * weightEgg;
    int totalWeight = totalWeightEgg + totalWeightBanana + totalWeightMilk + totalWeightIceCrema;
    short weightKg = 1000;
    float totalWeightKg =(float) totalWeight / weightKg;
    System.out.println("Вес данного продукта в " +totalWeight + " грамм");
    System.out.println("Вес данного продукта в " + totalWeightKg + " килограмм");

    byte totalWeightKilo = 7;
    int totalWeightGr = totalWeightKilo * 1000;
    short firstRation = 250;
    short secondRation = 500;
    int firstRationDays = totalWeightGr / firstRation;
    int secondRationDays = totalWeightGr / secondRation;
    int middle = (firstRationDays + secondRationDays) / 2;
    System.out.println("При первой диете уйдет " + firstRationDays + " дней на похудение.");
    System.out.println("При второй диете уйдет " + secondRationDays + " дней на похудение.");
    System.out.println("В среднем уйдет " + middle + " дней.");


    int userMari = 67760;
    int userDenis = 83690;
    int userKris = 76230;
    int mariForYear = userMari * 12;
    int denisForYear = userDenis * 12;
    int krisForYear = userKris * 12;
    float percentMari =(float) userMari * 0.1f;
    float percentDenis =(float) userDenis * 0.1f;
    float percentKris =(float) userKris * 0.1f;
    float newPayMari =(float) userMari + percentMari;
    float newPayDenis = (float) userDenis + percentDenis;
    float newPayKris = (float) userKris + percentKris;
    float newPayMariYear =(float) newPayMari * 12;
    float newPayDenisYear = (float) newPayDenis * 12;
    float newPayKrisYear = (float) newPayKris * 12;
    float diffMari = (float) newPayMariYear - mariForYear;
    float diffDenis = (float) newPayDenisYear - denisForYear;
    float diffKris = (float) newPayKrisYear - krisForYear;
    System.out.println("Маша теперь получает " + newPayMariYear + " рублей. Годовой доход вырос на " + diffMari + " рублей");
    System.out.println("Денис теперь получает " + newPayDenisYear + " рублей. Годовой доход вырос на " + diffDenis + " рублей");
    System.out.println("Кристина теперь получает " + newPayKrisYear + " рублей. Годовой доход вырос на " + diffKris + " рублей.");


    }
}