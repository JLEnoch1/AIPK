package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.generic.b;
import com.facebook.infer.annotation.ReturnsOwnership;
import defpackage.vb3;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class k91 {
    @Nullable
    private static Drawable a(Context context, TypedArray typedArray, int i) {
        int resourceId = typedArray.getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        return context.getResources().getDrawable(resourceId);
    }

    @ReturnsOwnership
    private static RoundingParams b(b bVar) {
        if (bVar.r() == null) {
            bVar.H(new RoundingParams());
        }
        return bVar.r();
    }

    @Nullable
    private static vb3.b c(TypedArray typedArray, int i) {
        switch (typedArray.getInt(i, -2)) {
            case -1:
                return null;
            case 0:
                return vb3.b.f27043a;
            case 1:
                return vb3.b.f27044b;
            case 2:
                return vb3.b.f27045c;
            case 3:
                return vb3.b.d;
            case 4:
                return vb3.b.e;
            case 5:
                return vb3.b.f;
            case 6:
                return vb3.b.g;
            case 7:
                return vb3.b.h;
            case 8:
                return vb3.b.i;
            default:
                throw new RuntimeException("XML attribute not specified!");
        }
    }

    public static b d(Context context, @Nullable AttributeSet attributeSet) throws Throwable {
        if (z21.d()) {
            z21.a("GenericDraweeHierarchyBuilder#inflateBuilder");
        }
        b bVarE = e(new b(context.getResources()), context, attributeSet);
        if (z21.d()) {
            z21.b();
        }
        return bVarE;
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x01e0 A[PHI: r1 r2 r3
      0x01e0: PHI (r1v18 boolean) = (r1v14 boolean), (r1v20 boolean) binds: [B:130:0x01de, B:115:0x01c4] A[DONT_GENERATE, DONT_INLINE]
      0x01e0: PHI (r2v13 boolean) = (r2v10 boolean), (r2v15 boolean) binds: [B:130:0x01de, B:115:0x01c4] A[DONT_GENERATE, DONT_INLINE]
      0x01e0: PHI (r3v9 boolean) = (r3v6 boolean), (r3v11 boolean) binds: [B:130:0x01de, B:115:0x01c4] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.facebook.drawee.generic.b e(com.facebook.drawee.generic.b r17, android.content.Context r18, @javax.annotation.Nullable android.util.AttributeSet r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 569
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k91.e(com.facebook.drawee.generic.b, android.content.Context, android.util.AttributeSet):com.facebook.drawee.generic.b");
    }
}
