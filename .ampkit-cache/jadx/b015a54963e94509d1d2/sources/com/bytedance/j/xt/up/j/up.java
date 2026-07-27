package com.bytedance.j.xt.up.j;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class up {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile up j;
    private Map<com.bytedance.j.xt.cw, cw> cw = new HashMap();
    private xt r;
    private r up;
    private Context xt;

    /* JADX INFO: renamed from: com.bytedance.j.xt.up.j.up$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] j;

        static {
            int[] iArr = new int[com.bytedance.j.xt.cw.values().length];
            j = iArr;
            try {
                iArr[com.bytedance.j.xt.cw.JAVA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                j[com.bytedance.j.xt.cw.ANR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                j[com.bytedance.j.xt.cw.CUSTOM_JAVA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private up(@NonNull Context context) {
        this.xt = context;
        this.r = new xt(this.xt);
        this.up = new r(this.xt);
    }

    public static up j() {
        if (j != null) {
            return j;
        }
        throw new IllegalArgumentException("CrashContextAssembly not init");
    }

    public static void j(Context context) {
        if (j == null) {
            j = new up(context);
        }
    }

    @Nullable
    private cw j(com.bytedance.j.xt.cw cwVar) {
        cw aeVar = this.cw.get(cwVar);
        if (aeVar != null) {
            return aeVar;
        }
        int i = AnonymousClass1.j[cwVar.ordinal()];
        if (i == 1) {
            aeVar = new ae(this.xt, this.r, this.up);
        } else if (i == 2) {
            aeVar = new j(this.xt, this.r, this.up);
        } else if (i == 3) {
            aeVar = new m(this.xt, this.r, this.up);
        }
        if (aeVar != null) {
            this.cw.put(cwVar, aeVar);
        }
        return aeVar;
    }

    public com.bytedance.j.xt.cw.j j(com.bytedance.j.xt.cw cwVar, com.bytedance.j.xt.cw.j jVar) {
        cw cwVarJ;
        return (cwVar == null || (cwVarJ = j(cwVar)) == null) ? jVar : cwVarJ.j(jVar);
    }
}
