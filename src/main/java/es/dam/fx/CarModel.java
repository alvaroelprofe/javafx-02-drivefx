package es.dam.fx;
public class CarModel {
    public double x = 100, y = 365, heading = 0, speed = 0, elapsed = 0;
    public int next = 0, laps = 0;
    public void reset() {
        x = 100;
        y = 365;
        heading = speed = elapsed = 0;
        next = laps = 0;
    }
    public void step(double dt, boolean gas, boolean brake, int steer, double max) {
        dt = Math.clamp(dt, 0,.05);
        speed = Math.clamp(speed + ((gas ? 140:0) - (brake ? 240:0) - (!gas ? 45:0))*dt, 0, max);
        heading += steer*120*dt*(speed>1 ? 1:0);
        double nx = x + Math.cos(Math.toRadians(heading))*speed*dt, ny = y + Math.sin(Math.toRadians(heading))*speed*dt;
        elapsed += dt;
        if (blocked(nx, ny)) {
            speed = 0;
            return;
        }
        x = nx;
        y = ny;
        int zone = zone(x, y);
        if (zone == next) {
            next++;
            if (next == 3) {
                laps++;
                next = 0;
            }
        }
    }
    public static boolean blocked(double x, double y) {
        return x<20 || x>700 || y<20 || y>410 || (x>155 && x<565 && y>85 && y<345);
    }
    public static int zone(double x, double y) {
        if (x>610 && y>330)return 0;
        if (x>610 && y<85)return 1;
        if (x<100 && y<85)return 2;
        return - 1;
    }
}
