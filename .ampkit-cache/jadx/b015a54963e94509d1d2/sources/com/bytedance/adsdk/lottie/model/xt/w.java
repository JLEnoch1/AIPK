package com.bytedance.adsdk.lottie.model.xt;

import android.graphics.Paint;
import com.bytedance.adsdk.lottie.j.j.kt;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class w implements cw {
    private final j ae;
    private final List<com.bytedance.adsdk.lottie.model.j.xt> cw;
    private final float g;
    private final String j;
    private final com.bytedance.adsdk.lottie.model.j.xt m;
    private final boolean oq;
    private final com.bytedance.adsdk.lottie.model.j.j r;
    private final xt tl;
    private final com.bytedance.adsdk.lottie.model.j.r up;
    private final com.bytedance.adsdk.lottie.model.j.xt xt;

    /* JADX INFO: renamed from: com.bytedance.adsdk.lottie.model.xt.w$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] j;
        static final /* synthetic */ int[] xt;

        static {
            int[] iArr = new int[xt.values().length];
            xt = iArr;
            try {
                iArr[xt.BEVEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                xt[xt.MITER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                xt[xt.ROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[j.values().length];
            j = iArr2;
            try {
                iArr2[j.BUTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                j[j.ROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                j[j.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public enum j {
        BUTT,
        ROUND,
        UNKNOWN;

        public Paint.Cap j() {
            int i = AnonymousClass1.j[ordinal()];
            return i != 1 ? i != 2 ? Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        }
    }

    public enum xt {
        MITER,
        ROUND,
        BEVEL;

        public Paint.Join j() {
            int i = AnonymousClass1.xt[ordinal()];
            if (i == 1) {
                return Paint.Join.BEVEL;
            }
            if (i == 2) {
                return Paint.Join.MITER;
            }
            if (i != 3) {
                return null;
            }
            return Paint.Join.ROUND;
        }
    }

    public w(String str, com.bytedance.adsdk.lottie.model.j.xt xtVar, List<com.bytedance.adsdk.lottie.model.j.xt> list, com.bytedance.adsdk.lottie.model.j.j jVar, com.bytedance.adsdk.lottie.model.j.r rVar, com.bytedance.adsdk.lottie.model.j.xt xtVar2, j jVar2, xt xtVar3, float f, boolean z) {
        this.j = str;
        this.xt = xtVar;
        this.cw = list;
        this.r = jVar;
        this.up = rVar;
        this.m = xtVar2;
        this.ae = jVar2;
        this.tl = xtVar3;
        this.g = f;
        this.oq = z;
    }

    public j ae() {
        return this.ae;
    }

    public com.bytedance.adsdk.lottie.model.j.r cw() {
        return this.up;
    }

    public float g() {
        return this.g;
    }

    @Override // com.bytedance.adsdk.lottie.model.xt.cw
    public com.bytedance.adsdk.lottie.j.j.cw j(com.bytedance.adsdk.lottie.tl tlVar, com.bytedance.adsdk.lottie.m mVar, com.bytedance.adsdk.lottie.model.layer.cw cwVar) {
        return new kt(tlVar, cwVar, this);
    }

    public com.bytedance.adsdk.lottie.model.j.xt m() {
        return this.xt;
    }

    public boolean oq() {
        return this.oq;
    }

    public com.bytedance.adsdk.lottie.model.j.xt r() {
        return this.m;
    }

    public xt tl() {
        return this.tl;
    }

    public List<com.bytedance.adsdk.lottie.model.j.xt> up() {
        return this.cw;
    }

    public com.bytedance.adsdk.lottie.model.j.j xt() {
        return this.r;
    }

    public String j() {
        return this.j;
    }
}
