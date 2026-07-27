package com.facebook.stetho.dumpapp;

/* JADX INFO: loaded from: classes3.dex */
class UnexpectedFrameException extends DumpappFramingException {
    public UnexpectedFrameException(byte b2, byte b3) {
        super("Expected '" + ((int) b2) + "', got: '" + ((int) b3) + "'");
    }
}
