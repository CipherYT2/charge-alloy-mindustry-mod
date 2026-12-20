package example;

import arc.*;
import arc.util.*;
import mindustry.mod.*;

public class ExampleJavaMod extends Mod{


    @Override
    public void loadContent(){
        ModItems.load();
        ModBlocks.load();
        ModUnits.load();
        Log.info("Loading some example content.");
    }

}
