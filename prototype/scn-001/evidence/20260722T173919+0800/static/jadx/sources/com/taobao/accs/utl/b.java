package com.taobao.accs.utl;

import com.alibaba.sdk.android.logger.LogLevel;
import com.taobao.accs.utl.ALog;

/* JADX INFO: loaded from: classes5.dex */
/* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ int[] f18057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final /* synthetic */ int[] f18058b;

    static {
        int[] iArr = new int[ALog.Level.values().length];
        f18058b = iArr;
        try {
            iArr[ALog.Level.D.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f18058b[ALog.Level.V.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f18058b[ALog.Level.I.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f18058b[ALog.Level.W.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f18058b[ALog.Level.E.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f18058b[ALog.Level.L.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        int[] iArr2 = new int[LogLevel.values().length];
        f18057a = iArr2;
        try {
            iArr2[LogLevel.DEBUG.ordinal()] = 1;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            f18057a[LogLevel.INFO.ordinal()] = 2;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            f18057a[LogLevel.WARN.ordinal()] = 3;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            f18057a[LogLevel.ERROR.ordinal()] = 4;
        } catch (NoSuchFieldError unused10) {
        }
    }
}
