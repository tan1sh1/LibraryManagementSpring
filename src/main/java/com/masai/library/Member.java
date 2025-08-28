package com.masai.library;

public class Member {
    private String memberId;
    private String name;

    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Member{id='" + memberId + "', name='" + name + "'}";
    }
}
