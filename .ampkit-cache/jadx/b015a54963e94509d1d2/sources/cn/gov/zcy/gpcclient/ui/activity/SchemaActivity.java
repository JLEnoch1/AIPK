package cn.gov.zcy.gpcclient.ui.activity;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import anetwork.channel.util.RequestConstant;
import cn.gov.zcy.gpcclient.GPCClientApp;
import cn.gov.zcy.gpcclient.R;
import cn.gov.zcy.gpcclient.privacy.Privacy;
import defpackage.c31;
import defpackage.k34;
import defpackage.pn1;
import defpackage.s31;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.h0;
import kotlin.text.p;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public final class SchemaActivity extends BaseActivity {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<Integer, View> f2573c = new LinkedHashMap();

    private final Intent A(Context context, String str, String str2, HashMap<String, String> map) {
        Set<String> setD;
        if (pn1.a(str, "app")) {
            if (pn1.a(str2, "/client")) {
                Intent intent = new Intent(context, (Class<?>) ZcyMainActivity.class);
                Bundle bundle = new Bundle();
                bundle.putString("url", map != null ? map.remove("url") : null);
                bundle.putString("eurl", map != null ? map.remove("eUrl") : null);
                bundle.putBoolean("showHeader", pn1.a(RequestConstant.TRUE, map != null ? map.remove("showHeader") : null));
                bundle.putString("title", map != null ? map.remove("title") : null);
                if (!(map == null || map.isEmpty())) {
                    if (map == null || (setD = map.keySet()) == null) {
                        setD = h0.d();
                    }
                    for (String str3 : setD) {
                        bundle.putString(str3, map.get(str3));
                    }
                }
                Log.d("SchemaActivity", "SchemaActivity bundle = " + bundle);
                intent.putExtras(bundle);
                return intent;
            }
            if (pn1.a(str2, "/home")) {
                return new Intent(context, (Class<?>) ZcyMainActivity.class);
            }
        }
        return null;
    }

    private final boolean w(String str) {
        return p.z(str, "http", false, 2, null) || p.z(str, "https", false, 2, null);
    }

    private final boolean x(String str) {
        return p.z(str, "zcy", false, 2, null) || p.z(str, "supplier", false, 2, null) || p.z(str, "food", false, 2, null) || p.z(str, "integration", false, 2, null) || p.z(str, "reimburse", false, 2, null) || p.z(str, "cyxy", false, 2, null);
    }

    private final Intent y(Context context, String str, String str2) {
        Intent intent = new Intent(context, (Class<?>) ZcyMainActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("url", str);
        bundle.putString("title", str2);
        intent.putExtras(bundle);
        return intent;
    }

    private final Intent z(Context context, String str, String str2) {
        HashMap<String, String> map;
        if (w(str)) {
            return y(context, str, "测试");
        }
        if (!x(str)) {
            return null;
        }
        Uri uri = Uri.parse(str);
        String host = uri.getHost();
        String path = uri.getPath();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        pn1.e(queryParameterNames, "queryParameterNames");
        if (!queryParameterNames.isEmpty()) {
            map = new HashMap<>();
            for (String str3 : queryParameterNames) {
                pn1.e(str3, "name");
                map.put(str3, uri.getQueryParameter(str3));
            }
        } else {
            map = null;
        }
        if (host == null || path == null) {
            return null;
        }
        return A(context, host, path, map);
    }

    @Override // cn.gov.zcy.gpcclient.ui.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Uri data = getIntent().getData();
        if (data != null) {
            try {
                String string = data.toString();
                pn1.e(string, "data.toString()");
                final Intent intentZ = z(this, string, null);
                if (intentZ != null) {
                    Privacy privacy = Privacy.f2557a;
                    if (privacy.f(this)) {
                        startActivity(intentZ);
                        finish();
                    } else {
                        setTheme(R.style.LaunchTheme);
                        setContentView(R.layout.activity_splash);
                        privacy.j(this, new c31<k34>() { // from class: cn.gov.zcy.gpcclient.ui.activity.SchemaActivity$onCreate$1$1$1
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
                                this.this$0.finish();
                            }
                        }, new c31<k34>() { // from class: cn.gov.zcy.gpcclient.ui.activity.SchemaActivity$onCreate$1$1$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                                this.this$0.startActivity(intentZ);
                                this.this$0.finish();
                            }
                        }, new s31<String, String, k34>() { // from class: cn.gov.zcy.gpcclient.ui.activity.SchemaActivity$onCreate$1$1$3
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
                                H5Activity.f2568c.startActivity(this.this$0, str2, str, Boolean.TRUE);
                            }
                        });
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                finish();
            }
        }
    }
}
