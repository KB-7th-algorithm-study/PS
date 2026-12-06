import java.util.*;

class Solution {

    class Node implements Comparable<Node> {
        String head;
        int num;
        int idx;

        public Node(String head, int num, int idx) {
            this.head = head.toLowerCase();
            this.num = num;
            this.idx = idx;
        }

        public int compareTo(Node o) {
            int headCompare = this.head.compareTo(o.head);
            if (headCompare != 0) {
                return headCompare;
            }

            int numCompare = Integer.compare(this.num, o.num);
            if (numCompare != 0) {
                return numCompare;
            }

            return Integer.compare(this.idx, o.idx);
        }
    }

    public String[] solution(String[] files) {
        List<Node> arr = new ArrayList<>();

        for (int i = 0; i < files.length; i++) {
            int startIdx = 0;

            while (!Character.isDigit(files[i].charAt(startIdx))) {
                startIdx++;
            }

            int endIdx = startIdx;

            while (
                endIdx < files[i].length()
                && Character.isDigit(files[i].charAt(endIdx))
                && endIdx - startIdx < 5
            ) {
                endIdx++;
            }

            String head = files[i].substring(0, startIdx);
            int num = Integer.parseInt(files[i].substring(startIdx, endIdx));

            arr.add(new Node(head, num, i));
        }

        Collections.sort(arr);

        String[] answer = new String[files.length];

        for (int i = 0; i < files.length; i++) {
            Node node = arr.get(i);
            answer[i] = files[node.idx];
        }

        return answer;
    }
}
