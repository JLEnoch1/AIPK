package cn.gov.zcy.gpcclient.ui.activity;

import android.app.TaskStackBuilder;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.example.config.APPConfig;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import defpackage.c4;
import defpackage.pn1;
import defpackage.rt1;
import defpackage.z33;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.a0;
import kotlin.collections.p;

/* JADX INFO: loaded from: classes.dex */
public final class AppLinksActivity extends FragmentActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Map<Integer, View> f2564a = new LinkedHashMap();

    private final void q(String str) {
        setIntent(new Intent(this, (Class<?>) H5Activity.class));
        Bundle bundle = new Bundle();
        bundle.putString("url", str);
        bundle.putBoolean("showHeader", false);
        getIntent().putExtras(bundle);
        getIntent().setFlags(268435456);
        if (c4.f2397a.a(this, ZcyMainActivity.class)) {
            startActivity(getIntent());
        } else {
            TaskStackBuilder.create(this).addParentStack(getIntent().getComponent()).addNextIntent(getIntent()).startActivities();
        }
    }

    private final void r(Uri uri) {
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        pn1.e(queryParameterNames, "uri.queryParameterNames");
        LinkedHashMap linkedHashMap = new LinkedHashMap(z33.b(a0.e(p.s(queryParameterNames, 10)), 16));
        for (Object obj : queryParameterNames) {
            String queryParameter = uri.getQueryParameter((String) obj);
            if (queryParameter == null) {
                queryParameter = null;
            }
            linkedHashMap.put(obj, queryParameter);
        }
        String host = uri.getHost();
        String path = uri.getPath();
        if (pn1.a(Uri.parse(APPConfig.INSTANCE.getBuildConfig().getHost()).getHost(), host)) {
            if (pn1.a(path, HXBridgeUtil.SPLIT_MARK) ? true : pn1.a(path, "")) {
                rt1.a(this);
                return;
            }
            String string = uri.toString();
            pn1.e(string, "uri.toString()");
            q(string);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Uri data = getIntent().getData();
        if (data != null) {
            r(data);
        }
        finish();
    }
}
