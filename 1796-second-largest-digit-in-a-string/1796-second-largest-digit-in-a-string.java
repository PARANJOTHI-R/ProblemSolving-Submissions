class Solution {
    public int secondHighest(String s) {
        List<Integer> list = new ArrayList<>();
        for (Character c : s.toCharArray()) {
            if (Character.isDigit(c))
                list.add(c - '0');
        }
        if (list.size() > 0) {
            Collections.sort(list);
            int num = list.get(list.size()-1);
            for (int i =list.size()-2; i>=0; i--)
                if (list.get(i) != num)
                    return list.get(i);
        }
        return -1;
    }
}