import outpututils.*;
import combat.*;
import items.*;

import java.util.*;

import characters.*;

public class Game {
    public enum Ending { GOOD, BAD, SECRET, NORMAL }

    public enum MenuAction {
        INTERACT("Interact"),
        EXAMINE("Examine"),
        LOOK("Look Around"),
        MAP("Open Map"),
        INVENTORY("Look in Your Inventory"),
        MOVE("Move"),
        HELP("Input to Give Help for Commands");

        private final String label;

        MenuAction(String label){
            this.label = label;
        }

        public String label(){
            return label;
        }
    }

    private static final String PROMPT = "\033[5m>\033[0m ";

    private final bear5 player;
    private final int gamePath;
    private final Scanner sc;
    
    public Game(bear5 player, int path, Scanner in){
        this.player = player;
        this.gamePath = path;
        this.sc = in;
    }


    private MenuAction input() {
        while (true) {
            MenuAction choice = askAction();
            switch (choice) {
                case INTERACT -> {}
                case EXAMINE  -> {}
                case LOOK -> {}
                case MAP   -> {}
                case INVENTORY -> {inventory(); return null;}
                case MOVE -> {}
                case HELP -> {}
            }
        }
    }

    private int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            try {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException notANumber) {
                // fall through to the message below
            }
            System.out.println("Invalid input, try again.");
        }
    }

    private MenuAction askAction(){
        MenuAction[] actions = MenuAction.values();
        StringBuilder menu = new StringBuilder();

        for (int i = 0; i < actions.length; i++) {
            String entry = actions[i].label() + " (" + (i + 1) + ")";
            if (i > 0) {
                menu.append(" | ");
            }
            menu.append(entry);
        }
        System.out.println("\n" + menu);
        while (true){
            MenuAction choice = actions[readInt(PROMPT, 1, actions.length) - 1];
            return choice;
        }
    }

    private Ending checkEnd() {
        if (!player.isAlive()) return Ending.BAD;
        return null;
    }

    private void interact(){

    }

    private void inventory(){
        //for (int i = 0; i < player.getInventory().size(); i++){
        int i = 0;
        for (Map.Entry<String, Integer> item : player.getInventory().entrySet()) {
            Item value = ItemRegistry.get(item.getKey());
            System.out.println(String.format("%d. %s (Amount: %d)\n\033[1m%s\033[0m", i + 1, value.name(), item.getValue(), value.description()));
        };
    }
    

    public Ending run(){
        Sprite bear5Sprite     = new Sprite("sprites/bear5_sprite.png"       );
        Sprite bear5JumpSprite = new Sprite("sprites/Bear5_Jumpscare.png"    );
        Sprite bear5Shocked    = new Sprite("sprites/shocked5.jpeg"          );
        Sprite bear5Dead       = new Sprite("sprites/scrapped5.png"          );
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
        Sprite cousinSprite    = new Sprite("sprites/cousin.png"             );
        Sprite bonSprite      = new Sprite("sprites/bon5.png"               );

        Ending ending = checkEnd();
        while (ending == null){
            switch (gamePath){
                case 1:{ // Chasing after Michael
                    input();
                    break;
                }

                case 2:{ // Not chasing after Michael
                    break;
                }
            }
        }
        return ending;
    }
}
