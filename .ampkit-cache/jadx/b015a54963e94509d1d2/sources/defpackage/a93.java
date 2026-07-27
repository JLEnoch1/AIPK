package defpackage;

import freemarker.template.j;
import freemarker.template.l;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

/* JADX INFO: loaded from: classes5.dex */
class a93 extends UnicastRemoteObject implements Remote {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f1212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f1213b;

    a93(l lVar, int i) throws RemoteException {
        this.f1212a = lVar;
        this.f1213b = a(lVar) + i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    private static int a(l lVar) {
        int i;
        int i2;
        ?? r0 = lVar instanceof nu3;
        int i3 = r0;
        if (lVar instanceof lu3) {
            i3 = r0 + 2;
        }
        int i4 = i3;
        if (lVar instanceof pt3) {
            i4 = i3 + 4;
        }
        int i5 = i4;
        if (lVar instanceof j) {
            i5 = i4 + 8;
        }
        int i6 = i5;
        if (lVar instanceof ou3) {
            i6 = i5 + 16;
        }
        int i7 = i6;
        if (lVar instanceof jt3) {
            i7 = i6 + 32;
        }
        if (lVar instanceof vt3) {
            i = i7 + 128;
        } else {
            i = i7;
            if (lVar instanceof ut3) {
                i = i7 + 64;
            }
        }
        if (lVar instanceof bu3) {
            i2 = i + 512;
        } else {
            i2 = i;
            if (lVar instanceof au3) {
                i2 = i + 256;
            }
        }
        return lVar instanceof qu3 ? i2 + 1024 : i2;
    }
}
