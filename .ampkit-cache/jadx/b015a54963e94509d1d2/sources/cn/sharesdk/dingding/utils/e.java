package cn.sharesdk.dingding.utils;

import android.os.Bundle;
import cn.sharesdk.dingding.utils.DDMediaMessage;
import cn.sharesdk.framework.utils.SSDKLog;

/* JADX INFO: loaded from: classes.dex */
public class e extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public DDMediaMessage f2631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2632c = 0;

    public e() {
    }

    @Override // cn.sharesdk.dingding.utils.d
    public int a() {
        return this.f2631b.getType();
    }

    @Override // cn.sharesdk.dingding.utils.d
    public void b(Bundle bundle) {
        super.b(bundle);
        this.f2631b = DDMediaMessage.a.a(bundle);
        this.f2632c = bundle.getInt("android.intent.ding.EXTRA_SEND_MESSAGE_SCENE");
    }

    @Override // cn.sharesdk.dingding.utils.d
    public void a(Bundle bundle) {
        super.a(bundle);
        bundle.putAll(DDMediaMessage.a.a(this.f2631b));
        bundle.putInt("android.intent.ding.EXTRA_SEND_MESSAGE_SCENE", this.f2632c);
    }

    public e(Bundle bundle) {
        b(bundle);
    }

    @Override // cn.sharesdk.dingding.utils.d
    public final boolean b() {
        DDMediaMessage dDMediaMessage = this.f2631b;
        if (dDMediaMessage == null) {
            SSDKLog.b().d("checkArgs fail ,message is null", new Object[0]);
            return false;
        }
        return dDMediaMessage.checkArgs();
    }
}
