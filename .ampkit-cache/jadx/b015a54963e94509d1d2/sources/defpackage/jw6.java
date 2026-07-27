package defpackage;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.google.android.datatransport.cct.a;

/* JADX INFO: loaded from: classes3.dex */
public final class jw6 implements rv6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private g23 f23181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g23 f23182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final tv6 f23183c;

    public jw6(Context context, tv6 tv6Var) {
        this.f23183c = tv6Var;
        a aVar = a.g;
        r04.f(context);
        final l04 l04VarG = r04.c().g(aVar);
        if (aVar.a().contains(qo0.b(BodyData.TYPE_JSON))) {
            this.f23181a = new vt1(new g23() { // from class: gw6
                @Override // defpackage.g23
                public final Object get() {
                    return l04VarG.a("FIREBASE_ML_SDK", byte[].class, qo0.b(BodyData.TYPE_JSON), new d04() { // from class: iw6
                        @Override // defpackage.d04
                        public final Object apply(Object obj) {
                            return (byte[]) obj;
                        }
                    });
                }
            });
        }
        this.f23182b = new vt1(new g23() { // from class: hw6
            @Override // defpackage.g23
            public final Object get() {
                return l04VarG.a("FIREBASE_ML_SDK", byte[].class, qo0.b("proto"), new d04() { // from class: fw6
                    @Override // defpackage.d04
                    public final Object apply(Object obj) {
                        return (byte[]) obj;
                    }
                });
            }
        });
    }

    @VisibleForTesting
    static kp0 b(tv6 tv6Var, qv6 qv6Var) {
        int iA = tv6Var.a();
        return qv6Var.zza() != 0 ? kp0.d(qv6Var.a(iA, false)) : kp0.e(qv6Var.a(iA, false));
    }

    @Override // defpackage.rv6
    public final void a(qv6 qv6Var) {
        if (this.f23183c.a() != 0) {
            ((i04) this.f23182b.get()).a(b(this.f23183c, qv6Var));
            return;
        }
        g23 g23Var = this.f23181a;
        if (g23Var != null) {
            ((i04) g23Var.get()).a(b(this.f23183c, qv6Var));
        }
    }
}
