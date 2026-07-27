package cn.sharesdk.framework;

import cn.sharesdk.framework.authorize.AuthorizeHelper;
import cn.sharesdk.framework.authorize.AuthorizeListener;
import cn.sharesdk.framework.authorize.SSOListener;

/* JADX INFO: loaded from: classes.dex */
public abstract class e implements AuthorizeHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Platform f2737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AuthorizeListener f2738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SSOListener f2739c;

    public e(Platform platform) {
        this.f2737a = platform;
    }

    protected void a(SSOListener sSOListener) {
        this.f2739c = sSOListener;
        cn.sharesdk.framework.authorize.d dVar = new cn.sharesdk.framework.authorize.d();
        dVar.a(sSOListener);
        dVar.a(this);
    }

    protected void b(AuthorizeListener authorizeListener) {
        this.f2738b = authorizeListener;
        cn.sharesdk.framework.authorize.g gVar = new cn.sharesdk.framework.authorize.g();
        gVar.a(this.f2738b);
        gVar.a(this);
    }

    public int c() {
        return this.f2737a.getPlatformId();
    }

    @Override // cn.sharesdk.framework.authorize.AuthorizeHelper
    public AuthorizeListener getAuthorizeListener() {
        return this.f2738b;
    }

    @Override // cn.sharesdk.framework.authorize.AuthorizeHelper
    public Platform getPlatform() {
        return this.f2737a;
    }

    @Override // cn.sharesdk.framework.authorize.AuthorizeHelper
    public SSOListener getSSOListener() {
        return this.f2739c;
    }

    @Override // cn.sharesdk.framework.authorize.AuthorizeHelper
    public cn.sharesdk.framework.authorize.e getSSOProcessor(cn.sharesdk.framework.authorize.d dVar) {
        return null;
    }
}
