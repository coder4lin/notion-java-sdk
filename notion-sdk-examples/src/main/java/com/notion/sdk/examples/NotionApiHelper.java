package com.notion.sdk.examples;

import com.notion.sdk.model.common.Parent;

import java.util.HashMap;
import java.util.Map;

/**
 * 辅助类：帮助构建正确的 Notion API 请求
 * 
 * 这个类提供了静态方法来构建符合 Notion API 规范的请求对象
 */
public class NotionApiHelper {
    
    /**
     * 创建数据库父对象
     * 
     * @param databaseId 数据库 ID
     * @return Parent 对象
     */
    public static Parent createDatabaseParent(String databaseId) {
        Parent parent = new Parent();
        parent.setType("database_id");
        parent.setDatabaseId(databaseId);
        return parent;
    }
    
    /**
     * 创建页面父对象
     * 
     * @param pageId 页面 ID
     * @return Parent 对象
     */
    public static Parent createPageParent(String pageId) {
        Parent parent = new Parent();
        parent.setType("page_id");
        parent.setPageId(pageId);
        return parent;
    }
    
    /**
     * 创建工作区父对象
     * 
     * @return Parent 对象
     */
    public static Parent createWorkspaceParent() {
        Parent parent = new Parent();
        parent.setType("workspace");
        parent.setWorkspace(true);
        return parent;
    }
    
    /**
     * 创建标题属性
     * 
     * @param title 标题文本
     * @return 标题属性 Map
     */
    public static Map<String, Object> createTitleProperty(String title) {
        Map<String, Object> titleProperty = new HashMap<>();
        titleProperty.put("type", "title");
        
        // 创建文本内容
        Map<String, Object> textContent = new HashMap<>();
        textContent.put("type", "text");
        textContent.put("text", Map.of("content", title));
        
        titleProperty.put("title", new Object[]{textContent});
        return titleProperty;
    }
    
    /**
     * 创建富文本属性
     * 
     * @param content 文本内容
     * @return 富文本属性 Map
     */
    public static Map<String, Object> createRichTextProperty(String content) {
        Map<String, Object> richTextProperty = new HashMap<>();
        richTextProperty.put("type", "rich_text");
        
        // 创建文本内容
        Map<String, Object> textContent = new HashMap<>();
        textContent.put("type", "text");
        textContent.put("text", Map.of("content", content));
        
        richTextProperty.put("rich_text", new Object[]{textContent});
        return richTextProperty;
    }
    
    /**
     * 创建数字属性
     * 
     * @param number 数字值
     * @return 数字属性 Map
     */
    public static Map<String, Object> createNumberProperty(Number number) {
        Map<String, Object> numberProperty = new HashMap<>();
        numberProperty.put("type", "number");
        numberProperty.put("number", number);
        return numberProperty;
    }
    
    /**
     * 创建选择属性
     * 
     * @param optionName 选项名称
     * @return 选择属性 Map
     */
    public static Map<String, Object> createSelectProperty(String optionName) {
        Map<String, Object> selectProperty = new HashMap<>();
        selectProperty.put("type", "select");
        selectProperty.put("select", Map.of("name", optionName));
        return selectProperty;
    }
    
    /**
     * 创建多选属性
     * 
     * @param optionNames 选项名称数组
     * @return 多选属性 Map
     */
    public static Map<String, Object> createMultiSelectProperty(String... optionNames) {
        Map<String, Object> multiSelectProperty = new HashMap<>();
        multiSelectProperty.put("type", "multi_select");
        
        Object[] options = new Object[optionNames.length];
        for (int i = 0; i < optionNames.length; i++) {
            options[i] = Map.of("name", optionNames[i]);
        }
        
        multiSelectProperty.put("multi_select", options);
        return multiSelectProperty;
    }
    
    /**
     * 创建日期属性
     * 
     * @param date 日期字符串 (ISO 8601 格式)
     * @return 日期属性 Map
     */
    public static Map<String, Object> createDateProperty(String date) {
        Map<String, Object> dateProperty = new HashMap<>();
        dateProperty.put("type", "date");
        dateProperty.put("date", Map.of("start", date));
        return dateProperty;
    }
    
    /**
     * 创建复选框属性
     * 
     * @param checked 是否选中
     * @return 复选框属性 Map
     */
    public static Map<String, Object> createCheckboxProperty(boolean checked) {
        Map<String, Object> checkboxProperty = new HashMap<>();
        checkboxProperty.put("type", "checkbox");
        checkboxProperty.put("checkbox", checked);
        return checkboxProperty;
    }
    
    /**
     * 创建 URL 属性
     * 
     * @param url URL 地址
     * @return URL 属性 Map
     */
    public static Map<String, Object> createUrlProperty(String url) {
        Map<String, Object> urlProperty = new HashMap<>();
        urlProperty.put("type", "url");
        urlProperty.put("url", url);
        return urlProperty;
    }
    
    /**
     * 创建邮箱属性
     * 
     * @param email 邮箱地址
     * @return 邮箱属性 Map
     */
    public static Map<String, Object> createEmailProperty(String email) {
        Map<String, Object> emailProperty = new HashMap<>();
        emailProperty.put("type", "email");
        emailProperty.put("email", email);
        return emailProperty;
    }
    
    /**
     * 创建电话号码属性
     * 
     * @param phone 电话号码
     * @return 电话号码属性 Map
     */
    public static Map<String, Object> createPhoneNumberProperty(String phone) {
        Map<String, Object> phoneProperty = new HashMap<>();
        phoneProperty.put("type", "phone_number");
        phoneProperty.put("phone_number", phone);
        return phoneProperty;
    }
}
