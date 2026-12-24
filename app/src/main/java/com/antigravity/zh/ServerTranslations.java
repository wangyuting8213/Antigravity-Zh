package com.antigravity.zh;

import java.util.Map;

/**
 * 服务端下发英文文案的精确译文词典（小写英文 → 简体中文）。
 *
 * 覆盖范围：
 * - 用量页额度标题与模型分组名（QuotaBucket / QuotaGroup）
 * - Remote 插件页分类标题（PluginShelfItem.displayName）
 * - Remote 插件页完整插件描述（PluginItem.summary，1000000144 实机抓取，共 91 条）
 *
 * 注意：全部为精确匹配，不使用前缀/反向前缀匹配，避免误译与碰撞。
 */
final class ServerTranslations {
    private ServerTranslations() {}

    static void fill(Map<String, String> map) {
        // 用量页：额度标题与模型分组名
        map.put("weekly limit remaining", "每周额度剩余");
        map.put("five hour limit remaining", "5 小时额度剩余");
        map.put("daily limit remaining", "每日额度剩余");
        map.put("monthly limit remaining", "每月额度剩余");
        map.put("hourly limit remaining", "每小时额度剩余");
        map.put("gemini models", "Gemini 模型");
        map.put("claude and gpt models", "Claude 和 GPT 模型");

        // Remote 插件页：分类标题
        map.put("more plugins", "更多插件");
        map.put("productivity & project management", "效率与项目管理");
        map.put("cloud hosting & deployment", "云托管与部署");
        map.put("developer tools", "开发者工具");
        map.put("design, creative & media", "设计、创意与媒体");
        map.put("science", "科学");
        map.put("build with google", "使用 Google 构建");
        map.put("google workspace", "Google Workspace");
        map.put("business", "商业");
        map.put("remote plugins", "远程插件");

        // Remote 插件页：插件描述（完整原文精确匹配）
        map.put("accept payments and grow your business. stripe's official mcp server enables ai agents to manage customers, products, prices, payment links, invoices, subscriptions, and refunds, as well as search stripe documentation.",
                "接受付款并发展业务。Stripe 官方 MCP 服务可让 AI 智能体管理客户、产品、价格、支付链接、账单、订阅与退款，并搜索 Stripe 文档。");
        map.put("access and clone github repositories in remote projects",
                "在远程项目中访问和克隆 GitHub 仓库");
        map.put("add auth0 authentication to any app: login, mfa, sso, organizations, rbac, custom domains, and branding. debug auth errors and migrate from other providers.",
                "为任意应用添加 Auth0 身份验证：登录、MFA、SSO、组织、RBAC、自定义域名与品牌定制；调试认证错误并从其他服务商迁移。");
        map.put("add authentication and user management with clerk. skills for setup, frameworks, organizations, billing, webhooks, and testing, plus the clerk mcp server.",
                "使用 Clerk 添加身份验证与用户管理。包含配置、框架、组织、计费、Webhook 与测试技能，以及 Clerk MCP 服务。");
        map.put("agent plugin for pingone multi-tenant. includes skills and a remote mcp server that lets ai agents configure and monitor your pingone environments.",
                "PingOne 多租户智能体插件。包含技能与远程 MCP 服务，让 AI 智能体配置并监控你的 PingOne 环境。");
        map.put("agent skills for neo4j graph database — write cypher queries, design graph models, use drivers, run imports, build graphrag pipelines, run gds algorithms, and manage aura instances.",
                "Neo4j 图数据库智能体技能：编写 Cypher 查询、设计图模型、使用驱动、执行导入、构建 GraphRAG 流水线、运行 GDS 算法及管理 Aura 实例。");
        map.put("alphagenome and major genetics databases to analyze dna variants, gene regulation, and links between genes and disease.",
                "通过 AlphaGenome 与主流遗传学数据库分析 DNA 变异、基因调控以及基因与疾病的关联。");
        map.put("antigravity for science highlights, and an overview of the main science plugins.",
                "Antigravity 科学精选以及主要科学插件概览。");
        map.put("ask a question of the live web and get a table back. keenable select runs many searches, reads the pages and extracts the fields you need in one call. sign in with a keenable account.",
                "向实时网页提问并直接获得表格结果。Keenable SELECT 会在一次调用中执行多次搜索、读取网页并提取所需字段。需使用 Keenable 账号登录。");
        map.put("automate workflows across 10,000+ apps. run one-off actions or build automations for youtube, instagram, gmail, facebook pages, linkedin, slack, pinterest.",
                "在 10,000+ 款应用间自动化工作流。为 YouTube、Instagram、Gmail、Facebook 主页、LinkedIn、Slack、Pinterest 等执行单次操作或构建自动化流程。");
        map.put("bring claude, gpt, kimi & more into antigravity. run a multi-model panel with cross-model reactions, or ask one model for a second opinion. us & canada only.",
                "把 Claude、GPT、Kimi 等模型带进 Antigravity。可运行跨模型互评的多模型评审团，或向单一模型征询第二意见（仅限美国与加拿大）。");
        map.put("build wix apps and headless sites, and manage wix stores, bookings, cms and more, with wix cli skills and the official wix mcp server.",
                "借助 Wix CLI 技能与官方 Wix MCP 服务，构建 Wix 应用与无头站点，并管理 Wix 商店、预约、CMS 等。");
        map.put("build and debug pipelines, manage deployments, investigate security findings, and operate harness with connected tools and reusable workflow skills.",
                "通过连接工具与可复用工作流技能，构建和调试流水线、管理部署、排查安全问题并运维 Harness。");
        map.put("build and deploy base44 full-stack apps: cli project management, javascript/typescript sdk development, and production troubleshooting skills.",
                "构建和部署 Base44 全栈应用：提供 CLI 项目管理、JavaScript/TypeScript SDK 开发与生产环境故障排查技能。");
        map.put("build and deploy on netlify: functions, edge functions, blobs, database, identity, forms, image cdn, caching, and ai gateway, plus the netlify mcp server.",
                "在 Netlify 上构建和部署：函数、边缘函数、Blobs、数据库、身份认证、表单、图片 CDN、缓存与 AI 网关，并提供 Netlify MCP 服务。");
        map.put("build and deploy web apps and ai agents on vercel with skills for next.js, ai sdk, and cloud services, plus the official vercel mcp server.",
                "借助 Next.js、AI SDK 与云服务技能及官方 Vercel MCP 服务，在 Vercel 上构建和部署 Web 应用与 AI 智能体。");
        map.put("build applications and shell workflows with the gemini interactions api, decisions api, live api, embeddings and file search rag, genie 4 interactive worlds, and gemini api cli, including text, image, video, speech, and music generation, managed agents, and real-time multimodal streaming.",
                "使用 Gemini Interactions API、Decisions API、Live API、Embeddings 与文件搜索 RAG、Genie 4 交互世界及 Gemini API CLI 构建应用与 Shell 工作流，涵盖文本/图像/视频/语音/音乐生成、托管智能体与实时多模态流。");
        map.put("build on zoho crm v8: rest api, deluge functions, clientscript, widgets, coql and connections, with live crm data through your zoho mcp server.",
                "基于 Zoho CRM v8 开发：REST API、Deluge 函数、ClientScript、微件、COQL 与连接，并通过 Zoho MCP 服务访问实时 CRM 数据。");
        map.put("build, deploy and manage apps on cloudflare workers, storage and ai, with platform skills and the cloudflare api through one mcp server.",
                "借助平台技能并通过单一 MCP 服务调用 Cloudflare API，在 Cloudflare Workers、存储与 AI 上构建、部署和管理应用。");
        map.put("build, deploy, and operate on google cloud from your coding agent: get a no-cost project (if eligible) and ship a full-stack web app using cloud run and firebase, or work safely in an existing google cloud codebase with gcloud, authentication, and grounded google cloud documentation.",
                "在编码智能体中基于 Google Cloud 构建、部署与运维：符合条件可获取免费项目并使用 Cloud Run 与 Firebase 上线全栈 Web 应用，或借助 gcloud、身份验证与官方文档在现有代码中安全协作。");
        map.put("build, publish, and manage wordpress.com and jetpack-connected sites. draft posts, edit blocks, check traffic stats, moderate comments, and manage plugins.",
                "构建、发布和管理 WordPress.com 及 Jetpack 连接的站点。起草文章、编辑区块、查看流量统计、审核评论并管理插件。");
        map.put("build, test, and debug docusign integrations with developer skills for authentication, template-based signing, envelope status, and troubleshooting.",
                "借助身份验证、模板签署、信封状态与故障排查等开发技能，构建、测试和调试 Docusign 集成。");
        map.put("build, test, and manage n8n workflows and agents through your instance mcp server. use official skills for node setup, credentials, and debugging.",
                "通过实例 MCP 服务构建、测试和管理 n8n 工作流与智能体，并使用官方技能完成节点配置、凭据与调试。");
        map.put("coderabbit is the governance and control layer for agentic software development helping developers trust ai written code.",
                "CodeRabbit 是面向智能体软件开发的治理与控制层，帮助开发者信任 AI 编写的代码。");
        map.put("collection of tools for tandem mass spectrometry (ms/ms) analysis, including spectrum preprocessing, gnps and mona spectral library search, sirius formula prediction, and metfrag and magma fragment annotation.",
                "串联质谱（MS/MS）分析工具集，涵盖谱图预处理、GNPS 与 MoNA 谱库检索、SIRIUS 分子式预测以及 MetFrag 与 MAGMa 碎片注释。");
        map.put("connect antigravity to dropbox to search, inspect, summarize, share, collect uploads, organize folders, and clean up files with confirmation for write actions.",
                "将 Antigravity 连接到 Dropbox，用于搜索、查看、摘要、分享、收集上传、整理文件夹以及在确认写入后清理文件。");
        map.put("connect antigravity to your clickup workspace — manage tasks, track time, and collaborate with your team without switching context.",
                "将 Antigravity 连接到你的 ClickUp 工作区，无需切换上下文即可管理任务、追踪工时并与团队协作。");
        map.put("connect antigravity to your notion workspace with the notion mcp server, plus skills for research, documentation, meeting prep, specs, trackers, and project updates.",
                "通过 Notion MCP 服务将 Antigravity 连接到 Notion 工作区，并提供调研、文档、会议准备、规范、进度追踪与项目更新技能。");
        map.put("connect zoho projects to antigravity to turn tasks and issues into working code. access project context, investigate bugs, and update work items as you develop.",
                "将 Zoho Projects 连接到 Antigravity，将任务与问题转化为可运行代码；在开发过程中访问项目上下文、排查缺陷并更新工作项。");
        map.put("connect to your managed looker mcp server to explore data, run saved looks, build dashboards, and validate lookml.",
                "连接到你的托管 Looker MCP 服务，用于探索数据、运行已保存的 Look、构建仪表盘并验证 LookML。");
        map.put("connect your agent to invideo's ai-native video editor. it trims, grades and mixes on a real timeline while you watch every change land.",
                "将智能体连接到 invideo 的 AI 原生视频编辑器，可在真实时间轴上剪辑、调色与混音，并实时查看每一处修改。");
        map.put("core tools and knowledge required to develop for android.",
                "Android 开发所需的核心工具与知识。");
        map.put("create and edit images with kling image 4.0, generate kling 4.0 and flash videos with supported hdr settings, reuse elements, and track tasks.",
                "使用 Kling Image 4.0 创建和编辑图像，生成支持 HDR 设置的 Kling 4.0 与 Flash 视频，复用元素并追踪任务。");
        map.put("create and send proposals, quotes, and contracts for e-signature. track signing progress and identify documents that need follow-up.",
                "创建并发送提案、报价单与合同以进行电子签署，追踪签署进度并识别需要跟进的文档。");
        map.put("create, edit, review, resize, and brand-check canva designs with the canva mcp server.",
                "通过 Canva MCP 服务创建、编辑、审核、调整尺寸并对 Canva 设计进行品牌检查。");
        map.put("create, run and debug leapwork play tests and runlists, build agents, and hand work to play's ai workflows, right from antigravity.",
                "直接在 Antigravity 中创建、运行和调试 Leapwork Play 测试与运行列表，构建智能体并将任务交由 Play 的 AI 工作流处理。");
        map.put("databricks skills for the cli, apps, lakebase, model serving, lakeflow jobs, spark declarative pipelines, declarative automation bundles (dabs), and classic-to-serverless migration. on cli v1.27.0+, the skills tag cli requests with loaded skill names in the user-agent, sent to your databricks workspace or account and, for some auth types, the token provider. opt out with databricks_cli_disable_telemetry=1.",
                "Databricks 技能：涵盖 CLI、Apps、Lakebase、Model Serving、Lakeflow 作业、Spark 声明式流水线、DABs 及经典架构向无服务器迁移。CLI v1.27.0+ 会在 User-Agent 中附带已加载技能名，可设置 DATABRICKS_CLI_DISABLE_TELEMETRY=1 关闭。");
        map.put("deploy, configure, monitor, and troubleshoot apps, databases, and infrastructure on railway from antigravity with railway's agent skill and hosted mcp server.",
                "借助 Railway 智能体技能与托管 MCP 服务，在 Antigravity 中部署、配置、监控并排查 Railway 上的应用、数据库与基础设施。");
        map.put("equip antigravity with specialized postman skills for the complete api lifecycle. discover, design, test, document, mock, monitor, and improve apis through agent-friendly, filesystem-first workflows.",
                "为 Antigravity 配备覆盖完整 API 生命周期的 Postman 专业技能，以文件系统优先的智能体工作流发现、设计、测试、记录、Mock、监控并改进 API。");
        map.put("generate 3d models from text or images with meshy, then texture them and download game-ready glb, fbx, obj and usdz files, using your meshy credits.",
                "使用 Meshy 从文本或图像生成 3D 模型、生成贴图并下载可用于游戏的 GLB、FBX、OBJ 与 USDZ 文件（消耗 Meshy 额度）。");
        map.put("give your ai agent 600,000+ real app screens, and the skills to use them. includes the mobbin mcp and a skill that redesigns your screen from patterns real apps ship, in your own design system, with the references behind every change.",
                "为 AI 智能体提供 600,000+ 真实应用界面与配套技能。内置 Mobbin MCP，可根据真实线上应用的设计模式在你的设计系统中重绘界面并附带参考依据。");
        map.put("give your agent a real browser: navigate, click, type, screenshot, and extract data from any site, locally or on browserbase cloud browsers.",
                "为智能体提供真实浏览器：可在本地或 Browserbase 云端浏览器上导航、点击、输入、截图并从任意网站提取数据。");
        map.put("integration skill and tools for google maps platform apis",
                "Google Maps Platform API 集成技能与工具");
        map.put("investigate cloud risk from your ide: query orca alerts, assets, attack paths, cves and compliance posture, and triage findings with orca's mcp server.",
                "在 IDE 中排查云端风险：通过 Orca MCP 服务查询告警、资产、攻击路径、CVE 与合规态势，并对发现项进行分类处置。");
        map.put("investigate files, urls, domains and ip addresses with virustotal threat intelligence, analysis and submission recovery.",
                "借助 VirusTotal 威胁情报、分析与提交恢复能力排查文件、URL、域名与 IP 地址。");
        map.put("investigate incidents, check who's on call, and query logs, metrics, traces, errors and rum in better stack. build dashboards and manage uptime monitors.",
                "在 Better Stack 中排查事故、查看值班人员并查询日志、指标、追踪、错误与 RUM，构建仪表盘并管理可用性监控。");
        map.put("investigate production issues with real dynatrace data: problems and root causes, logs, metrics, traces, and vulnerabilities, via skills and the mcp server.",
                "通过技能与 MCP 服务结合真实 Dynatrace 数据排查生产问题：问题与根因、日志、指标、追踪与漏洞。");
        map.put("keep your coding agent up to date with the latest web best practices.",
                "让你的编码智能体始终掌握最新的 Web 最佳实践。");
        map.put("make your coding agent a better engineer",
                "让你的编码智能体成为更出色的工程师");
        map.put("manage any.do personal tasks, workspace boards and sections, subtasks, reminders, and connected calendar events from your agent.",
                "通过智能体管理 Any.do 个人任务、工作区看板与分组、子任务、提醒及关联的日历日程。");
        map.put("manage your bigin crm from antigravity: review pipelines, find contacts and deals, log calls, plan follow-ups, and email customers.",
                "在 Antigravity 中管理 Bigin CRM：查看销售漏斗、查找联系人与交易、记录通话、规划跟进并向客户发送邮件。");
        map.put("official antigravity plugin for mongodb atlas (hosted mcp server + skills). connect to the mongodb-hosted atlas mcp server, explore data, manage collections, optimize queries, generate reliable code, implement best practices, develop advanced features, and more.",
                "MongoDB Atlas 官方 Antigravity 插件（托管 MCP 服务 + 技能）。连接 Atlas MCP 服务，探索数据、管理集合、优化查询、生成可靠代码并践行最佳实践。");
        map.put("official supabase plugin for antigravity with supabase skills and mcp access for project management, database work, auth, storage, and postgres best practices.",
                "Supabase 官方 Antigravity 插件，提供 Supabase 技能与 MCP 访问，用于项目管理、数据库、认证、存储及 Postgres 最佳实践。");
        map.put("official trello plugin with the trello mcp server and a skill for boards, lists, cards, checklists, inbox, and planner.",
                "Trello 官方插件，内置 Trello MCP 服务与涵盖看板、列表、卡片、清单、收件箱及规划器的技能。");
        map.put("official plugin for dart and flutter that installs flutter/dart skills, rules, custom agents, and dart mcp server for building natively compiled, visually stunning applications for mobile, web, desktop, and embedded devices from a single codebase",
                "Dart 与 Flutter 官方插件，安装 Flutter/Dart 技能、规则、自定义智能体及 Dart MCP 服务，用单一代码库构建覆盖移动端、Web、桌面与嵌入式设备的原生编译应用。");
        map.put("packaged workflows for sca remediation, ai sast triage, ci/cd posture, malware response, findings review, endor labs setup, and more.",
                "打包好的工作流：涵盖 SCA 修复、AI SAST 分类、CI/CD 态势评估、恶意软件响应、发现项评审及 Endor Labs 配置等。");
        map.put("plan and track work in monday.com from antigravity: create, update and assign items, write docs, and build forms that turn requests into items.",
                "在 Antigravity 中通过 monday.com 规划与追踪工作：创建、更新和分配事项，撰写文档，并构建将请求转为事项的表单。");
        map.put("prototype, build & run modern apps that users love with firebase's backend, ai, and operational infrastructure.",
                "借助 Firebase 的后端、AI 与运维基础设施，快速原型、构建并运行深受用户喜爱的现代应用。");
        map.put("query arize ax projects, traces, datasets, and experiments from antigravity, with skills for tracing, evals, and prompt optimization.",
                "在 Antigravity 中查询 Arize AX 项目、追踪、数据集与实验，并提供追踪、评估与提示词优化技能。");
        map.put("query grafana cloud metrics, logs, traces and profiles, manage dashboards, alerts and incidents, and ask grafana assistant through the hosted mcp server.",
                "通过托管 MCP 服务查询 Grafana Cloud 指标、日志、追踪与性能分析，管理仪表盘、告警与事故，并向 Grafana Assistant 提问。");
        map.put("read, create, and edit google docs documents",
                "读取、创建和编辑 Google 文档");
        map.put("read, create, and edit google sheets spreadsheets",
                "读取、创建和编辑 Google 电子表格");
        map.put("read, create, and edit google slides presentations",
                "读取、创建和编辑 Google 幻灯片演示文稿");
        map.put("read, create, and manage google calendar events",
                "读取、创建和管理 Google 日历日程");
        map.put("read, search, and manage files in google drive",
                "读取、搜索和管理 Google 云端硬盘文件");
        map.put("reliable automation, in-depth debugging, and performance analysis in chrome using chrome devtools and puppeteer",
                "借助 Chrome DevTools 与 Puppeteer 在 Chrome 中实现可靠自动化、深入调试与性能分析");
        map.put("research u.s. case law, statutes, regulations, and court rules. find authorities, check quotations against opinions, and see how later courts cite a case.",
                "研究美国判例法、成文法、法规与法院规则：查找法律依据、核对判例引文并查看后续法院引用情况。");
        map.put("research us case law, statutes, and regulations, plus live dockets from federal and state courts. a midpage account is required.",
                "研究美国判例法、法规与规章，以及联邦与州法院的实时案件卷宗（需要 Midpage 账号）。");
        map.put("respond to and investigate incidents, manage on-call schedules and escalations, and write runbooks and skills. bundles the official incident.io mcp server.",
                "响应和排查事故、管理值班排期与升级流程，并编写运维手册与技能。内置官方 incident.io MCP 服务。");
        map.put("run, debug and triage tests on the testmu ai cloud, plus kane cli for browser and mobile test automation and rook cli for testing ai agents.",
                "在 TestMu AI 云端运行、调试并分类测试，并附带用于浏览器与移动端自动化测试的 Kane CLI 及测试 AI 智能体的 Rook CLI。");
        map.put("seo workflows on live semrush data: keyword research, site audits, backlinks, competitor, traffic and market analytics, ppc, and ai brand visibility.",
                "基于 Semrush 实时数据的 SEO 工作流：关键词研究、站点审计、外链、竞品/流量与市场分析、PPC 及 AI 品牌可见度。");
        map.put("salaries, jobs & career advice. levels.fyi is your career companion to ensure you get paid fairly and find jobs you'll love.",
                "薪资、职位与职业建议。Levels.fyi 是你的职业伙伴，助你获得公平薪酬并找到心仪工作。");
        map.put("search and read your wispr flow meeting notes, transcripts, scratchpad notes, and calendar events. read-only access to your own account.",
                "搜索和阅读你的 Wispr Flow 会议笔记、转写、随手记与日历日程（对你本人账号的只读访问）。");
        map.put("search and retrieve google health api documentation and android health connect guides via the health developer mcp server.",
                "通过 Health Developer MCP 服务搜索并检索 Google Health API 文档与 Android Health Connect 指南。");
        map.put("search official google home, matter, and openthread documentation and query cloud-to-cloud user feedback integration diagnostics through the google home developer mcp server.",
                "通过 Google Home Developer MCP 服务搜索官方 Google Home、Matter 与 OpenThread 文档，并查询云到云用户反馈集成诊断。");
        map.put("search the web and read any page as clean markdown with keenable, a search engine built for ai agents. keyless: no signup or api key needed.",
                "使用专为 AI 智能体打造的 Keenable 搜索引擎检索网页并以简洁 Markdown 读取任意页面（免密钥、免注册）。");
        map.put("search, read, draft, and send emails in gmail",
                "在 Gmail 中搜索、阅读、起草和发送邮件");
        map.put("search, synthesize, and review scientific literature, clinical trials, and preprints.",
                "搜索、综合并综述科学文献、临床试验与预印本。");
        map.put("set up sentry monitoring, investigate production errors, and configure alerts and releases with expert skills and live context from your sentry projects.",
                "结合专家技能与 Sentry 项目实时上下文配置 Sentry 监控、排查生产错误，并管理告警与发布。");
        map.put("skills for integrating the scandit data capture sdk: product selection, docs and implementation guides for barcode scanning, id capture and smart label capture.",
                "Scandit Data Capture SDK 集成技能：提供条码扫描、证件采集与智能标签采集的产品选型、文档与实现指南。");
        map.put("the ai notepad for meetings. connect to your meeting history and use your conversation context to get things done.",
                "面向会议的 AI 笔记本。连接你的会议历史并结合对话上下文高效完成工作。");
        map.put("the product development system for teams and agents. manage issues, projects, and documents across your linear workspace from antigravity.",
                "面向团队与智能体的产品开发系统。在 Antigravity 中管理 Linear 工作区中的问题、项目与文档。");
        map.put("tools to work with molecules, their properties, and the data associated with them.",
                "用于处理分子、分子性质及相关数据的工具集。");
        map.put("transcribe meetings, interviews, podcasts and videos in 119 languages, then write minutes, show notes and subtitles from the transcripts.",
                "支持 119 种语言的会议、访谈、播客与视频转写，并基于转写稿生成纪要、节目笔记与字幕。");
        map.put("turn figma designs into code and create or edit figma files",
                "将 Figma 设计转化为代码，并创建或编辑 Figma 文件");
        map.put("u.s. immigration law research: published and unpublished bia/aao and federal cases, ina/cfr, uscis policy, citator validity checks, and visa bulletins.",
                "美国移民法研究：涵盖已发布与未发布的 BIA/AAO 及联邦判例、INA/CFR、USCIS 政策、引证效力核查与签证排期。");
        map.put("up-to-date documentation lookup. pull version-specific documentation and code examples directly from source repositories into your coding agent's context.",
                "最新文档检索：直接从源代码仓库拉取特定版本的文档与代码示例到编码智能体上下文中。");
        map.put("use the official crowdstrike-hosted mcp server to work across falcon: detections, cases, threat intel, siem, hosts, vulnerabilities, cloud, and more.",
                "使用官方 CrowdStrike 托管 MCP 服务协作处理 Falcon：检测、案件、威胁情报、SIEM、主机、漏洞与云端等。");
        map.put("using the google antigravity python sdk to build ai agents",
                "使用 Google Antigravity Python SDK 构建 AI 智能体");
        map.put("web search, content extraction, website crawling, url discovery, and deep research for antigravity via tavily's hosted mcp server and skills.",
                "通过 Tavily 托管 MCP 服务与技能为 Antigravity 提供网页搜索、正文提取、站点抓取、URL 发现与深度研究。");
        map.put("zoho desk plugin for antigravity. review, prioritize, and update zoho desk tickets directly from antigravity through zoho desk mcp and includes a ticket prioritization agent for triage and priority updates.",
                "Zoho Desk 的 Antigravity 插件。通过 Zoho Desk MCP 直接审阅、排序和更新工单，并内置工单优先级智能体用于分诊与优先级更新。");
    }
}
