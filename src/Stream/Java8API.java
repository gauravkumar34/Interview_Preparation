package Stream;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Java8API implements Java8APIInterface{
    public static void main(String[] args)  {
//        1. Given a list of integers, return a list containing only even numbers.
        List<Integer> numbers = Arrays.asList(9,1,11,1,2,3,4,5,6,7,8,11);
        List<String> names = Arrays.asList("Gaurav","Saurav","Giri","Vivek");
        String input = "Java articles are Awesome";
        HashMap<Integer,Integer> mp = new HashMap<>();
        int[] nums = {2,2,2,1};
//        HashMap<Integer,Integer> mp = new HashMap<>();
        for (int i=0; i<nums.length;i++){
            mp.put(
                    nums[i],
                    mp.getOrDefault(
                            nums[i],0
                    )+1
            );
        }
        for (Map.Entry<Integer, Integer> entry : mp.entrySet()) {
            if(entry.getKey() == 1){
                System.out.println(
                entry.getValue()
                );
            }
//            System.out.println(entry.getKey()+" : "+entry.getValue());
        }
//        return 0;
        Set<String> nonRep = new HashSet<>();
        Optional<String> nonReap = Arrays.stream(input.split(""))
                .filter(r->!nonRep.add(r))
                .findFirst();
        System.out.println(nonReap.orElse("none"));
        List<String> list1 = Arrays.asList("Java", "8");
        List<String> list2 = Arrays.asList("explained", "through", "programs");
        List<Integer> ans = numbers.stream().filter(r -> r%2 == 0).collect(Collectors.toList());
//        System.out.println(ans);
//        2. Find Maximum
        Optional<Integer> maxValue = numbers.stream().max(Integer::compare);
//        System.out.println(maxValue.orElse(0));
//        3. Find sum
        int sum = numbers.stream().mapToInt(Integer::intValue).sum();
//        System.out.println(sum);
//        4. List of Names to Uppercase
       List<String> UpperCaseName =  names.stream().map(r->r.toUpperCase()).collect(Collectors.toList());
        //System.out.println(UpperCaseName);
//        5. Sort list
        List<Integer> sortedList =  numbers.stream().sorted().collect(Collectors.toList());
//        System.out.println(sortedList);
//        6. Count Elements greater than 5
        List<Integer> greaterThan = numbers.stream().filter(r-> r>5).collect(Collectors.toList());
//        System.out.println(greaterThan);
//        7. Get Distinct Elements
        List<Integer> distinctElement = numbers.stream().distinct().collect(Collectors.toList());
//        System.out.println(distinctElement);
//        8. Reduce to Sum
        int total = numbers.stream().reduce(0,Integer::sum);
//        System.out.println(total);
//        9. Find Any
        Optional<Integer> findANy = numbers.stream().findAny();
//        System.out.println(findANy.orElse(0));
//        10. list firstName only;
        List<String> fullNames = Arrays.asList("Alice Johnson", "Bob Harris",
                "Charlie Lou");
        List<String> words = Arrays.asList("aa", "bb",
                "cc","aa");
        List<String> firstName = fullNames.stream().map(r -> r.split(" ")[0]).collect(Collectors.toList());
//        System.out.println(firstName);
//        11. All Match
        boolean checkedPositive =  numbers.stream().allMatch(r ->r >0);
//        12. None Match
        boolean uncheckedPositive =  numbers.stream().noneMatch(r ->r >0);
//        System.out.println(uncheckedPositive);
//        13. Find First
        Optional<Integer> findFirst = numbers.stream().findFirst();
//        System.out.println(findFirst.orElse(-1));
//        14. FlatMap for Nested Lists
        List<List<Integer>> nestedMap = Arrays.asList(
                Arrays.asList(1,2,3),
                Arrays.asList(4,5,6),
                Arrays.asList(7,8,9)
        );
        List<Integer> flatMap = nestedMap.stream().flatMap(List::stream).collect(Collectors.toList());
//        System.out.println(flatMap);
//        15.  Grouping Elements
        List<User> users= Arrays.asList(
                new User("Gaurav",22),
                new User("Utkarsh",22),
                new User("Ritik",21)
        );
        Map<Integer, List<User>> usersByAge = users.stream()
                .collect(Collectors.groupingBy(User::getAge));
//        System.out.println(usersByAge);

//        16. Peek Elements
//        Problem: Print elements of a stream during processing without altering the stream.
//        List<Integer> peekedNumbers = numbers.stream().peek(System.out::println).collect(Collectors.toList());
//        System.out.println(peekedNumbers);
//        17. Limit Stream - Limit the output to the first 3 elements of the list.
        List<Integer> limttoThree = numbers.stream().limit(3).collect(Collectors.toList());
//        System.out.println(limttoThree);
//        18. Skip Elements  Problem: Skip the first 2 elements of a list and return the rest.
        List<Integer> skipFirstTwo = numbers.stream().skip(2).collect(Collectors.toList());
//        System.out.println(skipFirstTwo);
//        19. Convert to Set  Problem: Convert a list of integers to a set to remove duplicates.
        Set<Integer> uniqueNUmber = numbers.stream().collect(Collectors.toSet());
//        System.out.println(uniqueNUmber);
//        20. Summarizing Statistics  Problem: Get summary statistics for a list of integers.
        IntSummaryStatistics summaryStatistics = numbers.stream().mapToInt(Integer::intValue).summaryStatistics();
//        System.out.println(summaryStatistics);
        Java8API java8API = new Java8API();
//        System.out.println(java8API.findAllEvenNumber(numbers));
//        System.out.println(java8API.startwithOne(numbers));
//        System.out.println(java8API.findDublicatesElement(numbers));
//        System.out.println(java8API.findFirstEle(numbers));
//        System.out.println(java8API.totalement(numbers));
//        System.out.println(java8API.findMaxEle(numbers));
//        System.out.println(java8API.findFirstNonRepeatChar(input));
//        System.out.println(java8API.findFirstRepeatChar(input));
//        System.out.println(java8API.sortList(numbers));
//        System.out.println(java8API.checkThisIsnotDIstinct(new int[]{11, 11, 9, 8, 7, 6, 5, 4, 3, 2, 1, 1}));
//        java8API.getCurrentDateTime();
//        java8API.concatenateTwoStreams(list1,list2);
//        System.out.println(java8API.performCube(numbers));
//        System.out.println(java8API.sortedArray(new int[]{11, 11, 9, 8, 7, 6, 5, 4, 3, 2, 1, 1}));
//        System.out.println(java8API.upperCaseName(names));
//        AtomicInteger count = new AtomicInteger(11);
//        System.out.println(count.getAndDecrement());
//        System.out.println(java8API.secondHighestNumber(numbers));

//        System.out.println(java8API.storeCountedElement(words));
//        System.out.println(java8API.returnDublicateAndStoreInKeyValue(words));
//        System.out.println(java8API.countOfEachChar(input));

    }


    @Override
    public int secondHighestNumber(List<Integer> numbers) {
        Optional<Integer> ans =  numbers.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).limit(1).findFirst();
        return ans.orElse(null);
    }

    @Override
    public List<Integer> findAllEvenNumber(List<Integer> numbers) {
        return numbers.stream().filter(r->r%2 == 0).collect(Collectors.toList());
    }

    @Override
    public List<Integer> startwithOne(List<Integer> numbers) {
        return numbers
                .stream()
                .map(r-> r+"")
                .filter(r->r.startsWith("1"))
                .map(Integer::valueOf)
                .collect(Collectors.toList());
    }

    @Override
    public List<Integer> findDublicatesElement(List<Integer> numbers) {
        Set<Integer> set = new HashSet();
        return numbers.stream().filter(r->!set.add(r)).collect(Collectors.toList());
    }

    @Override
    public Optional<Integer> findFirstEle(List<Integer> numbers) {
        Optional<Integer> findFirst = numbers.stream().findFirst();
        return Optional.of(findFirst.orElse(0));
    }

    @Override
    public Optional<Long> totalement(List<Integer> numbers) {
        long totalEle = numbers.stream().count();
        return Optional.of(totalEle);
    }

    @Override
    public Optional<Integer> findMaxEle(List<Integer> numbers) {
        Optional<Integer> findMax = numbers.stream().max(Integer::compare);
        return findMax;
    }

    @Override
    public Character findFirstNonRepeatChar(String str) {
        Character nonRepeat = str.chars()
                .mapToObj(s->Character.toLowerCase(
                        Character.valueOf((char) s)
                )).collect(
                        Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting())
                ).entrySet()
                .stream().filter(entry -> entry.getValue() == 1L)
                .map(entry ->entry.getKey())
                .findFirst()
                .get();
        Character nonRepeatSecond =   str.chars().mapToObj(c -> (char) c)
                .filter(ch->str.indexOf(ch) == str.lastIndexOf(ch))
                .findFirst()
                .orElse(null);
        return nonRepeatSecond;
    }

    @Override
    public Character findFirstRepeatChar(String str) {
        Character firstRepeatChar = str
                .chars()
                .mapToObj(c->(char) c)
                .filter(ch->str.indexOf(ch)!=str.lastIndexOf(ch))
                .findFirst()
                .orElse(null);
        return firstRepeatChar;
    }

    @Override
    public List<Integer> sortList(List<Integer> numbers) {
//        return numbers.stream().sorted().collect(Collectors.toList());
        return numbers.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
    }

    @Override
    public boolean checkThisIsnotDIstinct(int[] numbers) {
//            List<Integer> map = Arrays.stream(numbers).boxed().collect(Collectors.toList());
        List<Integer> map = Arrays.stream(numbers).boxed().collect(Collectors.toList());
//        Arrays.stream(numbers).boxed().forEach(System.out::println);
//        Arrays.stream(numbers).filter(r->r%2==0).forEach(System.out::println);
            Set<Integer> set = new HashSet<>(map);
            if(map.size() == set.size()) return false;
        return true;
    }

    @Override
    public void getCurrentDateTime() {
        System.out.println(java.time.LocalDate.now());
        System.out.println(java.time.LocalTime.now());
        System.out.println(java.time.LocalDateTime.now());
    }

    @Override
    public void concatenateTwoStreams(List<String> num, List<String> num2) {
        Stream<String> streamString = Stream.concat(num.stream(),num2.stream());
        streamString.forEach(str -> System.out.print(str + " "));
    }

    @Override
    public List<Integer>  performCube(List<Integer> numbers) {
        return  numbers.stream().map(r->r*r*r).filter(r->r>50).collect(Collectors.toList());
    }

    @Override
    public Stream<Integer> sortedArray(int[] numbers) {
        Arrays.stream(numbers).sorted().forEach(System.out::println);
        return  null;
    }

    @Override
    public List<String> upperCaseName(List<String> names) {
        return names.stream().map(String::toUpperCase).collect(Collectors.toList());
    }

    @Override
    public Map<String, Long> removeDublicateAndStoreInSorted() {
//        List<Node>
        return Map.of();
    }

    @Override
    public Map<String, Long> storeCountedElement(List<String> words) {
        Map<String,Long> mp = words
                .stream().sorted(Collections.reverseOrder())
                .collect(
                        Collectors.groupingBy(
                                Function.identity(),
                                Collectors.counting()
                        )
                );
        return mp;
    }

    @Override
    public Map<String, Long> returnDublicateAndStoreInKeyValue(List<String> words) {
        Map<String, Long> mp = words
                .stream()
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                )).entrySet().stream().filter(r->r.getValue()>1).collect(
                        Collectors.toMap(
                                Map.Entry::getKey,Map.Entry::getValue
                        )
                );
        return mp;
    }

    @Override
    public Boolean checkListIsEmptyOrNot(List<Integer> numbers) {
       List<Integer> ls=   Optional.ofNullable(numbers)
                .orElseGet(Collections::emptyList)
                .stream()
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
        return ls.size()>0?false:true;
    }

    @Override
    public Map<String, Long> countOfEachChar(String str) {
        Map<String, Long>   mp =  Arrays
                .stream(str.split(""))
                .map(String::toLowerCase)
                .collect(
                        Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                        )
                );
//        System.out.println(mp);
        return mp;
    }

}
