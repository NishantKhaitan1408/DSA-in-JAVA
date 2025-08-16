class Point{
    int x;
    int y;
    Point(){
        x=y=0;
    }
    Point(int m){
        x=y=m;
    }
    Point(int x,int y){
        this.x = x;
        this.y = y;
    }
    Point(Point p){
        x=p.x;
        y=p.y;
    }
    float find_Distance(){
        return (float)Math.sqrt((x*x)+(y*y));
    }
    float find_Distance(int p,int q){
        return (float)Math.sqrt(Math.pow(p-x,2)+Math.pow(q-y,2));
    }
    float find_Distance(Point p){
        return (float)Math.sqrt(Math.pow(p.x-x,2)+Math.pow(p.y-y,2));
    }
    boolean is_Equal(Point p1){
        return (p1.x==x) && (p1.y==y);
    }
    void show(){
        System.out.println("x:"+x);
        System.out.println("y:"+y);
    }
}

public class Point_Demo {
    public static void main(String[] args) {
        Point p1 = new Point(3,4);
        Point p2 = new Point(3,4);
        p1.show();
        p2.show();
        System.out.println(p1.find_Distance());
        System.out.println(p1.find_Distance(p2));
        System.out.println(p1.find_Distance(10, 6));
        System.out.println(p1.is_Equal(p2));
    }
}
