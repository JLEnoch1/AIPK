package com.secret.prettyhezi.controls.PullToRefresh;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.secret.prettyhezi.R;

/* JADX INFO: loaded from: classes.dex */
public class c extends e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RelativeLayout f8334e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ImageView f8335f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ProgressBar f8336g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private TextView f8337h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Animation f8338i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Animation f8339j;

    public c(Context context) {
        super(context);
        k(context);
    }

    private void k(Context context) {
        this.f8334e = (RelativeLayout) findViewById(R.id.pull_to_refresh_header_content);
        this.f8335f = (ImageView) findViewById(R.id.pull_to_refresh_header_arrow);
        this.f8337h = (TextView) findViewById(R.id.pull_to_refresh_header_hint_textview);
        this.f8336g = (ProgressBar) findViewById(R.id.pull_to_refresh_header_progressbar);
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, -180.0f, 1, 0.5f, 1, 0.5f);
        this.f8338i = rotateAnimation;
        rotateAnimation.setDuration(200L);
        this.f8338i.setFillAfter(true);
        RotateAnimation rotateAnimation2 = new RotateAnimation(-180.0f, 0.0f, 1, 0.5f, 1, 0.5f);
        this.f8339j = rotateAnimation2;
        rotateAnimation2.setDuration(200L);
        this.f8339j.setFillAfter(true);
    }

    @Override // com.secret.prettyhezi.controls.PullToRefresh.e
    protected View a(Context context, AttributeSet attributeSet) {
        return LayoutInflater.from(context).inflate(R.layout.pull_to_refresh_header, (ViewGroup) null);
    }

    @Override // com.secret.prettyhezi.controls.PullToRefresh.e
    protected void e() {
        if (d.RELEASE_TO_REFRESH == getPreState()) {
            this.f8335f.clearAnimation();
            this.f8335f.startAnimation(this.f8339j);
        }
        this.f8337h.setText("下拉即可刷新");
    }

    @Override // com.secret.prettyhezi.controls.PullToRefresh.e
    protected void f() {
        this.f8335f.clearAnimation();
        this.f8335f.setVisibility(4);
        this.f8336g.setVisibility(0);
        this.f8337h.setText("加载中");
    }

    @Override // com.secret.prettyhezi.controls.PullToRefresh.e
    protected void g() {
        this.f8335f.clearAnimation();
        this.f8335f.startAnimation(this.f8338i);
        this.f8337h.setText("松开即可刷新");
    }

    @Override // com.secret.prettyhezi.controls.PullToRefresh.e
    public int getContentSize() {
        int height;
        RelativeLayout relativeLayout = this.f8334e;
        return (relativeLayout == null || (height = relativeLayout.getHeight()) <= 0) ? (int) (getResources().getDisplayMetrics().density * 60.0f) : height;
    }

    @Override // com.secret.prettyhezi.controls.PullToRefresh.e
    protected void h() {
        this.f8335f.clearAnimation();
        this.f8337h.setText("下拉即可刷新");
    }

    @Override // com.secret.prettyhezi.controls.PullToRefresh.e
    protected void i(d dVar, d dVar2) {
        this.f8335f.setVisibility(0);
        this.f8336g.setVisibility(4);
        super.i(dVar, dVar2);
    }
}
