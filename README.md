# Draconic Healing Axe for GTNH

穿上任意一件 Draconic Evolution 的 Draconic 护甲，即可获得 Healing Axe 手持时的饥饿值和饱和度补给，手上可以拿其他物品。

[下载 0.2.1-beta](https://github.com/HOMEFTW/DraconicHealingAxe-GTNH/releases/tag/0.2.1-beta) · [反馈问题](https://github.com/HOMEFTW/DraconicHealingAxe-GTNH/issues)

## 安装与使用

1. 从 Release 下载 `draconichealingaxe-0.2.1-beta.jar`，放入 **GTNH 2.9.2** 实例的 `mods` 目录。多人游戏中请让服务端和客户端使用同一版本。
2. 移除实例中的旧版同名模组 JAR。`-dev.jar` 和 `-sources.jar` 用于开发。
3. 穿上任意一件 Draconic 护甲。每 10 个游戏刻，饥饿值和饱和度各补 1 点，饱和度最高与当前饥饿值相同。

如果安装了 Nutrition，每次补给会把各项营养值向 50% 移动 1 个百分点。

## 兼容性

| 组件 | 目标版本 |
| --- | --- |
| Minecraft / Forge | `1.7.10` / `10.13.4.1614` |
| GT New Horizons | `2.9.2` |
| Draconic Evolution | `1.5.37-GTNH` |
| AppleCore | `3.3.13` |
| Nutrition（可选） | `1.0.3` |

`0.2.1-beta` 使用 Nutrition `1.0.3` 的营养管理接口。完整构建和 10 项自动化测试已通过；游戏内的护甲触发和多人同步尚未实测。

## 从源码构建

将 `JAVA_HOME` 指向 JDK 25，然后运行 `.\gradlew.bat build`。生成的 JAR 位于 `build/libs/`。
