import java.util.Scanner;

import org.w3c.dom.Text;

import characters.*;
import outpututils.*;
import outpututils.TextUtils.bgColor;

public class Runner {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws java.io.IOException, java.lang.InterruptedException{
        //*     Sprites     *//
        Sprite bear5Sprite     = new Sprite("sprites/bear5_sprite.png"       );
        Sprite bear5JumpSprite = new Sprite("sprites/Bear5_Jumpscare.png"    );
        Sprite bear5Shocked    = new Sprite("sprites/shocked5.jpeg"          );
        Sprite bear5Dead       = new Sprite("sprites/scrapped5.jpeg"         );
        Sprite bear5OccuSprite = new Sprite("sprites/bear5_occupation.png"   );
        Sprite answerISprite   = new Sprite("sprites/answeris3.png"          ); 
        Sprite sprite2011x     = new Sprite("sprites/2011x.jpg"              );
        Sprite buzzfeedSprite  = new Sprite("sprites/buzzfeed_1.png"         ); 
        Sprite connerSprite    = new Sprite("sprites/conner.png"             );
        Sprite vSprite         = new Sprite("sprites/cyberpunkguy.png"       );
        Sprite glam5Sprite     = new Sprite("sprites/Glam5.png"              );
        Sprite helloSprite     = new Sprite("sprites/helloneighbor.png"      );
        Sprite leonSprite      = new Sprite("sprites/Leon_Kennedy.jpg"       );
        Sprite lolbitSprite    = new Sprite("sprites/LOLBIT2.png"            );
        Sprite maikolSprite    = new Sprite("sprites/maikol.png"             );
        Sprite marisaSprite    = new Sprite("sprites/marisa.jpg"             );
        Sprite rodneySprite    = new Sprite("sprites/rodney.png"             );
        Sprite southSprite     = new Sprite("sprites/Southparker.png"        );
        Sprite spamtonSprite   = new Sprite("sprites/spamton.png"            );
        Sprite reimuSprite     = new Sprite("sprites/Th20Reimu.jpg"          );
        Sprite tutorialSprite  = new Sprite("sprites/tutorial_fight.png"     );
        Sprite willySprite     = new Sprite("sprites/William_applebottom.png");
        Sprite youtubeSprite   = new Sprite("sprites/YouTuber douche.jpg"    );

        //*     Sound files     *//
        ShortSoundPlayer bear5Scream = new ShortSoundPlayer("soundeffects/bear-5-scream.wav");

        //*     Character     *//
        bear5 bear5 = new bear5(100, 100, "House", 0);
        
        TextUtils.dialogue("\nWB Faster", "Hello. Play my game.exe.", TextUtils.fgColor.WBFASTERFG.getColor(), TextUtils.bgColor.WBFASTERBG.getColor());
        TextUtils.typewriterText("We finally got the funding to feed more underpaid workers so now they finished the rest of the game.");
        Thread.sleep(1000);
        TextUtils.typewriterText("\nAnd I got this in the totally legal and not laundered business of gambling! ");
        Thread.sleep(1000);
        TextUtils.typewriterText("\nSo now we have less scuffed gameplay and the full stoy actually may b prob don.");
        Thread.sleep(1000);
        TextUtils.typewriterText("\nepik press enter to continue lol,\n");
        Thread.sleep(1000);
        System.out.print("\033[5m>\033[0m");
        sc.nextLine();

        TextUtils.clear();
        System.out.println("░▒▓███████▓▒░░▒▓████████▓▒░░▒▓██████▓▒░░▒▓███████▓▒░░▒▓████████▓▒░");
        System.out.println("░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░      ░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░");
        System.out.println("░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░      ░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░");
        System.out.println("░▒▓███████▓▒░░▒▓██████▓▒░ ░▒▓████████▓▒░▒▓███████▓▒░░▒▓███████▓▒░");
        System.out.println("░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░      ░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░░▒▓█▓▒░      ░▒▓█▓▒░");
        System.out.println("░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░      ░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░░▒▓█▓▒░      ░▒▓█▓▒░");
        System.out.println("░▒▓███████▓▒░░▒▓████████▓▒░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░░▒▓█▓▒░▒▓███████▓▒░");

