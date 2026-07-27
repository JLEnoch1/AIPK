package com.mob.tools.network;

import com.mob.tools.proguard.PublicMemberKeeper;
import com.mob.tools.utils.ReflectHelper;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public abstract class HTTPPart implements PublicMemberKeeper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f13905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private OnReadListener f13906b;

    protected abstract InputStream a() throws Throwable;

    protected abstract long b() throws Throwable;

    public Object getInputStreamEntity() throws Throwable {
        InputStream inputStream = toInputStream();
        long jB = b() - this.f13905a;
        ReflectHelper.importClass("org.apache.http.entity.InputStreamEntity");
        return ReflectHelper.newInstance("InputStreamEntity", inputStream, Long.valueOf(jB));
    }

    public void setOffset(long j) {
        this.f13905a = j;
    }

    public void setOnReadListener(OnReadListener onReadListener) {
        this.f13906b = onReadListener;
    }

    public InputStream toInputStream() throws Throwable {
        return new ByteCounterInputStream(a());
    }
}
