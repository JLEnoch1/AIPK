package cn.gov.zcy.gpcclient.ui.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import cn.gov.zcy.gpcclient.R;
import cn.gov.zcy.gpcclient.ui.activity.H5Activity;
import cn.gov.zcy.gpcclient.ui.fragments.ZcyWebViewFragment;
import com.umeng.analytics.pro.f;
import defpackage.ce0;
import defpackage.pn1;
import defpackage.sc4;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class H5Activity extends FragmentActivity implements sc4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f2568c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ZcyWebViewFragment f2569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map<Integer, View> f2570b = new LinkedHashMap();

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }

        public final void startActivity(Context context, String str, String str2) {
            pn1.f(context, f.X);
            startActivity(context, str, str2, Boolean.TRUE);
        }

        public final void startActivity(Context context, String str, String str2, Boolean bool) {
            pn1.f(context, f.X);
            Intent intent = new Intent(context, (Class<?>) H5Activity.class);
            Bundle bundle = new Bundle();
            bundle.putString("url", str);
            bundle.putString("title", str2);
            bundle.putBoolean("showHeader", bool != null ? bool.booleanValue() : false);
            intent.putExtras(bundle);
            context.startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(H5Activity h5Activity, View view) {
        pn1.f(h5Activity, "this$0");
        h5Activity.finish();
    }

    @Override // defpackage.sc4
    public void l(String str) {
        if (str != null) {
            ((TextView) findViewById(R.id.header_title_tv)).setText(str);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        Bundle extras;
        Bundle extras2;
        Bundle extras3;
        super.onCreate(bundle);
        setContentView(R.layout.activity_h5);
        Intent intent = getIntent();
        Boolean boolValueOf = null;
        String string = (intent == null || (extras3 = intent.getExtras()) == null) ? null : extras3.getString("url");
        Intent intent2 = getIntent();
        String string2 = (intent2 == null || (extras2 = intent2.getExtras()) == null) ? null : extras2.getString("title");
        Intent intent3 = getIntent();
        if (intent3 != null && (extras = intent3.getExtras()) != null) {
            boolValueOf = Boolean.valueOf(extras.getBoolean("showHeader", true));
        }
        if (TextUtils.isEmpty(string)) {
            Toast.makeText(this, "URL 不能为空", 0).show();
            finish();
            return;
        }
        if (boolValueOf == null || boolValueOf.booleanValue()) {
            TextView textView = (TextView) findViewById(R.id.header_title_tv);
            if (string2 == null) {
                string2 = "H5";
            }
            textView.setText(string2);
            findViewById(R.id.back_tv).setOnClickListener(new View.OnClickListener() { // from class: zb1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    H5Activity.s(this.f28660a, view);
                }
            });
        } else {
            findViewById(R.id.header_rl).setVisibility(8);
        }
        t(ZcyWebViewFragment.j.a(string, false));
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        pn1.e(fragmentTransactionBeginTransaction, "supportFragmentManager.beginTransaction()");
        fragmentTransactionBeginTransaction.add(R.id.web_fragment_container, r(), r().getClass().getSimpleName());
        fragmentTransactionBeginTransaction.commit();
        getSupportFragmentManager().executePendingTransactions();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        Bundle extras;
        Bundle extras2;
        super.onNewIntent(intent);
        String string = null;
        String string2 = (intent == null || (extras2 = intent.getExtras()) == null) ? null : extras2.getString("url");
        if (intent != null && (extras = intent.getExtras()) != null) {
            string = extras.getString("title");
        }
        if (TextUtils.isEmpty(string2)) {
            return;
        }
        TextView textView = (TextView) findViewById(R.id.header_title_tv);
        if (string == null) {
            string = "H5";
        }
        textView.setText(string);
        r().x(string2);
    }

    public final ZcyWebViewFragment r() {
        ZcyWebViewFragment zcyWebViewFragment = this.f2569a;
        if (zcyWebViewFragment != null) {
            return zcyWebViewFragment;
        }
        pn1.x("webViewFragment");
        return null;
    }

    public final void t(ZcyWebViewFragment zcyWebViewFragment) {
        pn1.f(zcyWebViewFragment, "<set-?>");
        this.f2569a = zcyWebViewFragment;
    }
}