        sc.nextLine();

        System.out.println("░▒▓███████▓▒░░▒▓████████▓▒░▒▓████████▓▒░▒▓█▓▒░░▒▓█▓▒░▒▓███████▓▒░░▒▓███████▓▒░");
        System.out.println("░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░         ░▒▓█▓▒░   ░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░░▒▓█▓▒░");
        System.out.println("░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░         ░▒▓█▓▒░   ░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░░▒▓█▓▒░");
        System.out.println("░▒▓███████▓▒░░▒▓██████▓▒░    ░▒▓█▓▒░   ░▒▓█▓▒░░▒▓█▓▒░▒▓███████▓▒░░▒▓█▓▒░░▒▓█▓▒░");
        System.out.println("░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░         ░▒▓█▓▒░   ░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░░▒▓█▓▒░");      
        System.out.println("░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░         ░▒▓█▓▒░   ░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░░▒▓█▓▒░");   
        System.out.println(" ▒▓█▓▒░░▒▓█▓▒░▒▓████████▓▒░  ░▒▓█▓▒░    ░▒▓██████▓▒░░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░░▒▓█▓▒░");
        sc.nextLine();
        System.out.println("      ░▒▓████████▓▒░▒▓██████▓▒░       ");
        System.out.println("         ░▒▓█▓▒░  ░▒▓█▓▒░░▒▓█▓▒░         ");
        System.out.println("         ░▒▓█▓▒░  ░▒▓█▓▒░░▒▓█▓▒░         ");
        System.out.println("         ░▒▓█▓▒░  ░▒▓█▓▒░░▒▓█▓▒░         ");
        System.out.println("         ░▒▓█▓▒░  ░▒▓█▓▒░░▒▓█▓▒░         ");
        System.out.println("         ░▒▓█▓▒░  ░▒▓█▓▒░░▒▓█▓▒░         ");
        System.out.println("         ░▒▓█▓▒░   ░▒▓██████▓▒░             ");                
        sc.nextLine();
        System.out.println("     ░▒▓████████▓▒░▒▓█▓▒░░▒▓█▓▒░▒▓████████▓▒░");
        System.out.println("        ░▒▓█▓▒░   ░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░         ");    
        System.out.println("        ░▒▓█▓▒░   ░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░            "); 
        System.out.println("        ░▒▓█▓▒░   ░▒▓████████▓▒░▒▓██████▓▒░        ");
        System.out.println("        ░▒▓█▓▒░   ░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░             ");
        System.out.println("        ░▒▓█▓▒░   ░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░             ");
        System.out.println("        ░▒▓█▓▒░   ░▒▓█▓▒░░▒▓█▓▒░▒▓████████▓▒░      ");
        sc.nextLine();
        System.out.println("░▒▓███████▓▒░░▒▓█▓▒░▒▓████████▓▒░▒▓████████▓▒░░▒▓██████▓▒░░▒▓███████▓▒░░▒▓█▓▒░░▒▓██████▓▒░  ");
        System.out.println("░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░      ░▒▓█▓▒░      ░▒▓█▓▒░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░▒▓█▓▒░░▒▓█▓▒░ ");
        System.out.println("░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░    ░▒▓██▓▒░     ░▒▓██▓▒░░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░▒▓█▓▒░░▒▓█▓▒░ ");
        System.out.println("░▒▓███████▓▒░░▒▓█▓▒░  ░▒▓██▓▒░     ░▒▓██▓▒░  ░▒▓████████▓▒░▒▓███████▓▒░░▒▓█▓▒░▒▓████████▓▒░ ");
        System.out.println("░▒▓█▓▒░      ░▒▓█▓▒░░▒▓██▓▒░     ░▒▓██▓▒░    ░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░▒▓█▓▒░░▒▓█▓▒░ ");
        System.out.println("░▒▓█▓▒░      ░▒▓█▓▒░▒▓█▓▒░      ░▒▓█▓▒░      ░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░▒▓█▓▒░░▒▓█▓▒░ ");
        System.out.println("░▒▓█▓▒░      ░▒▓█▓▒░▒▓████████▓▒░▒▓████████▓▒░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░░▒▓█▓▒░▒▓█▓▒░▒▓█▓▒░░▒▓█▓▒░");
        sc.nextLine();
        
