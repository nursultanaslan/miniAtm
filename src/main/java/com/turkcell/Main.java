package com.turkcell;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        String username = "group6";
        String password = "123";

        int loginCounter  = 3;

        Scanner sc = new Scanner(System.in);

        while (loginCounter > 0){
            System.out.println("Kullanıcı adınızı giriniz: ");
            String inputUsername = sc.nextLine();

            System.out.println("Şifrenizi giriniz: ");
            String inputPassword = sc.nextLine();

            if(username.equals(inputUsername) && password.equals(inputPassword)){
                System.out.println("Giriş Başarılı. Yönlendiriliyorsunuz..");
                showMenu();
                return;
            }else {
                System.out.println("Kullanıcı adı veya Şifre hatalı. "+ --loginCounter + " Deneme hakkınız kaldı.");
            }
        }
    }

    public static void showMenu(){
        Scanner sc = new Scanner(System.in);
        Transactions tr = new Transactions();

        while(true){
            System.out.println(
                    "Yapmak istediğiniz işlemi seçiniz:\n"+
                            "1 -> Para Yatır\n" +
                            "2 -> Para Çek\n" +
                            "3 -> Bakiye Görüntüle\n" +
                            "4 -> Fatura Öde\n" +
                            "5 -> İşlem Özetini Yazdır ve Çıkış");

            int action = sc.nextInt();

            switch (action){
                case 1:
                    System.out.println("Para Yatırma İşlemi Ekranındasınız.\n" +
                            "Yatırmak istediğiniz tutarı giriniz: ");
                    int amount = sc.nextInt();
                    tr.deposit(amount);
                    break;
                case 2:
                    System.out.println("Para Çekme İşlemi Ekranındasınız.\n" +
                            "Lütfen çekmek istediğiniz tutarı giriniz:");
                    int amount2 = sc.nextInt();
                    tr.withdraw(amount2);
                    break;
                case 3:
                    System.out.println("Mevcut Bakiyeniz: " + tr.getCurrentBalance());
                    break;
                case 4:
                    System.out.println("Fatura Ödeme Ekranındasınız: ");
                    System.out.println("Ödeme yapmak istediğiniz kategoriyi seçin:");
                    System.out.println("1-Elektrik 2-Su 3-İnternet");
                    int billType = sc.nextInt();
                    System.out.println("Yatırmak istediğiniz tutarı giriniz: ");
                    double billAmount = sc.nextDouble();
                    tr.payBill(billType, billAmount);
                    break;
                case 5:
                    System.out.println("İşlem Özetiniz: ");
                    tr.printSummary();
                    return;
                default:
                    System.out.println("Hatalı seçim yaptınız!");
                    continue;
            }
            System.out.println("\nYapmak istediginiz başka işlem var mı?");
        }

    }


}