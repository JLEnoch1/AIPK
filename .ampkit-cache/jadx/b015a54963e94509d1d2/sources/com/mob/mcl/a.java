package com.mob.mcl;

import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import com.mob.mcl.b.b;
import com.mob.tools.network.HttpConnection;
import com.mob.tools.network.HttpResponseCallback;
import com.mob.tools.utils.ActivityTracker;
import com.mob.tools.utils.HashonHelper;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: com.mob.mcl.a$a, reason: collision with other inner class name */
    public static class C0504a {
        public void a() {
        }

        public void b() {
        }
    }

    public static HttpConnection a(final b bVar) {
        return new HttpConnection() { // from class: com.mob.mcl.Tmpc$1
            @Override // com.mob.tools.network.HttpConnection
            public InputStream getErrorStream() throws IOException {
                return bVar.d();
            }

            @Override // com.mob.tools.network.HttpConnection
            public Map<String, List<String>> getHeaderFields() throws IOException {
                return bVar.e();
            }

            @Override // com.mob.tools.network.HttpConnection
            public InputStream getInputStream() throws IOException {
                return bVar.c();
            }

            @Override // com.mob.tools.network.HttpConnection
            public int getResponseCode() throws IOException {
                return bVar.b();
            }
        };
    }

    public static HttpResponseCallback a(String str, final com.mob.apc.a aVar) {
        return new HttpResponseCallback() { // from class: com.mob.mcl.Tmpc$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.mob.tools.network.HttpResponseCallback
            public void onResponse(HttpConnection httpConnection) throws Throwable {
                if (httpConnection instanceof b) {
                    Bundle bundle = new Bundle();
                    new HashonHelper();
                    bundle.putString("data", HashonHelper.fromHashMap(((b) httpConnection).a()));
                    aVar.e = bundle;
                }
            }
        };
    }

    public static ActivityTracker.Tracker a(final C0504a c0504a) {
        return new ActivityTracker.Tracker() { // from class: com.mob.mcl.Tmpc$3

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private long f13543b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private String f13544c;

            @Override // com.mob.tools.utils.ActivityTracker.Tracker
            public void onCreated(Activity activity, Bundle bundle) {
            }

            @Override // com.mob.tools.utils.ActivityTracker.Tracker
            public void onDestroyed(Activity activity) {
            }

            @Override // com.mob.tools.utils.ActivityTracker.Tracker
            public void onPaused(Activity activity) {
            }

            @Override // com.mob.tools.utils.ActivityTracker.Tracker
            public void onResumed(Activity activity) {
                try {
                    if (this.f13543b == 0) {
                        this.f13543b = SystemClock.elapsedRealtime();
                        c0504a.a();
                    }
                    this.f13544c = activity == null ? null : activity.toString();
                } catch (Throwable unused) {
                }
            }

            @Override // com.mob.tools.utils.ActivityTracker.Tracker
            public void onSaveInstanceState(Activity activity, Bundle bundle) {
            }

            @Override // com.mob.tools.utils.ActivityTracker.Tracker
            public void onStarted(Activity activity) {
            }

            @Override // com.mob.tools.utils.ActivityTracker.Tracker
            public void onStopped(Activity activity) {
                try {
                    String str = this.f13544c;
                    if (str != null) {
                        if (!str.equals(activity == null ? null : activity.toString())) {
                            return;
                        }
                    }
                    this.f13543b = 0L;
                    this.f13544c = null;
                    c0504a.b();
                } catch (Throwable unused) {
                }
            }
        };
    }
}
