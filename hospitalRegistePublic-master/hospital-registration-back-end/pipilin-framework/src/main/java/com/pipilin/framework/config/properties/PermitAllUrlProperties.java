package com.pipilin.framework.config.properties;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Pattern;
import org.apache.commons.lang3.RegExUtils;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.AnnotationUtils;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.mvc.method.RequestMappingInfo;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;
import com.pipilin.common.annotation.Anonymous;

/**
 * 设置Anonymous注解允许匿名访问的url
 * 
 * @author  931708230@qq.com
 */
@Configuration
public class PermitAllUrlProperties implements InitializingBean, ApplicationContextAware
{
    private static final Pattern PATTERN = Pattern.compile("\\{(.*?)\\}");

    private ApplicationContext applicationContext;

    private List<String> urls = new ArrayList<>();

    public String ASTERISK = "*";

    @Override
    public void afterPropertiesSet()
    {
        RequestMappingHandlerMapping mapping = applicationContext.getBean(RequestMappingHandlerMapping.class);
        Map<RequestMappingInfo, HandlerMethod> map = mapping.getHandlerMethods();

        map.keySet().forEach(info -> {
            HandlerMethod handlerMethod = map.get(info);

            // 获取方法上边的注解 替代path variable 为 *
            Anonymous method = AnnotationUtils.findAnnotation(handlerMethod.getMethod(), Anonymous.class);
            if (method != null) {
                info.getPatternsCondition().getPatterns().forEach(url -> {
                    // 替换路径参数为 *
                    String processedUrl = RegExUtils.replaceAll(url, PATTERN, ASTERISK);
                    urls.add(processedUrl);
                    // 对于DELETE请求，也添加不带路径参数的版本
                    if (info.getMethodsCondition().getMethods().contains(org.springframework.http.HttpMethod.DELETE)) {
                        // 移除最后的路径参数部分
                        int lastSlashIndex = processedUrl.lastIndexOf('/');
                        if (lastSlashIndex > 0 && processedUrl.endsWith("/*")) {
                            String baseUrl = processedUrl.substring(0, lastSlashIndex);
                            urls.add(baseUrl);
                        }
                    }
                });
            }

            // 获取类上边的注解, 替代path variable 为 *
            Anonymous controller = AnnotationUtils.findAnnotation(handlerMethod.getBeanType(), Anonymous.class);
            if (controller != null) {
                info.getPatternsCondition().getPatterns().forEach(url -> {
                    // 替换路径参数为 *
                    String processedUrl = RegExUtils.replaceAll(url, PATTERN, ASTERISK);
                    urls.add(processedUrl);
                });
            }
        });
    }

    @Override
    public void setApplicationContext(ApplicationContext context) throws BeansException
    {
        this.applicationContext = context;
    }

    public List<String> getUrls()
    {
        return urls;
    }

    public void setUrls(List<String> urls)
    {
        this.urls = urls;
    }
}
