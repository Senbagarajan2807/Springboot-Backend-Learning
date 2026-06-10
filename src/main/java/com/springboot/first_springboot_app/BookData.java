package com.springboot.first_springboot_app;

public class BookData {
    private Integer bookId;
    private String bookName;

    public BookData(){
    }
    public BookData(Integer bookId,String bookName){
        super();
        this.bookId = bookId;
        this.bookName = bookName;
    }

    public Integer getBookId(){
        return bookId;
    }
    public String getBookName(){
        return bookName;
    }
    public void setBookId(Integer bookId){
        this.bookId = bookId;
    }
    public void setBookName(String bookName){
        this.bookName = bookName;
    }

    @Override
    public String toString() {
        return "BookData [bookId=" + bookId + ", bookName=" + bookName + "]";
    }
}
