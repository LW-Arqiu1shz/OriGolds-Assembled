package cn.arqiuowo.origoldsassembled;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

/**
 * 客户端入口（专用服务端不会加载此类）。
 *
 * <p>NeoForge 26.1.2.130 起把 26.3 的新版模组列表（{@code client.gui.modlist}）搬了过来，旧列表成了
 * 「Open Legacy Screen」。新列表不走 {@code mixin.client} 里那几个旧列表 Mixin，所以名称要靠
 * {@link NewModListSupport} 注册 {@code ModDisplayInfo}。老的 26.1.2 NeoForge 没有这个类，只在类存在时才注册。</p>
 */
@Mod(value = OriGoldsAssembled.MOD_ID, dist = Dist.CLIENT)
public final class OriGoldsAssembledClient {
    public OriGoldsAssembledClient(ModContainer modContainer) {
        if (NewModListSupport.available()) {
            NewModListSupport.register(modContainer);
        }
    }
}
