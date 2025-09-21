# RAG（检索增强生成）学习路线与资源（离线优先）

## 目标
构建一个面向编程技术文档的 RAG（Retrieval-Augmented Generation）系统：
1. 抽取/收集编程类文档（PDF/Markdown/源码/问答）；
2. 清洗、分段、生成向量嵌入并存入向量库；
3. 使用检索到的上下文喂给生成模型产生回答。

## 本仓库包含（说明）
- `01_setup.md` —— 环境与向量数据库安装（Chroma / Milvus / FAISS）。
- `02_datasets.md` —— 可直接下载的编程相关数据集（CodeSearchNet、StackOverflow dump 等）。
- `03_pipeline_example.md` —— 基于 Python + LangChain 的 RAG 最小可运行示例（Chroma / Milvus）。
- `04_tips.md` —— 文档分割、向量尺寸、召回/精确率调优建议与常见问题。

## 推荐阅读（在线）
- LangChain 官方 RAG 教程（Python）：构建 RAG 问答应用。 :contentReference[oaicite:0]{index=0}
- Milvus 官方：用 Milvus 构建 RAG 的实践教程。 :contentReference[oaicite:1]{index=1}
