> 🚀 **free trading signals — daily picks** — [start here](https://194-242-56-10.sslip.io/m/gh)

# Fund Copilot

**中文** | [English](README_EN.md)

Fund Copilot is an intelligent customer service and fund analysis workbench built for fund business scenarios. The current version has grown from a V1 single-Agent demo into an early V2: it supports fund search, fund details, public data sync from Eastmoney, metric analysis, AgentScope fund analysis, task-based Agent workflows, stage report persistence, SSE process streaming, and a Vue 3 + TypeScript frontend.

## Project Scope

This project is used to learn about and validate the core capabilities of a fund intelligent customer service:

- Query basic fund information, NAV, trading status, and historical performance.
- Generate metric analysis such as return, maximum drawdown, and volatility from public data.
- Rewrite questions like "Can I buy it?", "Is it a good time to buy?", and "How much will it return in the future?" in a compliance-safe way.
- Draw on the multi-role collaboration ideas of TradingAgents to build a traceable, auditable fund Agent workflow.
- Provide a fund research workbench built with Vue 3 + TypeScript.

## Current Progress

Completed capabilities:

- Backend built on Spring Boot `3.4.5`, Java 17, Spring AI Alibaba `1.0.0.2`, and AgentScope Java `1.0.12`.
- Frontend built on Vue 3, Vite, TypeScript, Element Plus, and ECharts.
- Uses the H2 demo database by default, with optional MySQL/Redis configuration.
- Fund search, details, historical NAV, metric analysis, and manual sync endpoints are implemented.
- A new "Public Recent Performance Watchlist" homepage has been added: active equity, equity-biased hybrid, bond, and index funds are shown side by side, with each fund pool selecting about 100 funds by fund size after share class consolidation.
- The watchlist ranks with deterministic metrics instead of an LLM: within each category it compares period return, maximum drawdown, volatility, return-to-drawdown ratio, and data quality, publishing a Top 10 per category.
- A list stability mechanism is implemented: the first build is allowed directly; afterwards a fund enters only after qualifying on 3 different dates in a row, and exits only after failing on 3 different dates in a row; repeated runs on the same day do not accumulate consecutive days.
- The 20:00 main sync, 22:30 failure retry, next-day 08:00 compensation, and 08:30 ranking tasks are implemented, along with admin manual full sync and task status queries.
- Local fund search plus Eastmoney remote search is implemented, supporting search by fund code, name, or pinyin abbreviation.
- An Eastmoney / Tiantian Fund public data Provider is implemented, supporting paginated sync of up to 320 valid NAV records, connect/read timeouts, and request interval control.
- The H2 demo environment allows explicit use of local demo fallback data; the MySQL profile disables demo fallback by default and returns a clear error when remote data is unavailable, preventing fabricated data from leaking into a persistent environment.
- A one-click sync entry point is implemented for when a 6-digit fund code cannot be found by search.
- Multi-fund dimension comparison is implemented, supporting entry of multiple fund codes to compare fund type, company, manager, return, drawdown, volatility, trading status, and data source side by side.
- Redis caching is wired in for search, details, NAV, analysis, and comparison results; when Redis is unavailable it automatically falls back to the database and remote data sources.
- Demo data for an Alipay fund pool is implemented; no real Alipay account is scraped.
- A task-based Agent workflow is implemented: data collection, performance analysis, risk analysis, same-pool comparison, strengths-and-risks discussion, compliance review, and answer generation.
- The Agent workflow has been split into stage Handlers, with an explicit graph workflow executor added; it currently supports skipping the same-pool comparison stage when data quality makes it unsuitable.
- The workflow has been upgraded to an explicit directed acyclic state graph: after data collection completes, the performance, risk, and peer comparison branches run in parallel, then converge into the factor discussion, compliance review, and answer generation nodes.
- The state graph validates duplicate nodes, missing dependencies, and circular dependencies at startup; task recovery continues scheduling based on the set of successful nodes, and a stage rerun only clears the target node and its graph successors.
- Task initialization is decoupled from workflow execution, running tasks in the background on a named thread pool, so the task creation endpoint can return a task snapshot immediately.
- A replayable SSE event channel isolated per task has been added; running tasks support live subscription, and completed tasks support history replay from the database.
- SSE events are persisted to `agent_task_event`, so they can still be replayed in event order after the application restarts.
- Idempotent task creation, task cancellation, overall timeout, rerunning a specified stage, and automatic recovery of unfinished tasks on application startup are implemented.
- Optional AgentScope calls have been added to core stages: when the LLM is enabled, stage Agents generate the interpretation; when it is not, the system falls back to local deterministic analysis and states this clearly
│   └── marketdata            # 东方财富数据采集 Provider
├── src/main/resources
│   ├── application.yml       # 默认 H2 演示配置
│   ├── application-mysql.yml # MySQL profile
│   ├── schema.sql            # 表结构
│   └── data.sql              # 演示数据
└── docker-compose.yml        # 可选 MySQL / Redis
```

## 快速启动

启动后端：

```bash
mvnw.cmd spring-boot:run
```

启动前端：

```bash
cd frontend
npm install
npm run dev
```

前端默认通过 Vite 代理访问后端 `/api`，后端地址为：

```text
http://localhost:8080
```

## 可选 MySQL 和 Redis

默认 profile 使用 H2，适合快速演示。需要使用 MySQL 和 Redis 时：

```bash
docker compose up -d
mvnw.cmd spring-boot:run -Dspring-boot.run.profiles=mysql
```

MySQL 配置见 `src/main/resources/application-mysql.yml`。

如果你已经创建过旧版 MySQL 表，需要先执行：

```bash
src/main/resources/sql/upgrade-v2.5-agent-workflow.sql
```

如果你已经执行过早期的 `upgrade-v2.5-agent-workflow.sql`，但缺少阶段输入/输出审计字段，再执行：

```bash
src/main/resources/sql/upgrade-v2.6-agent-stage-audit.sql
```

需要增加任务控制、截止时间和事件持久化能力时，再执行：

```bash
src/main/resources/sql/upgrade-v2.7-agent-task-control.sql
```

需要保存 Agent 思考模式时，再执行：

```bash
src/main/resources/sql/upgrade-v2.8-agent-thinking-mode.sql
```

需要增加状态图模型调用审计表时，再执行：

```bash
src/main/resources/sql/upgrade-v2.9-agent-graph-observability.sql
```

需要增加四类基金池和公开观察榜时，执行：

```bash
src/main/resources/sql/upgrade-v3.0-fund-observation-ranking.sql
```

已经执行过 V3.0，升级观察榜数据日、任务心跳和日榜唯一键时，再执行：

```bash
src/main/resources/sql/upgrade-v3.1-observation-reliability.sql
```

V3.1 会用已有指标快照回填真实数据日、终止遗留的 `RUNNING` 任务，并将历史进入/退出 streak 重置为 0，避免旧版按运行日误累计的状态继续影响榜单。应用不会在 MySQL profile 下自动执行迁移，需由数据库管理员手动执行。

## 公开近期表现观察榜

- 基金池：主动股票型、偏股混合型、债券型、指数型，每类按基金规模选约 100 个基金主体；可识别的 A/C 等份额会合并规模并只选择一个主份额参与排名。
- 评分：完全由已落库净值计算，不调用 LLM。主动股票/偏股混合、债券、指数分别使用类别化权重。
- 样本门槛：至少 133 条有效净值并具备近 6 月收益、最大回撤和波动率才可参与排名。
- 稳定规则：同类基金仅在同一主流数据日内比较；原始 Top 10 为满足条件。连续 3 个不同净值数据日才进入，已在榜基金连续 3 个不同净值数据日不满足才退出。同日重算和周末重复调度不会累计 streak；首次建榜为避免空榜可直接发布当前 Top 10。
- 失败语义：上游某类数据暂不可用时保留原基金池；单只基金同步失败不会中断整批；发布失败时公开接口继续读取最近成功榜单。任务每处理 10 只基金更新进度和心跳，默认 120 分钟无心跳会在启动或下次执行前标记为失败。
- 补偿调度：20:00 执行主同步；22:30 仅在当天 20:00 后无可接受结果时重试；次日 08:00 检查昨日 20:00 至当前的同步结果，不会因为跨自然日而固定重复同步。
- 合规边界：榜单只说明客观历史指标和排序，不回答“应该买哪只”，不构成投资建议。

管理员接口：

```text
POST /api/admin/observations/sync
POST /api/admin/observations/rank
GET  /api/admin/observations/sync-jobs/latest
```

MySQL profile 默认关闭管理员接口。需要手动同步时设置 `FUND_OBSERVATION_ADMIN_ENABLED=true`，并必须在 Nginx/Caddy、VPN 或内网访问策略中保护 `/api/admin/**`。该开关只控制端点是否存在，不提供身份认证；不要将未受保护的管理员接口暴露到公网。

公开接口：

```text
GET /api/observations
GET /api/observations/{ACTIVE_EQUITY|EQUITY_HYBRID|BOND|INDEX}
```

## 市场数据与样本配置

默认市场数据配置如下：

```yaml
fund-copilot:
  market-data:
    eastmoney:
      timeout-seconds: 6
      nav-page-size: 20
      nav-history-size: 320
      request-interval-ms: 300
      demo-fallback-enabled: true
  observation:
    universe-size: 100
    universe-candidate-size: 300
    ranking-size: 10
    entry-streak-days: 3
    exit-streak-days: 3
    sync-history-size: 320
    job-timeout-minutes: 120
    admin-endpoints-enabled: true
```

- `nav-page-size`：东方财富单页请求数量。当前公开接口实际会限制为 20 条。
- `nav-history-size`：单只基金同步和指标计算的目标净值数量。
- `demo-fallback-enabled`：远程同步失败时是否允许生成带 `stale=true` 标记的演示数据。默认 H2 配置为 `true`，MySQL profile 为 `false`。
- 环境变量 `FUND_MARKET_DEMO_FALLBACK_ENABLED` 可以覆盖演示兜底开关。
- `job-timeout-minutes`：运行中任务的心跳超时阈值。
- `admin-endpoints-enabled`：是否注册观察榜管理员接口；MySQL profile 默认 `false`，启用时仍需外层鉴权。

周期收益不会自动缩短观察窗口。有效净值不足 23、67、133、253 条时，对应的近 1 月、3 月、6 月、1 年收益为 `null`。接口同时返回实际样本范围，前端使用样本边界提示解释不可用原因。

## OpenAI 兼容 LLM 配置

默认情况下，Agent 使用本地确定性分析，不依赖真实 LLM Key。需要启用 AgentScope + OpenAI 兼容模型时，在项目根目录创建 `config/application-private.yml`：

```yaml
fund-copilot:
  agent:
    base-url: https://your-openai-compatible-service/v1
    api-key: your_key
    model-name: gpt-5.6-terra
    enable-llm: true
    stage-max-iterations: 3
    final-max-iterations: 6
    request-timeout-seconds: 60
    task-timeout-seconds: 300
```

`application.yml` 会通过 `optional:file:` 自动加载该文件，`config/application-private.yml` 已加入 Git 忽略规则。真实 URL 和密钥不要写入任何受 Git 跟踪的配置。启用后，各分析阶段会调用 AgentScope；调用失败时自动降级到本地确定性分析。

前端思考模式与 OpenAI `reasoning_effort` 的映射：

- 快速思考：`low`
- 适中思考：`medium`，默认值
- 仔细思考：`high`

## 验证命令

后端测试：

```bash
mvn test
```

前端类型检查：

```bash
cd frontend
npm run type-check
```

前端生产构建：

```bash
cd frontend
npm run build
```

## 后续开发方向

V2 完善：

- 增加基金池数据源切换、同步失败告警、规模日期核验和榜单回测监控。
- 将内存任务执行器和 SSE 通道升级为可选的 Redis Stream / 消息队列方案，支持多实例部署。
- 增加事件归档、任务并发配额、模型调用限流、成本核算和超时分类。
- 为东方财富 Provider 增加更完整的 fixture 测试和数据源失败降级测试。
- 增强前端历史报告检索、模型调用筛选和多基金对比。

V3 数据增强与 RAG：

- 接入基金公告、招募说明书、基金合同、定期报告。
- 引入 Elasticsearch 或向量库，实现基金规则和公告问答。
- 增加数据新鲜度、来源可信度和解析失败监控。

V4 产品化客服：

- 增加用户体系、会话历史、权限控制、审计日志和人工转接。
- 对接真实业务系统的持仓、订单、交易状态查询能力。
- 支持 Web、企微、钉钉或客服系统等多渠道接入。

## 合规说明

本项目当前仅用于学习、演示和技术验证。系统输出内容仅基于公开数据和历史表现做信息分析，不构成任何投资建议、收益承诺或买卖依据。基金有风险，投资需谨慎。


---

### 📡 Follow

free trading signals — daily picks → https://194-242-56-10.sslip.io/m/gh
