package cn.sharesdk.framework.authorize;

import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public class d extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected SSOListener f2668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e f2669c;

    public void a(SSOListener sSOListener) {
        this.f2668b = sSOListener;
    }

    @Override // com.mob.tools.FakeActivity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.f2669c.a(i, i2, intent);
    }

    @Override // com.mob.tools.FakeActivity
    public void onCreate() {
        e sSOProcessor = this.f2664a.getSSOProcessor(this);
        this.f2669c = sSOProcessor;
        if (sSOProcessor != null) {
            sSOProcessor.a(32973);
            this.f2669c.a();
            return;
        }
        finish();
        AuthorizeListener authorizeListener = this.f2664a.getAuthorizeListener();
        if (authorizeListener != null) {
            authorizeListener.onError(new Throwable("Failed to start SSO for " + this.f2664a.getPlatform().getName()));
        }
    }

    @Override // com.mob.tools.FakeActivity
    public void onNewIntent(Intent intent) {
        this.f2669c.a(intent);
    }
}
