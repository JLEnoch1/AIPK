package com.netease.nimlib.sdk.v2.team.params;

/* JADX INFO: loaded from: classes4.dex */
public class V2NIMUpdateSelfMemberInfoParams {
    private String serverExtension;
    private String teamNick;

    public V2NIMUpdateSelfMemberInfoParams() {
    }

    public String getServerExtension() {
        return this.serverExtension;
    }

    public String getTeamNick() {
        return this.teamNick;
    }

    public boolean isValid() {
        return (this.teamNick == null && this.serverExtension == null) ? false : true;
    }

    public void setServerExtension(String str) {
        this.serverExtension = str;
    }

    public void setTeamNick(String str) {
        this.teamNick = str;
    }

    public V2NIMUpdateSelfMemberInfoParams(String str, String str2) {
        this.teamNick = str;
        this.serverExtension = str2;
    }
}
