package com.bytedance.pangle.log;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private String cw;
    private String j;
    private long r;
    private long up;
    private String xt;

    private j(String str, String str2, String str3) {
        this.j = str;
        this.xt = str2;
        this.cw = str3;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.up = jCurrentTimeMillis;
        this.r = jCurrentTimeMillis;
        ZeusLogger.i(this.j, this.xt + String.format(" watcher[%s]-start", str3));
    }

    public static j j(String str, String str2, String str3) {
        return new j(str, str2, str3);
    }

    public long j(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.up;
        long jCurrentTimeMillis2 = System.currentTimeMillis() - this.r;
        ZeusLogger.i(this.j, this.xt + String.format(" watcher[%s]-%s cost=%s, total=%s", this.cw, str, Long.valueOf(jCurrentTimeMillis), Long.valueOf(jCurrentTimeMillis2)));
        return jCurrentTimeMillis2;
    }

    public long j() {
        return System.currentTimeMillis() - this.r;
    }
}
