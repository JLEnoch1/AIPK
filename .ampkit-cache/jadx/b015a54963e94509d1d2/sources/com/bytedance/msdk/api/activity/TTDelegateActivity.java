package com.bytedance.msdk.api.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.msdk.core.vl.up;
import com.bytedance.msdk.core.xt;
import com.bytedance.msdk.j.up.cw;
import com.bytedance.msdk.j.up.m;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class TTDelegateActivity extends Activity {
    private Intent j;

    public static class j implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
        }
    }

    private void j() {
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.alpha = 0.0f;
        window.setAttributes(attributes);
    }

    private void xt() {
        try {
            int intExtra = this.j.getIntExtra("type", 0);
            if (intExtra == 1) {
                j(intExtra, this.j.getIntArrayExtra("permissions"));
                return;
            }
            if (intExtra == 2) {
                j(this.j.getStringExtra("permission_id_key"), this.j.getStringArrayExtra("permission_content_key"));
            } else if (intExtra != 3) {
                finish();
            } else {
                j(intExtra, (int[]) null);
            }
        } catch (Exception unused) {
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        j();
        this.j = getIntent();
        if (xt.getContext() == null) {
            xt.j(this);
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (xt.getContext() == null) {
            xt.j(this);
        }
        try {
            setIntent(intent);
            this.j = intent;
        } catch (Throwable unused) {
        }
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        up.j().j(this, strArr, iArr);
        m.r(new j());
        finish();
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (getIntent() != null) {
            xt();
        }
    }

    private void j(final String str, String[] strArr) {
        if (!TextUtils.isEmpty(str) && strArr != null && strArr.length > 0) {
            if (Build.VERSION.SDK_INT >= 23) {
                try {
                    up.j().j(this, strArr, new com.bytedance.msdk.core.vl.m() { // from class: com.bytedance.msdk.api.activity.TTDelegateActivity.1
                        @Override // com.bytedance.msdk.core.vl.m
                        public void j() {
                            com.bytedance.msdk.core.vl.j.j(str);
                            TTDelegateActivity.this.finish();
                        }

                        @Override // com.bytedance.msdk.core.vl.m
                        public void j(String str2) {
                            com.bytedance.msdk.core.vl.j.j(str, str2);
                            TTDelegateActivity.this.finish();
                        }
                    });
                    return;
                } catch (Exception unused) {
                    finish();
                    return;
                }
            } else {
                cw.j(MediationConstant.TAG, "已经有权限");
                finish();
                return;
            }
        }
        finish();
    }

    private void j(int i, int[] iArr) {
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                ArrayList arrayList = new ArrayList();
                if (i != 1) {
                    if (i == 3) {
                        arrayList.add("android.permission.ACCESS_COARSE_LOCATION");
                        arrayList.add("android.permission.ACCESS_FINE_LOCATION");
                        arrayList.add("android.permission.READ_PHONE_STATE");
                        arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
                    }
                } else if (iArr != null && iArr.length > 0) {
                    for (int i2 : iArr) {
                        if (i2 == 1) {
                            arrayList.add("android.permission.ACCESS_COARSE_LOCATION");
                            arrayList.add("android.permission.ACCESS_FINE_LOCATION");
                        } else if (i2 == 2) {
                            arrayList.add("android.permission.READ_PHONE_STATE");
                        } else if (i2 == 3) {
                            arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
                        }
                    }
                }
                String[] strArr = new String[arrayList.size()];
                arrayList.toArray(strArr);
                up.j().j(this, strArr, new com.bytedance.msdk.core.vl.m() { // from class: com.bytedance.msdk.api.activity.TTDelegateActivity.2
                    @Override // com.bytedance.msdk.core.vl.m
                    public void j() {
                        cw.j("TMe", "-------=----- onGranted");
                        m.r(new j());
                        TTDelegateActivity.this.finish();
                    }

                    @Override // com.bytedance.msdk.core.vl.m
                    public void j(String str) {
                        cw.j("TMe", "-------=----- onDenied: ".concat(String.valueOf(str)));
                        "android.permission.READ_PHONE_STATE".equals(str);
                        m.r(new j());
                        TTDelegateActivity.this.finish();
                    }
                });
                return;
            } catch (Exception unused) {
                finish();
                return;
            }
        }
        cw.j(MediationConstant.TAG, "已经有Read phone state权限");
        finish();
    }
}
