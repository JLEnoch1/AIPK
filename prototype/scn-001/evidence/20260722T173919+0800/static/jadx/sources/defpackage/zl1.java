package defpackage;

import com.sun.jna.Pointer;
import com.sun.jna.ptr.a;

/* JADX INFO: loaded from: classes5.dex */
public class zl1 extends a {
    public zl1() {
        this(0);
    }

    public int getValue() {
        return getPointer().getInt(0L);
    }

    public void setValue(int i) {
        getPointer().setInt(0L, i);
    }

    @Override // com.sun.jna.ptr.a, com.sun.jna.PointerType
    public String toString() {
        return String.format("int@0x%1$x=0x%2$x (%2$d)", Long.valueOf(Pointer.nativeValue(getPointer())), Integer.valueOf(getValue()));
    }

    public zl1(int i) {
        super(4);
        setValue(i);
    }
}
