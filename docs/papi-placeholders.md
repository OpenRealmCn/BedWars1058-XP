# BedWars1058-XP PlaceholderAPI 占位符清单

> 适用版本：BedWars1058-XP 26.12.1（基于 BedWars1058 v25.2 的分支）
> 结论先行：本项目只注册 **1 个** PAPI 扩展，标识符 `bw1058`，共提供 **30 个**占位符。
> 本分支新增的回城卷轴、自救平台、防守墙、经验起床 **没有**新增任何 PAPI 占位符。

本文分两部分：

1. 本插件**提供**给别的插件用的占位符：`%bw1058_xxx%`
2. 本插件**读取**别家 PAPI 占位符的配置位置：`%其他插件_xxx%` 写在哪些配置文件里会生效

---

## 1. 扩展基本信息

| 项目 | 值 | 出处 |
|---|---|---|
| 扩展类 | `com.andrei1058.bedwars.support.papi.PAPISupport` | `bedwars-plugin/src/main/java/com/andrei1058/bedwars/support/papi/PAPISupport.java:43` |
| 标识符 | `bw1058` | 同文件 `:47-49` |
| 作者 | `andrei1058` | `:53-55` |
| 版本号 | 取自 `plugin.getDescription().getVersion()`，当前为 `26.12.1` | `:59-61` |
| `persist()` | `true`（`/papi reload` 后不会被注销） | `:63-66` |
| 注册时机 | `onEnable` 末尾，`Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null` 时 `new PAPISupport().register()` | `bedwars-plugin/src/main/java/com/andrei1058/bedwars/BedWars.java:390-395` |
| 插件依赖声明 | `softdepend: [Vault,PlaceholderAPI,...]`，未装 PAPI 不会报错 | `bedwars-plugin/src/main/resources/plugin.yml:7` |
| 依赖坐标 | `me.clip:placeholderapi:2.11.6`，`scope=provided` | `bedwars-plugin/pom.xml` |

写法固定为 `%bw1058_<参数>%`。标识符与参数之间用**下划线**分隔，参数内部可以用 `_` 和 `+`。

未安装 PlaceholderAPI 时，`SupportPAPI` 会退化成 `noPAPI` 实现，配置文件里的 `%xxx%` 原样保留、不替换（`SupportPAPI.java:38-49`）。

---

## 2. 全部占位符总表（30 个）

"需要玩家"列的含义：`onPlaceholderRequest` 在 `player == null` 时直接返回 `null`，PAPI 会把该占位符**原样保留**不替换。所以这类占位符在控制台、离线解析、`/papi parse` 不带玩家时不可用。

### 2.1 不需要玩家的占位符（4 个）

| 占位符 | 返回内容 | 说明 |
|---|---|---|
| `%bw1058_arena_status_<竞技场名>%` | 该竞技场当前状态文本（等待中 / 即将开始 / 游戏中 / 重启中） | 竞技场不存在时返回"重启中"的文案。状态文本固定取默认语言，不跟随查看者语言（见第 5 节第 3 条） |
| `%bw1058_arena_count_<竞技场1>+<竞技场2>+...%` | 数字 | 把列出的竞技场当前**玩家**数相加。用 `+` 分隔多个竞技场，名字必须精确匹配 |
| `%bw1058_group_count_<组1>+<组2>+...%` | 数字 | 把列出的**组**下所有竞技场的玩家数相加。组名匹配忽略大小写 |
| `%bw1058_arena_group_<竞技场名>%` | 组名字符串 | 竞技场不存在时返回 `-` |

### 2.2 需要玩家的占位符（26 个）

#### 统计数据 `stats_*`（11 个）

数据来源是 `StatsManager` 里缓存的 `PlayerStats`。玩家数据未加载（`getUnsafe` 为 null）时返回 `null`，占位符原样保留。

