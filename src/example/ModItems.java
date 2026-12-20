package example;

import arc.graphics.*;
import mindustry.content.*;
import mindustry.type.*;
import mindustry.world.*;
import mindustry.world.blocks.production.*;
import mindustry.world.blocks.defense.*;
import mindustry.world.blocks.defense.*;
import mindustry.world.blocks.defense.turrets.*;

public class ModItems{
    public static Item chargedAlloy;
    public static void load(){
        chargedAlloy = new Item("charged-alloy", Color.valueOf("f3b851))")){{
            explosiveness = 1.8f;
            flammability = 0.8f;
            radioactivity = 5f;
            cost = 1.5f;
        }};

    }
}
