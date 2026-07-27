package defpackage;

import androidx.compose.ui.graphics.Color;

/* JADX INFO: loaded from: classes5.dex */
public final class vu3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Color f27222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f27223b;

    private vu3(Color color, boolean z) {
        this.f27222a = color;
        this.f27223b = z;
    }

    public /* synthetic */ vu3(Color color, boolean z, ce0 ce0Var) {
        this(color, z);
    }

    public final Color a() {
        return this.f27222a;
    }

    public final boolean b() {
        return this.f27223b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vu3)) {
            return false;
        }
        vu3 vu3Var = (vu3) obj;
        return pn1.a(this.f27222a, vu3Var.f27222a) && this.f27223b == vu3Var.f27223b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public int hashCode() {
        Color color = this.f27222a;
        int i = (color == null ? 0 : Color.hashCode-impl(color.unbox-impl())) * 31;
        boolean z = this.f27223b;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return i + r1;
    }

    public String toString() {
        return "TextAttributes(color=" + this.f27222a + ", hasFillModifier=" + this.f27223b + ')';
    }
}
