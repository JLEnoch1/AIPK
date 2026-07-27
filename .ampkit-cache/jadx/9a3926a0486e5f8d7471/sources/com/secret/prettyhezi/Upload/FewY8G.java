package com.secret.prettyhezi.Upload;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.media.MediaMetadataRetriever;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import com.secret.prettyhezi.BbNzcWfxR;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.QxCkV;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Server.a0;
import com.secret.prettyhezi.Server.v;
import com.secret.prettyhezi.Server.w;
import com.secret.prettyhezi.Upload.r;
import com.secret.prettyhezi.VOGkBN;
import com.secret.prettyhezi.WV6yEmE;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.ZIgnJ;
import com.secret.prettyhezi.controls.e0;
import com.secret.prettyhezi.t;
import java.io.File;
import java.io.FileOutputStream;
import java.io.Serializable;
import java.util.HashMap;
import okhttp3.HttpUrl;
import okhttp3.internal.ws.RealWebSocket;

/* JADX INFO: loaded from: classes.dex */
public class FewY8G extends QxCkV {
    static HashMap N = new HashMap();
    EditText A;
    EditText B;
    Bitmap C;
    ImageView D;
    LinearLayout M;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    LinearLayout f7439r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    String f7440s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    int f7441t;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    Spinner f7444w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    ArrayAdapter f7445x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    Spinner f7446y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    EditText f7447z;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    com.secret.prettyhezi.Upload.l[] f7442u = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    String[] f7443v = null;
    String E = HttpUrl.FRAGMENT_ENCODE_SET;
    String F = HttpUrl.FRAGMENT_ENCODE_SET;
    int G = 0;
    int H = 0;
    long I = 0;
    long J = 0;
    MediaMetadataRetriever K = null;
    String L = null;

