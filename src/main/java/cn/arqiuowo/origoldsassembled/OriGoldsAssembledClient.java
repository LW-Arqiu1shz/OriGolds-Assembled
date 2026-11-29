package cn.arqiuowo.origoldsassembled;

import net.minecraft.network.chat.Component;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.gui.modlist.DefaultModDisplayInfo;
import net.neoforged.neoforge.client.gui.modlist.ModDisplayInfo;

/** 客户端入口：模组列表里的名称按当前语言显示（{@value #NAME_KEY}），与金源工艺系列其它模组同一套做法。 */
@Mod(value = OriGoldsAssembled.MOD_ID, dist = Dist.CLIENT)
public final class OriGoldsAssembledClient {
    private static final String NAME_KEY = "neoforge.screen.mods.info.displayname." + OriGoldsAssembled.MOD_ID;

    public OriGoldsAssembledClient(ModContainer modContainer) {
        modContainer.registerExtensionPoint(ModDisplayInfo.class, new DefaultModDisplayInfo(modContainer) {
            @Override
            public Component displayName() {
                return Component.translatableWithFallback(NAME_KEY, modContainer.getModInfo().getDisplayName());
            }
        });
    }
}
