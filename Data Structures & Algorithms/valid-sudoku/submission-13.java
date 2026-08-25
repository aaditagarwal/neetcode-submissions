class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<Integer>[] rows = new HashSet[board.length];
        Set<Integer>[] cols = new HashSet[board.length];
        Set<Integer>[] boxes = new HashSet[board.length];
        for(int i=0;i<board.length;i++) {
            rows[i] = new HashSet<>();
            cols[i] = new HashSet<>();
            boxes[i] = new HashSet<>();
        }

        for(int i=0; i<board.length; i++){
            for(int j=0; j<board.length; j++) {
                int value = board[i][j] - '0';
                if(value >= 0 & value <= 9) {
                    if(rows[i].contains(value)){
                        System.out.println(i + " " + j + " " + value);
                        System.out.println("row" + i + ": "+ rows[i]);
                        return false;
                    }
                        rows[i].add(value);
                        System.out.println("row" + i + ": "+ rows[i]);

                    if(cols[j].contains(value)){
                        System.out.println(i + " " + j + " " + value);
                        System.out.println("col" + j + ": "+ cols[j]);
                        return false;
                    }
                        cols[j].add(value);
                        System.out.println("col" + j + ": "+ cols[j]);

                    int boxIdx = j/3;
                    if(i>=3 & i<=5){
                        boxIdx += 3;
                    } else if(i>=6 & i<=8){
                        boxIdx += 6;
                    }
                    if(boxes[boxIdx].contains(value)){
                        System.out.println(i + " " + j + " " + value);
                        System.out.println("boxes" + boxIdx + ": "+ boxes[boxIdx]);
                        return false;
                    }
                        boxes[boxIdx].add(value);
                        System.out.println("boxes" + boxIdx + ": "+ boxes[boxIdx]);
                }
            }
        }
        return true;
    }
}