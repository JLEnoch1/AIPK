package defpackage;

import com.sun.jna.Native;
import com.sun.jna.Pointer;
import com.sun.jna.ptr.a;

/* JADX INFO: loaded from: classes5.dex */
public class rx2 extends a {
    public rx2() {
        this(null);
    }

    public Pointer getValue() {
        return getPointer().getPointer(0L);
    }

    public void setValue(Pointer pointer) {
        getPointer().setPointer(0L, pointer);
    }

    public rx2(Pointer pointer) {
        super(Native.POINTER_SIZE);
        setValue(pointer);
    }
}
