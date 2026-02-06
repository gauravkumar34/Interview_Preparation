package LinkedList.Book;

public class Link {
    public int iData;
    public double dData;
    public Link next;
    Link(int iData, double dData){
        this.iData = iData;
        this.dData = dData;
    }
    public void display(){
        System.out.println( "{" + iData + ", " + dData + "} ");
    }
}
