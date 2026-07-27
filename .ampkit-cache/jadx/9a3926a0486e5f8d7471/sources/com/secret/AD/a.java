package com.secret.AD;

import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.view.View;
import android.widget.RelativeLayout;
import com.secret.prettyhezi.Server.g;
import com.secret.prettyhezi.Yclh4J3zF;
import com.secret.prettyhezi.controls.k;
import com.secret.prettyhezi.controls.r;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends RelativeLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Yclh4J3zF f6020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g.a f6021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f6022d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected boolean f6023e;

    /* JADX INFO: renamed from: com.secret.AD.a$a, reason: collision with other inner class name */
    class C0063a extends g4.e {
        C0063a() {
        }

        @Override // g4.e
        public void a(View view) {
            String str;
            g.a aVar = a.this.f6021c;
            if (aVar == null || (str = aVar.url) == null || str.length() <= 0) {
                return;
            }
            try {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse(a.this.f6021c.url));
                a.this.f6020b.startActivity(intent);
            } catch (Exception unused) {
            }
        }
    }

    class b extends d4.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RelativeLayout.LayoutParams f6025b;

        b(RelativeLayout.LayoutParams layoutParams) {
            this.f6025b = layoutParams;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(String str) {
            if (str == null) {
                return;
            }
            a.this.e();
            k kVar = new k(a.this.f6020b);
            kVar.setGifPath(str);
            a.this.addView(kVar, 0, this.f6025b);
            a aVar = a.this;
            if (aVar.f6022d) {
                return;
            }
            aVar.setClickListener(kVar);
        }
    }

    public a(Yclh4J3zF yclh4J3zF) {
        this(yclh4J3zF, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if ((childAt instanceof r) || (childAt instanceof k)) {
                removeViewAt(i6);
                return;
            }
        }
    }

    public abstract RelativeLayout.LayoutParams a();

    public void b() {
        this.f6023e = true;
    }

    public void c(g.a aVar) {
        this.f6021c = aVar;
        String str = aVar.img;
        String lowerCase = str.toLowerCase();
        RelativeLayout.LayoutParams layoutParamsA = a();
        if (!lowerCase.endsWith(".png") && !lowerCase.endsWith(".jpg") && !lowerCase.endsWith(".jpeg")) {
            if (lowerCase.toLowerCase().endsWith(".gif")) {
                new b(layoutParamsA).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, str);
            }
        } else {
            e();
            r rVar = new r(this.f6020b, str);
            addView(rVar, 0, layoutParamsA);
            if (this.f6022d) {
                return;
            }
            setClickListener(rVar);
        }
    }

    void setClickListener(View view) {
        view.setOnClickListener(new C0063a());
    }

    public a(Yclh4J3zF yclh4J3zF, boolean z5) {
        super(yclh4J3zF);
        this.f6021c = null;
        this.f6023e = false;
        this.f6020b = yclh4J3zF;
        this.f6022d = z5;
        if (z5) {
            setClickListener(this);
        }
    }
}