    class a extends e0 {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            FewY8G fewY8G = FewY8G.this;
            fewY8G.B.setText(fewY8G.b1());
            FewY8G.this.L = null;
        }
    }

    class b extends Yclh4J3zF.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f7449a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f7450b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f7451c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f7452d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ a0 f7453e;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                FewY8G.this.finish();
            }
        }

        b(long j6, String str, String str2, int i6, a0 a0Var) {
            this.f7449a = j6;
            this.f7450b = str;
            this.f7451c = str2;
            this.f7452d = i6;
            this.f7453e = a0Var;
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            r.g gVar = new r.g();
            gVar.fid = this.f7449a;
            FewY8G fewY8G = FewY8G.this;
            gVar.duration = (int) fewY8G.I;
            gVar.title = this.f7450b;
            gVar.content = this.f7451c;
            gVar.boxId = fewY8G.c1(this.f7452d).id;
            if (FewY8G.this.f7441t == 7) {
                r.f fVar = new r.f();
                gVar.audio = fVar;
                FewY8G fewY8G2 = FewY8G.this;
                fVar.path = fewY8G2.f7440s;
                fVar.size = fewY8G2.J;
            } else {
                gVar.zip = new r.f();
                FewY8G fewY8G3 = FewY8G.this;
                gVar.width = fewY8G3.G;
                gVar.height = fewY8G3.H;
                gVar.videoPath = fewY8G3.f7440s;
                gVar.videoSize = fewY8G3.J;
                gVar.thumbWidth = fewY8G3.C.getWidth();
                gVar.thumbHeight = FewY8G.this.C.getHeight();
                gVar.thumbPath = com.secret.prettyhezi.Upload.r.b() + File.separator + "thumb_" + System.currentTimeMillis() + ".jpeg";
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(gVar.thumbPath);
                    if (FewY8G.this.C.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream)) {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                    }
                } catch (Exception e6) {
                    e6.printStackTrace();
                }
            }
            com.secret.prettyhezi.Upload.r.a(gVar);
            a0 a0Var = this.f7453e;
            a0Var.integral.all -= (double) a0Var.pp;
            MainApplication.f6868r.x();
            ZIgnJ.N.f8280r.j();
            FewY8G.this.f7439r.postDelayed(new a(), 100L);
        }
    }

    class c implements Yclh4J3zF.r {
        c() {
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.r
        public void a() {
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.r
        public void b(Bitmap bitmap) {
            float height = bitmap.getHeight() / bitmap.getWidth();
            if (height > 2.0f || height < 0.5d) {
                FewY8G fewY8G = FewY8G.this;
                float f6 = fewY8G.H / fewY8G.G;
                if (f6 < 1.0f) {
                    f6 = 1.0f / f6;
                }
                if (height < 1.0f) {
                    height = 1.0f / height;
                }
                if (height / f6 > 1.2d) {
                    fewY8G.z("封面图比例跟视频比例不匹配");
                    return;
                }
            }
            FewY8G fewY8G2 = FewY8G.this;
            fewY8G2.C = bitmap;
            fewY8G2.D.setImageBitmap(bitmap);
            FewY8G.this.D.invalidate();
        }
    }

    class d extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ p f7457d;

        d(p pVar) {
            this.f7457d = pVar;
        }

        @Override // g4.e
        protected void a(View view) {
            FewY8G fewY8G;
            long j6;
            int i6;
            Class cls;
            FewY8G fewY8G2 = FewY8G.this;
            if (fewY8G2.f7441t == 7) {
                fewY8G2.P0(BbNzcWfxR.class, this.f7457d.id, 7);
                return;
            }
            if (fewY8G2.g1()) {
                fewY8G = FewY8G.this;
                j6 = this.f7457d.id;
                i6 = 2;
                cls = WV6yEmE.class;
            } else {
                fewY8G = FewY8G.this;
                j6 = this.f7457d.id;
                i6 = 5;
                cls = VOGkBN.class;
            }
            fewY8G.P0(cls, j6, i6);
        }
    }

    class e extends t.g {
        e(Yclh4J3zF yclh4J3zF) {
            super(yclh4J3zF);
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            if (FewY8G.this.isDestroyed() || FewY8G.this.isFinishing()) {
                return;
            }
            q qVar = (q) com.secret.prettyhezi.f.d(str, q.class);
            if (qVar.code != 200) {
                f(qVar.err);
                return;
            }
            FewY8G.this.M.removeAllViews();
            p[] pVarArr = qVar.data;
            int length = pVarArr == null ? 0 : pVarArr.length;
            if (length <= 0) {
                FewY8G fewY8G = FewY8G.this;
                fewY8G.M.addView(g4.d.c(fewY8G, 18, -16777216, "没有相关内容", 17), new LinearLayout.LayoutParams(-1, g4.h.r(80.0f)));
                return;
            }
            TextView textViewB = g4.d.b(FewY8G.this, 12.0f, Color.parseColor("#333333"), "有如下内容标题相似：");
            textViewB.setPadding(0, 0, 0, g4.h.r(4.0f));
            FewY8G.this.M.addView(textViewB);
            for (int i6 = 0; i6 < length; i6++) {
                LinearLayout linearLayoutY0 = FewY8G.this.Y0(qVar.data[i6]);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                layoutParams.bottomMargin = g4.h.r(4.0f);
                FewY8G.this.M.addView(linearLayoutY0, layoutParams);
            }
        }
    }

    class f extends t.g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f7460b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(Yclh4J3zF yclh4J3zF, int i6) {
            super(yclh4J3zF);
            this.f7460b = i6;
        }

        @Override // com.secret.prettyhezi.t.g
        public void g(String str) {
            String str2;
            if (FewY8G.this.isDestroyed() || FewY8G.this.isFinishing()) {
                return;
            }
            s sVar = (s) com.secret.prettyhezi.f.d(str, s.class);
            if (sVar.code == 200) {
                sVar.timeStamp = System.currentTimeMillis();
                FewY8G.N.put(Integer.valueOf(this.f7460b), sVar);
                r[] rVarArr = sVar.data;
                if (rVarArr != null && rVarArr.length != 0) {
                    FewY8G.this.j1();
                    return;
                }
                str2 = "没有可用的盒子";
            } else {
                str2 = sVar.err;
            }
            f(str2);
        }
    }

    class g extends Yclh4J3zF.s {
        g() {
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void a() {
            FewY8G.this.e1();
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            WThecgSfT.T0(FewY8G.this);
            FewY8G.this.finish();
        }
    }

    class h extends Yclh4J3zF.s {
        h() {
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            FewY8G.this.finish();
        }
    }

    class i extends Yclh4J3zF.s {
        i() {
        }

        @Override // com.secret.prettyhezi.Yclh4J3zF.s
        public void b() {
            FewY8G.this.finish();
        }
    }

    class j implements AdapterView.OnItemSelectedListener {
        j() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView, View view, int i6, long j6) {
            FewY8G.this.k1();
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
            FewY8G.this.k1();
        }
    }

    class k extends g4.e {
        k() {
        }

        @Override // g4.e
        public void a(View view) {
            FewY8G.this.T0();
        }
    }

    class l extends g4.e {
        l() {
        }

        @Override // g4.e
        public void a(View view) {
            FewY8G.this.a1(-1L);
        }
    }

    class m implements Runnable {
        m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FewY8G.this.a1(2L);
        }
    }

    class n extends g4.e {
        n() {
        }

        @Override // g4.e
        public void a(View view) {
            FewY8G.this.h1();
        }
    }

    class o extends g4.e {
        o() {
        }

        @Override // g4.e
        public void a(View view) {
            FewY8G.this.V0();
        }
    }

    static class p implements Serializable {
        public int am;
        public long at;
        public int dur;
        public long id;
        public String na;
        public long size;
        int st;

        p() {
        }
    }

    static class q extends w {
        public p[] data;

        q() {
        }
    }

    static class r implements Serializable {
        public long id;
        public String name;
        public int total;

        r() {
        }
    }

    static class s extends w {
        public r[] data;
        public long timeStamp;

        s() {
        }
    }

    void T0() {
        w(new c());
    }

    void U0(int i6) {
        s sVar = (s) N.get(Integer.valueOf(this.f7441t));
        if (sVar != null && System.currentTimeMillis() - sVar.timeStamp < 60000) {
            j1();
            return;
        }
        com.secret.prettyhezi.j.m(v.f7323a + "api/boxlist?t=" + i6, new f(this, i6));
    }

    void V0() {
        String strTrim = this.B.getText().toString().trim();
        String str = this.L;
        if (str == null || !str.equals(strTrim)) {
            this.L = strTrim;
            J0();
            int i6 = this.f7441t;
            if (i6 == 2 && !g1()) {
                i6 = 5;
            }
            com.secret.prettyhezi.j.m(v.f7323a + "api/search?name=" + strTrim + "&t=" + i6, new e(this));
        }
    }

    public String W0() {
        if (this.f7441t == 7) {
            if (this.I < 60) {
                return "必须是1分钟以上的语音 ";
            }
            return null;
        }
        int i6 = this.G;
        if (i6 < 900 && this.H < 900) {
            return "视频分辨率太低";
        }
        long j6 = this.I;
        if (j6 < 10) {
            return "必须是10秒以上的视频 ";
        }
        int i7 = this.H;
        if (i6 > i7 * 4 || i7 > i6 * 4) {
            return "视频比例不符合要求 ";
        }
        if ((this.J * 60) / j6 < 2097152) {
            return "视频质量过差";
        }
        return null;
    }

    TextView X0(String str) {
        TextView textViewC = g4.d.c(this, 16, -16777216, str, 17);
        textViewC.setBackground(g4.h.d(g4.h.c(-1, 6.0f, -16777216, 1.0f), g4.h.c(-7829368, 6.0f, -16777216, 1.0f)));
        return textViewC;
    }

    LinearLayout Y0(p pVar) {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setBackground(g4.h.d(g4.h.b(-1, 3.0f), g4.h.b(Color.parseColor("#e0e0e0"), 3.0f)));
        linearLayout.setPadding(g4.h.r(4.0f), g4.h.r(4.0f), g4.h.r(4.0f), g4.h.r(4.0f));
        linearLayout.addView(g4.d.b(this, 14.0f, Color.parseColor("#333333"), pVar.na), new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = g4.h.r(4.0f);
        linearLayout.addView(linearLayout2, layoutParams);
        linearLayout2.addView(g4.d.b(this, 12.0f, Color.parseColor("#333333"), "时长：" + g4.h.I(pVar.dur)), new LinearLayout.LayoutParams(g4.h.r(110.0f), -2));
        linearLayout2.addView(g4.d.b(this, 12.0f, Color.parseColor("#333333"), Z0(pVar.size)), new LinearLayout.LayoutParams(-2, -2));
        linearLayout2.addView(g4.d.c(this, 12, Color.parseColor("#555555"), "上传时间：" + g4.h.v(pVar.at), 5), new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout.setOnClickListener(new d(pVar));
        return linearLayout;
    }

    String Z0(long j6) {
        StringBuilder sb;
        String str;
        if (j6 > 1048576) {
            sb = new StringBuilder();
            sb.append((j6 / RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE) / RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE);
            str = "M";
        } else {
            sb = new StringBuilder();
            sb.append(j6 / RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE);
            str = "K";
        }
        sb.append(str);
        return sb.toString();
    }

    void a1(long j6) {
        if (j6 < 0) {
            j6 = ((int) (Math.random() * (this.I - 3))) + 2;
        }
        Bitmap frameAtTime = this.K.getFrameAtTime(j6 * 1000000);
        this.C = frameAtTime;
        this.D.setImageBitmap(frameAtTime);
        this.D.invalidate();
    }

    String b1() {
        String strTrim = this.f7447z.getText().toString().trim();
        if (strTrim.length() <= 0) {
            return this.F;
        }
        if (this.f7443v == null) {
            return strTrim;
        }
        int iIndexOf = strTrim.indexOf(91);
        int iLastIndexOf = strTrim.lastIndexOf(93);
        if (iIndexOf < 0 || iLastIndexOf <= iIndexOf) {
            return strTrim;
        }
        String strSubstring = strTrim.substring(iIndexOf + 1, iLastIndexOf);
        boolean z5 = false;
        int i6 = 0;
        while (true) {
            String[] strArr = this.f7443v;
            if (i6 >= strArr.length) {
                break;
            }
            if (strArr[i6].equals(strSubstring)) {
                z5 = true;
                break;
            }
            i6++;
        }
        return z5 ? strTrim.substring(iLastIndexOf + 1) : strTrim;
    }

    r c1(int i6) {
        return ((s) N.get(Integer.valueOf(this.f7441t))).data[i6 - 1];
    }

    void d1() {
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        this.K = mediaMetadataRetriever;
        mediaMetadataRetriever.setDataSource(this.f7440s);
        String str = this.f7440s;
        String strSubstring = str.substring(str.lastIndexOf(47) + 1);
        this.E = strSubstring;
        this.F = strSubstring.substring(0, strSubstring.lastIndexOf(46));
        if (this.f7441t != 7) {
            this.G = Integer.parseInt(this.K.extractMetadata(18));
            this.H = Integer.parseInt(this.K.extractMetadata(19));
            String strExtractMetadata = this.K.extractMetadata(24);
            if (strExtractMetadata.equals("90") || strExtractMetadata.equals(270)) {
                int i6 = this.G;
                this.G = this.H;
                this.H = i6;
            }
        }
        long j6 = (Long.parseLong(this.K.extractMetadata(9)) + 500) / 1000;
        this.I = j6;
        String str2 = String.format("%02d:%02d:%02d", Long.valueOf(j6 / 3600), Long.valueOf((this.I % 3600) / 60), Long.valueOf(this.I % 60));
        this.f7439r.addView(g4.d.b(this, 16.0f, -16777216, "文件名：" + this.E), new LinearLayout.LayoutParams(-1, -2));
        if (this.f7441t != 7) {
            str2 = str2 + "  " + this.G + "x" + this.H;
        }
        TextView textViewB = g4.d.b(this, 14.0f, -16777216, str2 + "  " + Z0(this.J));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        int iR = g4.h.r(6.0f);
        layoutParams.bottomMargin = iR;
        layoutParams.topMargin = iR;
        this.f7439r.addView(textViewB, layoutParams);
        if (this.f7441t == 7 || !g1()) {
            LinearLayout linearLayout = new LinearLayout(this);
            linearLayout.setOrientation(0);
            linearLayout.setGravity(16);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
            int iR2 = g4.h.r(4.0f);
            layoutParams2.bottomMargin = iR2;
            layoutParams2.topMargin = iR2;
            this.f7439r.addView(linearLayout, layoutParams2);
            linearLayout.addView(g4.d.b(this, 16.0f, -16777216, "类型："), new LinearLayout.LayoutParams(-2, -2));
            LinearLayout linearLayout2 = new LinearLayout(this);
            linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(0, -2, 1.0f));
            linearLayout2.setBackground(g4.h.d(g4.h.c(-1, 5.0f, -7829368, 1.0f), g4.h.c(-7829368, 5.0f, -7829368, 1.0f)));
            this.f7444w = new Spinner(this);
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, g4.h.r(40.0f));
            layoutParams3.leftMargin = g4.h.r(4.0f);
            linearLayout2.addView(this.f7444w, layoutParams3);
            this.f7444w.setOnItemSelectedListener(new j());
        }
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(16);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        int iR3 = g4.h.r(4.0f);
        layoutParams4.bottomMargin = iR3;
        layoutParams4.topMargin = iR3;
        this.f7439r.addView(linearLayout3, layoutParams4);
        linearLayout3.addView(g4.d.b(this, 16.0f, -16777216, "盒子："), new LinearLayout.LayoutParams(-2, -2));
        LinearLayout linearLayout4 = new LinearLayout(this);
        linearLayout3.addView(linearLayout4, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout4.setBackground(g4.h.d(g4.h.c(-1, 5.0f, -7829368, 1.0f), g4.h.c(-7829368, 5.0f, -7829368, 1.0f)));
        this.f7446y = new Spinner(this);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, g4.h.r(40.0f));
        layoutParams5.leftMargin = g4.h.r(4.0f);
        linearLayout4.addView(this.f7446y, layoutParams5);
        U0(this.f7441t);
        LinearLayout linearLayout5 = new LinearLayout(this);
        linearLayout5.setGravity(16);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.bottomMargin = g4.h.r(6.0f);
        this.f7439r.addView(linearLayout5, layoutParams6);
        linearLayout5.addView(g4.d.b(this, 16.0f, -16777216, "标题："));
        linearLayout5.addView(g4.d.b(this, 14.0f, -7829368, this.f7441t == 7 ? "格式：类型-标题" : g1() ? "格式：标题[番号,演员,内容]" : "格式：类型-标题[番号,演员,内容]"));
        EditText editText = new EditText(this);
        this.f7447z = editText;
        editText.setBackground(g4.h.b(Color.parseColor("#ffffff"), 4.0f));
        this.f7447z.setTextColor(-16777216);
        this.f7447z.setTextSize(16.0f);
        this.f7447z.setHintTextColor(-7829368);
        this.f7447z.setGravity(51);
        this.f7447z.setHint(this.f7441t == 7 ? "标题，例如:[有声小说]老鼠爱上猫" : "标题，例如：[自拍]ppnd-535 游泳比赛");
        this.f7447z.setPadding(g4.h.r(6.0f), g4.h.r(6.0f), g4.h.r(6.0f), g4.h.r(6.0f));
        com.secret.prettyhezi.controls.j.b(this.f7447z, 256);
        this.f7439r.addView(this.f7447z, new LinearLayout.LayoutParams(-1, g4.h.r(80.0f)));
        LinearLayout linearLayout6 = new LinearLayout(this);
        linearLayout6.setGravity(16);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-2, -2);
        int iR4 = g4.h.r(6.0f);
        layoutParams7.topMargin = iR4;
        layoutParams7.bottomMargin = iR4;
        this.f7439r.addView(linearLayout6, layoutParams7);
        linearLayout6.addView(g4.d.b(this, 16.0f, -16777216, "简介："));
        linearLayout6.addView(g4.d.b(this, 14.0f, -7829368, "（不超过200个字）"));
        EditText editText2 = new EditText(this);
        this.A = editText2;
        editText2.setBackground(g4.h.b(Color.parseColor("#ffffff"), 4.0f));
        this.A.setTextColor(-16777216);
        this.A.setTextSize(16.0f);
        this.A.setHintTextColor(-7829368);
        this.A.setGravity(51);
        this.A.setHint("简介");
        this.A.setPadding(g4.h.r(6.0f), g4.h.r(6.0f), g4.h.r(6.0f), g4.h.r(6.0f));
        com.secret.prettyhezi.controls.j.b(this.A, 256);
        this.f7439r.addView(this.A, new LinearLayout.LayoutParams(-1, g4.h.r(80.0f)));
        if (this.f7441t == 2) {
            LinearLayout linearLayout7 = new LinearLayout(this);
            linearLayout7.setGravity(17);
            this.f7439r.addView(linearLayout7, new LinearLayout.LayoutParams(-1, g4.h.r(56.0f)));
            TextView textViewX0 = X0("选择封面图");
            LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(g4.h.r(120.0f), g4.h.r(40.0f));
            layoutParams8.rightMargin = g4.h.r(40.0f);
            linearLayout7.addView(textViewX0, layoutParams8);
            textViewX0.setOnClickListener(new k());
            TextView textViewX02 = X0("换一张封面");
            linearLayout7.addView(textViewX02, new LinearLayout.LayoutParams(g4.h.r(120.0f), g4.h.r(40.0f)));
            textViewX02.setOnClickListener(new l());
            ImageView imageView = new ImageView(this);
            this.D = imageView;
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.f7439r.addView(this.D, new LinearLayout.LayoutParams(-1, g4.h.r(300.0f)));
            this.D.postDelayed(new m(), 100L);
        }
        V(this.f7439r, "上传", 20, 20).setOnClickListener(new n());
        TextView textViewB2 = g4.d.b(this, 16.0f, -16777216, "搜索已有上传内容标题查重：");
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams9.topMargin = g4.h.r(30.0f);
        this.f7439r.addView(textViewB2, layoutParams9);
        EditText editText3 = new EditText(this);
        this.B = editText3;
        editText3.setBackground(g4.h.b(Color.parseColor("#ffffff"), 4.0f));
        this.B.setTextColor(-16777216);
        this.B.setTextSize(14.0f);
        this.B.setHintTextColor(-7829368);
        this.B.setGravity(51);
        this.B.setPadding(g4.h.r(6.0f), g4.h.r(6.0f), g4.h.r(6.0f), g4.h.r(6.0f));
        com.secret.prettyhezi.controls.j.b(this.B, 130);
        LinearLayout.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(-1, g4.h.r(80.0f));
        layoutParams10.topMargin = g4.h.r(4.0f);
        this.f7439r.addView(this.B, layoutParams10);
        V(this.f7439r, "查重", 10, 10).setOnClickListener(new o());
        LinearLayout linearLayout8 = new LinearLayout(this);
        this.M = linearLayout8;
        linearLayout8.setOrientation(1);
        LinearLayout.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams11.topMargin = g4.h.r(20.0f);
        layoutParams11.bottomMargin = g4.h.r(20.0f);
        this.f7439r.addView(this.M, layoutParams11);
        k1();
        this.f7447z.addTextChangedListener(new a());
        this.B.setText(b1());
    }

    void e1() {
        String strW0;
        i iVar = null;
        try {
            d1();
            strW0 = null;
        } catch (Exception unused) {
            strW0 = "加载出错";
        }
        if (strW0 == null) {
            strW0 = W0();
        }
        if (strW0 != null) {
            iVar = new i();
        } else {
            if (this.f7441t != 2 || !g1()) {
                a0 a0VarR = MainApplication.f6868r.r();
                com.secret.prettyhezi.Upload.l[] lVarArr = this.f7441t == 7 ? a0VarR.mns : a0VarR.rns;
                if (lVarArr == null || lVarArr.length <= 0) {
                    return;
                }
                f1(lVarArr);
                i1();
                return;
            }
            strW0 = "时长少于5分钟的视频将上传到短视频，不消耗上传额度";
        }
        E(strW0, iVar, false);
    }

    public void f1(com.secret.prettyhezi.Upload.l[] lVarArr) {
        this.f7442u = lVarArr;
        String[] strArr = new String[lVarArr.length + 1];
        this.f7443v = strArr;
        int i6 = 0;
        strArr[0] = HttpUrl.FRAGMENT_ENCODE_SET;
        while (true) {
            com.secret.prettyhezi.Upload.l[] lVarArr2 = this.f7442u;
            if (i6 >= lVarArr2.length) {
                return;
            }
            int i7 = i6 + 1;
            this.f7443v[i7] = lVarArr2[i6].name;
            i6 = i7;
        }
    }

    boolean g1() {
        return this.f7441t == 2 && this.I < 300;
    }

    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1096)
        	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1050)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    void h1() {
        /*
            Method dump skipped, instruction units count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.secret.prettyhezi.Upload.FewY8G.h1():void");
    }

    void i1() {
        ArrayAdapter arrayAdapter = new ArrayAdapter(this, R.layout.upload_type_spinner_layout, this.f7443v);
        this.f7445x = arrayAdapter;
        this.f7444w.setAdapter((SpinnerAdapter) arrayAdapter);
        this.f7444w.setSelection(this.f7441t == 7 ? 2 : 0);
    }

    void j1() {
        r[] rVarArr;
        s sVar = (s) N.get(Integer.valueOf(this.f7441t));
        if (sVar == null || (rVarArr = sVar.data) == null || rVarArr.length == 0) {
            return;
        }
        String[] strArr = new String[rVarArr.length + 1];
        int i6 = 0;
        strArr[0] = HttpUrl.FRAGMENT_ENCODE_SET;
        while (i6 < rVarArr.length) {
            int i7 = i6 + 1;
            strArr[i7] = rVarArr[i6].name + "(" + rVarArr[i6].total + "/2000)";
            i6 = i7;
        }
        this.f7446y.setAdapter((SpinnerAdapter) new ArrayAdapter(this, R.layout.upload_type_spinner_layout, strArr));
    }

    void k1() {
        String strB1 = b1();
        int selectedItemPosition = !g1() ? this.f7444w.getSelectedItemPosition() : 0;
        if (selectedItemPosition > 0) {
            strB1 = "[" + this.f7443v[selectedItemPosition] + "]" + strB1;
        }
        this.f7447z.setText(strB1);
        this.A.setText(strB1);
    }

    @Override // com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f7440s = extras.getString("path");
            this.f7441t = extras.getInt("type");
        }
        LinearLayout linearLayoutD0 = D0();
        N(linearLayoutD0, this.f7441t == 7 ? "语音上传" : "视频上传");
        LinearLayout linearLayoutE = e(linearLayoutD0);
        this.f7439r = linearLayoutE;
        linearLayoutE.setPadding(g4.h.r(12.0f), g4.h.r(6.0f), g4.h.r(12.0f), g4.h.r(6.0f));
        try {
            long length = new File(this.f7440s).length();
            this.J = length;
            if (this.f7441t == 7 || length <= 524288000) {
                e1();
            } else {
                D("大于500M的视频建议使用windows上传工具上传", new String[]{"坚持使用手机上传", "下载工具"}, new g(), false);
            }
        } catch (Exception unused) {
            E("加载出错", new h(), false);
        }
    }
}
