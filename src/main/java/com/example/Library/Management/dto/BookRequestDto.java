package com.example.Library.Management.dto;

import com.example.Library.Management.model.Author;
import jakarta.persistence.*;

//client to server
public class BookRequestDto {

    private String name;
    private int pages;
    private int authorId;

    public int getAuthorId() {
        return authorId;
    }

    public void setAuthorId(int authorId) {
        this.authorId = authorId;
    }




    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
        this.pages = pages;
    }


}
