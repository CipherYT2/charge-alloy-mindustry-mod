package example;

import arc.*;
import mindustry.world.blocks.production.*;
import mindustry.type.*;
import mindustry.mod.*;
import mindustry.world.blocks.defense.turrets.*;
import mindustry.content.*;
import mindustry.world.*;
import mindustry.graphics.*;
import mindustry.world.blocks.defense.*;
import mindustry.entities.bullet.*;
import arc.graphics.*;
import mindustry.world.draw.*;





public class ModBlocks{
    public static GenericCrafter alloySmelter;
    public static Wall chargedWall;
    public static ItemTurret chargedTurret;


    public static void load(){
        alloySmelter = new GenericCrafter("charged-alloy-smelter"){{
            drawer = new DrawMulti(new DrawDefault(), new DrawFlame(Color.valueOf("f3e979")));
            outputItem = new ItemStack(ModItems.chargedAlloy, 1);
                consumeItems(ItemStack.with(Items.surgeAlloy, 1, Items.plastanium, 1, Items.pyratite, 2, Items.silicon, 2));
                consumePower(480f/60f);
                craftTime = 90f;
                craftEffect = Fx.smeltsmoke;
            requirements(Category.crafting, ItemStack.with(Items.silicon, 80, Items.surgeAlloy, 40, Items.plastanium, 50));
            health = 620;
            size = 3;
            }};


        chargedWall = new Wall("charged-wall"){{
            requirements(Category.defense, ItemStack.with(ModItems.chargedAlloy, 6));
            size = 2;
            health = 3200;
            lightningChance = 0.5f;
            lightningDamage = 45f;
            lightningColor = Pal.surge;
        }};

        chargedTurret = new ItemTurret("charged-turret"){{
            requirements(Category.turret, ItemStack.with(ModItems.chargedAlloy, 45, Items.plastanium, 80, Items.surgeAlloy, 50, Items.copper, 120, Items.metaglass, 80, Items.lead, 30, Items.phaseFabric, 10));
            size = 3;
            health = 18000;
            range = 280f;
            reload = 10f;
            rotateSpeed = 4f;
            ammo(
                ModItems.chargedAlloy, new BasicBulletType(8f, 160f){{
                    lifetime = 35f;
                    width = 12f;
                    height = 16f;
                    frontColor = Color.white;
                    backColor = Pal.surge;
                    lightning = 3;
                    lightningLength = 10;
                    lightningDamage = 30f;
                    lightningColor = Pal.surge;
                }}
            );
        }};
    }
}
