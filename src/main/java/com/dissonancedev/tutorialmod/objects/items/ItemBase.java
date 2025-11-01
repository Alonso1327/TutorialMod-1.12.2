package com.dissonancedev.tutorialmod.objects.items;

import com.dissonancedev.tutorialmod.TutorialMod;
import com.dissonancedev.tutorialmod.init.ItemInit;
import com.dissonancedev.tutorialmod.proxy.ClientProxy;
import com.dissonancedev.tutorialmod.util.IHasModel;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;

public class ItemBase extends Item implements IHasModel
{
    public ItemBase(String name)
    {
        setUnlocalizedName(name);
        setRegistryName(name);
        setCreativeTab(CreativeTabs.MATERIALS);

        ItemInit.ITEMS.add(this);
    }

    @Override
    public void registerModels() {
        TutorialMod.proxy.registerItemRenderer(this, 0, "inventory");
    }
}
