package com.turkcell;

public class Transactions {

    double currentBalance = 0;        //anlık bakiye
    double totalDeposit;             //toplam yatırılan tutar
    double totalWithdraw;           //toplam çekilen tutar
    int totalBillsPaidCount;       //toplam ödenen fatura sayısı

    public double getCurrentBalance(){   //get methodu
        return currentBalance;
    }


    //Para yatırma işlemi
    public void deposit(double amount){
        if (amount<=0){
            System.out.println("Geçersiz tutar girdiniz! Tekrar deneyin.");
            return;
        }
        currentBalance += amount;
        totalDeposit = totalDeposit +amount;
        System.out.println("İşleminiz gerçekleştirildi. Güncel Bakiyeniz: " + currentBalance);
    }

    //Para çekme işlemi
    public void withdraw(double amount){
        if (amount <=0){
            System.out.println("Geçersiz tutar girdiniz! Tekrar deneyin.");
            return;
        }
        double transactionalFee = amount > 5000 ? amount * 0.02 : 0;

        double totalWithdrawAmount = amount + transactionalFee;

        if (currentBalance < totalWithdrawAmount){
            System.out.println("Bakiye yetersiz!");
        } else {
            currentBalance -= totalWithdrawAmount;
            totalWithdraw += amount;
            System.out.println("İşleminiz gerçekleştirildi. Güncel bakiyeniz: " + currentBalance);
        }
    }

    //fatura ödeme işleme
    public void payBill(int billType, double amount){
        if(amount<=0){
            System.out.println("Geçersiz tutar girdiniz!");
            return;
        }

        double discountedAmount;
        switch (billType){
            case 1:
                discountedAmount = amount - amount * 0.05;
                break;
            case 2:
                discountedAmount = amount - amount * 0.03;
                break;
            case 3:
                discountedAmount = amount - amount * 0.02;
                break;
            default:
                System.out.println("Geçerli bir kategori seçiniz!");
                return;
        }
        if(currentBalance<discountedAmount){
            System.out.println("Ödeme yapılamadı! Bakiye yetersiz.");
        }else {
            System.out.println("İşlem başarılı! "+ billType + " Numaralı faturanız ödenmiştir.");
            currentBalance -= discountedAmount;
            totalBillsPaidCount++;
        }
    }

    //işlem özeti yazdır
    public void printSummary(){
        System.out.println("Mevcut Bakiye: " + currentBalance);
        System.out.println("Toplam yatırılan tutar: " + totalDeposit);
        System.out.println("Toplam çekilen tutar: " + totalWithdraw);
        System.out.println("Ödenen fatura adediniz: " + totalBillsPaidCount);
    }
}
