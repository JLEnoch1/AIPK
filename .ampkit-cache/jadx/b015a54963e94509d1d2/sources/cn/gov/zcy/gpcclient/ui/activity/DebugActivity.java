package cn.gov.zcy.gpcclient.ui.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import cn.gov.zcy.gpcclient.R;
import com.google.zxing.integration.android.a;
import com.google.zxing.integration.android.b;
import com.umeng.analytics.pro.f;
import defpackage.ce0;
import defpackage.d83;
import defpackage.gq3;
import defpackage.ii3;
import defpackage.k34;
import defpackage.pn1;
import defpackage.t31;
import defpackage.u3;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class DebugActivity extends BaseActivity {
    public static final a d = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<Integer, View> f2567c = new LinkedHashMap();

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }

        public final void startActivity(Context context) {
            pn1.f(context, f.X);
            context.startActivity(new Intent(context, (Class<?>) DebugActivity.class));
        }
    }

    @Override // cn.gov.zcy.gpcclient.ui.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_debug);
    }

    @Override // cn.gov.zcy.gpcclient.ui.activity.BaseActivity
    public void s() {
        super.s();
        v(R.id.scan_qr_btn);
        v(R.id.open_h5_btn);
        v(R.id.back_tv);
        String strD = ii3.d(this);
        if (strD != null) {
            ((TextView) findViewById(R.id.url_tv)).setText(strD);
        }
    }

    @Override // cn.gov.zcy.gpcclient.ui.activity.BaseActivity
    public void t(int i) {
        if (i == R.id.back_tv) {
            finish();
            return;
        }
        if (i != R.id.open_h5_btn) {
            if (i != R.id.scan_qr_btn) {
                return;
            }
            d83.a aVar = d83.f20054a;
            Intent intentC = new com.google.zxing.integration.android.a(this).c();
            pn1.e(intentC, "IntentIntegrator(context).createScanIntent()");
            aVar.a(this, intentC, 49374, new t31<Integer, Integer, Intent, k34>() { // from class: cn.gov.zcy.gpcclient.ui.activity.DebugActivity$onViewClick$1
                {
                    super(3);
                }

                @Override // defpackage.t31
                public /* bridge */ /* synthetic */ k34 invoke(Integer num, Integer num2, Intent intent) {
                    invoke(num.intValue(), num2.intValue(), intent);
                    return k34.f23233a;
                }

                public final void invoke(int i2, int i3, Intent intent) {
                    DebugActivity debugActivity = this.this$0;
                    b bVarH = a.h(i2, i3, intent);
                    if (bVarH != null) {
                        ((TextView) debugActivity.findViewById(R.id.url_tv)).setText(bVarH.b());
                    } else {
                        u3.a(debugActivity, "二维码扫描异常");
                    }
                }
            });
            return;
        }
        String string = ((TextView) findViewById(R.id.url_tv)).getText().toString();
        if (TextUtils.isEmpty(string)) {
            u3.d(this, "请输入url");
        } else if (gq3.a(string)) {
            ii3.o(this, string);
        } else {
            u3.d(this, "请输入有效url");
        }
    }
}
