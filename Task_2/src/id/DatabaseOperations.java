package com.Example.id;

public class DatabaseOperations {
    private String url ;
    private String username ;
    private String password ;

    public void setUrl(String url){
        this.url =url;
    }
    public void setUsername(String username){
        this.username = username ;
    }
    public void setPassword(String password){
        this.password = password ;
    }
    public void insretItemIntodb(String item){
        System.out.println(String.format("%s has been insert into db with username = %s , url = %s , password = %s",item,username,url,password));
    }
}
