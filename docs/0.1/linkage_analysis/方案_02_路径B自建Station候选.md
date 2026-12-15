# 方案_02 路径 B：自建 Diegesis Station 候选

目标：在保留 Overgeared 锻造语义的前提下，提供类 Hands-On 的世界内打铁体验。

## 推荐形态：MENU 权威挂 OG 菜单（第一期）

对齐 Hands-On Vanilla 模式，而不是立刻重写服务端逻辑。

| 项 | 建议 |
|----|------|
| Station id | 例如 `handson_overgeared:smithing_anvil` |
| 方块绑定 | `.tag(overgeared:smithing_anvil)` 或枚举各档砧 |
| Menu | `MenuBinding` → `overgeared:smithing_anvil_menu` |
| Schema | 锤子、可选蓝图、`grid[0..8]`、结果（结果可仅 Behavior 点击） |
| Scene | 新 JSON：3×3 布局 + 锤节点 + 火花/进度节点；勿直接复用 `anvil.json` |
| Behavior | 锤击动画；在适当时机 `MenuAccess.click` 结果槽；读取 `ContainerData` 显示进度 |
| hidesBlock | 建议开启或抑制 OG BER，避免双重绘制 |
| 依赖 | Diegesis + Overgeared；**不**需要 HOV |

### 槽索引陷阱

`AbstractSmithingAnvilMenu` 在蓝图开启时多一个槽，菜单槽下标会变。绑定策略：

- 按 handler 语义分组映射，或
- 运行时读 `hasBlueprintSlot()` 选两套 MenuBinding / 场景变体

## 小游戏（第二期）

OG 真锻造不在菜单按钮上：蹲+锤世界交互 → `StartMinigameS2C` → HUD → 每击 `PacketSendCounterC2S` → `increaseForgingProgress`（见 `overgeared_analysis/分析_02`）。`ContainerData` 的 progress/hitRemains 可供场景进度条读取。

第一期 MENU 外壳**不会**自动再现准星。候选：

1. **保留 OG overlay**：station 打开时仍允许 `AnvilMinigameOverlay`；Behavior 负责摆放/取结果/锤击演出。
2. **Diegesis 化准星**：场景节点 + `sendAction`，服务端复用 `PacketSendCounterC2S` / BE API（对齐节奏与校验）。
3. **简化原型**：点锤节点多次 ≈ `increaseForgingProgress`（弱化准星，仅原型）。

旁观者要看见锤击：倾向 **SERVER** station 或额外同步；纯 MENU 与 HOV 一样偏本地演出。

## 其他可建站候选（后期）

| 站 | 优先级 | 备注 |
|----|--------|------|
| Knapping | 中 | 独立 MenuType，Delight 式切板可参考 |
| 合金炉 | 中 | SERVER + bindSlots |
| 制箭台 | 低 | 已拦截原版 fletching table |

## 参考抄写路径

| 目标 | 抄谁 |
|------|------|
| MENU + 锤击取结果 | HOV `AnvilBehavior` / `SmithingTableBehavior` |
| 挂他模组方块 | Delight `CuttingBoardStation` / `CookingPotStation` |
| API 契约 | Diegesis `docs/stations.md`、`cookbook.md` |

## 验收草案

1. 右击 OG 各档锻造砧 → 相机进入场景，无原版 GUI 遮罩。
2. 可拖入 3×3 / 锤子 / 蓝图，结果可取出，配方与品质与原版 OG 一致。
3. 未装桥接模组时 OG 行为不变；未装 HOV 时路径 B 仍可用。
