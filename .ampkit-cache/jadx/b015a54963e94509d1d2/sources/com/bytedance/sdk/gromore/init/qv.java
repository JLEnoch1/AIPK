package com.bytedance.sdk.gromore.init;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.pangle.annotations.ForbidWrapParam;
import com.bytedance.sdk.openadsdk.core.AdSdkInitializerHolder;
import com.bytedance.sdk.openadsdk.core.la;
import com.bytedance.sdk.openadsdk.core.rn.h;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import defpackage.o95;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public class qv implements Function<SparseArray<Object>, Object> {
    private final com.bytedance.sdk.openadsdk.core.cw cw;
    private com.bytedance.sdk.gromore.j.xt.j j;
    private cw r;
    private Bundle up;
    private com.bytedance.sdk.openadsdk.core.wq.cw xt;

    public qv(Bundle bundle, com.bytedance.sdk.openadsdk.core.cw cwVar) {
        this.cw = cwVar;
        this.up = bundle;
        up.j();
        Bundle bundle2 = this.up;
        if (bundle2 != null) {
            up.j = bundle2.getLong("call_init_time");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(Context context, com.bytedance.sdk.gromore.j.xt.j jVar, com.bytedance.sdk.openadsdk.core.wq.cw cwVar, long j) {
        up.r = SystemClock.elapsedRealtime();
        cw cwVar2 = new cw();
        this.r = cwVar2;
        cwVar2.j(context, jVar, cwVar, j);
    }

    private void j(final Context context, final PluginValueSet pluginValueSet) {
        com.bytedance.sdk.openadsdk.core.wq.cw cwVar = new com.bytedance.sdk.openadsdk.core.wq.cw(this.j.cw());
        this.xt = cwVar;
        cwVar.j(new com.bytedance.sdk.openadsdk.core.wq.xt() { // from class: com.bytedance.sdk.gromore.init.qv.1
            @Override // com.bytedance.sdk.openadsdk.core.wq.xt
            public void j(boolean z) {
                long j;
                long j2 = 0;
                try {
                    long jLongValue = pluginValueSet.longValue(1, SystemClock.elapsedRealtime());
                    if (jLongValue != 0) {
                        try {
                            up.m = SystemClock.elapsedRealtime() - jLongValue;
                        } catch (Exception unused) {
                            j2 = jLongValue;
                            j = j2;
                        }
                    }
                    j = jLongValue;
                } catch (Exception unused2) {
                }
                if (z) {
                    up.cw = SystemClock.elapsedRealtime();
                    qv qvVar = qv.this;
                    qvVar.j(context, qvVar.j, qv.this.xt, j);
                }
            }
        });
        if (this.cw != null) {
            up.xt = SystemClock.elapsedRealtime();
            this.cw.j(context, pluginValueSet, this.xt);
        } else {
            this.xt.j(0, com.bytedance.sdk.openadsdk.i.up.j().j(false).j(MediationConstant.ErrorCode.ADN_INIT_FAIL).j("init error Initializer is null").xt());
        }
    }

    public boolean j() {
        com.bytedance.sdk.gromore.j.xt.j jVar = this.j;
        if (jVar != null && jVar.j()) {
            com.bytedance.sdk.openadsdk.core.cw cwVar = this.cw;
            return cwVar != null && this.r != null && cwVar.j() && this.r.j();
        }
        com.bytedance.sdk.openadsdk.core.cw cwVar2 = this.cw;
        if (cwVar2 != null) {
            return cwVar2.j();
        }
        return false;
    }

    @Override // java.util.function.Function
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet pluginValueSetK = o95.i(sparseArray).k();
        switch (pluginValueSetK.intValue(-99999987)) {
            case -999002:
                return Boolean.valueOf(j());
            case -999001:
                com.bytedance.sdk.gromore.j.xt.j jVarJ = com.bytedance.sdk.gromore.j.xt.j.j(pluginValueSetK);
                this.j = jVarJ;
                if (jVarJ.r()) {
                    com.bytedance.msdk.j.up.cw.j();
                    com.bytedance.sdk.component.g.j.j();
                }
                if (this.j.vl() && !AdSdkInitializerHolder.isSdkInitSuccess()) {
                    h.j();
                }
                j(pluginValueSetK);
                boolean zFx = v.xt().fx();
                Context context = (Context) pluginValueSetK.objectValue(-998000, Context.class);
                if (!this.j.j() && !zFx) {
                    up.xt = SystemClock.elapsedRealtime();
                    this.cw.apply(sparseArray);
                } else {
                    com.bytedance.msdk.core.qv.j.j().xt();
                    com.bytedance.msdk.core.qv.j.j().j(zFx);
                    j(context, pluginValueSetK);
                }
                break;
            case -999000:
                if (this.cw != null) {
                    com.bytedance.msdk.j.up.cw.xt("TMe", "getManager mediation");
                    la laVarXt = this.cw.xt();
                    if (laVarXt != null) {
                        return new oq(laVarXt);
                    }
                }
                break;
        }
        return o95.d.apply(sparseArray);
    }

    private void j(@ForbidWrapParam PluginValueSet pluginValueSet) {
        try {
            Boolean bool = (Boolean) pluginValueSet.objectValue(14, Boolean.class);
            if (bool != null) {
                com.bytedance.sdk.openadsdk.core.h.j = bool.booleanValue();
            }
        } catch (Exception unused) {
        }
    }
}
