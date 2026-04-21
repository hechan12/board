package com.boot.board.model;

public class Member {

    private String memid;
    private String mempwd;
    private String memname;
    private String nickname;

    public String getMemid() {
        return memid;
    }

    public void setMemid(String memid) {
        this.memid = memid;
    }

    public String getMempwd() {
        return mempwd;
    }

    public void setMempwd(String mempwd) {
        this.mempwd = mempwd;
    }

    public String getMemname() {
        return memname;
    }

    public void setMemname(String memname) {
        this.memname = memname;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }
}