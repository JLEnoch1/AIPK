package com.ss.android.socialbase.appdownloader.view;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.ss.android.socialbase.appdownloader.DownloadHandlerService;

/* JADX INFO: loaded from: classes5.dex */
public class DownloadHandleNotificationActivity extends Activity {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f17830b = {"android.permission.POST_NOTIFICATIONS"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DownloadHandlerService f17831a = new DownloadHandlerService();

    private void a() {
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                requestPermissions(f17830b, 1000);
            }
        } catch (Throwable th) {
            com.ss.android.socialbase.downloader.m.j.xt("DownloadNotificationJumpActivity", "requestNotificationPermissionError:".concat(String.valueOf(th)));
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent == null) {
            return;
        }
        if ("android.ss.intent.action.DOWNLOAD_REQUEST_PERMISSION".equals(intent.getAction())) {
            a();
        } else {
            this.f17831a.onStartCommand(intent, 0, 0);
        }
        finish();
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i != 1000 || iArr == null || iArr.length <= 0 || iArr[0] != 0) {
            com.ss.android.socialbase.downloader.m.j.xt("DownloadNotificationJumpActivity", "onRequestPermissionsResultNotification Permission denied");
        }
    }
}
