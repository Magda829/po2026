package agh.po.symulator;

public class Pozycja {
    protected double x;
    protected double y;

    public Pozycja() {
        this(0,0);
    }

    public Pozycja(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void aktualizujPozycje(double deltaX, double deltaY) {
        x += deltaX;
        y += deltaY;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public void przemiesc(double dt, double V, Pozycja cel) {
        double deltaX = cel.x - x;
        double deltaY = cel.y - y;
        double odleglosc = Math.sqrt(Math.pow(deltaX, 2) + Math.pow(deltaY, 2));
        if (odleglosc > 0) {
            double dx = V * dt * deltaX / odleglosc;
            double dy = V * dt * deltaY / odleglosc;
            aktualizujPozycje(dx, dy);
        }
    }

    public boolean rowna(double x, double y) {
        boolean czyRowna;
        if (x == getX() && y == getY()) {
            return true;
        } else {
            return false;
        }
    }
}

