# 方案_04 · 制箭台 Hands-On（2026-12-15）

纯客户端 H：原版制箭台右键 → Diegesis 认领 OG `fletching_station` 菜单，不出 2D GUI。

## GUI 核对

源码 `FletchingStationMenu` 槽序：

| 槽 | 语义 | 记号 |
|----|------|------|
| 0 | tip | 斜对角上 B |
| 1 | shaft | 斜对角中 B |
| 2 | feather | 斜对角下 B |
| 3 | potion | P |
| 4 | output | O |

画面目标布局（用户坐标，见 [`docs/standard/场景坐标系与用户图案.md`](../standard/场景坐标系与用户图案.md)）：

```text
__R_     R=tip 箭头尖
_S_O     S=shaft 木棍  O=输出
Y_P_     Y=feather 羽毛  P=药水
```

场景落点：左=大 x、上=大 z；勿盲目 yaw180。

## 交互

- 方块：`minecraft:fletching_table`
- 开菜单：OG `onUseFletching` → `player.openMenu`（原版 OpenScreen，非 Fabric Extended）
- MenuType：`overgeared:fletching_station`
- 合成逻辑全在 OG 菜单；H 只换皮

## 实现

- `FletchingStationStations` + `FletchingStationBehavior`
- 场景 `assets/handson_overgeared/diegesis/scenes/fletching_table.json`
- 认领：Diegesis 原版 OpenScreen；因 OG 抢先 `UseBlockCallback`，H 在 `useItemOn` HEAD / `handleOpenScreen` HEAD 预 `MenuSession.claimed`

## 非目标

不改 OG 配方；无服务端 mixin；无锤/蹲分流。
