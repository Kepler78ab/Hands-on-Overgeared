# 分析_03 client_only 约束与兼容边界

## 权威模型

全部正式工位使用 Diegesis **`Authority.MENU`**（`.menu(MenuBinding…)`），不是 `.clientOnly()`。

含义：

- 物品真实移动、配方结算在**服务端原版（或兼容）菜单**上完成
- 客户端只负责相机、场景、动画，以及把点击变成原版容器包
- 任意服务器只要有对应方块/菜单即可使用 HOV（玩家本机安装）

## 旁观者与多人

| 能力 | 状态 |
|------|------|
| 本地动画 / 音效 / 手臂 | 有（本地） |
| 其他玩家看见完整工位演出 | MENU 模式**不**同步 Diegesis 场景态；他人主要看到原版层面结果 |
| 熔炉口内物品世界显示 | `FurnaceContents`：联机为「上次打开所见」缓存；单人可直读 BE |
| 砧 / 锻造台 idle | `idle_visible: false`，无人时不在世界上画输入物 |

路径 A 的「完美接入」指的是**操作者**得到 Hands-On 体验，不等于路径 B 那种旁观者可见的 SERVER station。

## 兼容扩展模式（本模组内已有）

| 模式 | 例子 |
|------|------|
| 方块标签 | `#minecraft:anvil` |
| 延迟 twin 方块 | Visual Workbench、Easy Anvils、Easy Magic |
| `alsoAccepts(MenuType)` | 槽布局一致的替换菜单 |
| `openWhen` 让位 | 避免与修砧/特殊附魔等冲突 |
| BER 抑制 | `StationRenderers` 防止双重绘制 |
| 子屏幕 | JEI/EMI `registerChildScreen` |

**没有**「任意模组自定义 Menu 自动登记」的通用 API。

## 对双路径的边界结论

- **路径 A**：仅当机制改为打开 HOV 已绑定的原版 MenuType，且方块被绑定集合覆盖时成立。
- **路径 B**：自定义 Menu / 3×3 锻造 / 小游戏 → 必须自建 Diegesis station（可仍用 MENU 权威挂 OG 菜单，或 SERVER 权威自管状态）。
- Hands-On Vanilla **不必**被修改也能并存；联动更宜独立 compat / 桥接模组。
