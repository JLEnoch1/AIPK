package com.google.android.gms.common.api.internal;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import defpackage.Cif;
import defpackage.Task1;
import defpackage.h93;
import defpackage.hm2;
import defpackage.pb;

/* JADX INFO: loaded from: classes3.dex */
final class y implements hm2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f10436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final pb f10438c;
    private final long d;
    private final long e;

    @VisibleForTesting
    y(c cVar, int i, pb pbVar, long j, long j2, @Nullable String str, @Nullable String str2) {
        this.f10436a = cVar;
        this.f10437b = i;
        this.f10438c = pbVar;
        this.d = j;
        this.e = j2;
    }

    @Nullable
    static y a(c cVar, int i, pb pbVar) {
        boolean zD;
        if (!cVar.d()) {
            return null;
        }
        RootTelemetryConfiguration rootTelemetryConfigurationA = h93.b().a();
        if (rootTelemetryConfigurationA == null) {
            zD = true;
        } else {
            if (!rootTelemetryConfigurationA.A()) {
                return null;
            }
            zD = rootTelemetryConfigurationA.D();
            t tVarS = cVar.s(pbVar);
            if (tVarS != null) {
                if (!(tVarS.v() instanceof com.google.android.gms.common.internal.b)) {
                    return null;
                }
                com.google.android.gms.common.internal.b bVar = (com.google.android.gms.common.internal.b) tVarS.v();
                if (bVar.E() && !bVar.isConnecting()) {
                    ConnectionTelemetryConfiguration connectionTelemetryConfigurationB = b(tVarS, bVar, i);
                    if (connectionTelemetryConfigurationB == null) {
                        return null;
                    }
                    tVarS.G();
                    zD = connectionTelemetryConfigurationB.E();
                }
            }
        }
        return new y(cVar, i, pbVar, zD ? System.currentTimeMillis() : 0L, zD ? SystemClock.elapsedRealtime() : 0L, null, null);
    }

    @Nullable
    private static ConnectionTelemetryConfiguration b(t tVar, com.google.android.gms.common.internal.b bVar, int i) {
        int[] iArrW;
        int[] iArrA;
        ConnectionTelemetryConfiguration connectionTelemetryConfigurationC = bVar.C();
        if (connectionTelemetryConfigurationC == null || !connectionTelemetryConfigurationC.D() || ((iArrW = connectionTelemetryConfigurationC.w()) != null ? !Cif.a(iArrW, i) : !((iArrA = connectionTelemetryConfigurationC.A()) == null || !Cif.a(iArrA, i))) || tVar.s() >= connectionTelemetryConfigurationC.q()) {
            return null;
        }
        return connectionTelemetryConfigurationC;
    }

    @Override // defpackage.hm2
    @WorkerThread
    public final void onComplete(@NonNull Task1 task1) {
        t tVarS;
        int iE;
        int i;
        int i2;
        int i3;
        int iQ;
        long j;
        long j2;
        int iElapsedRealtime;
        if (this.f10436a.d()) {
            RootTelemetryConfiguration rootTelemetryConfigurationA = h93.b().a();
            if ((rootTelemetryConfigurationA == null || rootTelemetryConfigurationA.A()) && (tVarS = this.f10436a.s(this.f10438c)) != null && (tVarS.v() instanceof com.google.android.gms.common.internal.b)) {
                com.google.android.gms.common.internal.b bVar = (com.google.android.gms.common.internal.b) tVarS.v();
                boolean zD = this.d > 0;
                int iU = bVar.u();
                if (rootTelemetryConfigurationA != null) {
                    zD &= rootTelemetryConfigurationA.D();
                    int iQ2 = rootTelemetryConfigurationA.q();
                    int iW = rootTelemetryConfigurationA.w();
                    iE = rootTelemetryConfigurationA.E();
                    if (bVar.E() && !bVar.isConnecting()) {
                        ConnectionTelemetryConfiguration connectionTelemetryConfigurationB = b(tVarS, bVar, this.f10437b);
                        if (connectionTelemetryConfigurationB == null) {
                            return;
                        }
                        boolean z = connectionTelemetryConfigurationB.E() && this.d > 0;
                        iW = connectionTelemetryConfigurationB.q();
                        zD = z;
                    }
                    i = iQ2;
                    i2 = iW;
                } else {
                    iE = 0;
                    i = 5000;
                    i2 = 100;
                }
                c cVar = this.f10436a;
                if (task1.n()) {
                    i3 = 0;
                    iQ = 0;
                } else {
                    if (task1.l()) {
                        i3 = 100;
                    } else {
                        Exception excJ = task1.j();
                        if (excJ instanceof ApiException) {
                            Status status = ((ApiException) excJ).getStatus();
                            int iA = status.A();
                            ConnectionResult connectionResultQ = status.q();
                            if (connectionResultQ == null) {
                                i3 = iA;
                            } else {
                                iQ = connectionResultQ.q();
                                i3 = iA;
                            }
                        } else {
                            i3 = 101;
                        }
                    }
                    iQ = -1;
                }
                if (zD) {
                    long j3 = this.d;
                    long j4 = this.e;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - j4);
                    j = j3;
                    j2 = jCurrentTimeMillis;
                } else {
                    j = 0;
                    j2 = 0;
                    iElapsedRealtime = -1;
                }
                cVar.D(new MethodInvocation(this.f10437b, i3, iQ, j, j2, null, null, iU, iElapsedRealtime), iE, i, i2);
            }
        }
    }
}
