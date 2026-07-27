package defpackage;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class a80 {
    public static void a(@Nullable x70 x70Var) {
        if (x70Var != null) {
            try {
                x70Var.close();
            } catch (IOException unused) {
            }
        }
    }
}
