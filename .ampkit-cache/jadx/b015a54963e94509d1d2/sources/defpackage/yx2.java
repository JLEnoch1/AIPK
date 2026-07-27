package defpackage;

import com.facebook.imagepipeline.memory.b;
import com.facebook.imagepipeline.memory.d;
import com.facebook.imagepipeline.memory.e;
import com.facebook.imagepipeline.memory.f;
import com.facebook.imagepipeline.memory.g;
import com.facebook.imagepipeline.memory.i;
import javax.annotation.concurrent.NotThreadSafe;

/* JADX INFO: loaded from: classes3.dex */
@NotThreadSafe
public class yx2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final xx2 f28546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private yn f28547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d f28548c;
    private e d;
    private i e;
    private dy2 f;
    private gy2 g;
    private wq h;

    public yx2(xx2 xx2Var) {
        this.f28546a = (xx2) kz2.g(xx2Var);
    }

    private g e(int i) {
        if (i == 0) {
            return f();
        }
        if (i == 1) {
            return b();
        }
        throw new IllegalArgumentException("Invalid MemoryChunkType");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public yn a() {
        byte b2;
        if (this.f28547b == null) {
            String strE = this.f28546a.e();
            switch (strE.hashCode()) {
                case -1868884870:
                    b2 = !strE.equals("legacy_default_params") ? (byte) -1 : (byte) 2;
                    break;
                case -1106578487:
                    if (strE.equals("legacy")) {
                        b2 = 3;
                        break;
                    }
                    break;
                case -404562712:
                    if (strE.equals("experimental")) {
                        b2 = 1;
                        break;
                    }
                    break;
                case 95945896:
                    if (strE.equals("dummy")) {
                        b2 = 0;
                        break;
                    }
                    break;
            }
            if (b2 == 0) {
                this.f28547b = new nm0();
            } else if (b2 == 1) {
                this.f28547b = new g02(this.f28546a.b(), this.f28546a.a(), df2.h());
            } else if (b2 != 2) {
                this.f28547b = new b(this.f28546a.i(), this.f28546a.c(), this.f28546a.d());
            } else {
                this.f28547b = new b(this.f28546a.i(), vd0.a(), this.f28546a.d());
            }
        }
        return this.f28547b;
    }

    public d b() {
        if (this.f28548c == null) {
            this.f28548c = new d(this.f28546a.i(), this.f28546a.g(), this.f28546a.h());
        }
        return this.f28548c;
    }

    public e c() {
        if (this.d == null) {
            this.d = new e(this.f28546a.i(), this.f28546a.f());
        }
        return this.d;
    }

    public int d() {
        return this.f28546a.f().g;
    }

    public i f() {
        if (this.e == null) {
            this.e = new i(this.f28546a.i(), this.f28546a.g(), this.f28546a.h());
        }
        return this.e;
    }

    public dy2 g() {
        return h(0);
    }

    public dy2 h(int i) {
        if (this.f == null) {
            this.f = new z62(e(i), i());
        }
        return this.f;
    }

    public gy2 i() {
        if (this.g == null) {
            this.g = new gy2(j());
        }
        return this.g;
    }

    public wq j() {
        if (this.h == null) {
            this.h = new f(this.f28546a.i(), this.f28546a.j(), this.f28546a.k());
        }
        return this.h;
    }
}
