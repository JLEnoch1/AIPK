package defpackage;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.mlkit_common.zzai;
import com.google.mlkit.common.sdkinternal.a;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class qq6 {
    private static final zzai i = zzai.zzc("optional-module-barcode", "com.google.android.gms.vision.barcode");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f25675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f25676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final vp6 f25677c;
    private final yi3 d;
    private final Task1 e;
    private final Task1 f;
    private final String g;
    private final int h;

    public qq6(Context context, final yi3 yi3Var, vp6 vp6Var, String str) {
        new HashMap();
        new HashMap();
        this.f25675a = context.getPackageName();
        this.f25676b = yz.a(context);
        this.d = yi3Var;
        this.f25677c = vp6Var;
        or6.a();
        this.g = str;
        this.e = a.a().b(new Callable() { // from class: lq6
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f23993a.a();
            }
        });
        a aVarA = a.a();
        Objects.requireNonNull(yi3Var);
        this.f = aVarA.b(new Callable() { // from class: nq6
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return yi3Var.a();
            }
        });
        zzai zzaiVar = i;
        this.h = zzaiVar.containsKey(str) ? DynamiteModule.b(context, (String) zzaiVar.get(str)) : -1;
    }

    final /* synthetic */ String a() throws Exception {
        return hu1.a().b(this.g);
    }
}
