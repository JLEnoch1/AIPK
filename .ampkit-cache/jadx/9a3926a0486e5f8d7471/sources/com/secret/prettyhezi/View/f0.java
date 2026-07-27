package com.secret.prettyhezi.View;

import android.graphics.Color;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Video.DDnZkFhT;
import com.secret.prettyhezi.Video.RgO4o3I0L;
import com.secret.prettyhezi.Yclh4J3zF;
import okhttp3.HttpUrl;
import okhttp3.internal.ws.RealWebSocket;

/* JADX INFO: loaded from: classes.dex */
public class f0 extends u {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private com.secret.prettyhezi.Cache.g f8045m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    Yclh4J3zF f8046n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private RelativeLayout f8047o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private com.secret.prettyhezi.controls.r f8048p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f8049q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextView f8050r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private com.secret.prettyhezi.controls.z f8051s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private TextView f8052t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private TextView f8053u;

    class a extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Yclh4J3zF f8054d;

        a(Yclh4J3zF yclh4J3zF) {
            this.f8054d = yclh4J3zF;
        }

        @Override // g4.e
        public void a(View view) {
            if (f0.this.f8051s.getVisibility() != 0) {
                Yclh4J3zF yclh4J3zF = f0.this.f8046n;
                yclh4J3zF.q(yclh4J3zF.t0(R.string.DownloadingNotPlayableHint));
            } else if (!g4.f.a().b("keyVideoAutoLandscape") || f0.this.f8045m.f6142me.f7320w <= f0.this.f8045m.f6142me.f7318h) {
                DDnZkFhT.U0(this.f8054d, f0.this.f8045m.GetDownloadedPath(), f0.this.f8045m.navMode, f0.this.f8045m.id, 0L);
            } else {
                RgO4o3I0L.A1(this.f8054d, f0.this.f8045m.GetDownloadedPath(), f0.this.f8045m.navMode, f0.this.f8045m.id, 0L);
            }
        }
    }

    class b extends g4.e {
        b() {
        }

        @Override // g4.e
        public void a(View view) {
            f4.c.b(f0.this.f8045m.mp4File);
        }
    }

    public f0(Yclh4J3zF yclh4J3zF, int i6) {
        super(yclh4J3zF, i6);
        this.f8046n = yclh4J3zF;
        RelativeLayout relativeLayout = new RelativeLayout(yclh4J3zF);
        this.f8047o = relativeLayout;
        addView(relativeLayout, new LinearLayout.LayoutParams(i6, 100));
        com.secret.prettyhezi.controls.r rVar = new com.secret.prettyhezi.controls.r(yclh4J3zF, HttpUrl.FRAGMENT_ENCODE_SET);
        this.f8048p = rVar;
        this.f8047o.addView(rVar, new RelativeLayout.LayoutParams(-1, -1));
        TextView textViewC = g4.d.c(yclh4J3zF, 12, -1, HttpUrl.FRAGMENT_ENCODE_SET, 16);
        this.f8050r = textViewC;
        textViewC.setBackgroundColor(Color.parseColor("#55000000"));
        this.f8050r.setPadding(g4.h.r(4.0f), g4.h.r(2.0f), g4.h.r(4.0f), g4.h.r(2.0f));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(10, -1);
        this.f8047o.addView(this.f8050r, layoutParams);
        TextView textViewC2 = g4.d.c(yclh4J3zF, 12, -1, HttpUrl.FRAGMENT_ENCODE_SET, 16);
        this.f8049q = textViewC2;
        textViewC2.setBackgroundColor(Color.parseColor("#55000000"));
        this.f8049q.setPadding(g4.h.r(4.0f), g4.h.r(2.0f), g4.h.r(4.0f), g4.h.r(2.0f));
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(10, -1);
        layoutParams2.topMargin = g4.h.r(22.0f);
        this.f8047o.addView(this.f8049q, layoutParams2);
        TextView textViewC3 = g4.d.c(yclh4J3zF, 16, -1, HttpUrl.FRAGMENT_ENCODE_SET, 17);
        this.f8053u = textViewC3;
        textViewC3.setBackground(g4.h.b(Color.parseColor("#aa555555"), 5.0f));
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(g4.h.r(100.0f), g4.h.r(30.0f));
        layoutParams3.bottomMargin = g4.h.r(15.0f);
        layoutParams3.addRule(12, -1);
        layoutParams3.addRule(14, -1);
        this.f8047o.addView(this.f8053u, 1, layoutParams3);
        this.f8051s = new com.secret.prettyhezi.controls.z(yclh4J3zF, R.drawable.play_normal);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(g4.h.r(40.0f), g4.h.r(40.0f));
        layoutParams4.addRule(13, -1);
        this.f8047o.addView(this.f8051s, layoutParams4);
        setOnClickListener(new a(yclh4J3zF));
        TextView textViewC4 = g4.d.c(yclh4J3zF, 14, -1, yclh4J3zF.t0(R.string.SaveToAlbum), 17);
        this.f8052t = textViewC4;
        textViewC4.setBackgroundColor(Color.parseColor("#77000000"));
        this.f8052t.setPadding(g4.h.r(6.0f), 0, g4.h.r(6.0f), 0);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, g4.h.r(32.0f));
        layoutParams5.addRule(11, -1);
        layoutParams5.addRule(12, -1);
        this.f8047o.addView(this.f8052t, layoutParams5);
        this.f8052t.setOnClickListener(new b());
        c();
    }

    @Override // com.secret.prettyhezi.View.u
    public void a(com.secret.prettyhezi.Server.n nVar) {
        Yclh4J3zF yclh4J3zF;
        int i6;
        com.secret.prettyhezi.Cache.g gVar = (com.secret.prettyhezi.Cache.g) nVar;
        this.f8045m = gVar;
        com.secret.prettyhezi.Server.l lVar = gVar.co;
        this.f8048p.setBackgroundColor(Color.parseColor("#cccccc"));
        this.f8048p.b(lVar.f7319p);
        this.f8158b = (lVar.f7318h * this.f8160d) / lVar.f7320w;
        this.f8047o.setLayoutParams(new LinearLayout.LayoutParams(this.f8160d, this.f8158b));
        this.f8050r.setText(((((this.f8045m.fileSize + 1048576) - 1) / RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE) / RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE) + "M");
        this.f8049q.setText(g4.h.I(this.f8045m.dur));
        com.secret.prettyhezi.Cache.g gVar2 = this.f8045m;
        if (gVar2.status == 2) {
            this.f8051s.setVisibility(0);
            String str = this.f8045m.mp4File;
            this.f8052t.setVisibility((str == null || str.isEmpty()) ? false : true ? 0 : 8);
            this.f8053u.setVisibility(8);
            return;
        }
        this.f8051s.setVisibility((gVar2.f6142me.f7319p.endsWith(".m3u8") ? this.f8045m.percentValue() * this.f8045m.dur : 0) > 30 ? 0 : 8);
        this.f8052t.setVisibility(8);
        this.f8053u.setVisibility(0);
        String strPercent = this.f8045m.percent();
        int i7 = this.f8045m.status;
        if (i7 != 1) {
            if (i7 == 0) {
                yclh4J3zF = this.f8046n;
                i6 = R.string.Waiting;
                strPercent = yclh4J3zF.t0(i6);
            } else if (i7 == 3 || i7 == 4) {
                if (strPercent.isEmpty()) {
                    strPercent = this.f8046n.t0(R.string.Failed);
                } else {
                    strPercent = this.f8046n.t0(R.string.Failed) + "(" + strPercent + ")";
                }
            }
        } else if (strPercent == null || strPercent.isEmpty()) {
            yclh4J3zF = this.f8046n;
            i6 = R.string.Downloading;
            strPercent = yclh4J3zF.t0(i6);
        }
        this.f8053u.setText(strPercent);
    }

    @Override // com.secret.prettyhezi.View.u
    public RelativeLayout getTopRelativeLayout() {
        return this.f8047o;
    }

    @Override // com.secret.prettyhezi.View.u
    public void k() {
        j().z(this.f8045m, this);
    }
}
