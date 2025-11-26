package hu.progtech.amoba;

public class Board {
    private final int n = 10;
    private final char[][] t = new char[n][n];
    private char winner = 0;

    public Board() {
        for (int i=0;i<n;i++)
            for (int j=0;j<n;j++)
                t[i][j] = '.';
        t[n/2][n/2] = 'x';
    }

    public boolean canPlace(int r, int c) {
        if (r<0||r>=n||c<0||c>=n) return false;
        if (t[r][c] != '.') return false;
        for (int dr=-1; dr<=1; dr++)
            for (int dc=-1; dc<=1; dc++)
                if (!(dr==0 && dc==0)) {
                    int rr=r+dr, cc=c+dc;
                    if (rr>=0&&rr<n&&cc>=0&&cc<n && t[rr][cc] != '.') return true;
                }
        return false;
    }

    public void place(int r,int c,char m){
        t[r][c]=m;
        check();
    }

    private void check() {
        for (int i=0;i<n;i++)
            for (int j=0;j<n;j++) {
                char ch=t[i][j];
                if (ch=='.') continue;
                if (count(i,j,0,1,ch)>=5 ||
                    count(i,j,1,0,ch)>=5 ||
                    count(i,j,1,1,ch)>=5 ||
                    count(i,j,1,-1,ch)>=5)
                    winner = ch;
            }
    }

    private int count(int r,int c,int dr,int dc,char ch){
        int k=0;
        while (r>=0&&r<n&&c>=0&&c<n && t[r][c]==ch){
            k++; r+=dr; c+=dc;
        }
        return k;
    }

    public boolean hasWinner(){return winner!=0;}
    public char getWinner(){return winner;}

    public void print(){
        System.out.print("   ");
        for (int j=0;j<n;j++) System.out.print((char)('a'+j));
        System.out.println();
        for (int i=0;i<n;i++){
            System.out.printf("%2d ",i+1);
            for (int j=0;j<n;j++) System.out.print(t[i][j]);
            System.out.println();
        }
    }
}
