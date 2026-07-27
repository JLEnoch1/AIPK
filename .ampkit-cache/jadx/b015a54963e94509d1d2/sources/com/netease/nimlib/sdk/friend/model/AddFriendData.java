package com.netease.nimlib.sdk.friend.model;

import com.netease.nimlib.sdk.friend.constant.VerifyType;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class AddFriendData implements Serializable {
    private String account;
    private String msg;
    private VerifyType verifyType;

    public AddFriendData(String str, VerifyType verifyType) {
        this.account = str;
        this.verifyType = verifyType;
    }

    public String getAccount() {
        return this.account;
    }

    public String getMsg() {
        return this.msg;
    }

    public VerifyType getVerifyType() {
        return this.verifyType;
    }

    public AddFriendData(String str, VerifyType verifyType, String str2) {
        this.account = str;
        this.verifyType = verifyType;
        this.msg = str2;
    }
}
