package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Vector;

/* JADX INFO: loaded from: classes6.dex */
public abstract class xf5 extends vd5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Vector f27751a = new Vector();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f27752b = false;

    public xf5() {
    }

    public xf5(q25 q25Var, boolean z) {
        for (int i = 0; i != q25Var.a(); i++) {
            this.f27751a.addElement(q25Var.b(i));
        }
        if (z) {
            r();
        }
    }

    public static xf5 o(Object obj) {
        if (obj == null || (obj instanceof xf5)) {
            return (xf5) obj;
        }
        if (obj instanceof ug5) {
            return o(((ug5) obj).b());
        }
        if (obj instanceof byte[]) {
            try {
                return o(vd5.f((byte[]) obj));
            } catch (IOException e) {
                throw new IllegalArgumentException(bp4.a(e, ko4.a("failed to construct set from byte[]: ")));
            }
        }
        if (obj instanceof wx4) {
            vd5 vd5VarB = ((wx4) obj).b();
            if (vd5VarB instanceof xf5) {
                return (xf5) vd5VarB;
            }
        }
        throw new IllegalArgumentException(st4.a(obj, ko4.a("unknown object in getInstance: ")));
    }

    @Override // defpackage.vd5
    public boolean h(vd5 vd5Var) {
        if (!(vd5Var instanceof xf5)) {
            return false;
        }
        xf5 xf5Var = (xf5) vd5Var;
        if (this.f27751a.size() != xf5Var.f27751a.size()) {
            return false;
        }
        Enumeration enumerationElements = this.f27751a.elements();
        Enumeration enumerationElements2 = xf5Var.f27751a.elements();
        while (enumerationElements.hasMoreElements()) {
            wx4 wx4VarN = n(enumerationElements);
            wx4 wx4VarN2 = n(enumerationElements2);
            vd5 vd5VarB = wx4VarN.b();
            vd5 vd5VarB2 = wx4VarN2.b();
            if (vd5VarB != vd5VarB2 && !vd5VarB.equals(vd5VarB2)) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.pa5
    public int hashCode() {
        Enumeration enumerationElements = this.f27751a.elements();
        int size = this.f27751a.size();
        while (enumerationElements.hasMoreElements()) {
            size = (size * 17) ^ n(enumerationElements).hashCode();
        }
        return size;
    }

    @Override // defpackage.vd5
    public boolean j() {
        return true;
    }

    @Override // defpackage.vd5
    public vd5 k() {
        if (this.f27752b) {
            bm5 bm5Var = new bm5();
            bm5Var.f27751a = this.f27751a;
            return bm5Var;
        }
        Vector vector = new Vector();
        for (int i = 0; i != this.f27751a.size(); i++) {
            vector.addElement(this.f27751a.elementAt(i));
        }
        bm5 bm5Var2 = new bm5();
        bm5Var2.f27751a = vector;
        bm5Var2.r();
        return bm5Var2;
    }

    @Override // defpackage.vd5
    public vd5 l() {
        u75 u75Var = new u75();
        u75Var.f27751a = this.f27751a;
        return u75Var;
    }

    public wx4 m(int i) {
        return (wx4) this.f27751a.elementAt(i);
    }

    public final wx4 n(Enumeration enumeration) {
        wx4 wx4Var = (wx4) enumeration.nextElement();
        return wx4Var == null ? mf5.f24219a : wx4Var;
    }

    public final byte[] p(wx4 wx4Var) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new pd5(byteArrayOutputStream).f(wx4Var);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
            throw new IllegalArgumentException("cannot encode object added to SET");
        }
    }

    public int q() {
        return this.f27751a.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0058, code lost:
    
        r9 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005d  */
    /*  JADX ERROR: JadxOverflowException in pass: LoopRegionVisitor
        jadx.core.utils.exceptions.JadxOverflowException: LoopRegionVisitor.assignOnlyInLoop endless recursion
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void r() {
        /*
            r13 = this;
            boolean r0 = r13.f27752b
            if (r0 != 0) goto L78
            r0 = 1
            r13.f27752b = r0
            java.util.Vector r1 = r13.f27751a
            int r1 = r1.size()
            if (r1 <= r0) goto L78
            java.util.Vector r1 = r13.f27751a
            int r1 = r1.size()
            int r1 = r1 - r0
            r2 = 1
        L17:
            if (r2 == 0) goto L78
            java.util.Vector r2 = r13.f27751a
            r3 = 0
            java.lang.Object r2 = r2.elementAt(r3)
            wx4 r2 = (defpackage.wx4) r2
            byte[] r2 = r13.p(r2)
            r5 = r2
            r2 = 0
            r4 = 0
            r6 = 0
        L2a:
            if (r6 == r1) goto L75
            java.util.Vector r7 = r13.f27751a
            int r8 = r6 + 1
            java.lang.Object r7 = r7.elementAt(r8)
            wx4 r7 = (defpackage.wx4) r7
            byte[] r7 = r13.p(r7)
            int r9 = r5.length
            int r10 = r7.length
            int r9 = java.lang.Math.min(r9, r10)
            r10 = 0
        L41:
            if (r10 == r9) goto L53
            r11 = r5[r10]
            r12 = r7[r10]
            if (r11 == r12) goto L50
            r9 = r11 & 255(0xff, float:3.57E-43)
            r10 = r12 & 255(0xff, float:3.57E-43)
            if (r9 >= r10) goto L58
            goto L56
        L50:
            int r10 = r10 + 1
            goto L41
        L53:
            int r10 = r5.length
            if (r9 != r10) goto L58
        L56:
            r9 = 1
            goto L59
        L58:
            r9 = 0
        L59:
            if (r9 == 0) goto L5d
            r5 = r7
            goto L73
        L5d:
            java.util.Vector r2 = r13.f27751a
            java.lang.Object r2 = r2.elementAt(r6)
            java.util.Vector r4 = r13.f27751a
            java.lang.Object r7 = r4.elementAt(r8)
            r4.setElementAt(r7, r6)
            java.util.Vector r4 = r13.f27751a
            r4.setElementAt(r2, r8)
            r2 = r6
            r4 = 1
        L73:
            r6 = r8
            goto L2a
        L75:
            r1 = r2
            r2 = r4
            goto L17
        L78:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xf5.r():void");
    }

    public String toString() {
        return this.f27751a.toString();
    }
}
