package cn.arqiuowo.origoldsassembled;

import net.neoforged.fml.common.Mod;

/**
 * 金源工艺 · 合：本身没有玩法。金源工艺、古金极锻、工业时代三个模组以 jar-in-jar 的方式内嵌在本 jar 里，
 * 由 NeoForge 照常加载。本模组只负责模组列表里自己的双语名称。
 */
@Mod(OriGoldsAssembled.MOD_ID)
public final class OriGoldsAssembled {
    public static final String MOD_ID = "origolds_assembled";

    public OriGoldsAssembled() {
    }
}
