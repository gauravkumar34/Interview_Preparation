package Stream;

import java.util.*;
import java.util.stream.Stream;

public interface Java8APIInterface {
//    0) Second Highest number in java 8
    int secondHighestNumber(List<Integer> numbers);
//    1) Given a list of integers, find out all the even numbers that exist in the list using Stream functions?
    List<Integer> findAllEvenNumber(List<Integer> numbers);
//    2) Given a list of integers, find out all the numbers starting with 1 using Stream functions?
    List<Integer> startwithOne(List<Integer> numbers);
//    3) How to find duplicate elements in a given integers list in java using Stream functions?
    List<Integer> findDublicatesElement(List<Integer> numbers);
//    4) Given the list of integers, find the first element of the list using Stream functions?
    Optional<Integer> findFirstEle(List<Integer> numbers);
//    5) Given a list of integers, find the total number of elements present in the list using Stream functions?
    Optional<Long> totalement(List<Integer> numbers);
//    6) Given a list of integers, find the maximum value element present in it using Stream functions?
    Optional<Integer> findMaxEle(List<Integer> numbers);
//   **** 7) Given a String, find the first non-repeated character in it using Stream functions?
    Character findFirstNonRepeatChar(String str);
//    8) Given a String, find the first repeated character in it using Stream functions?
    Character findFirstRepeatChar(String str);
//    9) Given a list of integers, sort all the values present in it using Stream functions?
    List<Integer> sortList(List<Integer> numbers);
//    10) Given a list of integers, sort all the values present in it in descending order using Stream functions?
//    11) Given an integer array nums, return true if any value appears at least twice in the array, and
//        return false if every element is distinct.
    boolean checkThisIsnotDIstinct(int[] numbers);
//    12) How will you get the current date and time using Java 8 Date and Time API?
    void getCurrentDateTime();
//   ****   13) Write a Java 8 program to concatenate two Streams?
    void concatenateTwoStreams(List<String> num, List<String> num2);
//    14) Java 8 program to perform cube on list elements and filter numbers greater than 50.
    List<Integer>  performCube(List<Integer> numbers);
//    15) Write a Java 8 program to sort an array and then convert the sorted array into Stream?
    Stream<Integer> sortedArray(int[] numbers);
//    16) How to use map to convert object into Uppercase in Java 8?
    List<String> upperCaseName(List<String> names);
//    17) How to convert a List of objects into a Map by considering duplicated keys and store them in sorted order?
    Map<String,Long> removeDublicateAndStoreInSorted();
//    18) How to count each element/word from the String ArrayList in Java8?
    Map<String,Long> storeCountedElement(List<String> words);
//    19) How to find only duplicate elements with its count from the String ArrayList in Java8?
    Map<String,Long> returnDublicateAndStoreInKeyValue(List<String> words);
//    20) How to check if list is empty in Java 8 using Optional, if not null iterate through the list and
//    print the object?
    Boolean checkListIsEmptyOrNot(List<Integer> numbers);
//    21) Write a program to print the count of each character in a String?
    Map<String,Long> countOfEachChar(String str);
}
