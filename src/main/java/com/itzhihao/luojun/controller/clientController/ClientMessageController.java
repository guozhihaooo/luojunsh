package com.itzhihao.luojun.controller.clientController;

import com.itzhihao.luojun.common.R;
import com.itzhihao.luojun.entity.Message;
import com.itzhihao.luojun.service.MessageService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.imageio.ImageIO;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Random;

@Slf4j
@RestController
@RequestMapping("/client/message")
public class ClientMessageController {

    @Autowired
    private MessageService messageService;

    /**
     * 生成验证码
     */
    @GetMapping("/captcha")
    public void captcha(HttpServletRequest request, HttpServletResponse response) throws IOException {
        // 设置响应头
        response.setContentType("image/jpeg");
        response.setHeader("Pragma", "No-cache");
        response.setHeader("Cache-Control", "no-cache");
        response.setDateHeader("Expire", 0);

        // 创建验证码图片
        int width = 100;
        int height = 36;
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics g = image.getGraphics();

        // 设置背景色
        g.setColor(new Color(240, 240, 240));
        g.fillRect(0, 0, width, height);

        // 设置字体，确保数字和符号清晰可见
        g.setFont(new Font("Arial", Font.BOLD, 26));

        // 生成随机验证码（算术题）
        Random random = new Random();
        int num1 = random.nextInt(10) + 1;
        int num2 = random.nextInt(10) + 1;
        int result;
        String captchaText;

        // 随机选择加法或减法
        if (random.nextBoolean()) {
            // 加法
            result = num1 + num2;
            captchaText = num1 + "+" + num2;
        } else {
            // 减法，确保结果不为负数
            if (num1 < num2) {
                int temp = num1;
                num1 = num2;
                num2 = temp;
            }
            result = num1 - num2;
            captchaText = num1 + "-" + num2;
        }

        // 保存答案到session
        HttpSession session = request.getSession();
        session.setAttribute("captchaAnswer", String.valueOf(result));

        // 绘制干扰线
        g.setColor(new Color(200, 200, 200));
        for (int i = 0; i < 5; i++) {
            int x1 = random.nextInt(width);
            int y1 = random.nextInt(height);
            int x2 = random.nextInt(width);
            int y2 = random.nextInt(height);
            g.drawLine(x1, y1, x2, y2);
        }

        // 绘制验证码文字，增加字间距让符号更清晰
        g.setColor(new Color(0, 0, 0));
        FontMetrics fm = g.getFontMetrics();
        int charWidth = fm.stringWidth(captchaText);
        int startX = (width - charWidth) / 2;
        g.drawString(captchaText, startX, 28);

        // 绘制干扰点
        for (int i = 0; i < 30; i++) {
            int x = random.nextInt(width);
            int y = random.nextInt(height);
            g.drawOval(x, y, 2, 2);
        }

        g.dispose();

        // 输出图片
        ImageIO.write(image, "JPEG", response.getOutputStream());
    }

    /**
     * 提交留言
     */
    @PostMapping("/submit")
    public R<String> submit(@RequestBody Message message, HttpServletRequest request) {
        log.info("收到留言提交: {}", message);

        // 验证必填字段
        if (StringUtils.isEmpty(message.getConsultedProduct())) {
            return R.error("请输入产品名称");
        }
        if (StringUtils.isEmpty(message.getYourName())) {
            return R.error("请输入您的姓名");
        }
        if (StringUtils.isEmpty(message.getContactPhone())) {
            return R.error("请输入您的联系电话");
        }

        // 验证验证码
        String captchaAnswer = request.getParameter("captchaAnswer");
        HttpSession session = request.getSession();
        String correctAnswer = (String) session.getAttribute("captchaAnswer");

        if (StringUtils.isEmpty(captchaAnswer)) {
            return R.error("请输入验证码");
        }
        if (correctAnswer == null || !correctAnswer.equals(captchaAnswer)) {
            return R.error("验证码错误");
        }

        // 清除session中的验证码
        session.removeAttribute("captchaAnswer");

        // 设置默认值（客户端提交，无登录用户）
//        message.setIsDeleted(0);
//        message.setCreator(0L); // 设置默认创建人（0表示匿名用户）
//        message.setModifier(0L);

        // 保存留言
        boolean save = messageService.save(message);
        if (save) {
            return R.success("留言提交成功");
        }
        return R.error("留言提交失败");
    }
}
