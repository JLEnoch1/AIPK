package com.bytedance.sdk.openadsdk.downloadnew;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.app.ActivityCompat;
import com.bytedance.sdk.openadsdk.api.m;

/* JADX INFO: loaded from: classes3.dex */
public class ApiDownloadHandleNotificationActivity extends Activity {
    private static final String[] j = {"android.permission.POST_NOTIFICATIONS"};
    private ApiDownloadHandlerService xt = new ApiDownloadHandlerService();

    private void j() {
        try {
            ActivityCompat.requestPermissions(this, j, 1000);
        } catch (Throwable th) {
            m.xt("DownloadNotificationJumpActivity", "requestNotificationPermissionError:".concat(String.valueOf(th)));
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
            j();
        } else {
            this.xt.onStartCommand(intent, 0, 0);
        }
        finish();
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i != 1000 || iArr == null || iArr.length <= 0 || iArr[0] != 0) {
            m.xt("DownloadNotificationJumpActivity", "onRequestPermissionsResultNotification Permission denied");
        }
    }
}
