package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class yi3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public static final r00<?> f28422b = r00.a(yi3.class).b(qh0.g(hb2.class)).b(qh0.g(Context.class)).d(new a10() { // from class: aq6
        @Override // defpackage.a10
        public final Object a(w00 w00Var) {
            return new yi3((Context) w00Var.get(Context.class));
        }
    }).c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    protected final Context f28423a;

    public yi3(@NonNull Context context) {
        this.f28423a = context;
    }

    @NonNull
    public synchronized String a() {
        String string = b().getString("ml_sdk_instance_id", null);
        if (string != null) {
            return string;
        }
        String string2 = UUID.randomUUID().toString();
        b().edit().putString("ml_sdk_instance_id", string2).apply();
        return string2;
    }

    @NonNull
    protected final SharedPreferences b() {
        return this.f28423a.getSharedPreferences("com.google.mlkit.internal", 0);
    }
}
