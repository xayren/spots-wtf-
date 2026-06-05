package model;

public class Line
{
    private int[] value = new int[4];
    private int[] guess = new int[4];

    public Line(int v0, int v1, int v2, int v3)
    {
        this.value[0] = v0;
        this.value[1] = v1;
        this.value[2] = v2;
        this.value[3] = v3;

        for (int i = 0; i < 4; i++) this.guess[i] = 0;
    }
}