| 占位符 | 返回内容 |
|---|---|
| `%bw1058_stats_firstplay%` | 首次游玩时间，格式取自语言文件的 `format-stats-time`（默认 `yyyy/MM/dd HH:mm`） |
| `%bw1058_stats_lastplay%` | 最近游玩时间，格式同上 |
| `%bw1058_stats_total_kills%` | 总击杀 = 普通击杀 + 最终击杀 |
| `%bw1058_stats_kills%` | 普通击杀 |
| `%bw1058_stats_finalkills%` | 最终击杀 |
| `%bw1058_stats_deaths%` | 死亡 |
| `%bw1058_stats_finaldeaths%` | 最终死亡 |
| `%bw1058_stats_wins%` | 胜场 |
| `%bw1058_stats_losses%` | 败场 |
| `%bw1058_stats_bedsdestroyed%` | 破坏床数 |
| `%bw1058_stats_gamesplayed%` | 游戏场数 |

注意 `total_kills` 有下划线，`firstplay`、`finalkills`、`bedsdestroyed` 等是连写，没有下划线。

未识别的 `stats_xxx`（例如拼错成 `stats_kill`）不会报错，返回空字符串。

#### 竞技场与玩家状态（6 个）

| 占位符 | 返回内容 | 说明 |
|---|---|---|
| `%bw1058_current_online%` | 数字 | **不是服务器在线人数**，是"当前在某个竞技场里的玩家 + 旁观者"总数 |
| `%bw1058_current_arenas%` | 数字 | 已加载竞技场数量 |
| `%bw1058_current_playing%` | 数字 | 该玩家所在竞技场的**玩家**数（不含旁观者）；不在竞技场返回空串 |
| `%bw1058_current_arena_group%` | 组名 | 该玩家所在竞技场的组；不在竞技场返回空串 |
| `%bw1058_player_status%` | `WAITING` / `PLAYING` / `SPECTATING` / `RESTARTING` / `NONE` | `waiting` 和 `starting` 都返回 `WAITING`；不在竞技场返回 `NONE` |
| `%bw1058_player_team%` | 队伍前缀文本 | 见下方说明 |

`player_team` 的返回值由三段语言文案拼接：

- 刚喊话过的玩家，先拼上 `format-papi-player-shout`（默认 `&6[公屏]`）。判定用 `ShoutCommand.isShout`，窗口是**喊话冷却时长 + 1 秒**（默认 `shout-cmd-cooldown: 30`，即 31 秒），不是 1 秒。实测：冷却 30 秒时，+0ms 到 +30999ms 判定为 true，+31000ms 起为 false
- 在游戏中且是该场玩家，拼上 `format-papi-player-team`（默认 `{TeamColor}[{TeamName}]`，颜色和队名已替换）
- 该场旁观者，拼上 `format-papi-player-spectator`（默认 `&7[旁观者]`）

不在竞技场时返回空串。返回值里的 `&` 已经在 `Language.getMsg` 里转成了 `§` 颜色码（`api/language/Language.java:217`），调用方直接拼进文本即可，不要再转一次。

> 注意：因为判定窗口是"冷却时长 + 1 秒"，玩家喊话后 31 秒内的所有 `%bw1058_player_team%` 都会带 `[公屏]` 前缀。这不是"刚喊话的那一瞬间"。如果你的牌子/侧边栏不希望这样，需要在调用侧自己规避。

#### 队伍颜色（1 个）

| 占位符 | 返回内容 | 说明 |
|---|---|---|
| `%bw1058_player_team_color%` | 颜色码，例如 `§c` | 仅在"玩家在竞技场 + 是参战玩家 + 游戏处于 playing"时才有值，其余情况返回空串 |

#### 等级与经验 `player_*`（7 个）

由 `BedWars.getLevelSupport()`（默认 `InternalLevel`）提供。

| 占位符 | 返回内容 | 示例 |
|---|---|---|
| `%bw1058_player_level%` | 带颜色的等级名 | `§7[1✩] ` |
| `%bw1058_player_level_raw%` | 纯数字等级 | `1` |
| `%bw1058_player_progress%` | 进度条 | `§8 [§b■■■■■§7■■■■■§8]` |
| `%bw1058_player_xp%` | 当前经验数字 | `1234` |
| `%bw1058_player_xp_formatted%` | 格式化当前经验 | `1.23k` |
| `%bw1058_player_rerq_xp%` | 升级所需经验数字 | `2000` |
| `%bw1058_player_rerq_xp_formatted%` | 格式化升级所需经验 | `2k` |

`rerq` 是 `req` 的拼写错误，但**必须照抄这个拼写**，写 `player_req_xp` 会解析不到。

