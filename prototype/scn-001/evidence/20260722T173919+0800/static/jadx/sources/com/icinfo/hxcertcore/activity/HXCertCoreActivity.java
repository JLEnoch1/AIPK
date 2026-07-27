package com.icinfo.hxcertcore.activity;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.hisign.ivs.easy.api.ResultCallback;
import com.hisign.ivs.easy.api.hispLiveManager;
import com.icinfo.fastjson.JSON;
import com.icinfo.fastjson.JSONObject;
import com.icinfo.hxcertcore.R;
import com.icinfo.hxcertcore.bean.ConfigeInfo;
import com.icinfo.hxcertcore.config.ConstantConfig;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeHandler;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeWebView;
import com.icinfo.hxcertcore.hxJSBridge.HXCallBackFunction;
import com.icinfo.hxcertcore.utils.DeviceUtils;
import com.icinfo.hxcertcore.utils.LogUtil;
import com.icinfo.hxcertcore.utils.StatusBarUtil;
import com.icinfo.hxcertcore.webview.HXSafeBridge;
import com.icinfo.hxcertcore.webview.HXWebChromeClient;
import com.taobao.agoo.a.a.b;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class HXCertCoreActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HXBridgeWebView f12934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ThreadPoolExecutor f12935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f12936c = "";
    public HXCallBackFunction d;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u(boolean z, String str) {
        LogUtil.a(3, "isOk:" + z);
        LogUtil.a(3, "message:" + str);
        if (z) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("rslt", (Object) b.JSON_SUCCESS);
            jSONObject.put(MediationConstant.KEY_ERROR_MSG, (Object) "获取成功");
            this.d.onCallBack(jSONObject.toJSONString());
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("rslt", (Object) "fail");
        if (str.equals("Break") || str.equals("Quit")) {
            jSONObject2.put(MediationConstant.KEY_ERROR_MSG, (Object) "获取活体授权失败");
            this.d.onCallBack(jSONObject2.toJSONString());
        } else {
            jSONObject2.put(MediationConstant.KEY_ERROR_MSG, (Object) str);
            this.d.onCallBack(jSONObject2.toJSONString());
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        boolean z;
        ConfigeInfo configeInfo;
        super.onCreate(bundle);
        StatusBarUtil.a(this);
        if (Build.VERSION.SDK_INT >= 23) {
            z = true;
            StatusBarUtil.b(this, 3, true);
        } else {
            z = false;
        }
        if (!z) {
            getWindow().setStatusBarColor(1426063360);
        }
        setContentView(R.layout.activity_hxcert_core);
        s();
        this.f12935b = new ThreadPoolExecutor(5, 10, 1L, TimeUnit.MILLISECONDS, new ArrayBlockingQueue(5));
        Bundle extras = getIntent().getExtras();
        if (extras == null || (configeInfo = (ConfigeInfo) extras.getSerializable("ConfigeInfo")) == null) {
            return;
        }
        String optionType = configeInfo.getOptionType();
        optionType.getClass();
        if (optionType.equals("certManage")) {
            this.f12934a.loadUrl(ConstantConfig.f12939b);
        } else if (optionType.equals("processDataWithCert")) {
            if (configeInfo.getBusinessType().equals("1") || configeInfo.getBusinessType().equals("2")) {
                this.f12934a.loadUrl(ConstantConfig.f12940c);
            } else {
                this.f12934a.loadUrl(ConstantConfig.f12938a);
            }
        }
        HXSafeBridge.jsInit(this, this.f12934a, configeInfo, this.f12935b);
        this.f12934a.registerHandler("startLiveAuth", new HXBridgeHandler() { // from class: com.icinfo.hxcertcore.activity.HXCertCoreActivity.1
            @Override // com.icinfo.hxcertcore.hxJSBridge.HXBridgeHandler
            public void handler(String str, HXCallBackFunction hXCallBackFunction) {
                LogUtil.a(3, "startLiveAuth:" + str);
                HXCertCoreActivity.this.d = hXCallBackFunction;
                try {
                    HXCertCoreActivity.this.f12936c = JSON.parseObject(str).getString("liveUrl");
                    if (DeviceUtils.a(HXCertCoreActivity.this, "android.permission.CAMERA")) {
                        HXCertCoreActivity.this.v();
                    } else {
                        ActivityCompat.requestPermissions(HXCertCoreActivity.this, new String[]{"android.permission.CAMERA"}, 777);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        HXBridgeWebView hXBridgeWebView = this.f12934a;
        if (hXBridgeWebView != null) {
            hXBridgeWebView.clearHistory();
            this.f12934a.clearCache(true);
            this.f12934a.destroy();
            this.f12934a = null;
        }
        if (this.f12935b.isShutdown()) {
            this.f12935b.shutdown();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            this.f12934a.getUrl();
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i != 777) {
            return;
        }
        if (iArr.length <= 0 || iArr[0] != 0) {
            Toast.makeText(this, "开启相机权限后使用人脸", 1).show();
        } else {
            v();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
    }

    public final void s() {
        HXBridgeWebView hXBridgeWebView = (HXBridgeWebView) findViewById(R.id.webView);
        this.f12934a = hXBridgeWebView;
        hXBridgeWebView.setVisibility(0);
        findViewById(R.id.face_return).setOnClickListener(new View.OnClickListener() { // from class: dc1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f20092a.t(view);
            }
        });
        this.f12934a.getSettings().setJavaScriptEnabled(true);
        this.f12934a.getSettings().setDomStorageEnabled(true);
        this.f12934a.setWebChromeClient(new HXWebChromeClient());
    }

    public final void v() {
        try {
            hispLiveManager.getInstance().startLive(this, this.f12936c, new ResultCallback() { // from class: cc1
                @Override // com.hisign.ivs.easy.api.ResultCallback
                public final void onResult(boolean z, String str) {
                    this.f2460a.u(z, str);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
