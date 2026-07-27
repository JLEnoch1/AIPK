package com.baidu.platform.comapi.map.d0.e;

import android.util.Pair;
import android.view.MotionEvent;
import com.baidu.platform.comapi.map.d0.a;
import com.baidu.platform.comapi.map.d0.d;

/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a.C0116a f5939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a.C0116a f5940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a.C0116a f5941c;
    public MotionEvent d;
    private a f;
    public d e = new d();
    private boolean g = false;

    public interface a {
        boolean a(b bVar);

        boolean a(b bVar, MotionEvent motionEvent);

        boolean b(b bVar);
    }

    public b(a aVar) {
        this.f = aVar;
    }

    private void a() {
        this.e.b();
        this.f5939a = null;
        this.f5940b = null;
        this.f5941c = null;
        this.g = true;
        this.f.b(this);
    }

    private void c(MotionEvent motionEvent) {
        a.C0116a c0116aA = a.C0116a.a(motionEvent);
        a.C0116a c0116a = this.f5941c;
        if (c0116a == null) {
            c0116a = c0116aA;
        }
        this.f5940b = c0116a;
        this.f5941c = c0116aA;
        if (this.f5939a == null) {
            this.f5939a = c0116aA;
        }
    }

    public void b(MotionEvent motionEvent) {
        this.d = motionEvent;
        int action = motionEvent.getAction();
        if (action == 2) {
            if (this.g) {
                a(motionEvent);
                return;
            } else {
                if (motionEvent.getPointerCount() == 2) {
                    a();
                    return;
                }
                return;
            }
        }
        if (action != 6) {
            if (action == 261) {
                if (this.g) {
                    return;
                }
                a();
                return;
            } else if (action != 262) {
                return;
            }
        }
        if (this.g) {
            b();
        }
    }

    private void a(MotionEvent motionEvent) {
        this.e.a(motionEvent);
        Pair<a.d, a.d> pairC = this.e.c();
        if (motionEvent.getPointerCount() == 2) {
            if (Math.abs(((a.d) pairC.first).f5920a) > 0.0d || Math.abs(((a.d) pairC.first).f5921b) > 0.0d || Math.abs(((a.d) pairC.second).f5920a) > 0.0d || Math.abs(((a.d) pairC.second).f5921b) > 0.0d) {
                c(motionEvent);
                this.f.a(this, motionEvent);
            }
        }
    }

    private void b() {
        this.e.a();
        this.g = false;
        this.f.a(this);
    }
}