#### 对局时长（1 个）

| 占位符 | 返回内容 |
|---|---|
| `%bw1058_elapsed_time%` | 该玩家所在竞技场从开始到现在的时长 |

不在竞技场、或竞技场还没开始计时（`startTime` 为 null）时返回空串。

**这个占位符的格式有 bug**，见第 5 节。

---

## 3. 可以直接套用的写法

```yaml
# 侧边栏显示自己的状态
- "&f状态: &a%bw1058_player_status%"
# 队伍与颜色
- "%bw1058_player_team%"
# 等级与经验
- "&f等级: %bw1058_player_level% &7(%bw1058_player_xp_formatted%/%bw1058_player_rerq_xp_formatted%)"
- "%bw1058_player_progress%"
# 战绩
- "&f胜场: &a%bw1058_stats_wins%  &f击杀: &a%bw1058_stats_kills%"
# 大厅牌子显示某张图人数与状态
- "&e%bw1058_arena_status_solo_1% &7(%bw1058_arena_count_solo_1%)"
# 多张图合计
- "&f四张图总人数: &a%bw1058_arena_count_solo_1+solo_2+solo_3+solo_4%"
```

`/papi parse me %bw1058_player_status%` 可以直接在游戏里验证（PAPI 自带命令，不需要装 eCloud 扩展）。

---

## 4. 本插件读取别家 PAPI 占位符的位置

本插件同时是 PAPI 的**使用方**。`SupportPAPI.getSupportPAPI().replace(player, text)` 会把配置文本里的 `%其他插件_xxx%` 替换掉。以下配置项会走这条替换（未装 PAPI 时保持原样）：

| 配置位置 | 具体项 | 代码位置 |
|---|---|---|
| `config.yml` 的 `lobby-items` | 每个物品的 `name`、`lore` | `arena/Arena.java:1718-1719` |
| `config.yml` 的 `pre-game-items` | 每个物品的 `name`、`lore` | `arena/Arena.java:1759-1760` |
| `config.yml` 的 `spectator-items` | 每个物品的 `name`、`lore` | `arena/Arena.java:1799-1800` |
| `config.yml` 的 `victory-items` | 每个物品的 `name`、`lore` | `arena/Arena.java:1835-1836` |
| `config.yml` 的 `stats-gui` | 界面标题、每个物品的 `name`、`lore` | `arena/Misc.java:298,308,311` |
| 语言文件的 `game-end-top-chat` | 结算时的每行统计 | `arena/Arena.java:1992` |
| 语言文件的 `arena-start-tutorial` | 开局提示的每一行 | `arena/tasks/GameStartingTask.java:176` |
| 语言文件的聊天格式 `format-chat-*` | 大厅、等待、队伍、公屏、旁观者聊天格式 | `listeners/chat/ChatFormatting.java:147` |

**侧边栏、Tab 列表头尾、Tab 前后缀**走的是 SidebarLib 自己的 PAPI 通道（`%...%` 正则识别），不经过 `SupportPAPI`。这条通道由 `libs/sidebar-*.jar` 里的 `PAPIAdapter` 直接调 `PlaceholderAPI.setPlaceholders`，只要装了 PAPI 就生效，不需要额外配置（`sidebar-base` 的 `SidebarManager` 构造时用 `Class.forName` 探测）。

配置里的花括号写法 `{player}`、`{team}`、`{on}`、`{max}` 这些是插件**内置**占位符，不是 PAPI。内置占位符清单见语言文件与 `sidebar/BwSidebar.java`，不要和 `%bw1058_xxx%` 混用。

---

## 5. 已确认的问题与注意事项

下面 1-6 条都通过读代码或在本机实跑验证过。第 7 条是使用建议，不是实测结论。

1. **`%bw1058_elapsed_time%` 的分钟、秒算错**
   `PAPISupport.java:242-254` 用 `Duration.toMinutes()` / `toSeconds()` 取值，这两个方法返回的是**累计值**，不是余数。实际运行结果：330000ms 输出 `05:330`，3945000ms 输出 `01:65:3945`。正确写法应基于 `toMinutesPart()` / `toSecondsPart()`。
   （实测：`java` 直接跑等价代码，输出见上。）

