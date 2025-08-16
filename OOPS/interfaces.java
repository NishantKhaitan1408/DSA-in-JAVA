public class interfaces {
    public static void main(String[] args) {
        Queen q = new Queen();
        q.moves();
        Beer b = new Beer();
        b.eat();
    }
}
interface chessPlayer{
    void moves(); // by default: abstract, public and implementation cannot be done
}
class Queen implements chessPlayer{
    public void moves(){
        System.out.println("up, down, left, right, diagonal (in all 4 directions)");
    }
}
class Rook implements chessPlayer{
    public void moves(){
        System.out.println("up, down, left, right");
    }
}
class King implements chessPlayer{
    public void moves(){
        System.out.println("up, down, left, right, diagonal (by 1 step)");
    }
}

interface Herbivore{
    void eat();
}
interface Carnivore{
    void eat();
}
class Beer implements Herbivore,Carnivore{
    public void eat(){
        System.out.println("Beer is a Herbivore as well as Carnivore ");
    }
}