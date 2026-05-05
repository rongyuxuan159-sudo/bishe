<template>
  <div class="culture-news">
    <div class="container">
      <h1>文化资讯</h1>
      <div class="news-list">
        <div class="news-item">
          <div class="news-image">
            <img src="https://picsum.photos/600/400?random=26" alt="文化活动">
          </div>
          <div class="news-content">
            <h2>心理健康文化节顺利举办</h2>
            <p class="news-date">2026-04-15</p>
            <p>我校心理健康文化节于4月10日至14日顺利举办，活动包括心理健康讲座、心理测评、团体辅导等多种形式，吸引了众多学生参与。</p>
            <button class="read-more">阅读更多</button>
          </div>
        </div>
        <div class="news-item">
          <div class="news-image">
            <img src="https://picsum.photos/600/400?random=27" alt="研究成果">
          </div>
          <div class="news-content">
            <h2>我校心理研究团队取得新突破</h2>
            <p class="news-date">2026-04-10</p>
            <p>我校心理研究团队在青少年心理健康领域取得新突破，研究成果发表在国际知名期刊上，为青少年心理健康干预提供了新的理论依据。</p>
            <button class="read-more">阅读更多</button>
          </div>
        </div>
        <div class="news-item">
          <div class="news-image">
            <img src="https://picsum.photos/600/400?random=28" alt="获奖信息">
          </div>
          <div class="news-content">
            <h2>我校心理教师获省级教学成果奖</h2>
            <p class="news-date">2026-04-05</p>
            <p>我校心理教师团队凭借《大学生心理健康教育创新实践》项目获得省级教学成果一等奖，彰显了我校在心理健康教育领域的实力。</p>
            <button class="read-more">阅读更多</button>
          </div>
        </div>
        <div class="news-item">
          <div class="news-image">
            <img src="https://picsum.photos/600/400?random=29" alt="合作交流">
          </div>
          <div class="news-content">
            <h2>我校与多家机构建立心理健康合作关系</h2>
            <p class="news-date">2026-03-30</p>
            <p>我校与多家心理健康机构建立了长期合作关系，将共同开展心理健康教育、研究和服务工作，为学生提供更专业的心理健康支持。</p>
            <button class="read-more">阅读更多</button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
// 文化资讯页面逻辑
</script>

<style scoped>
.culture-news {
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

.news-list {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 30px;
}

.news-item {
  background-color: #fff;
  border-radius: 10px;
  overflow: hidden;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
  transition: transform 0.3s ease;
}

.news-item:hover {
  transform: translateY(-5px);
}

.news-image {
  width: 100%;
  height: 200px;
  overflow: hidden;
}

.news-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.3s ease;
}

.news-item:hover .news-image img {
  transform: scale(1.05);
}

.news-content {
  padding: 20px;
}

.news-content h2 {
  color: #333;
  margin-bottom: 10px;
  font-size: 1.5rem;
}

.news-date {
  color: #999;
  font-size: 0.9rem;
  margin-bottom: 10px;
}

.news-content p {
  color: #666;
  margin-bottom: 20px;
  line-height: 1.6;
}

.read-more {
  background-color: #E6A23C;
  color: #fff;
  border: none;
  padding: 10px 20px;
  border-radius: 5px;
  cursor: pointer;
  transition: background-color 0.3s ease;
}

.read-more:hover {
  background-color: #ebb563;
}

@media (max-width: 768px) {
  .news-list {
    grid-template-columns: 1fr;
  }
}
</style>