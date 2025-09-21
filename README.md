# AI 编程小助手

一个基于 Spring Boot 和 Vue.js 的智能编程助手应用，提供实时的编程学习和面试指导。

## 功能特性

- 🤖 智能 AI 对话，专注编程学习和面试指导
- 💬 实时流式对话体验
- 🔄 自动重连和错误恢复
- 📱 响应式设计，支持移动端
- 🎯 专业的编程问题解答

## 技术栈

### 后端
- Spring Boot 2.7.18
- Spring WebFlux (响应式编程)
- LangChain4j (AI 集成)
- Server-Sent Events (SSE)

### 前端
- Vue.js 3
- Vite (构建工具)
- Axios (HTTP 客户端)
- 原生 EventSource (SSE 客户端)

## 快速开始

### 前置要求

- Java 21+
- Node.js 16+
- Maven 3.6+

### 后端启动

1. 进入项目根目录
2. 配置 AI 服务密钥（在 `src/main/resources/application-local.yml` 中）
3. 启动后端服务：

```bash
mvn spring-boot:run
```

后端服务将在 `http://localhost:8081` 启动

### 前端启动

1. 进入前端目录：

```bash
cd frontend
```

2. 安装依赖：

```bash
npm install
```

3. 启动开发服务器：

```bash
npm run dev
```

前端应用将在 `http://localhost:3000` 启动

## API 接口

### 健康检查
```
GET /api/ai/health
```

### 聊天接口
```
GET /api/ai/chat?memoryId={会话ID}&message={消息内容}&messageId={消息ID}
```

- `memoryId`: 会话标识符（必需）
- `message`: 用户消息内容（必需）
- `messageId`: 消息唯一标识符（可选）

返回 Server-Sent Events 格式的流式响应。

## 项目结构

```
├── src/main/java/                 # 后端 Java 代码
│   └── com/tengjiao/aicodehelper/
│       ├── controller/            # 控制器层
│       ├── ai/                    # AI 服务层
│       └── AiCodeHelperApplication.java
├── src/main/resources/            # 后端资源文件
│   ├── application.yml            # 主配置文件
│   └── application-local.yml      # 本地配置文件
├── frontend/                      # 前端代码
│   ├── src/
│   │   ├── components/            # Vue 组件
│   │   ├── services/              # 服务层
│   │   ├── utils/                 # 工具函数
│   │   └── config/                # 配置文件
│   ├── vite.config.js             # Vite 配置
│   └── package.json               # 前端依赖
└── pom.xml                        # Maven 配置
```

## 开发说明

### 前端开发

- 使用 Vue 3 Composition API
- 组件化设计，职责分离
- 响应式状态管理
- 错误边界和重试机制

### 后端开发

- 响应式编程模型
- SSE 流式数据传输
- 统一错误处理
- 内存会话管理

## 部署

### 生产构建

前端：
```bash
cd frontend
npm run build
```

后端：
```bash
mvn clean package
```

### 环境配置

生产环境需要配置：
- AI 服务 API 密钥
- 数据库连接（如需要）
- 日志级别
- 跨域设置

## 故障排除

### 常见问题

1. **后端启动失败**
   - 检查 Java 版本是否为 8+
   - 确认端口 8081 未被占用
   - 验证 AI 服务配置

2. **前端连接失败**
   - 确认后端服务已启动
   - 检查代理配置是否正确
   - 验证网络连接

3. **SSE 连接中断**
   - 检查网络稳定性
   - 确认防火墙设置
   - 查看浏览器控制台错误

## 许可证

MIT License

## 贡献

欢迎提交 Issue 和 Pull Request！