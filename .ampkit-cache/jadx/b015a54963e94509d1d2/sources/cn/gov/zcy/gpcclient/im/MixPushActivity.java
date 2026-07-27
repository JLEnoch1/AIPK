package cn.gov.zcy.gpcclient.im;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.Nullable;
import defpackage.ii4;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class MixPushActivity extends Activity {
    void a() {
        HashMap map;
        Intent intent = getIntent();
        if (intent == null) {
            return;
        }
        Uri data = intent.getData();
        Bundle extras = intent.getExtras();
        if (data != null) {
            Set<String> queryParameterNames = data.getQueryParameterNames();
            map = new HashMap(((queryParameterNames.size() << 2) / 3) + 1);
            for (String str : queryParameterNames) {
                String queryParameter = data.getQueryParameter(str);
                if (queryParameter != null) {
                    map.put(str, queryParameter);
                }
            }
        } else if (extras != null) {
            map = new HashMap(((extras.size() << 2) / 3) + 1);
            for (String str2 : extras.keySet()) {
                Object obj = extras.get(str2);
                map.put(str2, obj == null ? null : obj.toString());
            }
        } else {
            map = new HashMap(0);
        }
        new ii4().onNotificationClicked(getApplicationContext(), map);
    }

    @Override // android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        a();
        finish();
    }
}
