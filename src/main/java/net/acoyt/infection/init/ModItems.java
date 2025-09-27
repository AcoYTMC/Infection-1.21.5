package net.acoyt.infection.init;

import net.acoyt.acornlib.impl.component.SweepParticleComponent;
import net.acoyt.acornlib.impl.index.AcornComponents;
import net.acoyt.infection.Infection;
import net.acoyt.infection.item.GloriousEvolutionItem;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.BlocksAttacksComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.Items;
import net.minecraft.item.ToolMaterial;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.DamageTypeTags;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;

import static net.acoyt.acornlib.api.util.ItemUtils.modifyItemNameColor;

public interface ModItems {
    Item GLORIOUS_EVOLUTION = create(
            "glorious_evolution",
            GloriousEvolutionItem::new,
            new Item.Settings()
                    .component(
                            AcornComponents.SWEEP_PARTICLE,
                            new SweepParticleComponent(
                                    0x063543,
                                    0x061f22
                            )
                    )
                    .component(
                            DataComponentTypes.BLOCKS_ATTACKS,
                            new BlocksAttacksComponent(
                                    0.25F,
                                    1.0F,
                                    List.of(new BlocksAttacksComponent.DamageReduction(90.0F, Optional.empty(), 0.0F, 1.0F)),
                                    new BlocksAttacksComponent.ItemDamage(3.0F, 1.0F, 1.0F),
                                    Optional.of(DamageTypeTags.BYPASSES_SHIELD),
                                    Optional.of(ModSounds.GLORIOUS_BLOCK),
                                    Optional.of(ModSounds.GLORIOUS_BREAK)
                            )
                    )
                    .component(DataComponentTypes.BREAK_SOUND, ModSounds.GLORIOUS_BREAK)
                    .sword(
                            ToolMaterial.NETHERITE,
                            3.0F,
                            -2.4F
                    )
                    .fireproof()
    );

    static Item create(String name, Function<Item.Settings, Item> factory, Item.Settings settings) {
        return Items.register(RegistryKey.of(RegistryKeys.ITEM, Infection.id(name)), factory, settings);
    }

    static void init() {
        modifyItemNameColor(GLORIOUS_EVOLUTION, 0x1c1823);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(itemGroup -> {
            itemGroup.add(GLORIOUS_EVOLUTION);
        });
    }
}
