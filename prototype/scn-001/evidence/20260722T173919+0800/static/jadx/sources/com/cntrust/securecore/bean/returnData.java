package com.cntrust.securecore.bean;

import defpackage.ko4;

/* JADX INFO: loaded from: classes3.dex */
public class returnData {
    public ReturnHeader message_header = new ReturnHeader();
    public ReturnContent message_content = new ReturnContent();

    public ReturnContent getMessage_content() {
        return this.message_content;
    }

    public ReturnHeader getMessage_header() {
        return this.message_header;
    }

    public void setMessage_content(ReturnContent returnContent) {
        this.message_content = returnContent;
    }

    public void setMessage_header(ReturnHeader returnHeader) {
        this.message_header = returnHeader;
    }

    public String toString() {
        StringBuilder sbA = ko4.a("message_header:");
        sbA.append(this.message_header.toString());
        sbA.append("message_content:");
        sbA.append(this.message_content.toString());
        return sbA.toString();
    }
}
