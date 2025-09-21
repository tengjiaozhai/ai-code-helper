#!/usr/bin/env node

/**
 * 检查后端服务状态的脚本
 */

const http = require('http');

const BACKEND_URL = 'http://localhost:8081';
const HEALTH_PATH = '/api/ai/health';

function checkBackend() {
  return new Promise((resolve, reject) => {
    const req = http.get(`${BACKEND_URL}${HEALTH_PATH}`, (res) => {
      let data = '';
      
      res.on('data', (chunk) => {
        data += chunk;
      });
      
      res.on('end', () => {
        if (res.statusCode === 200) {
          resolve({ status: 'ok', data: data.trim() });
        } else {
          reject(new Error(`HTTP ${res.statusCode}: ${data}`));
        }
      });
    });
    
    req.on('error', (err) => {
      reject(err);
    });
    
    req.setTimeout(5000, () => {
      req.destroy();
      reject(new Error('请求超时'));
    });
  });
}

async function main() {
  console.log('🔍 检查后端服务状态...');
  console.log(`📍 后端地址: ${BACKEND_URL}`);
  
  try {
    const result = await checkBackend();
    console.log('✅ 后端服务正常运行');
    console.log(`📝 响应: ${result.data}`);
    console.log('\n🚀 可以启动前端服务了！');
    process.exit(0);
  } catch (error) {
    console.log('❌ 后端服务不可用');
    console.log(`📝 错误: ${error.message}`);
    console.log('\n💡 解决方案:');
    console.log('1. 确保后端服务已启动');
    console.log('2. 检查端口 8081 是否被占用');
    console.log('3. 验证后端配置是否正确');
    console.log('\n启动后端服务的命令:');
    console.log('mvn spring-boot:run');
    process.exit(1);
  }
}

main();