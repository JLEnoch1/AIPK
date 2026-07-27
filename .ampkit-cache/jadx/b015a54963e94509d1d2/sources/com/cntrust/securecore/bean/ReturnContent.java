package com.cntrust.securecore.bean;

import defpackage.ko4;

/* JADX INFO: loaded from: classes3.dex */
public class ReturnContent {
    public String ID;
    public String PIN_ID;
    public String R;
    public String S2;
    public String S3;
    public String pubKey;

    public String getID() {
        return this.ID;
    }

    public String getPIN_ID() {
        return this.PIN_ID;
    }

    public String getPubKey() {
        return this.pubKey;
    }

    public String getR() {
        return this.R;
    }

    public String getS2() {
        return this.S2;
    }

    public String getS3() {
        return this.S3;
    }

    public void setID(String str) {
        this.ID = str;
    }

    public void setPIN_ID(String str) {
        this.PIN_ID = str;
    }

    public void setPubKey(String str) {
        this.pubKey = str;
    }

    public void setR(String str) {
        this.R = str;
    }

    public void setS2(String str) {
        this.S2 = str;
    }

    public void setS3(String str) {
        this.S3 = str;
    }

    public String toString() {
        StringBuilder sbA = ko4.a("ReturnContent{ID='");
        sbA.append(this.ID);
        sbA.append('\'');
        sbA.append(", pubKey='");
        sbA.append(this.pubKey);
        sbA.append('\'');
        sbA.append(", R='");
        sbA.append(this.R);
        sbA.append('\'');
        sbA.append(", S2='");
        sbA.append(this.S2);
        sbA.append('\'');
        sbA.append(", S3='");
        sbA.append(this.S3);
        sbA.append('\'');
        sbA.append(", PIN_ID='");
        sbA.append(this.PIN_ID);
        sbA.append('\'');
        sbA.append('}');
        return sbA.toString();
    }
}
