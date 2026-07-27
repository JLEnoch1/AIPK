package com.facebook.drawee.backends.pipeline;

import android.content.Context;
import android.net.Uri;
import com.facebook.common.internal.ImmutableList;
import com.facebook.drawee.controller.AbstractDraweeControllerBuilder;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import defpackage.bs;
import defpackage.cj1;
import defpackage.hl0;
import defpackage.ij1;
import defpackage.iw2;
import defpackage.n93;
import defpackage.s40;
import defpackage.s63;
import defpackage.tj1;
import defpackage.vx;
import defpackage.wl0;
import defpackage.xi1;
import defpackage.xr;
import defpackage.y70;
import defpackage.yx;
import defpackage.z21;
import java.util.Set;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class b extends AbstractDraweeControllerBuilder<b, ImageRequest, yx<vx>, xi1> {
    private final tj1 r;
    private final iw2 s;

    @Nullable
    private ImmutableList<hl0> t;

    @Nullable
    private cj1 u;

    @Nullable
    private ij1 v;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9039a;

        static {
            int[] iArr = new int[AbstractDraweeControllerBuilder.CacheLevel.values().length];
            f9039a = iArr;
            try {
                iArr[AbstractDraweeControllerBuilder.CacheLevel.FULL_FETCH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9039a[AbstractDraweeControllerBuilder.CacheLevel.DISK_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9039a[AbstractDraweeControllerBuilder.CacheLevel.BITMAP_MEMORY_CACHE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public b(Context context, iw2 iw2Var, tj1 tj1Var, Set<s40> set) {
        super(context, set);
        this.r = tj1Var;
        this.s = iw2Var;
    }

    public static ImageRequest.RequestLevel B(AbstractDraweeControllerBuilder.CacheLevel cacheLevel) {
        int i = a.f9039a[cacheLevel.ordinal()];
        if (i == 1) {
            return ImageRequest.RequestLevel.FULL_FETCH;
        }
        if (i == 2) {
            return ImageRequest.RequestLevel.DISK_CACHE;
        }
        if (i == 3) {
            return ImageRequest.RequestLevel.BITMAP_MEMORY_CACHE;
        }
        throw new RuntimeException("Cache level" + cacheLevel + "is not supported. ");
    }

    private xr C() {
        ImageRequest imageRequestM = m();
        bs bsVarD = this.r.d();
        if (bsVarD == null || imageRequestM == null) {
            return null;
        }
        return imageRequestM.f() != null ? bsVarD.c(imageRequestM, f()) : bsVarD.a(imageRequestM, f());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.drawee.controller.AbstractDraweeControllerBuilder
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public y70<yx<vx>> i(wl0 wl0Var, String str, ImageRequest imageRequest, Object obj, AbstractDraweeControllerBuilder.CacheLevel cacheLevel) {
        return this.r.a(imageRequest, obj, B(cacheLevel), E(wl0Var));
    }

    @Nullable
    protected s63 E(wl0 wl0Var) {
        if (wl0Var instanceof com.facebook.drawee.backends.pipeline.a) {
            return ((com.facebook.drawee.backends.pipeline.a) wl0Var).V();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.drawee.controller.AbstractDraweeControllerBuilder
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public com.facebook.drawee.backends.pipeline.a u() {
        if (z21.d()) {
            z21.a("PipelineDraweeControllerBuilder#obtainController");
        }
        try {
            wl0 wl0VarN = n();
            String strE = AbstractDraweeControllerBuilder.e();
            com.facebook.drawee.backends.pipeline.a aVarC = wl0VarN instanceof com.facebook.drawee.backends.pipeline.a ? (com.facebook.drawee.backends.pipeline.a) wl0VarN : this.s.c();
            aVarC.X(v(aVarC, strE), strE, C(), f(), this.t, this.u);
            aVarC.Y(this.v);
            return aVarC;
        } finally {
            if (z21.d()) {
                z21.b();
            }
        }
    }

    @Override // defpackage.tl3
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public b a(@Nullable Uri uri) {
        return uri == null ? (b) super.y(null) : (b) super.y(ImageRequestBuilder.q(uri).B(n93.b()).a());
    }
}
