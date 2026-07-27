package com.taobao.accs.data;

import android.text.TextUtils;
import anet.channel.appmonitor.AppMonitor;
import com.taobao.accs.common.Constants;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.ut.monitor.AssembleMonitor;
import com.taobao.accs.utl.ALog;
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
    */
    public byte[] a(int i, int i2, byte[] bArr) {
        long length;
        long jCurrentTimeMillis;
        if (ALog.isPrintLog(ALog.Level.D)) {
            ALog.d("AssembleMessage", "putBurst", Constants.KEY_DATA_ID, this.f17930b, "index", Integer.valueOf(i));
        }
        byte[] bArr2 = null;
        if (i2 != this.f17931c) {
            ALog.e("AssembleMessage", "putBurst fail as burstNums not match", new Object[0]);
            return null;
        }
        if (i >= 0 && i < i2) {
            synchronized (this) {
                if (this.f != 0) {
                    ALog.e("AssembleMessage", "putBurst fail", "status", Integer.valueOf(this.f));
                } else {
                    if (this.h.get(Integer.valueOf(i)) != null) {
                        ALog.e("AssembleMessage", "putBurst fail as exist old", new Object[0]);
                        return null;
                    }
                    if (this.h.isEmpty()) {
                        this.e = System.currentTimeMillis();
                    }
                    this.h.put(Integer.valueOf(i), bArr);
                    if (this.h.size() == this.f17931c) {
                        byte[] bArr3 = null;
                        for (byte[] bArr4 : this.h.values()) {
                            if (bArr3 == null) {
                                bArr3 = bArr4;
                            } else {
                                byte[] bArr5 = new byte[bArr3.length + bArr4.length];
                                System.arraycopy(bArr3, 0, bArr5, 0, bArr3.length);
                                System.arraycopy(bArr4, 0, bArr5, bArr3.length, bArr4.length);
                                bArr3 = bArr5;
                            }
                        }
                        if (!TextUtils.isEmpty(this.d)) {
                            String str = new String(a(com.taobao.accs.utl.d.a(bArr3)));
                            if (this.d.equals(str)) {
                                bArr2 = bArr3;
                            } else {
                                ALog.w("AssembleMessage", "putBurst fail", Constants.KEY_DATA_ID, this.f17930b, "dataMd5", this.d, "finalDataMd5", str);
                                this.f = 3;
                            }
                        }
                        if (bArr2 != null) {
                            length = bArr2.length;
                            jCurrentTimeMillis = System.currentTimeMillis() - this.e;
                            this.f = 2;
                            ALog.i("AssembleMessage", "putBurst completed", Constants.KEY_DATA_ID, this.f17930b, "length", Long.valueOf(length), "cost", Long.valueOf(jCurrentTimeMillis));
                        } else {
                            length = 0;
                            jCurrentTimeMillis = 0;
                        }
                        AssembleMonitor assembleMonitor = new AssembleMonitor(this.f17930b, String.valueOf(this.f));
                        assembleMonitor.assembleLength = length;
                        assembleMonitor.assembleTimes = jCurrentTimeMillis;
                        AppMonitor.getInstance().commitStat(assembleMonitor);
                        this.h.clear();
                        ScheduledFuture<?> scheduledFuture = this.g;
                        if (scheduledFuture != null) {
                            scheduledFuture.cancel(false);
                        }
                        return bArr2;
                    }
                }
                return null;
            }
        }
        ALog.e("AssembleMessage", "putBurst fail as burstIndex invalid", new Object[0]);
        return null;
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
