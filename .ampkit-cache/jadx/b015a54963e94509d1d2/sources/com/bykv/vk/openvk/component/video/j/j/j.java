package com.bykv.vk.openvk.component.video.j.j;

import android.content.Context;
import android.media.MediaDataSource;
import android.text.TextUtils;
import com.bykv.vk.openvk.component.video.api.cw.r;
import com.bykv.vk.openvk.component.video.j.j.j.cw;
import com.bykv.vk.openvk.component.video.j.j.j.xt;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class j extends MediaDataSource {
    public static final ConcurrentHashMap<String, j> j = new ConcurrentHashMap<>();
    private long cw = -2147483648L;
    private final Context r;
    private final r up;
    private final cw xt;

    public j(Context context, r rVar) {
        this.r = context;
        this.up = rVar;
        this.xt = new xt(context, rVar);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        com.bykv.vk.openvk.component.video.api.m.cw.j("SdkMediaDataSource", "close: ", this.up.av());
        cw cwVar = this.xt;
        if (cwVar != null) {
            cwVar.cw();
        }
        j.remove(this.up.i());
    }

    @Override // android.media.MediaDataSource
    public long getSize() throws IOException {
        if (this.cw == -2147483648L) {
            if (this.r == null || TextUtils.isEmpty(this.up.av())) {
                return -1L;
            }
            this.cw = this.xt.r();
            com.bykv.vk.openvk.component.video.api.m.cw.j("SdkMediaDataSource", "getSize: " + this.cw);
        }
        return this.cw;
    }

    public r j() {
        return this.up;
    }

    @Override // android.media.MediaDataSource
    public int readAt(long j2, byte[] bArr, int i, int i2) throws IOException {
        return this.xt.j(j2, bArr, i, i2);
    }

    public static j j(Context context, r rVar) {
        j jVar = new j(context, rVar);
        j.put(rVar.i(), jVar);
        return jVar;
    }
}
