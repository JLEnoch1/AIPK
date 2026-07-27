package com.netease.nimlib.search.model;

/* JADX INFO: loaded from: classes4.dex */
public class NIMIndexException extends Exception {
    private static final long serialVersionUID = -4045601267315586789L;

    public NIMIndexException(String str) {
        super(str);
    }

    public boolean isBusy() {
        return false;
    }
}
