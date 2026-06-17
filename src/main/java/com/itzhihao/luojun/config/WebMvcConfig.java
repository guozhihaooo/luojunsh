package com.itzhihao.luojun.config;

import com.itzhihao.luojun.common.JacksonObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.CacheControl;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Slf4j
@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    /**
     * 设置静态资源映射（含浏览器缓存策略）
     */
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        log.info("开启静态资源映射");

        // 上传文件映射（产品图/轮播图等）
        registry.addResourceHandler("/img/**")
                .addResourceLocations("file:upload/")
                .setCacheControl(CacheControl.maxAge(7, TimeUnit.DAYS).cachePublic());

        // 图片类资源缓存 7 天（文件名不变则内容不变）
        registry.addResourceHandler("/gateway/images/**")
                .addResourceLocations("classpath:/gateway/images/")
                .setCacheControl(CacheControl.maxAge(7, TimeUnit.DAYS).cachePublic());

        // 第三方库（vue/element-ui/axios）缓存 30 天
        registry.addResourceHandler("/gateway/plugins/**")
                .addResourceLocations("classpath:/gateway/plugins/")
                .setCacheControl(CacheControl.maxAge(30, TimeUnit.DAYS).cachePublic());

        // 自定义 CSS/JS 缓存 1 天
        registry.addResourceHandler("/gateway/js/**", "/gateway/styles/**", "/gateway/api/**")
                .addResourceLocations("classpath:/gateway/js/", "classpath:/gateway/styles/", "classpath:/gateway/api/")
                .setCacheControl(CacheControl.maxAge(1, TimeUnit.DAYS).cachePublic());

        // HTML 页面不缓存（保证及时更新）
        registry.addResourceHandler("/gateway/**")
                .addResourceLocations("classpath:/gateway/")
                .setCacheControl(CacheControl.noCache());

        registry.addResourceHandler("/backend/**").addResourceLocations("classpath:/backend/");
        registry.addResourceHandler("/front/**").addResourceLocations("classpath:/front/");
        registry.addResourceHandler("/baidu_verify_codeva-LzKZ5wgU5t.html").addResourceLocations("classpath:/gateway/");
        registry.addResourceHandler("/sitemap.xml").addResourceLocations("classpath:/gateway/");
    }

    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        registry.addViewController("/").setViewName("forward:/gateway/index.html");
        registry.addViewController("/gateway").setViewName("forward:/gateway/index.html");
        registry.addViewController("/gateway/").setViewName("forward:/gateway/index.html");
        registry.addViewController("/front").setViewName("forward:/front/index.html");
        registry.addViewController("/front/").setViewName("forward:/front/index.html");
        registry.addViewController("/backend").setViewName("forward:/backend/index.html");
        registry.addViewController("/backend/").setViewName("forward:/backend/index.html");
    }

    /**
     * 添加拦截器 — 为低频变更 API 添加浏览器缓存头
     */
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // 系统配置接口缓存 10 分钟（变更频率极低）
        registry.addInterceptor(new CacheHeaderInterceptor(600))
                .addPathPatterns("/client/system/model");

        // 分类树接口缓存 5 分钟
        registry.addInterceptor(new CacheHeaderInterceptor(300))
                .addPathPatterns("/client/product_category/list", "/client/product_category/select/**");

        // 轮播图列表缓存 3 分钟
        registry.addInterceptor(new CacheHeaderInterceptor(180))
                .addPathPatterns("/client/carousel/list");
    }

    /**
     * 扩展 MVC 框架的消息转换器
     */
    @Override
    public void extendMessageConverters(List<HttpMessageConverter<?>> converters) {
        log.info("扩展消息转换器...");
        MappingJackson2HttpMessageConverter messageConverter = new MappingJackson2HttpMessageConverter();
        messageConverter.setObjectMapper(new JacksonObjectMapper());
        converters.add(0, messageConverter);
    }

    /**
     * 轻量级缓存头拦截器 — 为响应添加 Cache-Control max-age
     */
    private static class CacheHeaderInterceptor implements HandlerInterceptor {
        private final int maxAgeSeconds;

        CacheHeaderInterceptor(int maxAgeSeconds) {
            this.maxAgeSeconds = maxAgeSeconds;
        }

        @Override
        public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
            response.setHeader("Cache-Control", "public, max-age=" + maxAgeSeconds);
            return true;
        }
    }
}
