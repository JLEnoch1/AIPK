package com.secret.prettyhezi;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.flask.colorpicker.a;
import com.secret.prettyhezi.controls.x;
import com.secret.prettyhezi.controls.z;
import java.io.FileInputStream;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class EM3E4sXX extends A4OkeE {
    public static g4.b F = g4.b.g();
    int A;
    LinearLayout B;
    TextView C;
    LinearLayout D;
    boolean E = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    long f6239x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    int f6240y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    String f6241z;

    class a implements x.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.secret.prettyhezi.controls.x f6242a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String[] f6243b;

        /* JADX INFO: renamed from: com.secret.prettyhezi.EM3E4sXX$a$a, reason: collision with other inner class name */
        class DialogInterfaceOnClickListenerC0076a implements DialogInterface.OnClickListener {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f6245b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f6246c;

            DialogInterfaceOnClickListenerC0076a(boolean z5, int i6) {
                this.f6245b = z5;
                this.f6246c = i6;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i6) {
                EM3E4sXX.this.Z0(this.f6245b, this.f6246c);
            }
        }

        class b implements t0.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ boolean f6248a;

            b(boolean z5) {
                this.f6248a = z5;
            }

            @Override // t0.a
            public void a(DialogInterface dialogInterface, int i6, Integer[] numArr) {
                EM3E4sXX.this.Z0(this.f6248a, i6);
            }
        }

        class c implements s0.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ boolean f6250a;

            c(boolean z5) {
                this.f6250a = z5;
            }

            @Override // s0.c
            public void a(int i6) {
                EM3E4sXX.this.Z0(this.f6250a, i6);
            }
        }

        a(com.secret.prettyhezi.controls.x xVar, String[] strArr) {
            this.f6242a = xVar;
            this.f6243b = strArr;
        }

        @Override // com.secret.prettyhezi.controls.x.c
        public void a(int i6) {
            if (!EM3E4sXX.this.j(this.f6242a) || i6 == 0) {
                return;
            }
            boolean z5 = i6 == 2;
            int iY0 = EM3E4sXX.this.Y0(z5);
            t0.b.s(EM3E4sXX.this).o(this.f6243b[i6]).h(iY0).r(a.c.FLOWER).d(12).m(new c(z5)).n(EM3E4sXX.this.t0(R.string.ok), new b(z5)).l(EM3E4sXX.this.t0(R.string.cancel), new DialogInterfaceOnClickListenerC0076a(z5, iY0)).c().show();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int currentScrollY = EM3E4sXX.this.f6106s.getCurrentScrollY() - (EM3E4sXX.this.o().y * 5);
            if (currentScrollY < 0) {
                currentScrollY = 0;
            }
            EM3E4sXX.this.f6106s.scrollTo(0, currentScrollY);
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int currentScrollY = EM3E4sXX.this.f6106s.getCurrentScrollY() + (EM3E4sXX.this.o().y * 5);
            if (currentScrollY > EM3E4sXX.this.B.getHeight() - EM3E4sXX.this.f6106s.getHeight()) {
                currentScrollY = EM3E4sXX.this.B.getHeight() - EM3E4sXX.this.f6106s.getHeight();
            }
            if (currentScrollY < 0) {
                currentScrollY = 0;
            }
            EM3E4sXX.this.f6106s.scrollTo(0, currentScrollY);
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EM3E4sXX.this.c1(r2.A - 1);
        }
    }

    class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EM3E4sXX eM3E4sXX = EM3E4sXX.this;
            eM3E4sXX.c1(eM3E4sXX.A + 1);
        }
    }

    private class f extends AsyncTask {

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ com.secret.prettyhezi.Cache.a f6257a;

            a(com.secret.prettyhezi.Cache.a aVar) {
                this.f6257a = aVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                EM3E4sXX.this.f6106s.scrollTo(0, this.f6257a.position);
            }
        }

        private f() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String doInBackground(String... strArr) {
            String str = strArr[0];
            String strD = str.startsWith("/") ? str : EM3E4sXX.F.d(str);
            String strB1 = strD != null ? EM3E4sXX.this.b1(strD) : null;
            if (strB1 != null) {
                return strB1;
            }
            String strN = g4.c.n();
            if (j.e(MainApplication.f6868r.s(str), strN) == 200 && (strB1 = EM3E4sXX.this.b1(strN)) != null) {
                EM3E4sXX.F.a(str, strN, true);
            }
            return strB1;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(String str) {
            EM3E4sXX.this.k0();
            EM3E4sXX.this.C.setText(str);
            EM3E4sXX.this.E = true;
            com.secret.prettyhezi.Cache.a aVarGetLastItem = com.secret.prettyhezi.Cache.a.GetLastItem();
            if (aVarGetLastItem != null) {
                long j6 = aVarGetLastItem.id;
                EM3E4sXX eM3E4sXX = EM3E4sXX.this;
                if (j6 == eM3E4sXX.f6239x && aVarGetLastItem.pageIndex == eM3E4sXX.f6240y) {
                    eM3E4sXX.C.postDelayed(new a(aVarGetLastItem), 80L);
                    return;
                }
            }
            com.secret.prettyhezi.Cache.a.SetPage(EM3E4sXX.this.f6240y);
        }

        /* synthetic */ f(EM3E4sXX eM3E4sXX, a aVar) {
            this();
        }
    }

    public static void a1(long j6, int i6, String str) {
        Intent intent = new Intent(g4.h.j(), (Class<?>) EM3E4sXX.class);
        Bundle bundle = new Bundle();
        bundle.putLong("id", j6);
        bundle.putInt("type", i6);
        bundle.putString("extra", str);
        intent.putExtras(bundle);
        g4.h.j().startActivity(intent);
    }

    @Override // com.secret.prettyhezi.A4OkeE
    public RelativeLayout T0() {
        return Q(this.f6105r, "第" + this.f6240y + "节");
    }

    @Override // com.secret.prettyhezi.A4OkeE
    public void U0(boolean z5) {
        super.U0(z5);
        this.D.setVisibility(z5 ? 0 : 8);
    }

    @Override // com.secret.prettyhezi.A4OkeE
    public View V0() {
        RelativeLayout relativeLayout = new RelativeLayout(this);
        LinearLayout linearLayout = new LinearLayout(this);
        this.B = linearLayout;
        linearLayout.setOrientation(1);
        this.B.setPadding(g4.h.r(12.0f), g4.h.r(8.0f), g4.h.r(12.0f), g4.h.r(12.0f));
        TextView textViewB = g4.d.b(this, this.A, Y0(false), HttpUrl.FRAGMENT_ENCODE_SET);
        this.C = textViewB;
        this.B.addView(textViewB, new LinearLayout.LayoutParams(-1, -2));
        relativeLayout.addView(this.B, new RelativeLayout.LayoutParams(-1, -2));
        this.f6105r.setBackgroundColor(Y0(true));
        LinearLayout linearLayout2 = new LinearLayout(this);
        this.D = linearLayout2;
        linearLayout2.setBackground(g4.h.b(Color.parseColor("#99333333"), 4.0f));
        this.D.setOrientation(1);
        this.D.setPadding(g4.h.r(6.0f), g4.h.r(10.0f), g4.h.r(6.0f), g4.h.r(10.0f));
        TextView textViewC = g4.d.c(this, 26, Color.parseColor("#333333"), "-", 17);
        textViewC.setBackground(g4.h.d(g4.h.b(-1, 20.0f), g4.h.b(Color.parseColor("#888888"), 20.0f)));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(g4.h.r(40.0f), g4.h.r(40.0f));
        layoutParams.bottomMargin = g4.h.r(16.0f);
        this.D.addView(textViewC, layoutParams);
        TextView textViewC2 = g4.d.c(this, 26, Color.parseColor("#333333"), k5.d.ANY_NON_NULL_MARKER, 17);
        textViewC2.setBackground(g4.h.d(g4.h.b(-1, 20.0f), g4.h.b(Color.parseColor("#888888"), 20.0f)));
        this.D.addView(textViewC2, new LinearLayout.LayoutParams(g4.h.r(40.0f), g4.h.r(40.0f)));
        z zVar = new z(this, R.drawable.backward_icon);
        zVar.setRotation(90.0f);
        com.secret.prettyhezi.controls.u uVarA = com.secret.prettyhezi.controls.u.a(zVar, 20, 15);
        uVarA.setBackground(g4.h.d(g4.h.b(-16777216, 20.0f), g4.h.b(Color.parseColor("#555555"), 20.0f)));
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(g4.h.r(40.0f), g4.h.r(40.0f));
        layoutParams2.topMargin = g4.h.r(16.0f);
        this.D.addView(uVarA, layoutParams2);
        z zVar2 = new z(this, R.drawable.backward_icon);
        zVar2.setRotation(270.0f);
        com.secret.prettyhezi.controls.u uVarA2 = com.secret.prettyhezi.controls.u.a(zVar2, 20, 15);
        uVarA2.setBackground(g4.h.d(g4.h.b(-16777216, 20.0f), g4.h.b(Color.parseColor("#555555"), 20.0f)));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(g4.h.r(40.0f), g4.h.r(40.0f));
        layoutParams3.topMargin = g4.h.r(16.0f);
        this.D.addView(uVarA2, layoutParams3);
        uVarA.setOnClickListener(new b());
        uVarA2.setOnClickListener(new c());
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.topMargin = o().x / 2;
        layoutParams4.leftMargin = g4.h.r(6.0f);
        relativeLayout.addView(this.D, layoutParams4);
        textViewC.setOnClickListener(new d());
        textViewC2.setOnClickListener(new e());
        return relativeLayout;
    }

    @Override // com.secret.prettyhezi.A4OkeE
    public void W0(int i6) {
        super.W0(i6);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.D.getLayoutParams();
        layoutParams.topMargin = (o().x / 2) + i6;
        this.D.setLayoutParams(layoutParams);
        com.secret.prettyhezi.Cache.a.SetPosition(i6);
    }

    @Override // com.secret.prettyhezi.A4OkeE
    protected void X0() {
        super.X0();
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f6239x = extras.getLong("id");
            this.f6240y = extras.getInt("type");
            this.f6241z = extras.getString("extra");
        }
        z0();
        this.A = g4.f.a().d("bookFontSize", 18);
        new f(this, null).execute(this.f6241z);
        J0();
    }

    int Y0(boolean z5) {
        return z5 ? g4.f.a().d("keyBookBGColor", Color.rgb(254, 242, 216)) : g4.f.a().d("keyBookTextColor", -16777216);
    }

    void Z0(boolean z5, int i6) {
        if (z5) {
            g4.f.a().o("keyBookBGColor", i6);
            this.f6105r.setBackgroundColor(i6);
        } else {
            g4.f.a().o("keyBookTextColor", i6);
            this.C.setTextColor(i6);
        }
    }

    String b1(String str) {
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            byte[] bArr = new byte[fileInputStream.available()];
            fileInputStream.read(bArr);
            return new String(bArr, "utf-8");
        } catch (Exception e6) {
            return e6.toString();
        }
    }

    void c1(int i6) {
        if (i6 < 4) {
            i6 = 4;
        }
        if (i6 > 60) {
            i6 = 60;
        }
        if (this.A != i6) {
            this.A = i6;
            g4.f.a().o("bookFontSize", this.A);
            this.C.setTextSize(this.A);
        }
    }

    @Override // com.secret.prettyhezi.A4OkeE, com.secret.prettyhezi.QxCkV, com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF, android.app.Activity
    protected void onPause() {
        super.onPause();
        if (this.E) {
            com.secret.prettyhezi.Cache.a.SetPosition(this.f6106s.getCurrentScrollY(), true);
        }
    }

    @Override // com.secret.prettyhezi.Yclh4J3zF
    protected void v0() {
        com.secret.prettyhezi.controls.x xVar = new com.secret.prettyhezi.controls.x(this);
        xVar.f(t0(R.string.ChooseColorFor));
        String[] strArr = {t0(R.string.cancel), t0(R.string.Text), t0(R.string.Background)};
        xVar.d(strArr, new a(xVar, strArr));
        y(xVar, null, true);
    }
}
