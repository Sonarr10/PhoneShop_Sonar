package com.sonar.PhoneShop.util;

import java.util.List;

public class GeneralUtil {

    public static List<Integer> stringToInteger(List<String> listString){

        return listString.stream()
                .map(String::length)
                .toList();
    }

}
