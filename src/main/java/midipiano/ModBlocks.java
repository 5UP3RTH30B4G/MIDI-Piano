package midipiano;

import net.minecraft.block.Block;
import net.minecraft.block.AbstractBlock;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModBlocks {
    // Piano blocks
    public static final Block PIANO = new PianoBlock(AbstractBlock.Settings.create().strength(2.0f).sounds(BlockSoundGroup.WOOD));
    public static final Block GRAND_PIANO = new GrandPianoBlock(AbstractBlock.Settings.create().strength(2.5f).sounds(BlockSoundGroup.WOOD));
    public static final Block ELECTRIC_PIANO = new ElectricPianoBlock(AbstractBlock.Settings.create().strength(2.0f).sounds(BlockSoundGroup.METAL));

    public static void initialize() {
        Registry.register(Registries.BLOCK, Identifier.of(ExampleMod.MOD_ID, "piano"), PIANO);
        Registry.register(Registries.BLOCK, Identifier.of(ExampleMod.MOD_ID, "grand_piano"), GRAND_PIANO);
        Registry.register(Registries.BLOCK, Identifier.of(ExampleMod.MOD_ID, "electric_piano"), ELECTRIC_PIANO);
    }
}