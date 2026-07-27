package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class vp {
    private static final String d = "vp";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private LocalBroadcastManager f27175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Intent f27176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f27177c;

    private void c() {
        if (this.f27176b == null) {
            Log.d(d, "intent is not created");
        }
        if (this.f27176b == null) {
            if (!TextUtils.isEmpty(this.f27177c)) {
                this.f27176b = new Intent(this.f27177c);
            }
            Log.d(d, "intent created with action");
        }
    }

    public static vp e(Context context) {
        vp vpVar = new vp();
        vpVar.f27175a = LocalBroadcastManager.getInstance(context.getApplicationContext());
        return vpVar;
    }

    public vp a(String str) {
        this.f27177c = str;
        return this;
    }

    public void b() {
        String str;
        c();
        Intent intent = this.f27176b;
        if (intent == null || (str = this.f27177c) == null) {
            return;
        }
        intent.setAction(str);
        LocalBroadcastManager localBroadcastManager = this.f27175a;
        if (localBroadcastManager != null) {
            localBroadcastManager.sendBroadcast(this.f27176b);
        }
    }

    public vp d(Bundle bundle) {
        c();
        Intent intent = this.f27176b;
        if (intent == null) {
            Log.e(d, "intent create failed");
            return this;
        }
        intent.putExtras(bundle);
        return this;
    }

    public void registerReceiver(BroadcastReceiver broadcastReceiver, List<String> list) {
        if (broadcastReceiver == null || list == null) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        if (list != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                intentFilter.addAction(it.next());
            }
        }
        LocalBroadcastManager localBroadcastManager = this.f27175a;
        if (localBroadcastManager != null) {
            localBroadcastManager.registerReceiver(broadcastReceiver, intentFilter);
        }
    }

    public void unregisterReceiver(BroadcastReceiver broadcastReceiver) {
        if (broadcastReceiver == null) {
            return;
        }
        try {
            this.f27175a.unregisterReceiver(broadcastReceiver);
        } catch (Exception unused) {
        }
    }

    public void unregisterReceiver(BroadcastReceiver broadcastReceiver, @NonNull String... strArr) {
        unregisterReceiver(broadcastReceiver);
    }

    public void registerReceiver(BroadcastReceiver broadcastReceiver, String... strArr) {
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        registerReceiver(broadcastReceiver, Arrays.asList(strArr));
    }
}
