import java.util.*;
import characters.*;
import combat.*;
import combat.Battle.Target;
import combat.gimmicks.NoEscape;
import combat.gimmicks.SealedSkills;
import items.Item;
import items.ItemRegistry;
import outpututils.*;
import outpututils.TextUtils.bgColor;
import outpututils.TextUtils.fgColor;

public class Runner {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws java.io.IOException, java.lang.InterruptedException, IllegalArgumentException{
        //*     Sprites     *//
        Sprite bear5Sprite     = new Sprite("sprites/bear5_sprite.png"       );
        Sprite bear5JumpSprite = new Sprite("sprites/Bear5_Jumpscare.png"    );
        Sprite bear5Shocked    = new Sprite("sprites/shocked5.jpeg"          );
        Sprite bear5Dead       = new Sprite("sprites/scrapped5.png"          );
        Sprite bear5OccuSprite = new Sprite("sprites/bear5_occupation.png"   );
        Sprite buzzfeedSprite  = new Sprite("sprites/buzzfeed_1.png"         ); 
        Sprite glam5Sprite     = new Sprite("sprites/Glam5.png"              );
        Sprite tutorialSprite  = new Sprite("sprites/tutorial_fight.png"     );
        Sprite willySprite     = new Sprite("sprites/William_applebottom.png");
        Sprite cousinSprite    = new Sprite("sprites/cousin.png"             );
        Sprite bonSprite      = new Sprite("sprites/bon5.png"               );

        //*     Sound files     *//
        ShortSoundPlayer bear5Scream = new ShortSoundPlayer("soundeffects/bear-5-scream.wav");

        //*     Character     *//
        bear5 bear5 = new bear5(100, 100, "House", 0, 0, 55);
        Enemy dndParty = new Enemy(new EnemyType("TutorialEnemy", "DNDParty", 100, 15));

        Skill lunge = new Skill("lunge", "Lunge", "FNAF Jumpscare your enemies\n\033[1mDeal 30 damage at the cost of 25 power\033[0m\n", 25,
            battle -> battle.damageEnemy(30, DamageSource.SKILL));

        Skill wallBuster = new Skill("wall_buster", "Wall Buster", "Throw yourself into your enemies, the same way you did to that wall\n\033[1mDeal 35 damage at the cost of 15 power, with 5 to 10 points of blowback, walls hurt afterall\033[0m\n", 15,
            battle -> {
                battle.damageEnemy(35, DamageSource.SKILL);
                battle.damagePlayer(5 + battle.rng().nextInt(6));   // recoil
            });

        Skill teleport = new Skill("teleport", "Teleport", "Teleport to a different side of the battlefield, using 50 power, however your enemies need to take time to get to you\n\033[1mPrevents all incoming damage from enemies for this turn and the next, but disables all skills after use ever other round\033[0m\n", 50, 
        battle -> {battle.addPlayerBuff("Enemies must reach you", Battle.BuffType.DEFENSE, 1, 2, Target.PLAYER); battle.addGimmick(new SealedSkills(2));});
        
        Skill enhancedSpeed = new Skill("enhanced_speed", "Enhanced Speed", "Speed up and deal damage over time to your enemies\n\033[1mDeal 5 over 3 turns at the cost of 15 power\033[0m\n", 15, 
        battle -> { battle.addPlayerBuff("Enhanced Speed", Battle.BuffType.DAMAGE_OVER_TIME, 5, 3, Target.ENEMY);});


        SkillRegistry.register(lunge);        
        SkillRegistry.register(wallBuster);
        SkillRegistry.register(enhancedSpeed);
        SkillRegistry.register(teleport);

