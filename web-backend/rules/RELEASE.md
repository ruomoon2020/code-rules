# 规则包发布前 Checklist

> 维护者改 `rules/**` 的完整清单见 `docs/contributing-rules-package.md`。

## 必做

- [ ] SQL / CRUD 规则变更时，核对表与字段注释、UTF-8/`utf8mb4`、四个审计字段及普通业务删除语义，同时核对技术主键发号、字符串 ID 与业务编号边界，跑 B07 / B64 / B70 和受影响的样板集成用例。

- [ ] 分页契约变更时核对三端规则、OpenAPI、样板和评测，确认 `pageNum` 从 1 开始，响应包含 `pageNum`、`pageSize`、`total`、`records`。

- [ ] 更新 `VERSION`、`CHANGELOG.md`
- [ ] 核对 `README.md` 文件清单与磁盘一致（含 `docs/onboarding-new-project.md`）
- [ ] 核对 `contracts/openapi.yaml`（monorepo 根）与 `05-openapi-contract` 描述一致
- [ ] 若契约有变更：确认目标分支已有被接受的 `openapi.baseline.yaml`；首次建立 baseline 须由 Owner 显式批准，禁止用 PR 说明代替门禁
- [ ] 用固定版本 `oasdiff breaking --fail-on WARN` 比对目标分支已发布 baseline；逐项审查 error、warning 与临时忽略项，发布新 baseline 后删除过期例外
- [ ] 核对 `codex/AGENTS.md` 与 `shared/` 存在性
- [ ] 核对 `cursor/*.mdc` 中 `rules/shared/...` 引用有效
- [ ] 核对 `examples/checkstyle`、`examples/ci` 样板存在且 README 有入口
- [ ] 核对 `evals` 用例数与门槛（**计数 SSOT**：`prompts.md` + `rubric.md` + `results-template.md`；`smoke-prompts.md` **只校验 B 编号覆盖，不计入条数**）
- [ ] 运行 `python scripts/validate-rules-package.py` 通过
- [ ] 若改核心 P1 列表：同步 `evals/smoke-prompts.md` 与 `evals/README.md` 套件表
- [ ] 改 eval 主题后：运行 monorepo `python scripts/generate-eval-topic-manifest.py --rules-dir web-backend/rules` 并提交 `evals/topic-manifest.yaml`
- [ ] 若改 AI / 工具安全：确认 B13 语义未漂移，并跑 `evals/ai-tool-safety.md` BAT01–BAT05 **5/5**
- [ ] 确认校验器已检查 `examples/scaffold/` 固定资产、异常可观测性契约和 MyBatis XML 语法
- [ ] 测试 / 可靠性规则变更已核对确定性、flaky 治理、失败证据、并发幂等、兼容迁移和故障演练边界，并运行 Testing Governance B29/B42 **2/2**

## 大版本 / 改 Hard Rules 或 ArchUnit 时追加

- [ ] 跑 **Full** evals：`evals/prompts.md` B01–B71，P0 **8/8**、P1 **≥57/63**（日常可用 Smoke，见 `evals/README.md`）
- [ ] 多库 CI：至少 MySQL + PostgreSQL 迁移或 Testcontainers 通过

## 不要做

- [ ] 生产禁止 `ddl-auto=update`（规则与代码评审双重约束）

## 开源调研规则发布核验

- [ ] 核对 Codex/Cursor 不熟悉功能入口及 AI 生成规则一致；执行 `evals/open-source-research.md` 三项评测并保存证据，未运行须明确标记。
