package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f5432c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private e3.d f5435f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextPaint f5430a = new TextPaint(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e3.f f5431b = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f5433d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private WeakReference f5434e = new WeakReference(null);

    class a extends e3.f {
        a() {
        }

        @Override // e3.f
        public void a(int i6) {
            h.this.f5433d = true;
            b bVar = (b) h.this.f5434e.get();
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // e3.f
        public void b(Typeface typeface, boolean z5) {
            if (z5) {
                return;
            }
            h.this.f5433d = true;
            b bVar = (b) h.this.f5434e.get();
            if (bVar != null) {
                bVar.a();
            }
        }
    }

    public interface b {
        void a();

        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public h(b bVar) {
        g(bVar);
    }

    private float c(CharSequence charSequence) {
        if (charSequence == null) {
            return 0.0f;
        }
        return this.f5430a.measureText(charSequence, 0, charSequence.length());
    }

    public e3.d d() {
        return this.f5435f;
    }

    public TextPaint e() {
        return this.f5430a;
    }

    public float f(String str) {
        if (!this.f5433d) {
            return this.f5432c;
        }
        float fC = c(str);
        this.f5432c = fC;
        this.f5433d = false;
        return fC;
    }

    public void g(b bVar) {
        this.f5434e = new WeakReference(bVar);
    }

    public void h(e3.d dVar, Context context) {
        if (this.f5435f != dVar) {
            this.f5435f = dVar;
            if (dVar != null) {
                dVar.k(context, this.f5430a, this.f5431b);
                b bVar = (b) this.f5434e.get();
                if (bVar != null) {
                    this.f5430a.drawableState = bVar.getState();
                }
                dVar.j(context, this.f5430a, this.f5431b);
                this.f5433d = true;
            }
            b bVar2 = (b) this.f5434e.get();
            if (bVar2 != null) {
                bVar2.a();
                bVar2.onStateChange(bVar2.getState());
            }
        }
    }

    public void i(boolean z5) {
        this.f5433d = z5;
    }

    public void j(Context context) {
        this.f5435f.j(context, this.f5430a, this.f5431b);
    }
}
