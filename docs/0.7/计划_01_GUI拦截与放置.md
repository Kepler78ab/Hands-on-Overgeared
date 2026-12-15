# 计划_01 · GUI 拦截与 Hands-On 放置（0.7）

对照 Cursor 计划「GUI拦截与放置」落地说明。

## 机制

Diegesis **MENU** 站：`arm` → 放行方块 use → 服务器开 OG Menu → `MenuSession.take` 吞掉 Screen → `FocusScreen` + `MenuAccess.click` 放置。

| 站 | MenuType | 开屏路径 | 菜单槽（要点） |
|----|----------|----------|----------------|
| 石锻造砧 | `smithing_anvil_menu` | Fabric Extended `open_screen` | 0 锤，1–9 网格，10 出 |
| 铁锻造砧 | 同上 | 同上 | 0 锤，1 蓝图，2–10 网格，11 出 |
| 蓝图台 | `blueprint_workbench` | 原版 `OpenScreen` | 0 入，1 出 |
| 合金炉 | `alloy_smelter_menu` | Fabric Extended `open_screen` | 玩家 0–35；机 36–39 / 40 燃料 / 41 出 |
| 敲石 | held SERVER | Mixin 旁路 OG GUI | — |

### Fabric Extended 认领（关键）

OG 砧/合金炉在 Fabric 上是 `ExtendedMenuType`，走 `fabric-menu-api-v1:open_screen`，**不会**进 Diegesis 的原版 `handleOpenScreen` mixin。

模组 H 客户端：

1. `FabricClientNetworkingMixin`：拦截 `ClientNetworking.openScreen`，用 `ExtendedMenuType.create(id, inv, data)` 建菜单
2. 调用 `MenuSession.onOpenScreen`；成功则 `cancel`（不 `setScreen`）
3. `MenuSessionCreateMixin`：认领时用预建菜单，避免 `MenuType.create(id, inv)` 对 Extended 抛异常

未认领时仍放行 OG 原版 GUI。超时（约 30 tick）会 Focus abort →「进站又退出」。

## 本阶段改动

- `StationDiagnostics`：方块解析日志 + `onMenuRefused`
- 锻造：`onMenuOpened` 后门闩敲打；锤右键只开菜单；捶打短动画
- 放置：`setInventoryFilter` + 场景槽名已对齐 schema
- 敲石：`onUsingKnappable` / `KnappableRockItem.use` 旁路
- **Extended 开屏认领**（修 TIMEOUT / 原版 GUI 漏出）

## 站内布局（铁砧）

`["_BBB_","PBBBO","_BBBA"]`：中间 3×3=`B`，左中=`P`蓝图，右中=`O`产物，右下=`A`锤；角上 `_` 为 `strike_*` 敲击垫。

## 站内操作提示

- **放置 / 取物**：点槽位（左/右键走 Diegesis 默认；敲击不再抢槽）
- **捶打**：点空格 `strike_*`，或控制里绑定「锻造敲击」可选键；槽 0 需有锤；首次点空格进入小游戏
- **蹲+右键**：等同普通右键进站（旁路 Diegesis 蹲持物禁开）
- **世界蹲锤**：已取消，必须进站
- **进站模型**：砧/合金炉不再 `hidesBlock`，方块模型保留

## 验收

- [ ] 右键砧 / 蓝图台 / 合金炉无原版 GUI，进 Hands-On Focus
- [ ] 日志出现 `Claimed Fabric extended menu …`，无 `MENU refused … TIMEOUT`
- [ ] 热键栏可点入场景槽
- [ ] 站内可敲（有锤动画/音效）；世界蹲锤无效
- [ ] 双手 knappable 进 held 站、无 OG 敲石屏
- [ ] `gradlew compileJava` 通过
