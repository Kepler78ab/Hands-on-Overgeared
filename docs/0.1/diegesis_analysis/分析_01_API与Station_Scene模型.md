# 分析_01 Diegesis API 与 Station / Scene 模型

源码：`src/origin/diegesis`（分支 `26.3`，`1.0.0-beta.26`）。官方文档在仓库 `docs/stations.md`、`docs/scenes.md`、`docs/cookbook.md`、`docs/getting-started.md`。

## 定位

世界内方块界面库：打开方块时相机飞到场景设定点，玩家直接操作 3D 节点（槽、控件、可抓取物、液体等），而不是原版 GUI 屏幕。自身不加玩法内容。

公开 API 包：`com.pockyl.diegesis.api`（入口类 `Diegesis` / `DiegesisClient`）。

## 分层

| 层 | 职责 | 关键类型 |
|----|------|----------|
| StationType | 绑定方块/标签/实体、schema、权威、logic 工厂、朝向 | `api.station.StationType` |
| StationSchema / StationState | 槽/罐/控件/输出声明与运行时状态 | `api.state.*` |
| StationLogic / StationContext | 规则（服务端或 CLIENT 时在客户端） | `StationLogic`, `StationContext` |
| Scene（JSON） | 相机、节点树、槽位绑定、grabbable | `assets/<ns>/diegesis/scenes/<id>.json` |
| StationBehavior / StationView | 客户端动画、手势、`sendAction` | `DiegesisClient` |

## 注册与生命周期

```text
Diegesis.station(id) → Builder → .build()
Diegesis.register(type)          // 双端 setup；MENU 可只在客户端
DiegesisClient.registerBehavior  // 客户端动画
```

SERVER 生命周期：`onOpen` → 操作（schema 先校验）→ `tick` → `onClose`。持久态走 `StationHost` 或对方模组 BE（`bindSlots`）。

场景默认 id = station id；可用 Builder 覆盖。

## Builder 常用能力

`.block` / `.tag` / `.entities` / `.schema` / `.logic` / `.clientOnly` / `.menu` / `.hidesBlock` / `.idleLogic` / `.openWhen` / `.orientation` …

## 场景能力摘要

- 相机：`position` / `target` / `fov` / `transition` / `neighbors` / `orbit` …
- 节点：模型、物品、槽 `slot`、控件、罐、`grabbable`、`trigger`
- 事件：`SceneEvent.Click` / `Grab` / `Release` / `Contact` / `Submerge` …

Hands-On Vanilla / Delight 的场景文件是最佳实例。
