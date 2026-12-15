# Hands-On Overgeared

给 [Overgeared](https://modrinth.com/mod/overgeared) 工作站加上类 Hands-On 的沉浸式客户端界面（Diegesis），**不改服务端玩法**。

| 项 | 值 |
|----|-----|
| 模组 ID | `handson_overgeared` |
| 环境 | **仅客户端**（`environment: client`） |
| 游戏 | Minecraft **26.3** · Fabric |
| Java | **25+** |
| 许可 | MIT |

服务端不必安装本模组；客户端需同时安装 Fabric API、Diegesis、Overgeared。

---

## 已接入界面

| 设施 | 行为摘要 |
|------|----------|
| 蓝图工坊 | 滚轮选 ToolType → 预填输出；取出输出格 = 确认合成 |
| 石 / 铁锻造砧 | 空手进 HO 放置；**持锤不开 GUI**，走 OG 敲击 / 小游戏 |
| 合金炉 / 下界合金炉 / 铸造炉 | 高炉风舱门 + 分套贴图 |
| 制箭台 | 原版 `fletching_table`；斜对角 tip / shaft / feather + 药水 + 输出 |

敲石、砂轮、砧合成配方等仍完全由 Overgeared / 原版负责，本模组不提供。

当前范围与分流细节见 [`docs/0.7/方案_03_接入范围重整.md`](docs/0.7/方案_03_接入范围重整.md)。

---

## 仓库结构

```text
.
├── docs/                 # 分析、方案、坐标系标准
├── src/
│   ├── dev/
│   │   └── handson-overgeared/   # 本模组工程（只改这里）
│   └── origin/                   # 上游镜像（Diegesis / OG 等，勿改）
├── dist/                 # 本地打包输出（gitignore）
└── README.md
```

- **实现只写在** `src/dev/**`
- **不要改** `src/origin/**`
- `pixel_drawer/` 为其它项目，已在 `.gitignore` 中排除

---

## 构建

```bash
cd src/dev/handson-overgeared
# Windows：先设好 JAVA_HOME（JDK 25）
gradlew.bat build -x test
```

产物：`src/dev/handson-overgeared/build/libs/handson-overgeared-0.1.0+26.3.jar`

开发调试：在 IDEA 打开 `src/dev/handson-overgeared`，运行配置 **Minecraft Client**（`:runClient`）。

办公环境约定：**以编译通过为准**；不要求 Agent 启动游戏做验收。

---

## 依赖版本（开发锁定）

| 依赖 | 说明 |
|------|------|
| Minecraft | 26.3 |
| Fabric Loader | ~0.20.1 |
| Fabric API | 与 26.3 匹配 |
| Diegesis | 运行时提供；工程内用 compile stubs |
| Overgeared | 建议 **≥ 1.7.0**（砧 id：`stone_smithing_anvil` / `iron_smithing_anvil`）；开发对照约 1.7.3 |

外置客户端请用与游戏匹配的 OG 版本；石砧等曾因 1.7.0 改名做过兼容。

---

## 文档索引

| 文档 | 内容 |
|------|------|
| [`docs/0.7/方案_03_接入范围重整.md`](docs/0.7/方案_03_接入范围重整.md) | 当前接入范围与砧分流 |
| [`docs/0.7/方案_04_制箭台HandsOn.md`](docs/0.7/方案_04_制箭台HandsOn.md) | 制箭台 Hands-On |
| [`docs/standard/场景坐标系与用户图案.md`](docs/standard/场景坐标系与用户图案.md) | 画面图案 ↔ Diegesis 坐标换算 |
| [`docs/0.1/final_analysis/方案_01_最终实现方案.md`](docs/0.1/final_analysis/方案_01_最终实现方案.md) | 早期总方案（历史） |

Cursor 注释约定：关键改动使用 `// YYYY-MM-DD cursor edit: …`（见 `.cursor/rules`）。

---

## 许可

MIT