        bear5.learnMove("lunge");             
        bear5.learnMove("wall_buster");
        /*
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

        System.out.print("\033[5m>\033[0m");
        sc.nextLine();
        TextUtils.clear();

        TextUtils.typewriterText("In the beautiful year of Cyberpunk: 2077, or whenever Security Breach takes place…\n[Bear5 walks into the pizzeria, excited to make some kids smile. He walks up to William Afton]\n");

        bear5Sprite.terminalOutput(10);
        TextUtils.dialogue("\nBear5", "Hor!", TextUtils.fgColor.BEAR5FG.getColor());
        System.out.print("\033[5m>\033[0m");
        sc.nextLine();
        TextUtils.clear();
        
        willySprite.terminalOutput(10);
        TextUtils.dialogue("\nWilliam Afton", "Finally yer here. Im texas because niche cant figure out how to type in a british accent .", TextUtils.fgColor.WILLYFG.getColor());
        System.out.print("\033[5m>\033[0m");
        sc.nextLine();
        TextUtils.clear();

        bear5Sprite.terminalOutput(10);
        TextUtils.dialogue("\nBear5", "Hor ok", TextUtils.fgColor.BEAR5FG.getColor());
        System.out.print("\033[5m>\033[0m");
        sc.nextLine();
        TextUtils.clear();

        willySprite.terminalOutput(10);
        TextUtils.dialogue("\nWilliam Adrian", "Anyway, I have a surprise for yew. Ya see we got yar on early retirement", TextUtils.fgColor.WILLYFG.getColor());
        System.out.print("\033[5m>\033[0m");
        sc.nextLine();
        TextUtils.clear();
        
        bear5Sprite.terminalOutput(10);
        TextUtils.dialogue("\nBear5", "لآثشق٥?", TextUtils.fgColor.BEAR5FG.getColor());
        System.out.print("\033[5m>\033[0m");
        sc.nextLine();
        TextUtils.clear();

        willySprite.terminalOutput(10);
        TextUtils.dialogue("\nWilly Applebottom", "Behold5, my beautiful investigation:\nGlamrockBear5 . Or Glam5 for short…", TextUtils.fgColor.WILLYFG.getColor());
        System.out.print("\033[5m>\033[0m");
        sc.nextLine();
        TextUtils.clear();
        
        glam5Sprite.terminalOutput();
        System.out.print("\033[5m>\033[0m");
        sc.nextLine();
        TextUtils.dialogue("Glam5", "yo", TextUtils.fgColor.GLAM5FG.getColor());
        System.out.print("\033[5m>\033[0m");
        sc.nextLine();
        TextUtils.clear();
        
        bear5Shocked.terminalOutput(30);
        TextUtils.dialogue("\nBear5", "Hor… :O( ?", TextUtils.fgColor.BEAR5FG.getColor());
        System.out.print("\033[5m>\033[0m");
        sc.nextLine();
        TextUtils.clear();
        
        willySprite.terminalOutput(10);
        TextUtils.dialogue("\nWilliam Aftie", "It was maikol’s idea. You see, we need  a bear5 that the kids can… “relate” to.", TextUtils.fgColor.WILLYFG.getColor());
        Thread.sleep(700);
        TextUtils.typewriterText("And by5 kids i mean kids who were born5 in the 70s because5 this is just blatantly david bowie5\n");
        System.out.print("\033[5m>\033[0m");
        sc.nextLine();
        TextUtils.clear();
        
        TextUtils.dialogue("\nBear5", "But im relatableHor", TextUtils.fgColor.BEAR5FG.getColor());
        bear5JumpSprite.terminalOutput(10);
        System.out.print("\033[5m>\033[0m");
        sc.nextLine();
        TextUtils.clear();

        willySprite.terminalOutput(10);
        TextUtils.dialogue("\nWilliam", "No Im sorry No im nto haha", TextUtils.fgColor.WILLYFG.getColor());
        System.out.print("\033[5m>\033[0m");
        sc.nextLine();
        TextUtils.clear();
        
        bear5Shocked.terminalOutput(30);
        TextUtils.dialogue("\nBear5", "Hor… hor?", TextUtils.fgColor.BEAR5FG.getColor());
        System.out.print("\033[5m>\033[0m");
        sc.nextLine();
        TextUtils.clear();
        
        willySprite.terminalOutput(10);
        TextUtils.dialogue("\nWilliam", "Yes, youre done, Bear5. Go enjoy retirmint", TextUtils.fgColor.WILLYFG.getColor());
        System.out.print("\033[5m>\033[0m");
        sc.nextLine();
        TextUtils.clear();
    
        bear5JumpSprite.terminalOutput(50);
        bear5Scream.playAsync();
        
        System.out.print("\033[1;3msChapter 2: \033[0m");
        Thread.sleep(500);
        TextUtils.typewriterText("\033[1;3m2 Bear5 2 Bear5\033[0m\n", 150);
        System.out.print("\033[5m>\033[0m");
        sc.nextLine();
        TextUtils.clear();
        
        TextUtils.typewriterText("Bear5 is all alone, out on the streets of Detroit, Michigan.\nHe’s become absolutely absorbed in his misery, and cannot find a singular human with the empathy to comfort him.\nInstead, he seeks stolas with his friend, Glamrock Bonnie\n");
        TextUtils.typewriterText("\nWhilst walking towards Glamrock Bonnie, Bear5 notices a strange mural on a brick wall nearby...\n");
        bear5.setLocation("Detroit");
        System.out.print("\033[5m>\033[0m");
        sc.nextLine();
        TextUtils.clear();
        
        cousinSprite.terminalOutput();
        TextUtils.typewriterText("How do you respond to this?\n");
        System.out.print("Say nothing and keep walking (1) | Punch the wall in anger (2) | Admire the political message and greater undertones of the murals message (3)\n\033[5m> \033[0m");
        
        int response = sc.nextInt();
        sc.nextLine();
        switch (response){
            case 1:
                {
                    TextUtils.typewriterText("You decide to ignore the mural, pretending like it doesn't exist.\n");
                    System.out.print("\033[5m>\033[0m");
                    sc.nextLine();
                    TextUtils.clear();

                    bonSprite.terminalOutput(10);
                    TextUtils.dialogue("\nGlamrock Bonnie", "Hey bear5, whats up twinjamin?", TextUtils.fgColor.BONNIEFG.getColor());
                    System.out.print("\033[5m>\033[0m");
                    sc.nextLine();
                    TextUtils.clear();

                    bear5Sprite.terminalOutput(10);
                    TextUtils.dialogue("\nBear5", "Hor hor.. :'(", TextUtils.fgColor.BEAR5FG.getColor());
                    System.out.print("\033[5m>\033[0m");
                    sc.nextLine();
                    TextUtils.clear();
                    break;
                }
            case 2:
                {
                    TextUtils.typewriterText("The mural fills you with an unexplained urge to destroy it.\n");
                    TextUtils.typewriterText("I mean, in all honesty...good riddance.\nYou shout out with all your strength at the horrific afront to all things good in this world and slam yourself into the wall\n");
                    System.out.print("\033[5m>\033[0m");
                    sc.nextLine();
                    TextUtils.clear();

                    bear5JumpSprite.terminalOutput(10);
                    TextUtils.dialogue("\nBear5", "HOR!!", TextUtils.fgColor.BEAR5FG.getColor());
                    System.out.print("\033[5m>\033[0m");
                    sc.nextLine();
                    TextUtils.clear();
                    
                    bonSprite.terminalOutput(10);
                    TextUtils.dialogue("\nGlamrock Bonnie", "Oh hey Bear5", TextUtils.fgColor.BONNIEFG.getColor());
                    Thread.sleep(500);
                    TextUtils.typewriterText("HOLY SHIT BRO YOU GOOD???\n", 30);
                    System.out.print("\033[5m>\033[0m");
                    sc.nextLine();
                    TextUtils.clear();

                    bear5Dead.terminalOutput(10);
                    TextUtils.dialogue("\nBear5", "Hor...hor hor", TextUtils.fgColor.BEAR5FG.getColor());
                    System.out.print("\033[5m>\033[0m");
                    sc.nextLine();
                    TextUtils.clear();

                    bonSprite.terminalOutput(10);
                    TextUtils.dialogue("\nGlamrock Bonnie", "Yeah, but that doesn't mean you go THROW YOURSELF INTO A WALL", TextUtils.fgColor.BONNIEFG.getColor());
                    System.out.print("\033[5m>\033[0m");
                    sc.nextLine();
                    TextUtils.clear();
                    
                    bear5Sprite.terminalOutput(10);
                    TextUtils.dialogue("\nBear5", "Hor but it was awesomehor", TextUtils.fgColor.BEAR5FG.getColor());
                    System.out.print("\033[5m>\033[0m");
                    sc.nextLine();
                    TextUtils.clear();

                    bonSprite.terminalOutput(10);
                    TextUtils.dialogue("\nGlamrock Bonnie", "I guess...but you good twincess?", TextUtils.fgColor.BONNIEFG.getColor());
                    System.out.print("\033[5m>\033[0m");
                    sc.nextLine();
                    TextUtils.clear();

                    bear5Sprite.terminalOutput(10);
                    TextUtils.dialogue("\nBear5", "Nor :'(", TextUtils.fgColor.BEAR5FG.getColor());
                    System.out.print("\033[5m>\033[0m");
                    sc.nextLine();
                    TextUtils.clear();
                    
                    TextUtils.typewriterText("\033[1mYou end up hurting yourself in the crash.\033[0m\n");
                    TextUtils.typewriterText("\033[1;2;3mYou end up losing 15 HP from the dents and injuries you received...\033[0m\n");
                    Thread.sleep(500);
                    TextUtils.typewriterText("\033[1;2;3mBut, you learn from your mistakes and gain 50 XP\033[0m\n");
                    System.out.print("\033[5m>\033[0m");
                    sc.nextLine();
                    TextUtils.clear();
                    bear5.takeDamage(15);
                    bear5.addXP(50);
                    break;
                }
            case 3:
                {
                    TextUtils.typewriterText("You ponder the deeper meaning of such a profound mural.\n");
                    TextUtils.typewriterText("Its message, one of longing and of tragic lust deeply pulls on your circuitry.\n");
                    TextUtils.typewriterText("You wonder who could've created such a deeply touching piece of work.\n");
                    TextUtils.typewriterText("Glamrock Bonnie comes over soon after, joining you at your side.\n");
                    sc.nextLine();
                    TextUtils.clear();

                    bonSprite.terminalOutput(10);
                    TextUtils.dialogue("\nGlamrock Bonnie", "What the FUCK are you looking at bro", TextUtils.fgColor.BONNIEFG.getColor());
                    System.out.print("\033[5m>\033[0m");
                    sc.nextLine();
                    TextUtils.clear();
                    
                    bear5Shocked.terminalOutput(30);
                    TextUtils.dialogue("\nBear5", "ts means something to mehor hor", TextUtils.fgColor.BEAR5FG.getColor());
                    System.out.print("\033[5m>\033[0m");
                    sc.nextLine();
                    TextUtils.clear();

                    bonSprite.terminalOutput(10);
                    TextUtils.dialogue("\nGlamrock Bonnie", "Dawg. This is the biggest piece of dogshit I've ever seen", TextUtils.fgColor.BONNIEFG.getColor());
                    System.out.print("\033[5m>\033[0m");
                    sc.nextLine();
                    TextUtils.clear();

                    bear5Sprite.terminalOutput(10);
                    TextUtils.dialogue("\nBear5", "hor hor fuck yor", TextUtils.fgColor.BEAR5FG.getColor());
                    System.out.print("\033[5m>\033[0m");
                    sc.nextLine();
                    TextUtils.clear();

                    bonSprite.terminalOutput(10);
                    TextUtils.dialogue("\nGlamrock Bonnie", "Whatever bro. What the hell happened that made you like...yknow...interested in this", TextUtils.fgColor.BONNIEFG.getColor());
                    System.out.print("\033[5m>\033[0m");
                    sc.nextLine();
                    TextUtils.clear();

                    bear5Sprite.terminalOutput(10);
                    TextUtils.dialogue("\nBear5", "Hor...:(", TextUtils.fgColor.BEAR5FG.getColor());
                    System.out.print("\033[5m>\033[0m");
                    sc.nextLine();
                    TextUtils.clear();
                    break;
                }
            default:
                {
                    TextUtils.typewriterText("I hate you so fucking much.\n");
                    TextUtils.typewriterText("Like just for doing that shit, Im gonna brick your game before you even got to the actual gameplay.\n");
                    TextUtils.typewriterText("Fuck you.\n");
                    throw new IllegalArgumentException(TextUtils.colorizeString("Fuck you, stupid bitch.", 255,0,0));
                }
        }
        
        buzzfeedSprite.terminalOutput(30);
        TextUtils.dialogue("\nGlamrock Bonnie", "hey, its ok bear5. They abandoned me too.", TextUtils.fgColor.BONNIEFG.getColor());
        System.out.print("\033[5m>\033[0m");
        sc.nextLine();
        TextUtils.dialogue("\nBear5", "hor...", TextUtils.fgColor.BEAR5FG.getColor());
        System.out.print("\033[5m>\033[0m");
        sc.nextLine();
        TextUtils.dialogue("\nGlamrock Bonnie", "It’s not fair, I know. Is there anything I can do to get your mind off things~?", TextUtils.fgColor.BONNIEFG.getColor());
        System.out.print("\033[5m>\033[0m");
        sc.nextLine();
        TextUtils.dialogue("\nBear5","hor hro Michael hor hor hro Hor Henry Jackson hor", TextUtils.fgColor.BEAR5FG.getColor());
        System.out.print("\033[5m>\033[0m");
        sc.nextLine();
        TextUtils.clear();

        bonSprite.terminalOutput(10);
        TextUtils.dialogue("\nGlamrock Bonnie", "I’m sure Michael just meant the best, Bear5.\nAlso I’ve no opinions on henry jackson what are you talking about", TextUtils.fgColor.BONNIEFG.getColor());
        System.out.print("\033[5m>\033[0m");
        sc.nextLine();
        TextUtils.clear();

        bear5Sprite.terminalOutput(10);
        TextUtils.dialogue("\nBear5", "HOR", TextUtils.fgColor.BEAR5FG.getColor());
        System.out.print("\033[5m>\033[0m");
        sc.nextLine();
        TextUtils.clear();

        bonSprite.terminalOutput(10);
        TextUtils.dialogue("\nGlamrock Bonnie", "there there little buddy", TextUtils.fgColor.BONNIEFG.getColor());
        System.out.print("\033[5m>\033[0m");
        sc.nextLine();
        
        TextUtils.typewriterText("\033[1;3m[Suddenly, a DND party appears]\033[0m\n");
        System.out.print("\033[5m>\033[0m");
        sc.nextLine();
        TextUtils.clear();

        tutorialSprite.terminalOutput(40);

        TextUtils.dialogue("\nBranislav", "GET THAT BEAR WE NEED FOOD\n", TextUtils.fgColor.BRANISLAVFG.getColor(), TextUtils.bgColor.BRANISLAVBG.getColor());
        TextUtils.dialogue("Kai", "i touch fish", TextUtils.fgColor.KAIFG.getColor(), TextUtils.bgColor.KAIBG.getColor());
        System.out.print("\033[5m>\033[0m");
        sc.nextLine();
        TextUtils.clear();

        bear5Shocked.terminalOutput(30);
        TextUtils.dialogue("\nBear5", "Hor?!", TextUtils.fgColor.BEAR5FG.getColor());
        
        TextUtils.typewriterText("\n\033[1;3mThinking on your feet you decide to:\033[0m");
        System.out.print("\nRun Away (1)"); 
        Thread.sleep(1500);
        System.out.print("\nFight them (2)"); 
        Thread.sleep(1500); 
        System.out.print("\nExplain how you eat concrete and its nutritional benefits (3)\n");
        
        System.out.print("\033[5m>\033[0m ");
        int action = sc.nextInt();
        TextUtils.clear();

        switch (action){
            case 1:{
                TextUtils.typewriterText("You attempt to flee, but then time stops.");
                TextUtils.typewriterText("\nYou look up, your eyes freezing in fear on the visage infront of you.\n");
                Thread.sleep(1500);
                TextUtils.dialogue("\nWB \"Game Master\" Faster", "Looks like you tried escaping, like a FATTY. Did you seriously think you could escape MY game?", TextUtils.fgColor.WBFASTERFG.getColor(), TextUtils.bgColor.WBFASTERBG.getColor());
                Thread.sleep(1500);
                TextUtils.dialogue("\nCB \"Game Master\" Faster", "MY TUTORIAL FIGHT????", TextUtils.fgColor.GAME.getColor(), TextUtils.bgColor.WBFASTERBG.getColor());
                Thread.sleep(1500);
                TextUtils.dialogue("\nC \"Game Master\" B", "You disgust me.", TextUtils.fgColor.GAME.getColor(), TextUtils.bgColor.GAME.getColor());
                Thread.sleep(1500);
                throw new InterruptedException(TextUtils.colorizeString("Come back when you actually feel like playing the game.", TextUtils.fgColor.GAME.getColor()));
            }
            case 2: {
                sc.nextLine();

                Battle battle = new Battle(bear5, dndParty, sc);
                battle.addGimmick(new NoEscape());
                
                switch (battle.run()) {
                    case LOSE -> {
                        TextUtils.clear();
                        bear5Dead.terminalOutput();
                        TextUtils.dialogue("\nWB Faster", "Looks like you died, like a FATTY. Adopted FATTY. Fatty fatty, no parents </3", TextUtils.fgColor.WBFASTERFG.getColor(), TextUtils.bgColor.WBFASTERBG.getColor());
                        return;
                    }
                    case FLED -> {}
                    case WIN  -> {
                        TextUtils.typewriterText("\nYou beat the " + TextUtils.colorizeString(dndParty.getName() + "\n", 255,0,0));
                        System.out.print("\033[5m>\033[0m ");
                        sc.nextLine();
                        TextUtils.clear();
                        TextUtils.typewriterText("\nWow, you beat the shit out of those guys\n");
                        TextUtils.typewriterText("I really wasn't expecting you to do them like that, shit...\n");
                        TextUtils.typewriterText("\033[2;3mYou gain 150XP because of your expert murdering skills\033[0m\n");
                        TextUtils.typewriterText("\033[2;3mYou also loot their \"corpses\" and find 500G on them\033[0m\n");
                        bear5.addMoney(500); 
                        bear5.addXP(150); 
                        System.out.print("\033[5m>\033[0m ");
                        sc.nextLine();
                        TextUtils.clear();
                        bonSprite.terminalOutput(10);
                        TextUtils.dialogue("\nGlamrock Bonnie", "Woah bear5, where'd you learn how to fight?", TextUtils.fgColor.BONNIEFG.getColor());
                        System.out.print("\033[5m>\033[0m ");
                        sc.nextLine();
                        TextUtils.clear();
                        bear5OccuSprite.terminalOutput(30);
                        bear5.learnMove("teleport");
                        bear5.learnMove("enhanced_speed");
                        TextUtils.dialogue("\nGlamrock Bonnie","\nOh yeah sure ok\nDude im sorry you got attacked that’s like not ok", TextUtils.fgColor.BONNIEFG.getColor());
                        System.out.print("\033[5m>\033[0m ");
                        sc.nextLine();
                        TextUtils.clear();
                    }
                }
                break;
            }

            case 3:{
                sc.nextLine();
                TextUtils.typewriterText("You attempt to reason with them, explaining how eating concrete actually is MORE beneficial\n");
                System.out.print("\033[5m>\033[0m ");
                sc.nextLine();
                tutorialSprite.terminalOutput();
                TextUtils.dialogue("\nBranislav", "WHAT? I NEVER KNEW CONCRETE HAS SUCH MANY MINERALS", fgColor.BRANISLAVFG.getColor(), bgColor.BRANISLAVBG.getColor());
                TextUtils.dialogue("Kai", "i wanna touch fish~", TextUtils.fgColor.KAIFG.getColor(), TextUtils.bgColor.KAIBG.getColor());
                System.out.print("\033[5m>\033[0m ");
                sc.nextLine();
                TextUtils.clear();
                TextUtils.typewriterText("You sneak past, handing them your supply of ~\033[1;3mconcrete\033[0m~ so they can snack on it\n");
                TextUtils.typewriterText("\033[2;3mYou gain 50XP because of your expert negotiation\033[0m\n");
                bear5.addXP(50);
                System.out.print("\033[5m>\033[0m ");
                sc.nextLine();
                TextUtils.clear();
                bonSprite.terminalOutput(10);
                TextUtils.dialogue("\nGlamrock Bonnie", "Woah bear5, do you even know how to fight?", TextUtils.fgColor.BONNIEFG.getColor());
                System.out.print("\033[5m>\033[0m ");
                sc.nextLine();
                TextUtils.clear();
                bear5OccuSprite.terminalOutput(30);
                bear5.learnMove("teleport");
                bear5.learnMove("enhanced_speed");
                TextUtils.dialogue("\nGlamrock Bonnie","\nOh yeah sure ok\nDude im sorry you almost got attacked that’s like not ok", TextUtils.fgColor.BONNIEFG.getColor());
                System.out.print("\033[5m>\033[0m ");
                sc.nextLine();
                TextUtils.clear();
                break;
            }
        }

        bear5Sprite.terminalOutput(10);
        TextUtils.dialogue("\nBear5", "Hor hor hor", TextUtils.fgColor.BEAR5FG.getColor());
        System.out.print("\033[5m>\033[0m ");
        sc.nextLine();
        TextUtils.clear();

        bonSprite.terminalOutput(10);
        TextUtils.dialogue("\nGlamrock Bonnie", "yeah. Its a sad world", TextUtils.fgColor.BONNIEFG.getColor());
        System.out.print("\033[5m>\033[0m ");
        sc.nextLine();
        TextUtils.clear();

        bear5Sprite.terminalOutput(10);
        TextUtils.dialogue("\nBear5", "hor....", TextUtils.fgColor.BEAR5FG.getColor());
        System.out.print("\033[5m>\033[0m ");
        sc.nextLine();
        TextUtils.clear();

        bonSprite.terminalOutput(10);
        TextUtils.dialogue("\nGlamrock Bonnie", "what", TextUtils.fgColor.BONNIEFG.getColor());
        System.out.print("\033[5m>\033[0m ");
        sc.nextLine();
        TextUtils.clear();
        
        bear5Sprite.terminalOutput(10);
        TextUtils.dialogue("\nBear5", "hor hor michael", TextUtils.fgColor.BEAR5FG.getColor());
        System.out.print("\033[5m>\033[0m ");
        sc.nextLine();
        TextUtils.clear();

        bonSprite.terminalOutput(10);
        TextUtils.dialogue("\nGlamrock Bonnie", "No you can’t go after Michael that’s wrong!", TextUtils.fgColor.BONNIEFG.getColor());
        System.out.print("\033[5m>\033[0m ");
        sc.nextLine();
        TextUtils.clear();

        bear5JumpSprite.terminalOutput(10);
        TextUtils.dialogue("\nBear5", "hor >:(", TextUtils.fgColor.BEAR5FG.getColor());
        System.out.print("\033[5m>\033[0m ");
        sc.nextLine();
        TextUtils.clear();
        
        bonSprite.terminalOutput(10);
        TextUtils.dialogue("\nGlamrock Bonnie", "No bear5 he just wanted to help the kids! Think of the kids!", TextUtils.fgColor.BONNIEFG.getColor());
        System.out.print("\033[5m>\033[0m ");
        sc.nextLine();
        TextUtils.clear();

        bear5Dead.terminalOutput(10);
        TextUtils.dialogue("\nBear5", "imnot gonna think of kids", TextUtils.fgColor.BEAR5FG.getColor());
        System.out.println("--------------");
        TextUtils.typewriterText(String.format("Bear5: %s\nPoliticians: %s\nYoutubers: %s\n", TextUtils.colorizeString("1", 0,255,0), TextUtils.colorizeString("0", 0,0,0), TextUtils.colorizeString("0", 0,0,0)));
        System.out.println("--------------");
        System.out.print("\033[5m>\033[0m ");
        sc.nextLine();
        TextUtils.clear();

        bonSprite.terminalOutput(10);
        TextUtils.dialogue("\nGlamrock Bonnie", "oh #fairs", TextUtils.fgColor.BONNIEFG.getColor());
        System.out.print("\033[5m>\033[0m ");
        sc.nextLine();
        TextUtils.clear();
        
        TextUtils.dialogue("\nC \"Game Master\" B", "You have an incredibly important choice to make.", TextUtils.fgColor.GAME.getColor(), TextUtils.bgColor.GAME.getColor());
        TextUtils.dialogue("\nC \"Game Master\" B", "Like, life changingly important.", TextUtils.fgColor.GAME.getColor(), TextUtils.bgColor.GAME.getColor());
        TextUtils.dialogue("\nC \"Game Master\" B", "Will you chase after Michael Afternoon?. (Yes -> 1 | No -> 2)", TextUtils.fgColor.GAME.getColor(), TextUtils.bgColor.GAME.getColor());
        System.out.print("\033[5m>\033[0m ");
        */
        int response = sc.nextInt();
        sc.nextLine();
        TextUtils.dialogue("\nC \"Game Master\" B", "So be it.", TextUtils.fgColor.GAME.getColor(), TextUtils.bgColor.GAME.getColor());
        System.out.print("\033[5m>\033[0m ");
        sc.nextLine();
        TextUtils.clear();
        
        Item test = new Item("test_item", "Test", "A test item to check for inventory usability", false, null);
        ItemRegistry.register(test);
        bear5.addToInventory(test);

        Game mainGame = new Game(bear5, response, sc);
        switch (mainGame.run()){
            case GOOD -> {}
            case BAD -> {}
            case SECRET -> {}
            case NORMAL -> {}
        }

        

        

    } 
}
