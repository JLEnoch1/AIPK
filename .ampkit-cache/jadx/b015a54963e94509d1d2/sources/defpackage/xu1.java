package defpackage;

import java.util.ArrayList;
import kotlinx.coroutines.channels.AbstractChannel;
import kotlinx.coroutines.channels.a;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.UndeliveredElementException;

/* JADX INFO: loaded from: classes5.dex */
public class xu1<E> extends AbstractChannel<E> {
    public xu1(e31<? super E, k34> e31Var) {
        super(e31Var);
    }

    @Override // kotlinx.coroutines.channels.a
    protected Object B(E e) {
        p43<?> p43VarD;
        do {
            Object objB = super.B(e);
            sr3 sr3Var = q.f25394b;
            if (objB == sr3Var) {
                return sr3Var;
            }
            if (objB != q.f25395c) {
                if (objB instanceof cy) {
                    return objB;
                }
                throw new IllegalStateException(("Invalid offerInternal result " + objB).toString());
            }
            p43VarD = D(e);
            if (p43VarD == null) {
                return sr3Var;
            }
        } while (!(p43VarD instanceof cy));
        return p43VarD;
    }

    @Override // kotlinx.coroutines.channels.AbstractChannel
    protected final boolean P() {
        return true;
    }

    @Override // kotlinx.coroutines.channels.AbstractChannel
    protected final boolean Q() {
        return true;
    }

    @Override // kotlinx.coroutines.channels.AbstractChannel
    protected void U(Object obj, cy<?> cyVar) {
        UndeliveredElementException undeliveredElementExceptionC = null;
        if (obj != null) {
            if (obj instanceof ArrayList) {
                ArrayList arrayList = (ArrayList) obj;
                UndeliveredElementException undeliveredElementExceptionC2 = null;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    me3 me3Var = (me3) arrayList.get(size);
                    if (me3Var instanceof a.C0701a) {
                        e31<E, k34> e31Var = this.f23528a;
                        undeliveredElementExceptionC2 = e31Var != null ? OnUndeliveredElementKt.c(e31Var, ((a.C0701a) me3Var).d, undeliveredElementExceptionC2) : null;
                    } else {
                        me3Var.R(cyVar);
                    }
                }
                undeliveredElementExceptionC = undeliveredElementExceptionC2;
            } else {
                me3 me3Var2 = (me3) obj;
                if (me3Var2 instanceof a.C0701a) {
                    e31<E, k34> e31Var2 = this.f23528a;
                    if (e31Var2 != null) {
                        undeliveredElementExceptionC = OnUndeliveredElementKt.c(e31Var2, ((a.C0701a) me3Var2).d, null);
                    }
                } else {
                    me3Var2.R(cyVar);
                }
            }
        }
        if (undeliveredElementExceptionC != null) {
            throw undeliveredElementExceptionC;
        }
    }

    @Override // kotlinx.coroutines.channels.a
    protected final boolean y() {
        return false;
    }

    @Override // kotlinx.coroutines.channels.a
    protected final boolean z() {
        return false;
    }
}
