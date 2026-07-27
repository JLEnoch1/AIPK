package com.secret.prettyhezi.controls.PullToRefresh;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.secret.prettyhezi.R;

/* JADX INFO: loaded from: classes.dex */
public class a extends e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ProgressBar f8326e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f8327f;

    public a(Context context) {
        super(context);
        k(context);
    }

    private void k(Context context) {
        this.f8326e = (ProgressBar) findViewById(R.id.pull_to_load_footer_progressbar);
        this.f8327f = (TextView) findViewById(R.id.pull_to_load_footer_hint_textview);
        setState(d.RESET);
    }

    @Override // com.secret.prettyhezi.controls.PullToRefresh.e
    protected View a(Context context, AttributeSet attributeSet) {
        return LayoutInflater.from(context).inflate(R.layout.pull_to_load_footer, (ViewGroup) null);
    }

    @Override // com.secret.prettyhezi.controls.PullToRefresh.e
    protected void c() {
        this.f8327f.setVisibility(0);
        this.f8327f.setText("- 到底了 -");
    }

    @Override // com.secret.prettyhezi.controls.PullToRefresh.e
    protected void e() {
        this.f8327f.setVisibility(0);
        this.f8327f.setText("上拉可以加载");
    }

    @Override // com.secret.prettyhezi.controls.PullToRefresh.e
    protected void f() {
        this.f8326e.setVisibility(0);
        this.f8327f.setVisibility(0);
        this.f8327f.setText("加载中");
    }

    @Override // com.secret.prettyhezi.controls.PullToRefresh.e
    protected void g() {
        this.f8327f.setVisibility(0);
        this.f8327f.setText("松开后加载");
    }

    @Override // com.secret.prettyhezi.controls.PullToRefresh.e
    public int getContentSize() {
        View viewFindViewById = findViewById(R.id.pull_to_load_footer_content);
        return viewFindViewById != null ? viewFindViewById.getHeight() : (int) (getResources().getDisplayMetrics().density * 40.0f);
    }

    @Override // com.secret.prettyhezi.controls.PullToRefresh.e
    protected void h() {
        this.f8327f.setText("加载中");
    }

    @Override // com.secret.prettyhezi.controls.PullToRefresh.e
    protected void i(d dVar, d dVar2) {
        this.f8326e.setVisibility(8);
        this.f8327f.setVisibility(4);
        super.i(dVar, dVar2);
    }

    @Override // com.secret.prettyhezi.controls.PullToRefresh.e
    public void setLastUpdatedLabel(CharSequence charSequence) {
    }
}