        TextUtils.clear();
        System.out.println("\033[1;3msChapter 1: Tron: Bear5 Betrayal\033[0m");

        sc.nextLine();
        TextUtils.clear();

        TextUtils.typewriterText("In the beautiful year of Cyberpunk: 2077, or whenever Security Breach takes place…\n[Bear5 walks into the pizzeria, excited to make some kids smile. He walks up to William Afton]\n");

        bear5Sprite.terminalOutput(10);
        TextUtils.dialogue("\nBear5", "Hor!", TextUtils.fgColor.BEAR5FG.getColor());
        sc.nextLine();
        TextUtils.clear();
        
        willySprite.terminalOutput(10);
        TextUtils.dialogue("\nWilliam Afton", "Finally yer here. Im texas because niche cant figure out how to type in a british accent .", TextUtils.fgColor.WILLYFG.getColor());
        sc.nextLine();
        TextUtils.clear();

        bear5Sprite.terminalOutput(10);
        TextUtils.dialogue("\nBear5", "Hor ok", TextUtils.fgColor.BEAR5FG.getColor());
        sc.nextLine();
        TextUtils.clear();

        willySprite.terminalOutput(10);
        TextUtils.dialogue("\nWilliam Adrian", "Anyway, I have a surprise for yew. Ya see we got yar on early retirement", TextUtils.fgColor.WILLYFG.getColor());
        sc.nextLine();
        TextUtils.clear();
        
        bear5Sprite.terminalOutput(10);
        TextUtils.dialogue("\nBear5", "لآثشق٥?", TextUtils.fgColor.BEAR5FG.getColor());
        sc.nextLine();
        TextUtils.clear();

        willySprite.terminalOutput(10);
        TextUtils.dialogue("\nWilly Applebottom", "Behold5, my beautiful investigation:\nGlamrockBear5 . Or Glam5 for short…", TextUtils.fgColor.WILLYFG.getColor());
        sc.nextLine();
        TextUtils.clear();
        
        glam5Sprite.terminalOutput();
        sc.nextLine();
        TextUtils.dialogue("Glam5", "yo", TextUtils.fgColor.GLAM5FG.getColor());
        sc.nextLine();
        TextUtils.clear();
        
        bear5Shocked.terminalOutput(30);
        TextUtils.dialogue("\nBear5", "Hor… :O( ?", TextUtils.fgColor.BEAR5FG.getColor());
        sc.nextLine();
        TextUtils.clear();
        
        willySprite.terminalOutput(10);
        TextUtils.dialogue("\nWilliam Aftie", "It was maikol’s idea. You see, we need  a bear5 that the kids can… “relate” to.", TextUtils.fgColor.WILLYFG.getColor());
        Thread.sleep(700);
        TextUtils.typewriterText("And by5 kids i mean kids who were born5 in the 70s because5 this is just blatantly david bowie5");
        sc.nextLine();
        TextUtils.clear();
        
        TextUtils.dialogue("\nBear5", "But im relatableHor", TextUtils.fgColor.BEAR5FG.getColor());
        bear5JumpSprite.terminalOutput(10);

        willySprite.terminalOutput(10);
        TextUtils.dialogue("\nWilliam", "No Im sorry No im nto haha", TextUtils.fgColor.WILLYFG.getColor());
        sc.nextLine();
        TextUtils.clear();
        
        bear5Shocked.terminalOutput(30);
        TextUtils.dialogue("\nBear5", "Hor….. hor?", TextUtils.fgColor.BEAR5FG.getColor());
        sc.nextLine();
        TextUtils.clear();
        
        willySprite.terminalOutput(10);
        TextUtils.dialogue("\nWilliam", "Yes, youre done, Bear5. Go enjoy retirmint", TextUtils.fgColor.WILLYFG.getColor());
        sc.nextLine();
        TextUtils.clear();

        bear5JumpSprite.terminalOutput();
        System.out.println();
        sc.nextLine();
        TextUtils.clear();
        
    } 
}
