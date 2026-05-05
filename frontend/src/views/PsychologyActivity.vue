<template>
  <div class="psychology-activity">
    <div class="container">
      <h1>心理活动</h1>
      <div class="activity-list">
        <div class="activity-item">
          <div class="activity-image">
            <img src="https://picsum.photos/600/400?random=22" alt="团体辅导">
          </div>
          <div class="activity-content">
            <h2>团体辅导</h2>
            <p>时间：2026-04-20 14:00-16:00</p>
            <p>地点：心理辅导中心</p>
            <p>内容：通过团体活动，帮助参与者认识自己的情绪，提高情绪管理能力。</p>
            <button class="participate">参与活动</button>
          </div>
        </div>
        <div class="activity-item">
          <div class="activity-image">
            <img src="https://picsum.photos/600/400?random=23" alt="心理工作坊">
          </div>
          <div class="activity-content">
            <h2>心理工作坊</h2>
            <p>时间：2026-04-22 10:00-12:00</p>
            <p>地点：学生活动中心</p>
            <p>内容：通过互动游戏和讨论，帮助参与者学习压力管理技巧。</p>
            <button class="participate">参与活动</button>
          </div>
        </div>
        <div class="activity-item">
          <div class="activity-image">
            <img src="https://picsum.photos/600/400?random=24" alt="心理健康讲座">
          </div>
          <div class="activity-content">
            <h2>心理健康讲座</h2>
            <p>时间：2026-04-25 15:00-17:00</p>
            <p>地点：教学楼A301</p>
            <p>内容：邀请专家讲解大学生心理健康知识，解答常见心理问题。</p>
            <button class="participate">参与活动</button>
          </div>
        </div>
        <div class="activity-item">
          <div class="activity-image">
            <img src="https://picsum.photos/600/400?random=25" alt="户外拓展">
          </div>
          <div class="activity-content">
            <h2>户外拓展</h2>
            <p>时间：2026-04-28 9:00-16:00</p>
            <p>地点：城市公园</p>
            <p>内容：通过户外团队活动，增强团队凝聚力，培养积极心态。</p>
            <button class="participate">参与活动</button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
// 心理活动页面逻辑
</script>

<style scoped>
.psychology-activity {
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

.activity-list {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 30px;
}

.activity-item {
  background-color: #fff;
  border-radius: 10px;
  overflow: hidden;
  box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
  transition: transform 0.3s ease;
}

.activity-item:hover {
  transform: translateY(-5px);
}

.activity-image {
  width: 100%;
  height: 200px;
  overflow: hidden;
}

.activity-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.3s ease;
}

.activity-item:hover .activity-image img {
  transform: scale(1.05);
}

.activity-content {
  padding: 20px;
}

.activity-content h2 {
  color: #333;
  margin-bottom: 10px;
  font-size: 1.5rem;
}

.activity-content p {
  color: #666;
  margin-bottom: 10px;
  line-height: 1.6;
}

.participate {
  background-color: #67C23A;
  color: #fff;
  border: none;
  padding: 10px 20px;
  border-radius: 5px;
  cursor: pointer;
  transition: background-color 0.3s ease;
  margin-top: 10px;
}

.participate:hover {
  background-color: #85ce61;
}

@media (max-width: 768px) {
  .activity-list {
    grid-template-columns: 1fr;
  }
}
</style>