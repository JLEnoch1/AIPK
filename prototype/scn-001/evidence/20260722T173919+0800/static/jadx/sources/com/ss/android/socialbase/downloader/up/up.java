package com.ss.android.socialbase.downloader.up;

/* JADX INFO: loaded from: classes5.dex */
public class up extends j {
    private final long j;
    private final long xt;

    public up(long j, long j2) {
        super(1006, String.format("space is not enough required space is : %s but available space is :%s", String.valueOf(j2), String.valueOf(j)));
        this.j = j;
        this.xt = j2;
    }

    public long r() {
        return this.j;
    }

    public long up() {
        return this.xt;
    }
}
