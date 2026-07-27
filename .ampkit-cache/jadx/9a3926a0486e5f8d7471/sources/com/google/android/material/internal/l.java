package com.google.android.material.internal;

import android.content.Context;
import android.graphics.PorterDuff;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewParent;
import e0.b0;
import e0.u;
import e0.v0;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    static class a implements u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f5439a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f5440b;

        a(c cVar, d dVar) {
            this.f5439a = cVar;
            this.f5440b = dVar;
        }

        @Override // e0.u
        public v0 a(View view, v0 v0Var) {
            return this.f5439a.a(view, v0Var, new d(this.f5440b));
        }
    }

    static class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            view.removeOnAttachStateChangeListener(this);
            b0.i0(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    public interface c {
        v0 a(View view, v0 v0Var, d dVar);
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f5441a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f5442b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f5443c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f5444d;

        public d(int i6, int i7, int i8, int i9) {
            this.f5441a = i6;
            this.f5442b = i7;
            this.f5443c = i8;
            this.f5444d = i9;
        }

        public d(d dVar) {
            this.f5441a = dVar.f5441a;
            this.f5442b = dVar.f5442b;
            this.f5443c = dVar.f5443c;
            this.f5444d = dVar.f5444d;
        }
    }

    public static void a(View view, c cVar) {
        b0.w0(view, new a(cVar, new d(b0.G(view), view.getPaddingTop(), b0.F(view), view.getPaddingBottom())));
        f(view);
    }

    public static float b(Context context, int i6) {
        return TypedValue.applyDimension(1, i6, context.getResources().getDisplayMetrics());
    }

    public static float c(View view) {
        float fW = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            fW += b0.w((View) parent);
        }
        return fW;
    }

    public static boolean d(View view) {
        return b0.B(view) == 1;
    }

    public static PorterDuff.Mode e(int i6, PorterDuff.Mode mode) {
        if (i6 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i6 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i6 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i6) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case WebSocketProtocol.B0_MASK_OPCODE /* 15 */:
                return PorterDuff.Mode.SCREEN;
            case WebSocketProtocol.B0_FLAG_RSV3 /* 16 */:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    public static void f(View view) {
        if (b0.Q(view)) {
            b0.i0(view);
        } else {
            view.addOnAttachStateChangeListener(new b());
        }
    }
}
