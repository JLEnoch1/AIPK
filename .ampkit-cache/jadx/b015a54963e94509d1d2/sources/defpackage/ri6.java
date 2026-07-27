package defpackage;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.google.android.datatransport.cct.a;

/* JADX INFO: loaded from: classes3.dex */
public final class ri6 implements rh6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private g23 f25927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g23 f25928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final vh6 f25929c;

    public ri6(Context context, vh6 vh6Var) {
        this.f25929c = vh6Var;
        a aVar = a.g;
        r04.f(context);
        final l04 l04VarG = r04.c().g(aVar);
        if (aVar.a().contains(qo0.b(BodyData.TYPE_JSON))) {
            this.f25927a = new vt1(new g23() { // from class: li6
                @Override // defpackage.g23
                public final Object get() {
                    return l04VarG.a("FIREBASE_ML_SDK", byte[].class, qo0.b(BodyData.TYPE_JSON), new d04() { // from class: pi6
                        @Override // defpackage.d04
                        public final Object apply(Object obj) {
                            return (byte[]) obj;
                        }
                    });
                }
            });
        }
        this.f25928b = new vt1(new g23() { // from class: ni6
            @Override // defpackage.g23
            public final Object get() {
                return l04VarG.a("FIREBASE_ML_SDK", byte[].class, qo0.b("proto"), new d04() { // from class: ji6
                    @Override // defpackage.d04
                    public final Object apply(Object obj) {
                        return (byte[]) obj;
                    }
                });
            }
        });
    }

    @VisibleForTesting
    static kp0 b(vh6 vh6Var, ph6 ph6Var) {
        return kp0.e(ph6Var.b(vh6Var.a(), false));
    }

    @Override // defpackage.rh6
    public final void a(ph6 ph6Var) {
        if (this.f25929c.a() != 0) {
            ((i04) this.f25928b.get()).a(b(this.f25929c, ph6Var));
            return;
        }
        g23 g23Var = this.f25927a;
        if (g23Var != null) {
            ((i04) g23Var.get()).a(b(this.f25929c, ph6Var));
        }
    }
}