2. **`%bw1058_stats_firstplay%` 和 `stats_lastplay%` 在首次游玩时间为空时抛空指针**
   `PAPISupport.java:126,129` 调用 `new SimpleDateFormat(...).format(null)`。Java 实测该调用抛 `NullPointerException`。玩家第一次离开对局后才写入 `firstPlay`（`stats/StatsListener.java:141-144`），所以新玩家可能命中。
   这个异常不会被 PAPI 吞掉：`CharsReplacer.apply` 直接调用 `expansion.onRequest(...)`，外层没有 try/catch，异常会抛给调用 `PlaceholderAPI.setPlaceholders` 的那段代码（例如计分板刷新、物品名称生成），可能打断整行甚至整个刷新逻辑。
   旁证：`database/SQLite.java:181-182` 读库时对 `first_play` / `last_play` 没有判空，直接 `.toInstant()`，列值为 NULL 时同样会抛 NPE；MySQL 分支（`database/MySQL.java:221-224`）判了空。

3. **`arena_status_` 的状态文本不跟随查看者语言**
   `PAPISupport.java:79` 调用 `a.getDisplayStatus(Language.getDefaultLanguage())`，固定用默认语言。多语言服务器里，英文玩家看到的仍是默认语言状态文案。
   例外：竞技场不存在时（`:76-77`）走的是 `Language.getMsg(player, ...)`，这时反而跟随玩家语言。两条分支行为不一致。

4. **`arena_count_` 的竞技场名区分大小写**
   `Arena.getArenaByName` 是 `HashMap` 精确查找（`arena/Arena.java:1252-1254`），而 `group_count_` 的组名匹配用的是 `equalsIgnoreCase`（`:2153-2163`）。两者行为不一致，写配置时注意。

5. **`current_online` 不是服务器在线人数**
   取的是 `Arena.getArenaByPlayer().size()`（`PAPISupport.java:156`），即"在竞技场内的玩家 + 旁观者"，大厅挂机的玩家不计入。想要服务器在线人数请用 `%server_online%` 之类的外部占位符。

6. **未知参数返回空串而不是保留原样**
   带 `stats_` 前缀但后缀写错时返回 `""`；其余未知参数（例如 `%bw1058_foo%`）落到 `switch` 的 `default`，返回空串。只有"需要玩家但 player 为 null"和"玩家数据未加载"这两种情况才会返回 `null` 并保留原样。

7. **`/papi info bw1058` 看不到占位符列表**
   `PAPISupport` 没有重写 `PlaceholderExpansion#getPlaceholders()`（`PAPISupport.java` 只重写了 `getIdentifier` / `getAuthor` / `getVersion` / `persist` / `onPlaceholderRequest`），所以 PAPI 的扩展信息界面里占位符列表是空的。要以本文为准。

8. **使用建议：不要在异步线程里解析**
   `stats_*`、`player_team`、`player_level` 系列会读 `StatsManager` 缓存、`Arena` 静态表和 Bukkit 玩家对象。这些表本身是 `ConcurrentHashMap` / `HashMap` 混用，异步调用虽然大概率不炸，但不保证一致。放在计分板刷新、物品生成这类主线程路径里用。

---

## 6. 这份清单是怎么核对的

- 全仓搜索 `extends PlaceholderExpansion`：仅 `PAPISupport.java` 一处，确认只有 `bw1058` 一个扩展。
- 逐个读 `PAPISupport.onPlaceholderRequest` 的 `startsWith` / `switch` 分支，得到 30 个参数名。
- 搜索 `SupportPAPI` / `setPlaceholders`，确认读取方向的所有调用点。
- 解包 `libs/sidebar-base-25.2.2-SNAPSHOT.jar` 与 `libs/sidebar-v1_20_R3-25.2.2-SNAPSHOT.jar`，确认 `PAPIAdapter`、`SidebarLine.getTrimReplacePlaceholders` 的调用链，确认侧边栏/Tab 支持 `%...%`。
- 用 `java` 实测 `Duration` 累计值问题和 `SimpleDateFormat.format(null)` 的 NPE。

---

[![](https://img.shields.io/badge/powered_by-dsh-4D6BFE?style=flat-square&logo=deepseek&logoColor=white)](https://github.com/deepseek-ai/deepseek-harness)
