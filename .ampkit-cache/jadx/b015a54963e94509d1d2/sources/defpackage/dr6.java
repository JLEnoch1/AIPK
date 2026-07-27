package defpackage;

import android.content.Context;
import androidx.annotation.Nullable;
import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.google.android.datatransport.cct.a;

/* JADX INFO: loaded from: classes3.dex */
public final class dr6 implements vp6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private g23 f20257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g23 f20258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final gq6 f20259c;

    public dr6(Context context, gq6 gq6Var) {
        this.f20259c = gq6Var;
        a aVar = a.g;
        r04.f(context);
        final l04 l04VarG = r04.c().g(aVar);
        if (aVar.a().contains(qo0.b(BodyData.TYPE_JSON))) {
            this.f20257a = new vt1(new g23() { // from class: xq6
                @Override // defpackage.g23
                public final Object get() {
                    return l04VarG.a("FIREBASE_ML_SDK", byte[].class, qo0.b(BodyData.TYPE_JSON), new d04() { // from class: br6
                        @Override // defpackage.d04
                        public final Object apply(Object obj) {
                            return (byte[]) obj;
                        }
                    });
                }
            });
        }
        this.f20258b = new vt1(new g23() { // from class: zq6
            @Override // defpackage.g23
            public final Object get() {
                return l04VarG.a("FIREBASE_ML_SDK", byte[].class, qo0.b("proto"), new d04() { // from class: vq6
                    @Override // defpackage.d04
                    public final Object apply(Object obj) {
                        return (byte[]) obj;
                    }
                });
            }
        });
    }
}
