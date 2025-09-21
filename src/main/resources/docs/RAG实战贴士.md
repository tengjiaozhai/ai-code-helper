
---

# `04_tips.md`

```markdown
# 实战小贴士（分割、向量、检索、评估）

## 文档分割
- chunk_size 推荐 500–1000 tokens（或字符），根据模型上下文长度调整；
- overlap（重叠）保留 50–150 字符以防止断裂导致重要信息丢失。

## 向量维度与模型
- 选模型时衡量：准确率（semantic quality） vs 性能/成本；
- 小模型（all-MiniLM-L6-v2）适合快速迭代；大模型（如 BGE/大型 sentence-transformers）适合更高语义需求。

## 向量库选择
- Chroma：易上手、适合本地快速开发。 :contentReference[oaicite:13]{index=13}  
- Milvus：企业级、大规模检索与部署。 :contentReference[oaicite:14]{index=14}  
- FAISS：索引库，通常作为索引层与自定义存储结合使用。 :contentReference[oaicite:15]{index=15}

## 检索与生成结合
- 检索出的上下文过多会触发“提示过长”，建议：先做基于相似度的候选筛选，再用基于稀疏检索或基于规则的二次过滤；
- 可在生成前先对检索结果做简短摘要（reduce）以压缩上下文。

## 评估
- 准确率（precision@k）与人工评价（是否可直接答题）是常用指标；
- 可以用 CodeSearchNet 的训练/验证集做检索性能基准。 :contentReference[oaicite:16]{index=16}
