package cn.sharesdk.tencent.qzone.utils;

import android.app.PendingIntent;
import android.widget.LinearLayout;
import cn.sharesdk.framework.PlatformActionListener;
import cn.sharesdk.framework.utils.SSDKLog;
import cn.sharesdk.tencent.qq.ReceiveActivity;
import com.mob.tools.FakeActivity;

/* JADX INFO: loaded from: classes.dex */
public class QzoneShareImgArrayActivity extends FakeActivity {
    private String appid;
    private PlatformActionListener pa;

    @Override // com.mob.tools.FakeActivity
    public void onCreate() {
        try {
            LinearLayout linearLayout = new LinearLayout(this.activity);
            linearLayout.setOrientation(1);
            this.activity.setContentView(linearLayout);
        } catch (Throwable th) {
            SSDKLog.b().a(th);
        }
        try {
            int i = ReceiveActivity.f3009a;
            ReceiveActivity.class.getMethod("setUriScheme", String.class).invoke(null, "tencent" + this.appid);
            ReceiveActivity.class.getMethod("setPlatformActionListener", PlatformActionListener.class).invoke(null, this.pa);
        } catch (Throwable th2) {
            SSDKLog.b().a("setlistener" + th2, new Object[0]);
        }
        PendingIntent pendingIntent = (PendingIntent) this.activity.getIntent().getParcelableExtra("key_extra_pending_intent");
        if (pendingIntent == null) {
            SSDKLog.b().a("pI null", new Object[0]);
            return;
        }
        try {
            this.activity.startIntentSenderForResult(pendingIntent.getIntentSender(), 0, null, 0, 0, 0);
            finish();
        } catch (Throwable th3) {
            SSDKLog.b().d("startIntentSenderForResult: " + th3, new Object[0]);
            PlatformActionListener platformActionListener = this.pa;
            if (platformActionListener != null) {
                platformActionListener.onError(null, 9, new Throwable("-20 QQ版本过低"));
            }
            finish();
        }
    }

    public void setAppid(String str) {
        this.appid = str;
    }

    public void setSharedCallback(PlatformActionListener platformActionListener) {
        this.pa = platformActionListener;
    }
}
