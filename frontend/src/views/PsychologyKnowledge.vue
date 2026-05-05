<template>
  <div class="psychology-knowledge">
    <div class="container">
      <h1>心理科普</h1>
      <div class="knowledge-list">
        <div class="knowledge-item">
          <div class="knowledge-image">
            <img src="https://picsum.photos/600/400?random=18" alt="情绪认知">
          </div>
          <div class="knowledge-content">
            <h2>情绪认知</h2>
            <p>情绪认知是指对自己和他人情绪的识别、理解和表达能力。良好的情绪认知能力有助于我们更好地管理情绪，提高心理健康水平。</p>
            <button class="read-more">阅读更多</button>
          </div>
        </div>
        <div class="knowledge-item">
          <div class="knowledge-image">
            <img src="https://picsum.photos/600/400?random=19" alt="情绪管理">
          </div>
          <div class="knowledge-content">
            <h2>情绪管理</h2>
            <p>情绪管理是指通过各种方法和技巧，有效地调节和控制自己的情绪，以达到心理平衡和健康的状态。</p>
            <button class="read-more">阅读更多</button>
          </div>
        </div>
        <div class="knowledge-item">
          <div class="knowledge-image">
            <img src="https://picsum.photos/600/400?random=20" alt="社交技巧">
          </div>
          <div class="knowledge-content">
            <h2>社交技巧</h2>
            <p>良好的社交技巧有助于建立和维护健康的人际关系，提高社会适应能力，减少社交焦虑和压力。</p>
            <button class="read-more">阅读更多</button>
          </div>
        </div>
        <div class="knowledge-item">
          <div class="knowledge-image">
            <img src="https://picsum.photos/600/400?random=21" alt="压力管理">
          </div>
          <div class="knowledge-content">
            <h2>压力管理</h2>
            <p>压力管理是指通过各种方法和技巧，有效地应对和减轻生活和工作中的压力，以保持身心健康。</p>
            <button class="read-more">阅读更多</button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
// 心理科普页面逻辑
</script>

<style scoped>
.psychology-knowledge {
  min-height: 100vh;
  padding: 40px 20px;
  background-color: #f5f7fa;
}

.container {
  max-width: 1200px;
  margin: 0 auto;
}

h1 {
  text-align: center;
  color: #333;
  margin-bottom: 40px;
  font-size: 2.5rem;
}

.knowledge-list {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 30px;
}

.knowledge-item {
  background-color: #fff;
  border-radius: 10px;
  overflow: hidden;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
  transition: transform 0.3s ease;
}

.knowledge-item:hover {
  transform: translateY(-5px);
}

.knowledge-image {
  width: 100%;
  height: 200px;
  overflow: hidden;
}

.knowledge-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.3s ease;
}

.knowledge-item:hover .knowledge-image img {
  transform: scale(1.05);
}

.knowledge-content {
  padding: 20px;
}

.knowledge-content h2 {
  color: #333;
  margin-bottom: 10px;
  font-size: 1.5rem;
}

.knowledge-content p {
  color: #666;
  margin-bottom: 20px;
  line-height: 1.6;
}

.read-more {
  background-color: #409EFF;
  color: #fff;
  border: none;
  padding: 10px 20px;
  border-radius: 5px;
  cursor: pointer;
  transition: background-color 0.3s ease;
}

.read-more:hover {
  background-color: #66b1ff;
}

@media (max-width: 768px) {
  .knowledge-list {
    grid-template-columns: 1fr;
  }
}
</style>