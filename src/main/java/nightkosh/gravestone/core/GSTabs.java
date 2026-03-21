package nightkosh.gravestone.core;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.RegisterEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import nightkosh.gravestone.api.GraveStoneAPI;
import nightkosh.gravestone.api.ModInfo;
import nightkosh.gravestone.api.grave.EnumGraveMaterial;

/**
 * GraveStone mod
 *
 * @author NightKosh
 * @license Lesser GNU Public License v3 (http://www.gnu.org/licenses/lgpl.html)
 */
@Mod.EventBusSubscriber(modid = ModInfo.ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class GSTabs {

    public static CreativeModeTab GS_TAB;

    @SubscribeEvent
    public static void registerTabs(RegisterEvent event) {
        if (event.getRegistryKey().equals(Registries.CREATIVE_MODE_TAB)) {
            GS_TAB = CreativeModeTab.builder()
                    .icon(() -> new ItemStack(GSBlocks.getGraveStone(EnumGraveMaterial.STONE)))
                    .title(Component.translatable("itemGroup." + ModInfo.ID))
                    .displayItems((params, output) -> {
                        for (var mat : EnumGraveMaterial.values()) {
                            output.accept(new ItemStack(GSBlocks.getGraveStone(mat)));
                        }
                        for (var mat : EnumGraveMaterial.values()) {
                            output.accept(new ItemStack(GSBlocks.getCross(mat)));
                        }
                        for (var mat : EnumGraveMaterial.values()) {
                            output.accept(new ItemStack(GSBlocks.getGravePlate(mat)));
                        }
                        for (var mat : EnumGraveMaterial.values()) {
                            output.accept(new ItemStack(GSBlocks.getObelisk(mat)));
                        }
                        for (var mat : EnumGraveMaterial.values()) {
                            output.accept(new ItemStack(GSBlocks.getCelticCross(mat)));
                        }
                        for (var mat : EnumGraveMaterial.values()) {
                            output.accept(new ItemStack(GSBlocks.getPetGraveStone(mat)));
                        }
                        for (var mat : EnumGraveMaterial.values()) {
                            output.accept(new ItemStack(GSBlocks.getVillagerGraveStone(mat)));
                        }
                    })
                    .build();
            event.register(Registries.CREATIVE_MODE_TAB, ResourceLocation.fromNamespaceAndPath(ModInfo.ID, "gravestone"), () -> GS_TAB);
            GraveStoneAPI.gravesTab = GS_TAB;
        }
    }

}
