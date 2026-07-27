package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.ParserException;
import defpackage.cq2;
import defpackage.cz3;

/* JADX INFO: loaded from: classes3.dex */
abstract class TagPayloadReader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final cz3 f9425a;

    public static final class UnsupportedFormatException extends ParserException {
        public UnsupportedFormatException(String str) {
            super(str, null, false, 1);
        }
    }

    protected TagPayloadReader(cz3 cz3Var) {
        this.f9425a = cz3Var;
    }

    public final boolean a(cq2 cq2Var, long j) throws ParserException {
        return b(cq2Var) && c(cq2Var, j);
    }

    protected abstract boolean b(cq2 cq2Var) throws ParserException;

    protected abstract boolean c(cq2 cq2Var, long j) throws ParserException;
}
