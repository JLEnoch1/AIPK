package com.example.flutter_official_webview.activity;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import defpackage.pn1;

/* JADX INFO: loaded from: classes3.dex */
public class BaseActivity extends FragmentActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Bundle f8956a;

    private final void init() {
        q();
        s();
    }

    private final void q() {
        Bundle extras = getIntent().getExtras();
        this.f8956a = extras;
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
