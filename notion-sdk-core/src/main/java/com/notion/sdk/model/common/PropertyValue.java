package com.notion.sdk.model.common;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Represents a property value in Notion.
 */
public class PropertyValue {
    
    @JsonProperty("id")
    private String id;
    
    @JsonProperty("type")
    private String type;
    
    @JsonProperty("title")
    private Object title;
    
    @JsonProperty("rich_text")
    private Object richText;
    
    @JsonProperty("number")
    private Object number;
    
    @JsonProperty("select")
    private Object select;
    
    @JsonProperty("multi_select")
    private Object multiSelect;
    
    @JsonProperty("date")
    private Object date;
    
    @JsonProperty("people")
    private Object people;
    
    @JsonProperty("files")
    private Object files;
    
    @JsonProperty("checkbox")
    private Object checkbox;
    
    @JsonProperty("url")
    private Object url;
    
    @JsonProperty("email")
    private Object email;
    
    @JsonProperty("phone_number")
    private Object phoneNumber;
    
    @JsonProperty("formula")
    private Object formula;
    
    @JsonProperty("relation")
    private Object relation;
    
    @JsonProperty("rollup")
    private Object rollup;
    
    @JsonProperty("created_time")
    private Object createdTime;
    
    @JsonProperty("created_by")
    private Object createdBy;
    
    @JsonProperty("last_edited_time")
    private Object lastEditedTime;
    
    @JsonProperty("last_edited_by")
    private Object lastEditedBy;
    
    // Getters and setters
    public String getId() {
        return id;
    }
    
    public void setId(String id) {
        this.id = id;
    }
    
    public String getType() {
        return type;
    }
    
    public void setType(String type) {
        this.type = type;
    }
    
    public Object getTitle() {
        return title;
    }
    
    public void setTitle(Object title) {
        this.title = title;
    }
    
    public Object getRichText() {
        return richText;
    }
    
    public void setRichText(Object richText) {
        this.richText = richText;
    }
    
    public Object getNumber() {
        return number;
    }
    
    public void setNumber(Object number) {
        this.number = number;
    }
    
    public Object getSelect() {
        return select;
    }
    
    public void setSelect(Object select) {
        this.select = select;
    }
    
    public Object getMultiSelect() {
        return multiSelect;
    }
    
    public void setMultiSelect(Object multiSelect) {
        this.multiSelect = multiSelect;
    }
    
    public Object getDate() {
        return date;
    }
    
    public void setDate(Object date) {
        this.date = date;
    }
    
    public Object getPeople() {
        return people;
    }
    
    public void setPeople(Object people) {
        this.people = people;
    }
    
    public Object getFiles() {
        return files;
    }
    
    public void setFiles(Object files) {
        this.files = files;
    }
    
    public Object getCheckbox() {
        return checkbox;
    }
    
    public void setCheckbox(Object checkbox) {
        this.checkbox = checkbox;
    }
    
    public Object getUrl() {
        return url;
    }
    
    public void setUrl(Object url) {
        this.url = url;
    }
    
    public Object getEmail() {
        return email;
    }
    
    public void setEmail(Object email) {
        this.email = email;
    }
    
    public Object getPhoneNumber() {
        return phoneNumber;
    }
    
    public void setPhoneNumber(Object phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    
    public Object getFormula() {
        return formula;
    }
    
    public void setFormula(Object formula) {
        this.formula = formula;
    }
    
    public Object getRelation() {
        return relation;
    }
    
    public void setRelation(Object relation) {
        this.relation = relation;
    }
    
    public Object getRollup() {
        return rollup;
    }
    
    public void setRollup(Object rollup) {
        this.rollup = rollup;
    }
    
    public Object getCreatedTime() {
        return createdTime;
    }
    
    public void setCreatedTime(Object createdTime) {
        this.createdTime = createdTime;
    }
    
    public Object getCreatedBy() {
        return createdBy;
    }
    
    public void setCreatedBy(Object createdBy) {
        this.createdBy = createdBy;
    }
    
    public Object getLastEditedTime() {
        return lastEditedTime;
    }
    
    public void setLastEditedTime(Object lastEditedTime) {
        this.lastEditedTime = lastEditedTime;
    }
    
    public Object getLastEditedBy() {
        return lastEditedBy;
    }
    
    public void setLastEditedBy(Object lastEditedBy) {
        this.lastEditedBy = lastEditedBy;
    }
}
