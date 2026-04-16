// 智能客服相关功能
var customerServiceMixin = {
  data() {
    return {
      // 智能客服相关
      chatVisible: false, // 聊天窗口是否显示
      userInput: '', // 用户输入
      unreadCount: 0, // 未读消息数
      isTyping: false, // 机器人是否正在输入
      chatMessages: [], // 聊天记录
      quickReplies: ['有哪些产品？', '产品介绍', '联系方式', '公司地址', '人工客服']
    }
  },
  mounted() {
    // 初始化客服欢迎消息
    this.initChat();
  },
  methods: {
    // 初始化聊天
    initChat() {
      this.chatMessages = [{
        type: 'bot',
        time: this.getCurrentTime(),
        content: '您好！欢迎来到洛钧科技官网 🎉<br>我是智能客服小助手，很高兴为您服务！<br>您可以问我关于产品、公司等问题哦~'
      }];
    },
    // 切换聊天窗口
    toggleChat() {
      this.chatVisible = !this.chatVisible;
      if (this.chatVisible) {
        this.unreadCount = 0;
        this.$nextTick(() => {
          this.scrollToBottom();
        });
      }
    },
    // 发送消息
    sendMessage() {
      if (!this.userInput.trim()) return;
      const userMsg = this.userInput.trim();
      this.chatMessages.push({
        type: 'user',
        time: this.getCurrentTime(),
        content: userMsg
      });
      this.userInput = '';
      this.$nextTick(() => {
        this.scrollToBottom();
      });
      // 模拟机器人回复
      this.simulateBotReply(userMsg);
    },
    // 快捷回复
    sendQuickReply(text) {
      this.userInput = text;
      this.sendMessage();
    },
    // 模拟机器人回复
    simulateBotReply(userMsg) {
      this.isTyping = true;
      const delay = 800 + Math.random() * 1200;
      setTimeout(() => {
        this.isTyping = false;
        const reply = this.getBotReply(userMsg);
        this.chatMessages.push({
          type: 'bot',
          time: this.getCurrentTime(),
          content: reply
        });
        this.$nextTick(() => {
          this.scrollToBottom();
        });
        // 如果窗口未打开，增加未读数
        if (!this.chatVisible) {
          this.unreadCount++;
        }
      }, delay);
    },
    // 获取机器人回复
    getBotReply(msg) {
      const lowerMsg = msg.toLowerCase();
      // 关键词匹配
      if (lowerMsg.includes('产品') || lowerMsg.includes('有哪些')) {
        return '我们洛钧科技主要产品包括：<br>🔹 工业自动化设备<br>🔹 智能制造解决方案<br>🔹 物联网相关产品<br>🔹 定制化技术服务<br><br>您可以点击导航栏的<b>【产品中心】</b>查看详细信息！';
      }
      if (lowerMsg.includes('介绍') || lowerMsg.includes('详情')) {
        return '洛钧科技是一家专注于工业自动化和智能制造的高新技术企业。<br>我们致力于为客户提供优质的产品和技术服务。<br><br>如需了解更多，建议查看<b>【关于我们】</b>页面哦~';
      }
      if (lowerMsg.includes('联系') || lowerMsg.includes('电话') || lowerMsg.includes('客服')) {
        return '您可以通过以下方式联系我们：<br>📞 联系电话：<b>' + (this.ruleForm.contactPhone || '400-xxx-xxxx') + '</b><br>📧 邮箱：<b>' + (this.ruleForm.email || 'service@luojun.com') + '</b><br>🏢 地址：页面底部有详细地址哦~';
      }
      if (lowerMsg.includes('地址') || lowerMsg.includes('位置')) {
        return '我们的公司地址是：<br>📍 <b>' + (this.ruleForm.address || '上海市xxx区xxx路xxx号') + '</b><br><br>欢迎来访！建议提前预约哦~';
      }
      if (lowerMsg.includes('人工') || lowerMsg.includes('真人')) {
        return '如需人工客服，请拨打：<br>📞 <b>' + (this.ruleForm.contactPhone || '400-xxx-xxxx') + '</b><br><br>服务时间：周一至周五 9:00-18:00<br>我会一直在这里为您服务的 😊';
      }
      if (lowerMsg.includes('你好') || lowerMsg.includes('您好') || lowerMsg.includes('hi') || lowerMsg.includes('hello')) {
        return '您好呀！很高兴为您服务 😊<br>请问有什么可以帮助您的吗？<br><br>您可以问我关于产品、公司信息等问题~';
      }
      if (lowerMsg.includes('价格') || lowerMsg.includes('多少钱')) {
        return '关于产品价格，由于产品种类繁多，建议您：<br>1️⃣ 查看<b>【产品中心】</b>了解产品详情<br>2️⃣ 拨打 <b>' + (this.ruleForm.contactPhone || '400-xxx-xxxx') + '</b> 咨询<br>3️⃣ 在<b>【在线留言】</b>留下您的需求<br><br>我们会尽快给您报价的！';
      }
      if (lowerMsg.includes('谢谢') || lowerMsg.includes('感谢')) {
        return '不客气！很高兴能帮助到您 😊<br>如果还有其他问题，随时问我哦~<br>祝您生活愉快！🎉';
      }
      if (lowerMsg.includes('再见') || lowerMsg.includes('拜拜')) {
        return '再见！感谢您的咨询 👋<br>如有任何问题，随时欢迎回来~<br>祝您一切顺利！🌟';
      }
      // 默认回复
      const defaultReplies = [
        '感谢您的咨询！关于这个问题，建议您：<br>📞 拨打我们的客服电话 <b>' + (this.ruleForm.contactPhone || '400-xxx-xxxx') + '</b><br>📧 发送邮件至 <b>' + (this.ruleForm.email || 'service@luojun.com') + '</b><br>💬 或者在<b>【在线留言】</b>页面提交您的问题<br><br>我们会尽快回复您的！',
        '这个问题我需要进一步了解，建议您联系我们的专业客服：<br>📞 电话：<b>' + (this.ruleForm.contactPhone || '400-xxx-xxxx') + '</b><br>他们能给您更专业的解答哦~ 😊',
        '感谢您的关注！您可以先浏览一下我们的<b>【产品中心】</b>和<b>【技术文章】</b>，<br>看看是否有您感兴趣的内容。<br>如有任何问题，随时问我哦~ 🤖'
      ];
      return defaultReplies[Math.floor(Math.random() * defaultReplies.length)];
    },
    // 获取当前时间
    getCurrentTime() {
      const now = new Date();
      return now.getHours().toString().padStart(2, '0') + ':' + now.getMinutes().toString().padStart(2, '0');
    },
    // 滚动到底部
    scrollToBottom() {
      const container = this.$refs.chatMessages;
      if (container) {
        setTimeout(() => {
          container.scrollTop = container.scrollHeight;
        }, 100);
      }
    }
  }
};
