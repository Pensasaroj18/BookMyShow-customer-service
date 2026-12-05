package com.alpha.customerservice.dto;

public class MovieDTO {

private int id;
private String title;
private String description;
private String cast;
private String language;
private double duration;

public MovieDTO(String title, String description, String cast, String language, double duration) {
super();
this.title = title;
this.description = description;
this.cast = cast;
this.language = language;
this.duration = duration;
}
public MovieDTO() {
super();
}
public int getId() {
return id;
}
public void setId(int id) {
this.id = id;
}
public String getTitle() {
return title;
}
public void setTitle(String title) {
this.title = title;
}
public String getDescription() {
return description;
}
public void setDescription(String description) {
this.description = description;
}
public String getCast() {
return cast;
}
public void setCast(String cast) {
this.cast = cast;
}
public String getLanguage() {
return language;
}
public void setLanguage(String language) {
this.language = language;
}
public double getDuration() {
return duration;
}
public void setDuration(double duration) {
this.duration = duration;
}

}
