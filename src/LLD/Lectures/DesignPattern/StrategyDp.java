package LLD.Lectures.DesignPattern;
// composition class based
    abstract class Robort{
        protected WalkAble walkable;
        protected TalkAble talkAble;
        protected FlyAble flyAble;
        public Robort(WalkAble walkable, FlyAble flyAble, TalkAble talkAble){
            this.walkable = walkable;
            this.talkAble = talkAble;
            this.flyAble = flyAble;
        }
         abstract void projections();

        public void walk(){
            walkable.walk();
        }
        public void fly(){
            flyAble.fly();
        }
        public void talk(){
            talkAble.talk();
        }

    }
    interface WalkAble {
        void walk();
    }

    interface TalkAble{
        void talk();
    }

    interface FlyAble{
        void fly();
    }

    class NormalWalk implements WalkAble{
        @Override
        public void walk(){
            // method for walk
            System.out.println("This robot is walkable");
        }
    }

    class NoWalk implements WalkAble{
        @Override
        public void walk(){
            System.out.println("This robort is not walkable");
        }
    }

    class NormalTalk implements TalkAble{

        @Override
        public void talk(){
            System.out.println("This robot is talk able");
        }
    }
    class NoTalk implements TalkAble{

        @Override
        public void talk(){
            System.out.println("This robot is not able to talk");
        }
    }
    class NormalFly implements FlyAble{

        @Override
        public void fly(){
            System.out.println("This robot is fly able");
        }
    }
    class NoFly implements FlyAble{

        @Override
        public void fly(){
            System.out.println("This robot is not able to fly");
        }
    }
    class ComparisionRobort extends Robort{
        public ComparisionRobort(WalkAble walkable, FlyAble flyAble, TalkAble talkAble) {
            super(walkable, flyAble, talkAble);
        }

        @Override
        public void projections(){
            System.out.println("Projection for Comparition Robort");
        }
    }
    class SparrowRobort extends Robort{
        public SparrowRobort(WalkAble walkable, FlyAble flyAble, TalkAble talkAble) {
            super(walkable, flyAble, talkAble);
        }

        @Override
        public void projections(){
            System.out.println("Projection for Sparrow Robort");
        }
    }

public class StrategyDp {
    public static void main(String[] args) {
        Robort robot1 = new ComparisionRobort(new NoWalk(),new NoFly(), new NormalTalk());
        robot1.walk();
        robot1.fly();
        robot1.talk();
        robot1.projections();
        System.out.println("----------------------------------------------");


        Robort robot2 = new SparrowRobort(new NormalWalk(),new NormalFly(), new NoTalk());
        robot2.walk();
        robot2.talk();
        robot2.fly();
        robot2.projections();

    }

}
