import javax.swing.JPanel;
import javax.swing.Timer;
import javax.swing.ImageIcon;
import java.awt.Point;
import java.awt.Graphics;
import java.awt.Font;
import java.awt.Color;
import java.awt.event.KeyEvent;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferInt;
import java.util.HashMap;
import java.util.Iterator;
import java.util.ArrayList;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class SandArtPanel extends JPanel implements MouseListener, MouseMotionListener, MouseWheelListener
{	
   private static int delay;		         			//#miliseconds delay between each screen refresh for the timer        
   private Timer t;											//used to set the speed
   private int numFrames;                          //keep track of total # frames for timing events in Listener
   private static int screenWidth, screenHeight;	//dimensions of the screen
   private static int textSize;

   protected static int mouseX;							//locations for the mouse pointer
   protected static int mouseY;
   protected static ImageIcon paintMouse = new ImageIcon("mouseCursors/paint.GIF");
   protected static ImageIcon eraseMouse = new ImageIcon("mouseCursors/erase.GIF");
   protected static ImageIcon faucetMouse = new ImageIcon("mouseCursors/faucet.GIF");
   protected static ImageIcon arrowMouse = new ImageIcon("mouseCursors/arrow.GIF");
   private static int sliderColor;                 //used for RGB color sliders, -1 if mouse is not over a slider bar
   private static Color[][] sand;			         //null if no sand or plaform is there, the color of the sand or platform otherwise		

   private static final byte DRAW=0, ERASE=1, FAUCET=2, NUM_MODES=3;
   private static byte cursorMode;						//DRAW, ERASE r FAUCET
   private static String[] brushes = {"  DRAW"," ERASE","FAUCET"};
   private static int brushSize;							//size of brush to paint walls
   private static boolean rain;							//do we rain sand from the top?
   private static boolean allowFall;               //do we allow particles to be pulled down by gravity or frozen in place?
   private static int rainFreq;							//density of sand
   private static final String[] forcast = {"  STEADY", "VARIABLE", "  RANDOM"};
   private static int freqIndex;                   //will the frequency of sand change or not
   private static final String[] winds = {"  STEADY", "VARIABLE", "  RANDOM"};
   private static int windIndex;                   //will the winds change?
   private static int windPower;                   //-10 to +10

   private static int colorVariation;					//how much color variation
   private static Color currentColor;	            //current color of sand
   private static Color backgroundColor;           //color of the background
   private static ArrayList<Color> platformColors; //any color that is in this collection will be a platform, idea courtesy of Sailee Varde, 2025
   private static int red, green, blue;            //for assigning currentColor
   private static final String[] colorChange = {"NONE", "SUBTLE", "MIXED", "RANDOM"};
   private static int changeIndex;                 //will the current color not change, change subtlely or randomly (0, 1, 2)
   private static final String[] weight = {" LIGHT", "MEDIUM", " HEAVY"};
   private static int weightIndex;                 //weight of sand - determines how they settle
                                                   //x and y mins and max for color selection sliders
   private static int colorXmin, colorXmax, rYmin, rYmax, gYmin, gYmax, bYmin, bYmax;
   private static final int RED=0;
   private static final int GREEN=1;
   private static final int BLUE=2;

   public SandArtPanel()
   {
      numFrames = 0;
      screenWidth = 530; 
      screenHeight = 530;    
      textSize = 15;
   
      sand = new Color[screenWidth][screenHeight];
      cursorMode = DRAW;
      brushSize = 5;
      rain = false;
      allowFall = true;
      rainFreq = 9;
      freqIndex = 0;
      windPower = 0;
      windIndex = 0;
      colorVariation = 20;
      currentColor = randomColor();
      platformColors = new ArrayList<Color>();
      platformColors.add(Color.white);
      backgroundColor = Color.black;
      changeIndex = 3;
      weightIndex = 0;
   
      addMouseListener( this );
      addMouseMotionListener( this );
      addMouseWheelListener(this);
      mouseX = 0;
      mouseY = 0;
      sliderColor = -1;
   
      colorXmin  = (screenWidth +  textSize/2)+(textSize*3);
      colorXmax  = (screenWidth +  textSize/2)+(textSize*3)+100;
      int yStart = textSize*23;     
      rYmin = yStart;
      rYmax = rYmin + textSize;
      gYmin = yStart + (textSize);
      gYmax = gYmin + textSize;
      bYmin = yStart + (textSize * 2);
      bYmax = bYmin + textSize;
   
      delay = 0;
      t = new Timer(delay, new Listener());			//the higher the value of DELAY, the slower the enemy will move
      t.start();
   }

  //post: returns a dimension of the canvas of our picture for the driver program to make a screenshot
   public static int getPanelWidth()
   {
      return screenWidth;
   }

  //post: returns a dimension of the canvas of our picture for the driver program to make a screenshot
   public static int getPanelHeight()
   {
      return screenHeight;
   }

//post:  returns true if x and y are valid screen coordinates
   private static boolean isValid(double r, double c)
   {
      return (r >= 0 && c >= 0 && r < sand.length && c < sand[0].length);
   }

//post: returns a random color
   public static Color randomColor()
   {
      red = (int)(Math.random()*254)+1;
      green = (int)(Math.random()*254)+1;
      blue = (int)(Math.random()*254)+1;
      return new Color(red, green, blue);
   }
   
    //post: returns a random color
   public static Color makeRandomColor()
   {
      int red = (int)(Math.random()*256);
      int green = (int)(Math.random()*256);
      int blue = (int)(Math.random()*256);
      return new Color(red, green, blue);
   }

//pre: c != null
//post:returns a slight variation of the color c
   public static Color varyColor(Color c)
   {
      return varyColor(c, colorVariation);
   }
   
//pre: c != null, cVary >= 1
//post:returns a slight variation of the color c
   public static Color varyColor(Color c, int cVary)
   {
      int redX = Math.abs(c.getRed() + ((int)(Math.random()*(cVary*2))-cVary));
      redX = Math.max(0, Math.min(255, redX));
      int greenX = Math.abs(c.getGreen() + ((int)(Math.random()*(cVary*2))-cVary));
      greenX = Math.max(0, Math.min(255, greenX));
      int blueX = Math.abs(c.getBlue() + ((int)(Math.random()*(cVary*2))-cVary));
      blueX = Math.max(0, Math.min(255, blueX));
      return new Color(redX, greenX, blueX);
   }
   
   //pre:  c != null
   //post: will return a color that is close or the same as c so long as it is not the same as the background or platform colors
   public static Color varySandColor(Color c)
   {
      if(c == null)
         return null;
      Color sandColor = new Color(c.getRed(), c.getGreen(), c.getBlue());
      if(sandColor != null && isPlatformColor(sandColor))
      {
         int range = 1;
         do 
         {
            sandColor = varyColor(sandColor, range);
            range++;
         } while(isPlatformColor(sandColor));
      }
      return sandColor;
   }
   
 //pre:  c != null
 //post: given a color, returns a 1, 2 or 3 to determine sand size
   public static int colorToSize(Color c)
   {
      return ((c.getRed() + c.getGreen() + c.getBlue()) % 4) + 1;
   }

   //pre: c != null
   //post: returns true of c is a platform color
   //idea courtesy of Sailee Varde, 2025
   public static boolean isPlatformColor(Color c)
   {
      if(platformColors == null || c == null || platformColors.size() == 0)
      {
         return false;
      }
      for(Color plat:platformColors)
      {
         if(c.equals(plat))
            return true;
      }
      return false;
   }
      
 //post:  removes all plaforms (anything of a color that is contained in platfromColors list)
   public static void clearPlatforms()
   {
      for(int r = 0; r < sand.length; r++)
      {
         for(int c = 0; c < sand[0].length; c++)
         {
            if(sand[r][c] != null)
            {
               sand[r][c] = varySandColor(sand[r][c]);
            }
         }
      }
      Color last = platformColors.get(platformColors.size()-1);
      platformColors.add(Color.white);
      platformColors.add(last);
   }

  //post:  display all sand, platforms and instructions on the screen
   public static void showBoard(Graphics g)	
   {
      for(int r = 0; r < sand.length; r++)
      {
         for(int c = 0; c < sand[0].length; c++)
         {
            Color sandColor = sand[r][c];
            if(sandColor != null)
            {
               int size = colorToSize(sandColor);
               g.setColor(sandColor);
               if(isPlatformColor(sandColor))
                  size = 1;    
               g.fillRect(c, r, size, size);
            }
         }
      }
      int x = screenWidth +  textSize/2;
      int y = textSize/2;
      g.setColor(Color.black);
      g.fillRect(screenWidth, 0, screenWidth+200, screenHeight);
      g.setFont(new Font("Monospaced", Font.PLAIN,textSize));
      g.setColor(Color.lightGray);
      g.drawString("******SAND ART*****", x, y+=textSize);
      g.drawString("F12:     SCREENSHOT", x, y+=textSize);
      g.drawString("P  :   PAUSED:"+(!allowFall), x, y+=textSize);
      g.drawString("</>:        DELAY:" +delay, x, y+=textSize);
      g.drawString("+/-:   BRUSH SIZE:"+brushSize, x, y+=textSize);
      g.drawString("INS:    TYPE:"+brushes[cursorMode], x, y+=textSize);
      
      g.drawString("******FORCAST******", x, y+=textSize);
      g.drawString("SPACE:   start/stop", x, y+=textSize);
      g.drawString("0-9:    FREQUENCY:" +rainFreq, x, y+=textSize);
      g.drawString("F: FORCAST:" +forcast[freqIndex], x, y+=textSize);
      
      g.drawString("*******WINDS*******", x, y+=textSize);     
      g.drawString("WIND: " +winds[windIndex] + " at "+windPower, x, y+=textSize);
      g.drawString("UP:    change winds", x, y+=textSize);
      g.drawString("DOWN: disable winds", x, y+=textSize);
      g.drawString("LEFT/RIGHT:set wind", x, y+=textSize);
   
      g.drawString("W:    WEIGHT:" +weight[weightIndex], x, y+=textSize);
      
      g.drawString("*****PLATFORMS*****", x, y+=textSize);
      g.drawString("V: remove platforms", x, y+=textSize);
      g.drawString("F1-F3: flip mult 90", x, y+=textSize);
          
      g.drawString("******COLORS*******", x, y+=textSize);
      g.drawString("A:AUTO MORPH:" +colorChange[changeIndex], x, y+=textSize);
      g.drawString("ENTER: random color", x, y+=textSize);
   
      g.setColor(currentColor);
      g.fillRect(x+(textSize*3)+110, y+textSize/2, textSize, textSize*2);
      g.setColor(Color.lightGray);
      //slider bars for color selection
      g.drawLine(colorXmin, rYmin, colorXmax, rYmin); 
      g.drawLine(colorXmin, rYmin+textSize, colorXmax, rYmin+textSize); 
      g.drawLine(colorXmin, rYmin+textSize*2, colorXmax, rYmin+textSize*2); 
      //draw dot to show color position on slider bar for each color
      g.setColor(Color.red);
      int redX = (int)((currentColor.getRed()/255.0) * 100) + colorXmin;
      g.fillOval(redX, rYmin - (textSize/2), textSize, textSize);
      
      g.setColor(Color.green);
      int greenX = (int)((currentColor.getGreen()/255.0) * 100) + colorXmin;
      g.fillOval(greenX, gYmin - (textSize/2), textSize, textSize);
   
      g.setColor(Color.blue);
      int blueX = (int)((currentColor.getBlue()/255.0) * 100) + colorXmin;
      g.fillOval(blueX, bYmin - (textSize/2), textSize, textSize);
   
      g.setColor(Color.lightGray);
      g.drawString("r/R:", x, y+=textSize);
      g.drawString("g/G:", x, y+=textSize);
      g.drawString("b/B:", x, y+=textSize);
   
      g.drawString("I:    invert colors", x, y+=textSize);
      g.setColor(platformColors.get(platformColors.size()-1));
      g.fillRect(x+(textSize*3)+110, y+textSize/3, textSize, textSize);
      g.setColor(Color.lightGray);
      g.drawRect(x+(textSize*3)+110, y+textSize/3, textSize, textSize);
      g.drawString("S:set plat color", x, y+=textSize);
      g.setColor(backgroundColor);
      g.fillRect(x+(textSize*3)+110, y+textSize/3, textSize, textSize);
      g.setColor(Color.lightGray);
      g.drawRect(x+(textSize*3)+110, y+textSize/3, textSize, textSize);
      g.drawString("Z:set background", x, y+=textSize);
      g.drawString("X: clear background", x, y+=textSize);
      g.drawString("L: load picture.png", x, y+=textSize);
      g.drawString("*******MOUSE*******", x, y+=textSize);
      g.drawString("WHEEL:   brush size", x, y+=textSize);
      g.drawString("LEFT:   paint/erase", x, y+=textSize);
      g.drawString("RIGHT:       "+brushes[cursorMode], x, y+=textSize);    
                 
      if(mouseX >= x)
         g.drawImage(arrowMouse.getImage(), mouseX-(brushSize), mouseY-(brushSize), 16, 16, null);  //scaled image
      else
      {
         if(cursorMode==ERASE)
            g.drawImage(eraseMouse.getImage(), mouseX-(brushSize), mouseY-(brushSize), brushSize*2, brushSize*2, null);  //scaled image
         else if(cursorMode==FAUCET)
            g.drawImage(faucetMouse.getImage(), mouseX-(brushSize), mouseY-(brushSize), brushSize*2, brushSize*2, null);  //scaled image
         else
            g.drawImage(paintMouse.getImage(), mouseX-(brushSize), mouseY-(brushSize), brushSize*2, brushSize*2, null);  //scaled image
      }
   }

   public static void moveSnow()
   {
      if(!allowFall)
         return;
      for(int c = 0; c < sand[0].length; c++)
      {
         for(int r = sand.length-1; r >= 0; r--)             //bottom row moves first
         {
            Color type = sand[r][c];                         //type: color of current sand to possibly move
            Color typeBelow = null;
            if(r+1 < sand.length)                            //typeBelow: color of sand (if any) of the spot below current sand 
               typeBelow = sand[r+1][c];
            Color belowLeft = null;
            if(r+1 < sand.length && c-1 >= 0)                //belowLeft: color of sand (if any) of the spot below and left of the current sand
               belowLeft = sand[r+1][c-1];
            Color belowRight = null;
            if(r+1 < sand.length && c+1 < sand[0].length)    //belowRight: color of sand (if any) of the spot below and right of the current sand
               belowRight = sand[r+1][c+1];
            Color left = null;
            if(c-1 >= 0)                                     //left: color of sand (if any) of the spot left of the current sand
               left = sand[r][c-1];
            Color right = null;
            if(c+1 < sand[0].length)                         //right: color of sand (if any) of the spot right of the current sand
               right = sand[r][c+1];   
            
            if(type!=null)
            {
               boolean windPushEast = (windPower > 0 && Math.random() < windPower/11.0);
               double rand = Math.random();     //allow possibility that the sand wanders left or right as it falls 
               if(weight[weightIndex].contains("MEDIUM"))
                  rand *= 4;
               else if(weight[weightIndex].contains("HEAVY"))
                  rand *= 8;
               if(isPlatformColor(type) || (typeBelow!=null && isPlatformColor(typeBelow)) || (typeBelow!=null && belowLeft!=null && belowRight!=null))
               {
               //sand stays put:  its a wall, or there is a wall beneath it or other sand below, below left and below right
                  if(!isPlatformColor(type))
                  {
                     if(weight[weightIndex].contains("HEAVY") || ((weight[weightIndex].contains("MEDIUM")  && Math.random() < .5) || (windPushEast && right==null)))
                     {
                        if(left==null && right==null)
                        {                             //nothing left or right, so randomly move either left or right
                           sand[r][c] = null;
                           if(Math.random() < .5 || windPushEast)
                           {
                              if(isValid(r, c+1))
                                 sand[r][c+1] = type;
                           }
                           else
                           {
                              if(isValid(r, c-1))
                                 sand[r][c-1] = type;
                           }
                        }
                        else if(right==null)
                        {
                           sand[r][c] = null;
                           if(isValid(r, c+1))
                              sand[r][c+1] = type;
                        }
                        else if(left==null)
                        {
                           sand[r][c] = null;
                           if(isValid(r, c-1))
                              sand[r][c-1] = type;
                        }
                     }
                  }
               }
               else if(r+1>=sand.length || sand[r+1][c] == null)	
               {
                  sand[r][c] = null;	               //nothing below it, so drop down a step
                  if(belowLeft==null && belowRight==null)
                  {
                     if(rand < .33 || windPushEast)
                     {
                        if(isValid(r+1, c+1))
                           sand[r+1][c+1] = type;
                     }
                     else if(rand < .66)
                     {
                        if(isValid(r+1, c-1))
                           sand[r+1][c-1] = type;
                     }
                     else if(isValid(r+1, c))
                        sand[r+1][c] = type;
                  }
                  else if(belowRight!=null && belowLeft==null)
                  {                                   //nothing below, nothing below left, something below right
                     if(rand < .33 && isValid(r+1, c-1))
                        sand[r+1][c-1] = type;
                     else if(isValid(r+1, c))
                        sand[r+1][c] = type;
                  }
                  else if(belowLeft!=null && belowRight==null) 
                  {                                   //nothing below, nothing below right, something below left
                     if((rand < .33 || windPushEast) && isValid(r+1, c+1))
                        sand[r+1][c+1] = type;
                     else if(isValid(r+1, c))
                        sand[r+1][c] = type;
                  }
                  else if(isValid(r+1, c))
                     sand[r+1][c] = type;
               }
               else
                  if(typeBelow!=null && belowLeft==null && belowRight==null)
                  {											//if there is something below it but not below left and right, randomly move below left or below right
                     sand[r][c] = null;
                     if(rand < .5 || windPushEast)
                     {
                        if(isValid(r+1, c+1))
                           sand[r+1][c+1] = type;
                     }
                     else
                     {
                        if(isValid(r+1, c-1))
                           sand[r+1][c-1] = type;
                     }
                  }
                  else										//sand below and below left, so move below right
                     if(typeBelow!=null && belowLeft!=null && belowRight==null)
                     {
                        sand[r][c] = null;
                        if(isValid(r+1, c+1))
                           sand[r+1][c+1] = type;
                     }
                     else									//sand below and below right, so move below left
                        if(typeBelow!=null && belowLeft==null && belowRight!=null)
                        {
                           sand[r][c] = null;
                           if(isValid(r+1, c-1))
                              sand[r+1][c-1] = type;
                        }
            }
         }
      }
   }
   
   //pre:  picture.png exists and is in the same folder as this program
   //post: adds sand for each pixel in the picture and places it on the canvas
   //idea courtesy of Peter Bierma, 2025
   public static void loadImage()
   {
      BufferedImage picture = null;
      try 
      {
         picture = ImageIO.read(new File("picture.png"));
         BufferedImage buffered = new BufferedImage( sand.length, sand[0].length, BufferedImage.TYPE_INT_RGB );
         int width = Math.min(picture.getWidth(), sand[0].length);
         int height = Math.min(picture.getHeight(), sand.length);
         buffered.getGraphics().drawImage(picture, 0, 0, width, height, null );
         int [] pixels = ( (DataBufferInt) buffered.getRaster().getDataBuffer() ).getData();
         int row = 0;
         int col = 0;
         if(picture.getWidth() < sand[0].length)
         {
            col = (sand[0].length/2 - picture.getWidth()/2);
         }
         for (int i = 0 ; i < pixels.length ; i++ ) 
         {
            Color pixel = new Color(pixels[i]);
            if(!pixel.equals(backgroundColor) && !isPlatformColor(pixel))
            {
               sand[row][col] = pixel;
            }
            col++;
            if (col == sand[0].length) 
            {
               row++;
               col = 0;
            }
            if (row >= sand.length) 
            {
               break;
            }
         }
      } 
      catch (IOException e) 
      {
         System.err.println(e);
      }
   }

//THIS METHOD IS ONLY CALLED THE MOMENT A KEY IS HIT - NOT AT ANY OTHER TIME
//pre:   k is a valid keyCode
//post:  performs action depending on what key the user hit
   public void processUserInput(int k, boolean shiftPressed)
   {
      if(k==KeyEvent.VK_ESCAPE)	//End the program	
      {
         System.exit(1);
      }  
      if(k==KeyEvent.VK_R || k==KeyEvent.VK_G || k==KeyEvent.VK_B)
      {
         red = currentColor.getRed();
         green = currentColor.getGreen();
         blue = currentColor.getBlue();
      }
      if(k==KeyEvent.VK_ENTER)								//change sand to a random color
      {
         currentColor = varySandColor(randomColor());
      }
      else if(k==KeyEvent.VK_P)								//freeze sand or allow it to fall
      {
         allowFall = !allowFall;
      }
      else if(k==KeyEvent.VK_A)								//change value for how colors change automatically
      {
         changeIndex = (changeIndex+1)%colorChange.length;
      }
      else if(k==KeyEvent.VK_F1)                      //flip the screen 90
      {
         SandUtilities.rotateRight(sand);
      }
      else if(k==KeyEvent.VK_F2)                      //flip the screen 180
      {
         SandUtilities.flipUpsideDown(sand);
      }
      else if(k==KeyEvent.VK_F3)                      //flip the screen 270
      {
         SandUtilities.rotateLeft(sand);
      }
      else if(k==KeyEvent.VK_B)
      {
         if(shiftPressed && blue > 1)
            blue--;
         else if(blue < 254)
            blue++;
         currentColor = varySandColor(new Color(red, green, blue));  
      }
      else if(k==KeyEvent.VK_G)
      {
         if(shiftPressed && green > 1)
            green--;
         else if(green < 254)
            green++;
         currentColor = varySandColor(new Color(red, green, blue));  
      }
      else if(k==KeyEvent.VK_R)
      {
         if(shiftPressed && red > 1)
            red--;
         else if(red < 254)
            red++;
         currentColor = varySandColor(new Color(red, green, blue));  
      }
      else if(k==KeyEvent.VK_I)                       //Invert colors
      {
         SandUtilities.invertColors(sand);
         currentColor = varySandColor(SandUtilities.invert(currentColor));
         red = currentColor.getRed();
         green = currentColor.getGreen();
         blue = currentColor.getBlue();
      }
      else if(k==KeyEvent.VK_Z)							   //change background to a random color
      {
         backgroundColor = currentColor;
         for(int c = 0; c < sand[0].length; c++)
         {
            for(int r = sand.length-1; r >= 0; r--)             //bottom row moves first
            {
               if(sand[r][c]!=null && sand[r][c].equals(backgroundColor))
               {
                  sand[r][c] = null;
               }
            }
         }
      }
      else if(k==KeyEvent.VK_X)
      {
         backgroundColor = Color.black;
      }
      else if(k==KeyEvent.VK_V)
      {
         clearPlatforms();
      }
      else if(k==KeyEvent.VK_S)
      {
         platformColors.add(currentColor);
      }
      else if(k==KeyEvent.VK_L)
      {
         loadImage();
      }
      else if(k==KeyEvent.VK_W)						      //change value for weight of sand
      {
         weightIndex = (weightIndex+1)%weight.length;
      }
      else if(k==KeyEvent.VK_UP)						      //change value for wind change
      {
         windIndex = (windIndex+1)%winds.length;
      }
      else if(k==KeyEvent.VK_DOWN)						   //eliminate winds
      {
         freqIndex = 0;
         windIndex = 0;
         windPower = 0;
      }
      else if(k==KeyEvent.VK_LEFT && windPower > 0)
      {
         windPower--;
      }
      else if(k==KeyEvent.VK_RIGHT && windPower < 9)
      {
         windPower++;
      }
      else if((k == KeyEvent.VK_PLUS || k == KeyEvent.VK_ADD  || k == KeyEvent.VK_EQUALS) && brushSize <= 19)   
      {                                            
         brushSize += 1;                              //change size of the brush
      }
      else if((k == KeyEvent.VK_MINUS || k == KeyEvent.VK_SUBTRACT  || k == KeyEvent.VK_UNDERSCORE) && brushSize >= 4)
      {
         brushSize -= 1;
      }
      else if(k==KeyEvent.VK_INSERT)                  //change brush type
      {
         cursorMode = (byte)((cursorMode+1)%NUM_MODES);
      }
      else if(k==KeyEvent.VK_F)							   //change value for forcast (steady, variable, random)
      {
         freqIndex = (freqIndex+1)%forcast.length;
      }
      else if(k==KeyEvent.VK_SPACE)							//toggle rain on and off
      {
         rain = !rain;
      }
      else if(k == KeyEvent.VK_0)
      {
         rainFreq = 0; 
      }
      else if(k == KeyEvent.VK_1)							//change frequency of rain
      {
         rain = true;
         rainFreq = 1;
      }
      else if(k == KeyEvent.VK_2)
      {
         rain = true;
         rainFreq = 2;
      }
      else if(k == KeyEvent.VK_3)
      {
         rain = true;
         rainFreq = 3;
      }
      else if(k == KeyEvent.VK_4)
      {
         rain = true;
         rainFreq = 4;
      }
      else if(k == KeyEvent.VK_5)
      {
         rain = true;
         rainFreq = 5;
      }
      else if(k == KeyEvent.VK_6)
      {
         rain = true;
         rainFreq = 6;
      }
      else if(k == KeyEvent.VK_7)
      {
         rain = true;
         rainFreq = 7;
      }
      else if(k == KeyEvent.VK_8)
      {
         rain = true;
         rainFreq = 8;
      }
      else if(k == KeyEvent.VK_9)
      {
         rain = true;
         rainFreq = 9;
      }
      if(k==KeyEvent.VK_COMMA && delay > 0)     //speed up
      {
         delay = Math.max(0, delay-1);
         t.setDelay(delay);   
         return;
      }
      if(k==KeyEvent.VK_PERIOD && delay < 99)   //slow down		
      {
         delay++;
         t.setDelay(delay); 
         return;
      }
      repaint();			                        //refresh the screen
   }

   public void paintComponent(Graphics g)
   {
      super.paintComponent(g); 
      g.setColor(backgroundColor);		         //draw the background
      g.fillRect(0, 0, screenWidth, screenHeight);
      showBoard(g);						            //draw the sand particles on the screen
   }

//post: given the position of the mouse, returns RED, GREEN or BLUE if it is in a color slider area, -1 if not
   public static int mouseSliderLocation(int mouseX, int mouseY)
   {
      if(mouseX>=colorXmin && mouseX<=colorXmax && mouseY>=rYmin && mouseY<=rYmax)
      {
         return RED;  
      }
      else if(mouseX>=colorXmin && mouseX<=colorXmax && mouseY>=gYmin && mouseY<=gYmax)
      {
         return GREEN;  
      }
      else if(mouseX>=colorXmin && mouseX<=colorXmax && mouseY>=bYmin && mouseY<=bYmax)
      {
         return BLUE;  
      }
      return -1;
   }

 //***BEGIN MOUSE STUFF***
   private class Listener implements ActionListener
   {
      public void actionPerformed(ActionEvent e)	//this is called for each timer iteration
      {
         numFrames++;
         if(numFrames == Integer.MAX_VALUE)			//roll over frame count and reset shot times if we get to max int value
            numFrames = 0;
         if(rain && allowFall)
         {
            for(int i=0; i<rainFreq; i++)          //make sand fall from the top or from faucet
            {
               int row = 0;
               int col = (int)(Math.random()*sand[0].length);
               if(cursorMode==FAUCET)
               {
                  col = (int)(Math.random()*((mouseX-brushSize)-(mouseX+brushSize)+1)) + (mouseX-brushSize) + brushSize*2;
                  row = mouseY-brushSize;
               }
               if(isValid(row, col))
                  sand[row][col] = varyColor(currentColor);
            }
            if(cursorMode!=FAUCET && windPower > 0)      //east winds - add sand from the left side
            {
               for(int i=0; i<windPower/2; i++)          //make sand fall from the left
               {
                  int randY = (int)(Math.random()*(sand.length-2))+1;
                  sand[randY][0] = varyColor(currentColor);
               }
            }
         }
         if(changeIndex > 0 && rain && allowFall)
         {
            if(Math.random() < 0.005)                    //subtle color change
            {
               currentColor = varyColor(currentColor);
               red = currentColor.getRed();
               green = currentColor.getGreen();
               blue = currentColor.getBlue();
            }
            if(changeIndex >= 2 && Math.random() < 0.002)   
            {               
               double changeProb = 0.33;                 //random color change is less frequent
               if(changeIndex == 3)                      
               {
                  changeProb = 0.9;
               }
               if(Math.random() < changeProb)
               {
                  currentColor = varySandColor(randomColor());
               }
               else
               {
                  currentColor = varyColor(currentColor);
               }
               red = currentColor.getRed();
               green = currentColor.getGreen();
               blue = currentColor.getBlue();
            }
         }
         if(freqIndex > 0 && allowFall)                  //forcast might change
         {
            if(Math.random() < 0.002)	
            {	  
               if(forcast[freqIndex].contains("RANDOM"))
                  rainFreq = (int)(Math.random()*9) + 1;
               else
               {
                  rainFreq += (int)(Math.random()*3)-1;
                  if(rainFreq < 1)
                     rainFreq = 1;
                  else if(rainFreq > 9)
                     rainFreq = 9;
               }
            }
         }
         if(!winds[windIndex].contains("STEADY") && allowFall)
         {
            if(winds[windIndex].contains("VARIABLE"))
            {                                            //allow possibility for wind to change
               if(numFrames % 500 == 0 && Math.random() < .5)		
                  windPower += (int)(Math.random()*4) - 2;
            }
            else //if(winds[windIndex].contains("RANDOM"))
            {
               if(numFrames % 500 == 0 && Math.random() < .5)	
                  windPower = (int)(Math.random()*10);
            }
            if(windPower < 0)
               windPower = 0;
            else if(windPower > 9)
               windPower = 9;
         }
         moveSnow();
      
         repaint();
      }
   }

   public void mouseClicked( MouseEvent e )
   {
      int button = e.getButton();
   
      if(button == MouseEvent.BUTTON3) //toggle between paint/erase/faucet tool
      {
         cursorMode = (byte)((cursorMode+1)%NUM_MODES);
      }
      if( cursorMode==FAUCET && button == MouseEvent.BUTTON1)  
      {
         rain = !rain;
      }
      mouseX = e.getX();               //update mouse position do draw mouse icon on the screen
      mouseY = e.getY();
   
      //see if mouse is being clicked in a slider bar for colors: Red, Green, Blue
      int red = currentColor.getRed();
      int green = currentColor.getGreen();
      int blue = currentColor.getBlue();
   
      if(mouseSliderLocation(mouseX, mouseY) != -1)            //mouse is being clicked in R,G or B slider area
      {
         if(sliderColor == RED)
         {
            int currX = mouseX - colorXmin;
            red = Math.max(0, Math.min(255, (int)(255 * (currX/100.0))));
            currentColor = varySandColor(new Color(red, green, blue));  
         }
         else if(sliderColor == GREEN)
         {
            int currX = mouseX - colorXmin;
            green = Math.max(0, Math.min(255, (int)(255 * (currX/100.0))));;
            currentColor = varySandColor(new Color(red, green%256, blue));  
         }
         else if(sliderColor == BLUE)
         {
            int currX = mouseX - colorXmin;
            blue = Math.max(0, Math.min(255, (int)(255 * (currX/100.0))));
            currentColor = varySandColor(new Color(red, green, blue%256));  
         }
      }
      repaint();
   }

   public void mousePressed( MouseEvent e )
   {
      sliderColor = mouseSliderLocation(mouseX, mouseY);
   }

   public void mouseReleased( MouseEvent e )
   {
      sliderColor = -1;
   }

   public void mouseEntered( MouseEvent e )
   {}

   public void mouseMoved( MouseEvent e)
   {
      mouseX = e.getX();               //update mouse position do draw mouse icon on the screen
      mouseY = e.getY();
   
      repaint();		               	//refresh the screen
   }

   public void mouseDragged( MouseEvent e)
   {
      mouseX = e.getX();
      mouseY = e.getY();
      
      if(sliderColor != -1)            //mouse is being dragged in R,G or B slider area
      {
         if(sliderColor == RED)
         {
            int currX = mouseX - colorXmin;
            red = Math.max(0, Math.min(255, (int)(255 * (currX/100.0))));
            currentColor = varySandColor(new Color(red, green, blue));  
         }
         else if(sliderColor == GREEN)
         {
            int currX = mouseX - colorXmin;
            green = Math.max(0, Math.min(255, (int)(255 * (currX/100.0))));;
            currentColor = varySandColor(new Color(red, green%256, blue));  
         }
         else if(sliderColor == BLUE)
         {
            int currX = mouseX - colorXmin;
            blue = Math.max(0, Math.min(255, (int)(255 * (currX/100.0))));
            currentColor = varySandColor(new Color(red, green, blue%256));  
         }
      }
      else if(cursorMode==DRAW && isValid(mouseY, mouseX))     
      {                                //paint tool to make platforms
         for(int i = mouseY - brushSize; i < mouseY + brushSize; i++)
            for(int j = mouseX - brushSize; j < mouseX + brushSize; j++)
               if(isValid(i, j))
                  sand[i][j] =  platformColors.get(platformColors.size()-1);
      }
      else if(cursorMode==ERASE)       //erase tool to remove platforms
      {
         for(int i = mouseY - brushSize; i < mouseY + brushSize; i++)
            for(int j = mouseX - brushSize; j < mouseX + brushSize; j++)
               if(isValid(i, j) && sand[i][j]!=null)
                  sand[i][j] = null;
      }
   }

   public void mouseExited( MouseEvent e )
   {}

   public void mouseWheelMoved(MouseWheelEvent e) 
   {
      int WHEEL_SENSITIVITY = 1;
      int notches = e.getWheelRotation();
      if (notches >= WHEEL_SENSITIVITY && brushSize >= 4)
         brushSize -= 1;               //change brush size of paint/erase/faucet tool
      else if (notches <= -WHEEL_SENSITIVITY && brushSize <= 19)
         brushSize += 1; 
   }
}



