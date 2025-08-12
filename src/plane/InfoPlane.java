package plane;

public class InfoPlane {
    public static void main(String[] args) {
        Plane plane = new Plane();

        Plane  a1 = plane.create("Boing","Germany",2010,78,"not military",40.000,130,880,78,20000);
        Plane  a2 = plane.create("Airco","USE",2018,82,"not military",60.000,140,890,84,25000);
        Plane  a3 = plane.create("ATR 42","United Kingdom",2022,90,"military",10.000,90,1300,2,80000);


        System.out.println(a1);
    }


}
