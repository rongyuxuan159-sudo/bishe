<template>
  <div class="ai-assistant">
    <div class="container">
      <h1>AI助手</h1>
      <div class="chat-container">
        <div class="chat-header">
          <h2>心理健康AI助手</h2>
          <p>您可以向我咨询任何心理健康相关的问题，我会尽力为您提供帮助。</p>
        </div>
        <div class="chat-messages" ref="chatMessages">
          <div class="message bot-message">
            <div class="message-content">
              <p>您好！我是心理健康AI助手，有什么可以帮助您的吗？</p>
            </div>
          </div>
          <div v-for="(message, index) in messages" :key="index" :class="['message', message.type === 'user' ? 'user-message' : 'bot-message']">
            <div class="message-content">
              <p>{{ message.content }}</p>
            </div>
          </div>
        </div>
        <div class="chat-input">
          <input type="text" v-model="inputMessage" @keyup.enter="sendMessage" placeholder="请输入您的问题...">
          <button @click="sendMessage">发送</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, watch } from 'vue';

const messages = ref([]);
const inputMessage = ref('');
const chatMessages = ref(null);

// 模拟AI回复
const getAIResponse = (message) => {
  // 简单的回复逻辑
  if (message.includes('压力') || message.includes('焦虑')) {
    return '压力和焦虑是常见的心理问题，您可以尝试通过深呼吸、冥想、运动等方式来缓解。如果情况严重，建议您寻求专业心理咨询。';
  } else if (message.includes('抑郁') || message.includes('情绪')) {
    return '情绪低落是正常的，但如果持续时间较长，影响到日常生活，建议您及时寻求帮助。保持规律的生活作息、与朋友家人交流、适当运动都有助于改善情绪。';
  } else if (message.includes('失眠') || message.includes('睡眠')) {
    return '良好的睡眠对心理健康非常重要。建议您保持规律的作息时间，睡前避免使用电子设备，创造安静舒适的睡眠环境。如果失眠问题严重，建议咨询医生。';
  } else if (message.includes('人际关系') || message.includes('社交')) {
    return '良好的人际关系对心理健康至关重要。建议您主动与他人交流，学会倾听和表达，尊重他人的观点，建立健康的边界。';
  } else {
    return '感谢您的咨询。如果您有任何心理健康相关的问题，都可以随时向我咨询。您也可以尝试使用我们的心理测评功能，了解自己的心理健康状况。';
  }
};

const sendMessage = () => {
  if (inputMessage.value.trim() === '') return;
  
  // 添加用户消息
  messages.value.push({
    type: 'user',
    content: inputMessage.value
  });
  
  // 清空输入框
  const message = inputMessage.value;
  inputMessage.value = '';
  
  // 模拟AI回复
  setTimeout(() => {
    const response = getAIResponse(message);
    messages.value.push({
      type: 'bot',
      content: response
    });
    // 滚动到底部
    scrollToBottom();
  }, 1000);
  
  // 滚动到底部
  scrollToBottom();
};

const scrollToBottom = () => {
  setTimeout(() => {
    if (chatMessages.value) {
      chatMessages.value.scrollTop = chatMessages.value.scrollHeight;
    }
  }, 100);
};

// 监听消息变化，自动滚动到底部
watch(messages, () => {
  scrollToBottom();
}, { deep: true });
</script>

<style scoped>
.ai-assistant {
  min-height: 100vh;
  padding: 40px 20px;
  background-color: #f5f7fa;
}

.container {
  max-width: 800px;
  margin: 0 auto;
}

h1 {
  text-align: center;
  color: #333;
  margin-bottom: 40px;
  font-size: 2.5rem;
}

.chat-container {
  background-color: #fff;
  border-radius: 10px;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
  overflow: hidden;
}

.chat-header {
  background-color: #409EFF;
  color: #fff;
  padding: 20px;
  text-align: center;
}

.chat-header h2 {
  margin-bottom: 10px;
  font-size: 1.8rem;
}

.chat-header p {
  font-size: 1rem;
  opacity: 0.9;
}

.chat-messages {
  height: 500px;
  overflow-y: auto;
  padding: 20px;
}

.message {
  margin-bottom: 20px;
  display: flex;
}

.user-message {
  justify-content: flex-end;
}

.bot-message {
  justify-content: flex-start;
}

.message-content {
  max-width: 70%;
  padding: 12px 16px;
  border-radius: 18px;
  line-height: 1.4;
}

.user-message .message-content {
  background-color: #409EFF;
  color: #fff;
  border-bottom-right-radius: 4px;
}

.bot-message .message-content {
  background-color: #f0f0f0;
  color: #333;
  border-bottom-left-radius: 4px;
}

.chat-input {
  display: flex;
  padding: 20px;
  border-top: 1px solid #f0f0f0;
}

.chat-input input {
  flex: 1;
  padding: 12px 16px;
  border: 1px solid #dcdfe6;
  border-radius: 20px;
  outline: none;
  font-size: 1rem;
}

.chat-input button {
  margin-left: 10px;
  padding: 0 20px;
  background-color: #409EFF;
  color: #fff;
  border: none;
  border-radius: 20px;
  cursor: pointer;
  transition: background-color 0.3s ease;
}

.chat-input button:hover {
  background-color: #66b1ff;
}

@media (max-width: 768px) {
  .chat-messages {
    height: 400px;
  }
  
  .message-content {
    max-width: 85%;
  }
  
  h1 {
    font-size: 2rem;
  }
  
  .chat-header h2 {
    font-size: 1.5rem;
  }
}
</style>