# 分诊角色到 Linear 的映射

KIN 团队里**没有** `needs-triage` / `needs-info` / `ready-for-agent` / `ready-for-human` / `wontfix` 这五个标签，不要尝试打标。分诊角色用 Linear 状态流 + assignee + 评论表达：

| 技能角色 | Linear 里怎么落 |
| --- | --- |
| `needs-triage` | issue 未分配处理人（Todo），等维护者评估 |
| `needs-info` | 保持 Todo，评论里 @报告人列出待补信息，等回复 |
| `ready-for-agent` / `ready-for-human` | 指定 assignee 并在评论里附 agent brief；无法委托的原因写在评论里 |
| `wontfix` | 置 `Canceled` 并评论原因；enhancement 拒绝另写 `.out-of-scope/` |
| （完成待验证） | 修复完成、等待 QA 验证时置 **`In QA`** |

## 状态说明

`Backlog`（未排期）→ `Todo`（待处理）→ `In Progress` → `In Review` → `In QA` → `Done`，另有 `Canceled`、`Reopen`。

- `In QA`：处理人修改完成、已提交代码，等 QA/报告人验证。
- 分类用类型标签（`Bug` / `Feature` / `Improvement`），不叫 category 标签。

## 处理流程惯例

- issue 一般按 assignee（处理人）归属，再按创建时间从旧到新处理。
- 处理前先按合理性判断缺陷归属（前端 / 后端 / 边缘端 / 数据配置 / 需一起改）：该谁改就谁改，该一起改就一起改；不属于本仓库改的在 bug 下评论说明结论并反馈对应方即可。
- 处理前先核对是否升级迁移引入：与升级前仓库 `D:\IdeaProjects\meos-control-parent` 对比同类代码。
- 已修复的 bug 按验证规则在对应测试环境（见 `environments.md`）复现/回归后，提交代码并置 `In QA`。
- **不能只改状态**：置 `In QA` 前必须先在 issue 评论区写修复记录，包含问题原因/根因、修复方案、影响范围、提交记录（各仓 commit hash + 提交信息）和验证结果。
