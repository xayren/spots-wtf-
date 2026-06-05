package model;

public class Spots
{
    private Line[] spots = new Line[11];

    public Spots(int v0, int v1, int v2, int v3)
    {
        this.spots[0] = new Line(v0, v1, v2, v3);
        for (int i = 1; i < 11; i++) this.spots[i] = new Line(-1, -1, -1, -1);
    }
}