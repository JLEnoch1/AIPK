package com.netease.nimlib.sdk.v2.chatroom.option;

import android.text.TextUtils;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class V2NIMChatroomTagMemberOption implements Serializable {
    private Integer limit;
    private String pageToken;
    private String tag;

    public V2NIMChatroomTagMemberOption() {
    }

    public int getLimit() {
        Integer num = this.limit;
        if (num == null) {
            return 100;
        }
        return num.intValue();
    }

    public String getPageToken() {
        String str = this.pageToken;
        return str == null ? "" : str;
    }

    public String getTag() {
        return this.tag;
    }

    public boolean isValid() {
        if (TextUtils.isEmpty(this.tag)) {
            return false;
        }
        Integer num = this.limit;
        return num == null || num.intValue() > 0;
    }

    public void setLimit(int i) {
        this.limit = Integer.valueOf(i);
    }

    public void setPageToken(String str) {
        this.pageToken = str;
    }

    public void setTag(String str) {
        this.tag = str;
    }

    public V2NIMChatroomTagMemberOption(String str, String str2, Integer num) {
        this.tag = str;
        this.pageToken = str2;
        this.limit = num;
    }
}
