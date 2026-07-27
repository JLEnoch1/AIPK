package com.cntrust.securecore.bean;

/* JADX INFO: loaded from: classes3.dex */
public class ReturnHeader {
    public String Buss_id;
    public String ErrorCode;
    public String ErrorInfo;
    public String Version;

    public String getBuss_id() {
        return this.Buss_id;
    }

    public String getErrorCode() {
        return this.ErrorCode;
    }

    public String getErrorInfo() {
        return this.ErrorInfo;
    }

    public String getVersion() {
        return this.Version;
    }

    public void setBuss_id(String str) {
        this.Buss_id = str;
    }

    public void setErrorCode(String str) {
        this.ErrorCode = str;
    }

    public void setErrorInfo(String str) {
        this.ErrorInfo = str;
    }

    public void setVersion(String str) {
        this.Version = str;
    }

    public String toString() {
        return "Buss_id:" + this.Buss_id + " version:" + this.Version + " ErrorCode:" + this.ErrorCode + " ErrorInfo:" + this.ErrorInfo;
    }
}
