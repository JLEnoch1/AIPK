package cn.gov.zcy.gpcclient.ui.activity;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import defpackage.pn1;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class BaseActivity extends FragmentActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Bundle f2565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map<Integer, View> f2566b = new LinkedHashMap();

    private final void init() {
        q();
        s();
    }

    private final void q() {
        Bundle extras = getIntent().getExtras();
        this.f2565a = extras;
        if (extras != null) {
            pn1.c(extras);
            r(extras);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == null || u(view)) {
            return;
        }
        t(view.getId());
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    public void r(Bundle bundle) {
        pn1.f(bundle, "bundle");
    }

    public void s() {
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        super.setContentView(view);
        init();
    }

    public void setOnclick(View view) {
        if (view != null) {
            view.setOnClickListener(this);
        }
    }

    public void t(int i) {
    }

    public boolean u(View view) {
        pn1.f(view, "v");
        return false;
    }

    public void v(int i) {
        View viewFindViewById = findViewById(i);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(this);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(int i) {
        super.setContentView(i);
        init();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(view, layoutParams);
        init();
    }
}
