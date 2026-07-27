package io.sentry.rrweb;

import com.huawei.hms.push.constant.RemoteMessageConst;
import defpackage.ld3;
import defpackage.mf1;
import defpackage.pl2;
import defpackage.pr1;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayOptions;
import io.sentry.rrweb.b;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends b implements pr1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f22776c;
    private Map<String, Object> d;
    private Map<String, Object> e;
    private Map<String, Object> f;

    public e() {
        super(RRWebEventType.Custom);
        this.d = new HashMap();
        this.f22776c = "options";
    }

    private void h(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        pl2Var.f(RemoteMessageConst.Notification.TAG).h(this.f22776c);
        pl2Var.f("payload");
        i(pl2Var, mf1Var);
        Map<String, Object> map = this.f;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.f.get(str);
                pl2Var.f(str);
                pl2Var.d(mf1Var, obj);
            }
        }
        pl2Var.endObject();
    }

    private void i(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        Map<String, Object> map = this.d;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.d.get(str);
                pl2Var.f(str);
                pl2Var.d(mf1Var, obj);
            }
        }
        pl2Var.endObject();
    }

    public Map<String, Object> g() {
        return this.d;
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        new b.C0696b().a(this, pl2Var, mf1Var);
        pl2Var.f("data");
        h(pl2Var, mf1Var);
        Map<String, Object> map = this.e;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.e.get(str);
                pl2Var.f(str);
                pl2Var.d(mf1Var, obj);
            }
        }
        pl2Var.endObject();
    }

    public e(SentryOptions sentryOptions) {
        this();
        ld3 sdkVersion = sentryOptions.getSdkVersion();
        if (sdkVersion != null) {
            this.d.put("nativeSdkName", sdkVersion.f());
            this.d.put("nativeSdkVersion", sdkVersion.h());
        }
        SentryReplayOptions sessionReplay = sentryOptions.getSessionReplay();
        this.d.put("errorSampleRate", sessionReplay.g());
        this.d.put("sessionSampleRate", sessionReplay.k());
        this.d.put("maskAllImages", Boolean.valueOf(sessionReplay.e().contains("android.widget.ImageView")));
        this.d.put("maskAllText", Boolean.valueOf(sessionReplay.e().contains("android.widget.TextView")));
        this.d.put("quality", sessionReplay.h().serializedName());
        this.d.put("maskedViewClasses", sessionReplay.e());
        this.d.put("unmaskedViewClasses", sessionReplay.m());
    }
}
