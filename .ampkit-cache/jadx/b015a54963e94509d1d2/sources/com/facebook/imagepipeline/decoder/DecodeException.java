package com.facebook.imagepipeline.decoder;

import defpackage.io0;

/* JADX INFO: loaded from: classes3.dex */
public class DecodeException extends RuntimeException {
    private final io0 mEncodedImage;

    public DecodeException(String str, io0 io0Var) {
        super(str);
        this.mEncodedImage = io0Var;
    }

    public io0 getEncodedImage() {
        return this.mEncodedImage;
    }

    public DecodeException(String str, Throwable th, io0 io0Var) {
        super(str, th);
        this.mEncodedImage = io0Var;
    }
}
