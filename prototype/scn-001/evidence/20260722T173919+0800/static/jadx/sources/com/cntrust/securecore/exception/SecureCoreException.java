package com.cntrust.securecore.exception;

/* JADX INFO: loaded from: classes3.dex */
public class SecureCoreException extends Exception {
    private int mError;
    private String message;

    public SecureCoreException(int i) {
        this.message = "";
        this.mError = i;
    }

    public int getError() {
        return this.mError;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return Integer.toString(this.mError) + this.message;
    }

    public SecureCoreException(int i, String str) {
        this.mError = i;
        this.message = str;
    }
}
