package com.secret.prettyhezi.message;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.secret.prettyhezi.LGskX9UQH;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Server.w;
import com.secret.prettyhezi.j;
import java.io.File;
import java.io.IOException;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public class i extends LinearLayout {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static int f8759l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static int f8760m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    LinearLayout f8761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    TextView f8762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    TextView f8763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    TextView f8764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    View f8765f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    View f8766g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f8767h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f8768i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f8769j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    e f8770k;

    class a extends g4.e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ LN8s2nY f8771d;

        a(LN8s2nY lN8s2nY) {
            this.f8771d = lN8s2nY;
        }

        @Override // g4.e
        public void a(View view) {
            String strD;
            String strGetFakeUrl = i.this.f8770k.GetFakeUrl();
            if (strGetFakeUrl == null || (strD = g4.b.g().d(strGetFakeUrl)) == null) {
                return;
            }
            LGskX9UQH.S0(this.f8771d, new String[]{strD}, 0);
        }
    }

    class b extends j.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f8773a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f8774b;

        b(String str, String str2) {
            this.f8773a = str;
            this.f8774b = str2;
        }

        @Override // com.secret.prettyhezi.j.e
        public void a(IOException iOException) {
        }

        @Override // com.secret.prettyhezi.j.e
        public void b(int i6) {
        }

        @Override // com.secret.prettyhezi.j.e
        public void c(String str) {
            String str2;
            e eVar = i.this.f8770k;
            if (eVar == null || (str2 = eVar.image) == null || str2 != this.f8773a) {
                return;
            }
            d dVar = (d) com.secret.prettyhezi.f.d(str, d.class);
            if (dVar.code == 200) {
                String str3 = g4.h.j().getFilesDir() + File.separator + "tmpSessionFile" + this.f8773a + System.currentTimeMillis() + ".jpg";
                g4.h.U(dVar.data, str3);
                Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str3);
                if (bitmapDecodeFile != null) {
                    g4.b.g().a(this.f8774b, str3, true);
                    i.this.setBitmap(bitmapDecodeFile);
                }
            }
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Bitmap f8776a;

        c(Bitmap bitmap) {
            this.f8776a = bitmap;
        }

        @Override // java.lang.Runnable
        public void run() {
            int height;
            int width;
            i.this.f8765f.setBackground(new BitmapDrawable(this.f8776a));
            if (this.f8776a.getWidth() > this.f8776a.getHeight()) {
                width = i.f8760m;
                height = (this.f8776a.getHeight() * width) / this.f8776a.getWidth();
            } else {
                height = i.f8760m;
                width = (this.f8776a.getWidth() * height) / this.f8776a.getHeight();
            }
            i.this.f8765f.setLayoutParams(new LinearLayout.LayoutParams(width, height));
        }
    }

    static class d extends w {
        public String data;

        d() {
        }
    }

    public i(LN8s2nY lN8s2nY) {
        super(lN8s2nY);
        this.f8767h = true;
        this.f8768i = false;
        this.f8769j = false;
        if (f8759l == 0 || f8760m == 0) {
            int iR = lN8s2nY.o().x - g4.h.r(78.0f);
            f8759l = iR;
            f8760m = iR - g4.h.r(24.0f);
        }
        setOrientation(0);
        setGravity(48);
        setBaselineAligned(false);
        setPadding(g4.h.r(12.0f), g4.h.r(6.0f), g4.h.r(12.0f), g4.h.r(6.0f));
        int iR2 = g4.h.r(59.0f);
        View view = new View(lN8s2nY);
        this.f8766g = view;
        addView(view, new LinearLayout.LayoutParams(0, 46, 1.0f));
        LinearLayout linearLayout = new LinearLayout(lN8s2nY);
        this.f8761b = linearLayout;
        linearLayout.setOrientation(1);
        addView(this.f8761b, new LinearLayout.LayoutParams(-2, -2));
        TextView textViewA = g4.d.a(lN8s2nY, 12.0f, -16776961);
        this.f8762c = textViewA;
        this.f8761b.addView(textViewA, new LinearLayout.LayoutParams(-2, -2));
        TextView textViewA2 = g4.d.a(lN8s2nY, 16.0f, -1);
        this.f8763d = textViewA2;
        textViewA2.setTextIsSelectable(true);
        this.f8761b.addView(this.f8763d, new LinearLayout.LayoutParams(-2, -2));
        View view2 = new View(lN8s2nY);
        this.f8765f = view2;
        LinearLayout linearLayout2 = this.f8761b;
        int i6 = f8760m;
        linearLayout2.addView(view2, new LinearLayout.LayoutParams(i6, i6));
        this.f8765f.setOnClickListener(new a(lN8s2nY));
        TextView textViewA3 = g4.d.a(lN8s2nY, 12.0f, Color.parseColor("#666666"));
        this.f8764e = textViewA3;
        textViewA3.setBackground(g4.h.c(-1, 10.0f, Color.parseColor("#888888"), 0.5f));
        this.f8764e.setPadding(0, 0, 0, 0);
        this.f8764e.setGravity(17);
        addView(this.f8764e, new LinearLayout.LayoutParams(g4.h.r(46.0f), g4.h.r(46.0f)));
        setMinimumHeight(iR2);
    }

    public void a() {
        this.f8763d.setTextColor(-65536);
        this.f8768i = true;
    }

    public void b(e eVar, boolean z5, boolean z6) {
        String str;
        this.f8770k = eVar;
        if (this.f8767h != z5 || z6 || this.f8768i) {
            this.f8767h = z5;
            this.f8768i = false;
            if (z5) {
                f();
            } else {
                g();
                if (this.f8769j && (str = eVar.sender_share) != null && str.length() > 0) {
                    this.f8762c.setVisibility(0);
                    this.f8762c.setText(eVar.sender_share);
                }
            }
            this.f8762c.setVisibility(8);
        }
        boolean z7 = !eVar.IsImage();
        TextView textView = this.f8763d;
        if (z7) {
            textView.setVisibility(0);
            this.f8765f.setVisibility(8);
            this.f8765f.setBackground(null);
            this.f8763d.setText(eVar.GetText());
        } else {
            textView.setVisibility(8);
            this.f8765f.setVisibility(0);
            String strGetFakeUrl = eVar.GetFakeUrl();
            String strD = g4.b.g().d(strGetFakeUrl);
            Bitmap bitmapDecodeFile = strD != null ? BitmapFactory.decodeFile(strD) : null;
            if (bitmapDecodeFile != null) {
                setBitmap(bitmapDecodeFile);
            } else {
                e(eVar, strGetFakeUrl);
            }
        }
        c(z5, z7);
        Date date = new Date(eVar.created_at * 1000);
        this.f8764e.setText(String.format("%02d/%02d\n%02d:%02d", Integer.valueOf(date.getMonth() + 1), Integer.valueOf(date.getDate()), Integer.valueOf(date.getHours()), Integer.valueOf(date.getMinutes())));
    }

    void c(boolean z5, boolean z6) {
        View view;
        int i6;
        removeView(this.f8761b);
        if (z6) {
            this.f8763d.measure(View.MeasureSpec.makeMeasureSpec(f8760m, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
            this.f8763d.setLayoutParams(new LinearLayout.LayoutParams(this.f8763d.getMeasuredWidth(), this.f8763d.getMeasuredHeight()));
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        if (z5) {
            layoutParams.rightMargin = g4.h.r(8.0f);
            view = this.f8761b;
            i6 = 1;
        } else {
            layoutParams.leftMargin = g4.h.r(8.0f);
            view = this.f8761b;
            i6 = 2;
        }
        addView(view, i6, layoutParams);
    }

    j.e d(String str, String str2) {
        return new b(str, str2);
    }

    void e(e eVar, String str) {
        j.e eVarD = d(eVar.image, str);
        String str2 = eVar.chat_id > 0 ? "chat?id=" : "message?id=";
        com.secret.prettyhezi.j.q(MainApplication.f6868r.p(19) + str2 + eVar.image, null, 6, eVarD);
    }

    void f() {
        this.f8761b.setBackgroundResource(R.drawable.msg_box_from_me);
        this.f8761b.setPadding(g4.h.r(8.0f), g4.h.r(6.0f), g4.h.r(10.0f), g4.h.r(6.0f));
        this.f8763d.setTextColor(-1);
        this.f8766g.setVisibility(0);
    }

    void g() {
        this.f8761b.setBackgroundResource(R.drawable.msg_box_to_me);
        this.f8761b.setPadding(g4.h.r(12.0f), g4.h.r(6.0f), g4.h.r(12.0f), g4.h.r(8.0f));
        this.f8763d.setTextColor(-16777216);
        this.f8766g.setVisibility(8);
    }

    void setBitmap(Bitmap bitmap) {
        this.f8765f.post(new c(bitmap));
    }
}
