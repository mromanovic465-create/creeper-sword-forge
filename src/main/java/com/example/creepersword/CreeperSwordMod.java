package com.example.creepersword;

import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod("creepersword")
public class CreeperSwordMod {

    public static final DeferredRegister<Item> ITEMS =
        DeferredRegister.create(ForgeRegistries.ITEMS, "creepersword");

    public static final RegistryObject<Item> CREEPER_SWORD = ITEMS.register(
        "creeper_sword",
        () -> new CreeperSwordItem(new Item.Properties()
            .group(ItemGroup.COMBAT)
            .maxStackSize(1))
    );

    public CreeperSwordMod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        ITEMS.register(modEventBus);
    }
}
