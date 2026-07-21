package org.example;

public interface purchase {
    public default boolean purchase_fruits() {
        System.out.println("Didn't purchase anything");
        return false;
    }
}
