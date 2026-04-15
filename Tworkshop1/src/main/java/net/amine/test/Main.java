package net.amine.test;

import net.amine.utils.Mydatabase;

public class Main {
    public static void main(String[] args) { // pour assure la creation dune insatnce
        Mydatabase mydatabase = Mydatabase.getMydatabase();
        System.out.println(mydatabase);

    }
}