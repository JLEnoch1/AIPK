package com.bytedance.msdk.api.r.j.xt.m;

import android.content.Context;
import androidx.annotation.Nullable;
import com.bytedance.msdk.api.r.j.xt.cw.xt;
import com.bytedance.sdk.openadsdk.core.wq.r;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j extends r {
    private static final String cw = "TTMediationSDK_" + j.class.getSimpleName();
    private xt r;
    private final AtomicBoolean up = new AtomicBoolean(false);
    protected long j = 0;
    protected int xt = 0;

    public void ae() {
        this.xt = 0;
        this.j = 0L;
    }

    public final void cw() {
        this.up.set(true);
    }

    public abstract String j();

    @Nullable
    public String j(Context context, Map<String, Object> map) {
        return null;
    }

    public abstract void j(Context context, xt xtVar, Map<String, Object> map);

    public int m() {
        return this.xt;
    }

    public final boolean r() {
        return this.up.get();
    }

    public long up() {
        return this.j;
    }

    public abstract String xt();

    @Nullable
    public String xt(Context context, Map<String, Object> map) {
        return null;
    }

    public final void xt(Context context, xt xtVar, Map<String, Object> map) {
        this.up.set(false);
        this.r = xtVar;
        j(context, xtVar, map);
    }
}
