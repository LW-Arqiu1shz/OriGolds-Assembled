package cn.arqiuowo.origoldsassembled.mixin.client;

import cn.arqiuowo.origoldsassembled.AssembledModListSearch;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.client.gui.modlist.ModDisplayInfo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

/**
 * 新版模组列表（NeoForge 26.1.2.130+）的搜索过滤：本模组同时按翻译名与原名匹配。
 *
 * <p>{@code @Pseudo} + 字符串 targets：老的 26.1.2 NeoForge 没有这个类，Mixin 会直接跳过，不会报错。</p>
 */
@Pseudo
@Mixin(targets = "net.neoforged.neoforge.client.gui.modlist.ModListScreen")
public abstract class NewModListSearchMixin {
    /** require = 0：其它 NeoForge 小版本的 lambda 编号可能不同，挂不上时只会少掉"双名搜索"，不会让游戏启动失败。 */
    @WrapOperation(method = "lambda$updateModsList$0", require = 0,
            at = @At(value = "INVOKE", target = "Lnet/neoforged/neoforge/client/gui/modlist/ModDisplayInfo;displayName()Lnet/minecraft/network/chat/Component;"))
    private static Component origolds_assembled$searchBothNames(ModDisplayInfo info, Operation<Component> original) {
        return AssembledModListSearch.searchName(info.id(), original.call(info));
    }
}
