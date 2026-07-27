package com.facebook.imagepipeline.request;

import android.net.Uri;
import com.facebook.imagepipeline.common.Priority;
import com.huawei.hms.push.constant.RemoteMessageConst;
import defpackage.b73;
import defpackage.ki1;
import defpackage.lr;
import defpackage.n93;
import defpackage.oy2;
import defpackage.ql2;
import defpackage.r44;
import defpackage.r62;
import defpackage.s63;
import defpackage.xr;
import java.io.File;
import javax.annotation.Nullable;
import javax.annotation.concurrent.Immutable;

/* JADX INFO: loaded from: classes3.dex */
@Immutable
public class ImageRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CacheChoice f9122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Uri f9123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f9124c;
    private File d;
    private final boolean e;
    private final boolean f;
    private final ki1 g;
    private final n93 h;

    @Nullable
    private final lr i;
    private final Priority j;
    private final RequestLevel k;
    private final boolean l;
    private final boolean m;

    @Nullable
    private final oy2 n;

    @Nullable
    private final s63 o;

    public enum CacheChoice {
        SMALL,
        DEFAULT
    }

    public enum RequestLevel {
        FULL_FETCH(1),
        DISK_CACHE(2),
        ENCODED_MEMORY_CACHE(3),
        BITMAP_MEMORY_CACHE(4);

        private int mValue;

        RequestLevel(int i) {
            this.mValue = i;
        }

        public static RequestLevel getMax(RequestLevel requestLevel, RequestLevel requestLevel2) {
            return requestLevel.getValue() > requestLevel2.getValue() ? requestLevel : requestLevel2;
        }

        public int getValue() {
            return this.mValue;
        }
    }

    protected ImageRequest(ImageRequestBuilder imageRequestBuilder) {
        this.f9122a = imageRequestBuilder.d();
        Uri uriL = imageRequestBuilder.l();
        this.f9123b = uriL;
        this.f9124c = q(uriL);
        this.e = imageRequestBuilder.p();
        this.f = imageRequestBuilder.n();
        this.g = imageRequestBuilder.e();
        imageRequestBuilder.j();
        this.h = imageRequestBuilder.k() == null ? n93.a() : imageRequestBuilder.k();
        this.i = imageRequestBuilder.c();
        this.j = imageRequestBuilder.i();
        this.k = imageRequestBuilder.f();
        this.l = imageRequestBuilder.m();
        this.m = imageRequestBuilder.o();
        this.n = imageRequestBuilder.g();
        this.o = imageRequestBuilder.h();
    }

    private static int q(Uri uri) {
        if (uri == null) {
            return -1;
        }
        if (r44.k(uri)) {
            return 0;
        }
        if (r44.i(uri)) {
            return r62.c(r62.b(uri.getPath())) ? 2 : 3;
        }
        if (r44.h(uri)) {
            return 4;
        }
        if (r44.e(uri)) {
            return 5;
        }
        if (r44.j(uri)) {
            return 6;
        }
        if (r44.d(uri)) {
            return 7;
        }
        return r44.l(uri) ? 8 : -1;
    }

    @Nullable
    public lr a() {
        return this.i;
    }

    public CacheChoice b() {
        return this.f9122a;
    }

    public ki1 c() {
        return this.g;
    }

    public boolean d() {
        return this.f;
    }

    public RequestLevel e() {
        return this.k;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ImageRequest)) {
            return false;
        }
        ImageRequest imageRequest = (ImageRequest) obj;
        if (ql2.a(this.f9123b, imageRequest.f9123b) && ql2.a(this.f9122a, imageRequest.f9122a) && ql2.a(this.d, imageRequest.d) && ql2.a(this.i, imageRequest.i) && ql2.a(this.g, imageRequest.g)) {
            if (ql2.a(null, null) && ql2.a(this.h, imageRequest.h)) {
                oy2 oy2Var = this.n;
                xr xrVarC = oy2Var != null ? oy2Var.c() : null;
                oy2 oy2Var2 = imageRequest.n;
                return ql2.a(xrVarC, oy2Var2 != null ? oy2Var2.c() : null);
            }
        }
        return false;
    }

    @Nullable
    public oy2 f() {
        return this.n;
    }

    public int g() {
        return 2048;
    }

    public int h() {
        return 2048;
    }

    public int hashCode() {
        oy2 oy2Var = this.n;
        return ql2.b(this.f9122a, this.f9123b, this.d, this.i, this.g, null, this.h, oy2Var != null ? oy2Var.c() : null);
    }

    public Priority i() {
        return this.j;
    }

    public boolean j() {
        return this.e;
    }

    @Nullable
    public s63 k() {
        return this.o;
    }

    @Nullable
    public b73 l() {
        return null;
    }

    public n93 m() {
        return this.h;
    }

    public synchronized File n() {
        if (this.d == null) {
            this.d = new File(this.f9123b.getPath());
        }
        return this.d;
    }

    public Uri o() {
        return this.f9123b;
    }

    public int p() {
        return this.f9124c;
    }

    public boolean r() {
        return this.l;
    }

    public boolean s() {
        return this.m;
    }

    public String toString() {
        return ql2.d(this).b("uri", this.f9123b).b("cacheChoice", this.f9122a).b("decodeOptions", this.g).b("postprocessor", this.n).b(RemoteMessageConst.Notification.PRIORITY, this.j).b("resizeOptions", null).b("rotationOptions", this.h).b("bytesRange", this.i).toString();
    }
}
