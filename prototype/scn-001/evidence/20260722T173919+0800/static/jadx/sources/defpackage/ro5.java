package defpackage;

import android.content.Context;
import android.util.SparseIntArray;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.b;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;

/* JADX INFO: loaded from: classes3.dex */
public final class ro5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseIntArray f25969a = new SparseIntArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f25970b;

    public ro5(@NonNull b bVar) {
        mz2.k(bVar);
        this.f25970b = bVar;
    }

    public final int a(Context context, int i) {
        return this.f25969a.get(i, -1);
    }

    @ResultIgnorabilityUnspecified
    public final int b(@NonNull Context context, @NonNull a.f fVar) {
        mz2.k(context);
        mz2.k(fVar);
        int i = 0;
        if (!fVar.e()) {
            return 0;
        }
        int iK = fVar.k();
        int iA = a(context, iK);
        if (iA == -1) {
            int i2 = 0;
            while (true) {
                if (i2 >= this.f25969a.size()) {
                    i = -1;
                    break;
                }
                int iKeyAt = this.f25969a.keyAt(i2);
                if (iKeyAt > iK && this.f25969a.get(iKeyAt) == 0) {
                    break;
                }
                i2++;
            }
            iA = i == -1 ? this.f25970b.h(context, iK) : i;
            this.f25969a.put(iK, iA);
        }
        return iA;
    }

    public final void c() {
        this.f25969a.clear();
    }
}
