package com.taobao.accs.data;

import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.umeng.analytics.pro.ei;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    public static final int SPLIT_DATA_INDEX = 17;
    public static final int SPLIT_DATA_MD5 = 18;
    public static final int SPLIT_DATA_NUMS = 16;
    public static final int SPLIT_TIME_OUT = 15;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f17929a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f17930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f17931c;
    private final String d;
    private long e;
    private ScheduledFuture<?> g;
    private volatile int f = 0;
    private final Map<Integer, byte[]> h = new TreeMap(new b(this));

    public a(String str, int i, String str2) {
        this.f17930b = str;
        this.f17931c = i;
        this.d = str2;
    }

    public void a(long j) {
        if (j <= 0) {
            j = 30000;
        }
        this.g = ThreadPoolExecutorFactory.getScheduledExecutor().schedule(new c(this), j, TimeUnit.MILLISECONDS);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public byte[] a(int r13, int r14, byte[] r15) {
        /*
            Method dump skipped, instruction units count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.taobao.accs.data.a.a(int, int, byte[]):byte[]");
    }

    private static char[] a(byte[] bArr) {
        char[] cArr = new char[bArr.length << 1];
        int i = 0;
        for (byte b2 : bArr) {
            int i2 = i + 1;
            char[] cArr2 = f17929a;
            cArr[i] = cArr2[(b2 & 240) >>> 4];
            i = i2 + 1;
            cArr[i2] = cArr2[b2 & ei.m];
        }
        return cArr;
    }
}
