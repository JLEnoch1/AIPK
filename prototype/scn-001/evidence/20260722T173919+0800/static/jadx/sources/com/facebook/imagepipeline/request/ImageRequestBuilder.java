package com.facebook.imagepipeline.request;

import android.net.Uri;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.request.ImageRequest;
import defpackage.b73;
import defpackage.ki1;
import defpackage.kz2;
import defpackage.lr;
import defpackage.n93;
import defpackage.oy2;
import defpackage.r44;
import defpackage.s63;
import defpackage.uj1;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class ImageRequestBuilder {

    @Nullable
    private s63 l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Uri f9125a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ImageRequest.RequestLevel f9126b = ImageRequest.RequestLevel.FULL_FETCH;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private n93 f9127c = null;
    private ki1 d = ki1.a();
    private ImageRequest.CacheChoice e = ImageRequest.CacheChoice.DEFAULT;
    private boolean f = uj1.e().a();
    private boolean g = false;
    private Priority h = Priority.HIGH;

    @Nullable
    private oy2 i = null;
    private boolean j = true;
    private boolean k = true;

    @Nullable
    private lr m = null;

    public static class BuilderException extends RuntimeException {
        public BuilderException(String str) {
            super("Invalid request builder: " + str);
        }
    }

    private ImageRequestBuilder() {
    }

    public static ImageRequestBuilder b(ImageRequest imageRequest) {
        ImageRequestBuilder imageRequestBuilderZ = q(imageRequest.o()).t(imageRequest.c()).r(imageRequest.a()).s(imageRequest.b()).u(imageRequest.d()).v(imageRequest.e()).w(imageRequest.f()).x(imageRequest.j()).z(imageRequest.i());
        imageRequest.l();
        return imageRequestBuilderZ.A(null).y(imageRequest.k()).B(imageRequest.m());
    }

    public static ImageRequestBuilder q(Uri uri) {
        return new ImageRequestBuilder().C(uri);
    }

    public ImageRequestBuilder A(@Nullable b73 b73Var) {
        return this;
    }

    public ImageRequestBuilder B(@Nullable n93 n93Var) {
        this.f9127c = n93Var;
        return this;
    }

    public ImageRequestBuilder C(Uri uri) {
        kz2.g(uri);
        this.f9125a = uri;
        return this;
    }

    protected void D() {
        Uri uri = this.f9125a;
        if (uri == null) {
            throw new BuilderException("Source must be set!");
        }
        if (r44.j(uri)) {
            if (!this.f9125a.isAbsolute()) {
                throw new BuilderException("Resource URI path must be absolute.");
            }
            if (this.f9125a.getPath().isEmpty()) {
                throw new BuilderException("Resource URI must not be empty");
            }
            try {
                Integer.parseInt(this.f9125a.getPath().substring(1));
            } catch (NumberFormatException unused) {
                throw new BuilderException("Resource URI path must be a resource id.");
            }
        }
        if (r44.e(this.f9125a) && !this.f9125a.isAbsolute()) {
            throw new BuilderException("Asset URI path must be absolute.");
        }
    }

    public ImageRequest a() {
        D();
        return new ImageRequest(this);
    }

    @Nullable
    public lr c() {
        return this.m;
    }

    public ImageRequest.CacheChoice d() {
        return this.e;
    }

    public ki1 e() {
        return this.d;
    }

    public ImageRequest.RequestLevel f() {
        return this.f9126b;
    }

    @Nullable
    public oy2 g() {
        return this.i;
    }

    @Nullable
    public s63 h() {
        return this.l;
    }

    public Priority i() {
        return this.h;
    }

    @Nullable
    public b73 j() {
        return null;
    }

    @Nullable
    public n93 k() {
        return this.f9127c;
    }

    public Uri l() {
        return this.f9125a;
    }

    public boolean m() {
        return this.j && r44.k(this.f9125a);
    }

    public boolean n() {
        return this.g;
    }

    public boolean o() {
        return this.k;
    }

    public boolean p() {
        return this.f;
    }

    public ImageRequestBuilder r(@Nullable lr lrVar) {
        this.m = lrVar;
        return this;
    }

    public ImageRequestBuilder s(ImageRequest.CacheChoice cacheChoice) {
        this.e = cacheChoice;
        return this;
    }

    public ImageRequestBuilder t(ki1 ki1Var) {
        this.d = ki1Var;
        return this;
    }

    public ImageRequestBuilder u(boolean z) {
        this.g = z;
        return this;
    }

    public ImageRequestBuilder v(ImageRequest.RequestLevel requestLevel) {
        this.f9126b = requestLevel;
        return this;
    }

    public ImageRequestBuilder w(oy2 oy2Var) {
        this.i = oy2Var;
        return this;
    }

    public ImageRequestBuilder x(boolean z) {
        this.f = z;
        return this;
    }

    public ImageRequestBuilder y(s63 s63Var) {
        this.l = s63Var;
        return this;
    }

    public ImageRequestBuilder z(Priority priority) {
        this.h = priority;
        return this;
    }
}
