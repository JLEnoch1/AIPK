package cn.gov.zcy.gpcclient.splash;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import cn.gov.zcy.gpcclient.GPCClientApp;
import cn.gov.zcy.gpcclient.R;
import cn.gov.zcy.gpcclient.privacy.Privacy;
import cn.gov.zcy.gpcclient.ui.activity.H5Activity;
import cn.gov.zcy.gpcclient.ui.activity.ZcyMainActivity;
import defpackage.c31;
import defpackage.ce0;
import defpackage.k34;
import defpackage.pn1;
import defpackage.s31;
import defpackage.wj0;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public final class SplashActivity extends Activity {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f2561b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static float f2562c = 1.0f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map<Integer, View> f2563a = new LinkedHashMap();

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        if (context == null) {
            return;
        }
        super.attachBaseContext(wj0.a(context, f2562c));
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        Resources resources = wj0.getResources(this, super.getResources(), f2562c);
        pn1.e(resources, "getResources(this, resources, fontScale)");
        return resources;
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_splash);
        Privacy privacy = Privacy.f2557a;
        if (!privacy.f(this)) {
            privacy.j(this, new c31<k34>() { // from class: cn.gov.zcy.gpcclient.splash.SplashActivity.onCreate.1
                {
                    super(0);
                }

                @Override // defpackage.c31
                public /* bridge */ /* synthetic */ k34 invoke() {
                    invoke2();
                    return k34.f23233a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    GPCClientApp.f2550c.d().c();
                    SplashActivity.this.finish();
                }
            }, new c31<k34>() { // from class: cn.gov.zcy.gpcclient.splash.SplashActivity.onCreate.2
                {
                    super(0);
                }

                @Override // defpackage.c31
                public /* bridge */ /* synthetic */ k34 invoke() throws JSONException {
                    invoke2();
                    return k34.f23233a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() throws JSONException {
                    GPCClientApp.f2550c.d().h();
                    ZcyMainActivity.a aVar = ZcyMainActivity.j;
                    SplashActivity splashActivity = SplashActivity.this;
                    Intent intent = splashActivity.getIntent();
                    pn1.e(intent, "intent");
                    aVar.b(splashActivity, intent);
                    SplashActivity.this.finish();
                    SplashActivity.this.overridePendingTransition(0, 0);
                }
            }, new s31<String, String, k34>() { // from class: cn.gov.zcy.gpcclient.splash.SplashActivity.onCreate.3
                {
                    super(2);
                }

                @Override // defpackage.s31
                public /* bridge */ /* synthetic */ k34 invoke(String str, String str2) {
                    invoke2(str, str2);
                    return k34.f23233a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(String str, String str2) {
                    pn1.f(str, "title");
                    pn1.f(str2, "url");
                    H5Activity.f2568c.startActivity(SplashActivity.this, str2, str, Boolean.TRUE);
                }
            });
            return;
        }
        ZcyMainActivity.a aVar = ZcyMainActivity.j;
        Intent intent = getIntent();
        pn1.e(intent, "intent");
        aVar.b(this, intent);
        finish();
    }
}
