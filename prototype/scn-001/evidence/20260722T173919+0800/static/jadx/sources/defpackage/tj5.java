package defpackage;

import defpackage.fo4;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Vector;

/* JADX INFO: loaded from: classes5.dex */
public abstract class tj5 extends bh5 implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Vector f26520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f26521b;

    public tj5() {
        this.f26520a = new Vector();
        this.f26521b = false;
    }

    public static tj5 s(Object obj) {
        if (obj == null || (obj instanceof tj5)) {
            return (tj5) obj;
        }
        if (obj instanceof ek5) {
            return s(((ek5) obj).b());
        }
        if (obj instanceof byte[]) {
            try {
                return s(bh5.f((byte[]) obj));
            } catch (IOException e) {
                throw new IllegalArgumentException(bp4.a(e, ko4.a("failed to construct set from byte[]: ")));
            }
        }
        if (obj instanceof l65) {
            bh5 bh5VarB = ((l65) obj).b();
            if (bh5VarB instanceof tj5) {
                return (tj5) bh5VarB;
            }
        }
        throw new IllegalArgumentException(st4.a(obj, ko4.a("unknown object in getInstance: ")));
    }

    @Override // defpackage.wd5
    public int hashCode() {
        Enumeration enumerationElements = this.f26520a.elements();
        int size = this.f26520a.size();
        while (enumerationElements.hasMoreElements()) {
            size = (size * 17) ^ p(enumerationElements).hashCode();
        }
        return size;
    }

    @Override // java.lang.Iterable
    public Iterator<l65> iterator() {
        l65[] l65VarArr = new l65[this.f26520a.size()];
        for (int i = 0; i != this.f26520a.size(); i++) {
            l65VarArr[i] = o(i);
        }
        return new fo4.a(l65VarArr);
    }

    @Override // defpackage.bh5
    public boolean j(bh5 bh5Var) {
        if (!(bh5Var instanceof tj5)) {
            return false;
        }
        tj5 tj5Var = (tj5) bh5Var;
        if (this.f26520a.size() != tj5Var.f26520a.size()) {
            return false;
        }
        Enumeration enumerationElements = this.f26520a.elements();
        Enumeration enumerationElements2 = tj5Var.f26520a.elements();
        while (enumerationElements.hasMoreElements()) {
            l65 l65VarP = p(enumerationElements);
            l65 l65VarP2 = p(enumerationElements2);
            bh5 bh5VarB = l65VarP.b();
            bh5 bh5VarB2 = l65VarP2.b();
            if (bh5VarB != bh5VarB2 && !bh5VarB.equals(bh5VarB2)) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.bh5
    public boolean l() {
        return true;
    }

    @Override // defpackage.bh5
    public bh5 m() {
        if (this.f26521b) {
            d55 d55Var = new d55();
            d55Var.f26520a = this.f26520a;
            return d55Var;
        }
        Vector vector = new Vector();
        for (int i = 0; i != this.f26520a.size(); i++) {
            vector.addElement(this.f26520a.elementAt(i));
        }
        d55 d55Var2 = new d55();
        d55Var2.f26520a = vector;
        d55Var2.t();
        return d55Var2;
    }

    @Override // defpackage.bh5
    public bh5 n() {
        ve5 ve5Var = new ve5();
        ve5Var.f26520a = this.f26520a;
        return ve5Var;
    }

    public l65 o(int i) {
        return (l65) this.f26520a.elementAt(i);
    }

    public final l65 p(Enumeration enumeration) {
        l65 l65Var = (l65) enumeration.nextElement();
        return l65Var == null ? bk5.f2171a : l65Var;
    }

    public int size() {
        return this.f26520a.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0064, code lost:
    
        r11 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0069  */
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
    public void t() {
        /*
            r15 = this;
            java.lang.String r0 = "cannot encode object added to SET"
            java.lang.String r1 = "DER"
            boolean r2 = r15.f26521b
            if (r2 != 0) goto L90
            r2 = 1
            r15.f26521b = r2
            java.util.Vector r3 = r15.f26520a
            int r3 = r3.size()
            if (r3 <= r2) goto L90
            java.util.Vector r3 = r15.f26520a
            int r3 = r3.size()
            int r3 = r3 - r2
            r4 = 1
        L1b:
            if (r4 == 0) goto L90
            java.util.Vector r4 = r15.f26520a
            r5 = 0
            java.lang.Object r4 = r4.elementAt(r5)
            l65 r4 = (defpackage.l65) r4
            bh5 r4 = r4.b()     // Catch: java.io.IOException -> L8a
            byte[] r4 = r4.a(r1)     // Catch: java.io.IOException -> L8a
            r7 = r4
            r4 = 0
            r6 = 0
            r8 = 0
        L32:
            if (r8 == r3) goto L87
            java.util.Vector r9 = r15.f26520a
            int r10 = r8 + 1
            java.lang.Object r9 = r9.elementAt(r10)
            l65 r9 = (defpackage.l65) r9
            bh5 r9 = r9.b()     // Catch: java.io.IOException -> L81
            byte[] r9 = r9.a(r1)     // Catch: java.io.IOException -> L81
            int r11 = r7.length
            int r12 = r9.length
            int r11 = java.lang.Math.min(r11, r12)
            r12 = 0
        L4d:
            if (r12 == r11) goto L5f
            r13 = r7[r12]
            r14 = r9[r12]
            if (r13 == r14) goto L5c
            r11 = r13 & 255(0xff, float:3.57E-43)
            r12 = r14 & 255(0xff, float:3.57E-43)
            if (r11 >= r12) goto L64
            goto L62
        L5c:
            int r12 = r12 + 1
            goto L4d
        L5f:
            int r12 = r7.length
            if (r11 != r12) goto L64
        L62:
            r11 = 1
            goto L65
        L64:
            r11 = 0
        L65:
            if (r11 == 0) goto L69
            r7 = r9
            goto L7f
        L69:
            java.util.Vector r4 = r15.f26520a
            java.lang.Object r4 = r4.elementAt(r8)
            java.util.Vector r6 = r15.f26520a
            java.lang.Object r9 = r6.elementAt(r10)
            r6.setElementAt(r9, r8)
            java.util.Vector r6 = r15.f26520a
            r6.setElementAt(r4, r10)
            r4 = r8
            r6 = 1
        L7f:
            r8 = r10
            goto L32
        L81:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            r1.<init>(r0)
            throw r1
        L87:
            r3 = r4
            r4 = r6
            goto L1b
        L8a:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            r1.<init>(r0)
            throw r1
        L90:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tj5.t():void");
    }

    public String toString() {
        return this.f26520a.toString();
    }

    public tj5(l65 l65Var) {
        Vector vector = new Vector();
        this.f26520a = vector;
        this.f26521b = false;
        vector.addElement(l65Var);
    }

    public tj5(i75 i75Var, boolean z) {
        this.f26520a = new Vector();
        this.f26521b = false;
        for (int i = 0; i != i75Var.a(); i++) {
            this.f26520a.addElement(i75Var.b(i));
        }
        if (z) {
            t();
        }
    }
}
