package example;

import arc.*;
import arc.graphics.*;
import mindustry.world.blocks.units.*;
import mindustry.entities.bullet.*;
import mindustry.graphics.*;
import mindustry.content.*;
import mindustry.type.*;
import mindustry.gen.*;
import mindustry.entities.abilities.ShieldRegenFieldAbility;

public class ModUnits{
    public static UnitType chargedBomber;

    public static void load(){
        chargedBomber = new UnitType("charged-bomber"){{
            abilities.add(new ShieldRegenFieldAbility(
                200f,  // amount: shield restored per pulse
                600f,  // max: maximum personal shield HP
                180f,  // reload: ticks between pulses (60 ticks = 1 second)
                40f    // range: radius in world units (40f = 5 tiles)
            ));
            constructor = UnitEntity::create;
            flying = true;
            speed = 4.2f;
            health = 850;
            hitSize = 11f;
            crashDamageMultiplier = 3f;
            weapons.add(new Weapon(){{
                range = 24f;
                reload = 10f;
                shootOnDeath = true;
                mirror = false;
                x = 0f;
                y = 0f;
                bullet = new BombBulletType(500f, 300f){{
                    killShooter = true;
                    instantDisappear = true;
                    splashDamage = 1400f;
                    splashDamageRadius = 100f;
                    hitEffect = Fx.coreExplosion;
                    lightning = 10;
                    lightningLength = 12;
                    lightningDamage = 150f;
                    lightningColor = Pal.surge;
                    incendAmount = 6;
                    status = StatusEffects.shocked;
                }};

            }});
        }};
        ((UnitFactory)Blocks.airFactory).plans.add(
            new UnitFactory.UnitPlan(
                chargedBomber,
                60f * 20f,
                ItemStack.with(Items.silicon, 35, ModItems.chargedAlloy, 15, Items.surgeAlloy, 30, Items.blastCompound, 5, Items.copper, 40, Items.metaglass, 30)
            )
        );
    }
}
