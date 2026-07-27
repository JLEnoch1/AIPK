package com.secret.prettyhezi;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.Server.g;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class M8ap1rhM extends QxCkV {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f6863r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    TextView[] f6864s = new TextView[20];

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.secret.prettyhezi.Server.x f6865a;

        a(com.secret.prettyhezi.Server.x xVar) {
            this.f6865a = xVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f6865a.f();
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            M8ap1rhM.this.V0();
        }
    }

    void T0(int i6) {
        com.secret.prettyhezi.Server.x xVarN = MainApplication.f6868r.n(i6);
        StringBuilder sb = new StringBuilder();
        sb.append(U0(i6));
        g.b bVar = xVarN.f7332d;
        sb.append(bVar == null ? HttpUrl.FRAGMENT_ENCODE_SET : bVar.api_url);
        TextView textViewB = g4.d.b(this, 16.0f, -16777216, sb.toString());
        textViewB.setPadding(g4.h.r(12.0f), 0, 0, 0);
        textViewB.setGravity(16);
        textViewB.setBackgroundColor(Color.parseColor("#f0f0f0"));
        textViewB.setTag(xVarN);
        this.f6864s[i6] = textViewB;
        int i7 = -1;
        this.f6863r.addView(textViewB, new LinearLayout.LayoutParams(-1, g4.h.r(48.0f)));
        W(this.f6863r, Color.parseColor("#cccccc"), 0.5f, 0, 0);
        for (g.b bVar2 : xVarN.f7330b) {
            TextView textViewC = g4.d.c(this, 14, -16777216, bVar2.api_url + " sort:" + bVar2.sort, 16);
            textViewC.setPadding(g4.h.r(20.0f), 0, 0, 0);
            textViewC.setBackgroundColor(i7);
            this.f6863r.addView(textViewC, new LinearLayout.LayoutParams(i7, g4.h.r(42.0f)));
            W(this.f6863r, Color.parseColor("#cccccc"), 0.5f, 10, 0);
            textViewC.setTag(bVar2.api_url);
            g.c[] cVarArr = bVar2.cdns;
            if (cVarArr != null && cVarArr.length > 0) {
                for (g.c cVar : cVarArr) {
                    TextView textViewB2 = g4.d.b(this, 10.0f, -16777216, cVar.type + ": " + cVar.api_url);
                    textViewB2.setPadding(g4.h.r(20.0f), 0, 0, 0);
                    textViewB2.setGravity(16);
                    textViewB2.setBackgroundColor(Color.parseColor("#dddddd"));
                    this.f6863r.addView(textViewB2, new LinearLayout.LayoutParams(-1, g4.h.r(26.0f)));
                }
            }
            i7 = -1;
        }
        xVarN.g();
        this.f6863r.postDelayed(new a(xVarN), ((i6 - 1) * 1000) + 1);
    }

    String U0(int i6) {
        return i6 == 2 ? "配置服务器" : i6 == 1 ? "数据服务器" : i6 == 3 ? "短视频服务器" : i6 == 4 ? "短视频封面服务器" : i6 == 5 ? "散图服务器" : i6 == 12 ? "套图服务器" : i6 == 13 ? "语音服务器" : i6 == 6 ? "APK服务器" : i6 == 18 ? "专属APK服务器" : i6 == 8 ? "长视频服务器" : i6 == 11 ? "长视频封面" : i6 == 9 ? "视频影视下载" : i6 == 10 ? "长视频下载下载" : i6 == 14 ? "小说服务器" : i6 == 15 ? "图片解锁" : i6 == 19 ? "聊天图片" : i6 == 16 ? "游戏" : i6 == 17 ? "help " : "未知";
    }

    void V0() {
        int childCount = this.f6863r.getChildCount();
        int i6 = 0;
        boolean z5 = false;
        while (true) {
            TextView[] textViewArr = this.f6864s;
            if (i6 >= textViewArr.length) {
                break;
            }
            TextView textView = textViewArr[i6];
            if (textView != null) {
                com.secret.prettyhezi.Server.x xVar = MainApplication.f6868r.f6883l[i6];
                StringBuilder sb = new StringBuilder();
                sb.append(U0(i6));
                g.b bVar = xVar.f7332d;
                sb.append(bVar == null ? HttpUrl.FRAGMENT_ENCODE_SET : bVar.api_url);
                textView.setText(sb.toString());
                for (g.b bVar2 : xVar.f7330b) {
                    if (bVar2.detected) {
                        String str = bVar2.api_url + " sort:" + bVar2.sort + ":        " + bVar2.delay;
                        int i7 = 0;
                        while (true) {
                            if (i7 < childCount) {
                                View childAt = this.f6863r.getChildAt(i7);
                                if (childAt.getTag() == null || !childAt.getTag().equals(bVar2.api_url)) {
                                    i7++;
                                } else {
                                    TextView textView2 = (TextView) childAt;
                                    textView2.setText(str);
                                    if (bVar2.delay == -1) {
                                        textView2.setTextColor(-65536);
                                    }
                                }
                            }
                        }
                    } else {
                        z5 = true;
                    }
                }
            }
            i6++;
        }
        if (z5) {
            this.f6863r.postDelayed(new b(), 1000L);
        }
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (MainApplication.f6868r.k() == null) {
            finish();
            return;
        }
        LinearLayout linearLayoutD0 = D0();
        N(linearLayoutD0, "IP 检测");
        this.f6863r = e(linearLayoutD0);
        T0(1);
        T0(5);
        T0(12);
        T0(13);
        T0(4);
        T0(3);
        T0(11);
        T0(8);
        T0(9);
        T0(10);
        T0(14);
        T0(6);
        T0(18);
        T0(15);
        T0(19);
        T0(16);
        T0(17);
        V0();
    }
}
