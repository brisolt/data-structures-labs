//Mash, Mangle & Munch - Rev Dr Douglas R Oberle, July 2012  doug.oberle@fcps.edu
//Entity <- Player <- (abstract) Monster <- Dinosaur

public class Blop extends Monster {
   // ARGS: row, col, image collection
   public Blop(int r, int c, String[][][] image) {
      super("Blop", r, c, image, 15, 20, 1, 0, 90, "SLUDGE", 50);
      // super ARGS: name, row, col, image collection, animation delay, stomp power,
      // speed penalty, reload time, walk damage, projectileType, burnDamage
      setIsSwimmer(true);
      setCanSplit(true);
      setImperviousToBullets(true);
      setSlimeTrail(true);
      setCanEatAll(true); // we can grab and eat    every type of unit
   }

   // ARGS: name, row loc, col loc, image collection, stomp power, speed penalty,
   // reload time
   public Blop(String n, int r, int c, String[][][] image, int sp, int spp, int rt) {
      super(n, r, c, image, 15, sp, spp, rt, 90, "SLUDGE", 50);
      setIsSwimmer(true);
      setCanSplit(true);
      setImperviousToBullets(true);
      setSlimeTrail(true);
      setCanEatAll(true); // we can grab and eat every type of unit
   }

   // returns true if the monster can grab the unit of type specified by name
   // Gobzilly can grab any kind of boat
   public boolean canGrabUnit(String name) {
      return true;
   }

   // grabs a unit of type specified by name
   public void grabUnit(String name) {
      super.setClawContents(name);
   }

   // eats a unit and updates health and claw contents
   public void eatUnit() {
      String[] contents = super.getClawContents();
      int index = -1; // index of claw contents that are full
      if (!contents[0].equals("empty"))
         index = 0;
      else if (!contents[1].equals("empty"))
         index = 1;
      int healthInc = (int) (5 + Math.random()) * 6;
      if (index >= 0) {
         if (super.getHunger() > 0) {
            super.setHunger(super.getHunger() - 1);
            setHealth(healthInc + getHealth());
         }
         if (contents[index].startsWith("CROWD") || contents[index].endsWith("destroyer")) // more satisfaction for
                                                                                           // eating a crowd of people

         { // or destroyer
            super.setHunger(super.getHunger() - 1);
            setHealth(healthInc + getHealth());
         } else if (contents[index].endsWith("bus")) // satisfy hunger more for eating a bus
         {
            super.setHunger(super.getHunger() - 1);
            setHealth(healthInc + getHealth());
         } else {
            super.setHunger(super.getHunger() - 1);
            setHealth(healthInc + getHealth());
         }
         super.clearClawContents();
      }
   }

   public String reloadingMessage() {
      return "Out of breath!";
   }

}