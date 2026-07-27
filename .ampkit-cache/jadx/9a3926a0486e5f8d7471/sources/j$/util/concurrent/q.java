package j$.util.concurrent;

import java.util.concurrent.locks.LockSupport;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
final class q extends l {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Unsafe f11310h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f11311i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    r f11312e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    volatile r f11313f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    volatile Thread f11314g;
    volatile int lockState;

    static {
        try {
            Unsafe unsafeC = u.c();
            f11310h = unsafeC;
            f11311i = unsafeC.objectFieldOffset(q.class.getDeclaredField("lockState"));
        } catch (Exception e6) {
            throw new Error(e6);
        }
    }

    q(r rVar) {
        int iD;
        int iJ;
        super(-2, null, null, null);
        this.f11313f = rVar;
        r rVar2 = null;
        while (rVar != null) {
            r rVar3 = (r) rVar.f11297d;
            rVar.f11317g = null;
            rVar.f11316f = null;
            if (rVar2 == null) {
                rVar.f11315e = null;
                rVar.f11319i = false;
            } else {
                Object obj = rVar.f11295b;
                int i6 = rVar.f11294a;
                r rVar4 = rVar2;
                Class clsC = null;
                while (true) {
                    Object obj2 = rVar4.f11295b;
                    int i7 = rVar4.f11294a;
                    iJ = i7 > i6 ? -1 : i7 < i6 ? 1 : ((clsC == null && (clsC = ConcurrentHashMap.c(obj)) == null) || (iD = ConcurrentHashMap.d(clsC, obj, obj2)) == 0) ? j(obj, obj2) : iD;
                    r rVar5 = iJ <= 0 ? rVar4.f11316f : rVar4.f11317g;
                    if (rVar5 == null) {
                        break;
                    } else {
                        rVar4 = rVar5;
                    }
                }
                rVar.f11315e = rVar4;
                if (iJ <= 0) {
                    rVar4.f11316f = rVar;
                } else {
                    rVar4.f11317g = rVar;
                }
                rVar = c(rVar2, rVar);
            }
            rVar2 = rVar;
            rVar = rVar3;
        }
        this.f11312e = rVar2;
    }

    static r b(r rVar, r rVar2) {
        while (rVar2 != null && rVar2 != rVar) {
            r rVar3 = rVar2.f11315e;
            if (rVar3 == null) {
                rVar2.f11319i = false;
                return rVar2;
            }
            if (rVar2.f11319i) {
                rVar2.f11319i = false;
                return rVar;
            }
            r rVar4 = rVar3.f11316f;
            if (rVar4 == rVar2) {
                rVar4 = rVar3.f11317g;
                if (rVar4 != null && rVar4.f11319i) {
                    rVar4.f11319i = false;
                    rVar3.f11319i = true;
                    rVar = h(rVar, rVar3);
                    rVar3 = rVar2.f11315e;
                    rVar4 = rVar3 == null ? null : rVar3.f11317g;
                }
                if (rVar4 == null) {
                    rVar2 = rVar3;
                } else {
                    r rVar5 = rVar4.f11316f;
                    r rVar6 = rVar4.f11317g;
                    if ((rVar6 == null || !rVar6.f11319i) && (rVar5 == null || !rVar5.f11319i)) {
                        rVar4.f11319i = true;
                        rVar2 = rVar3;
                    } else {
                        if (rVar6 == null || !rVar6.f11319i) {
                            if (rVar5 != null) {
                                rVar5.f11319i = false;
                            }
                            rVar4.f11319i = true;
                            rVar = i(rVar, rVar4);
                            rVar3 = rVar2.f11315e;
                            rVar4 = rVar3 != null ? rVar3.f11317g : null;
                        }
                        if (rVar4 != null) {
                            rVar4.f11319i = rVar3 == null ? false : rVar3.f11319i;
                            r rVar7 = rVar4.f11317g;
                            if (rVar7 != null) {
                                rVar7.f11319i = false;
                            }
                        }
                        if (rVar3 != null) {
                            rVar3.f11319i = false;
                            rVar = h(rVar, rVar3);
                        }
                        rVar2 = rVar;
                        rVar = rVar2;
                    }
                }
            } else {
                if (rVar4 != null && rVar4.f11319i) {
                    rVar4.f11319i = false;
                    rVar3.f11319i = true;
                    rVar = i(rVar, rVar3);
                    rVar3 = rVar2.f11315e;
                    rVar4 = rVar3 == null ? null : rVar3.f11316f;
                }
                if (rVar4 == null) {
                    rVar2 = rVar3;
                } else {
                    r rVar8 = rVar4.f11316f;
                    r rVar9 = rVar4.f11317g;
                    if ((rVar8 == null || !rVar8.f11319i) && (rVar9 == null || !rVar9.f11319i)) {
                        rVar4.f11319i = true;
                        rVar2 = rVar3;
                    } else {
                        if (rVar8 == null || !rVar8.f11319i) {
                            if (rVar9 != null) {
                                rVar9.f11319i = false;
                            }
                            rVar4.f11319i = true;
                            rVar = h(rVar, rVar4);
                            rVar3 = rVar2.f11315e;
                            rVar4 = rVar3 != null ? rVar3.f11316f : null;
                        }
                        if (rVar4 != null) {
                            rVar4.f11319i = rVar3 == null ? false : rVar3.f11319i;
                            r rVar10 = rVar4.f11316f;
                            if (rVar10 != null) {
                                rVar10.f11319i = false;
                            }
                        }
                        if (rVar3 != null) {
                            rVar3.f11319i = false;
                            rVar = i(rVar, rVar3);
                        }
                        rVar2 = rVar;
                        rVar = rVar2;
                    }
                }
            }
        }
        return rVar;
    }

    static r c(r rVar, r rVar2) {
        r rVar3;
        rVar2.f11319i = true;
        while (true) {
            r rVar4 = rVar2.f11315e;
            if (rVar4 == null) {
                rVar2.f11319i = false;
                return rVar2;
            }
            if (!rVar4.f11319i || (rVar3 = rVar4.f11315e) == null) {
                break;
            }
            r rVar5 = rVar3.f11316f;
            if (rVar4 == rVar5) {
                rVar5 = rVar3.f11317g;
                if (rVar5 == null || !rVar5.f11319i) {
                    if (rVar2 == rVar4.f11317g) {
                        rVar = h(rVar, rVar4);
                        r rVar6 = rVar4.f11315e;
                        rVar3 = rVar6 == null ? null : rVar6.f11315e;
                        rVar4 = rVar6;
                        rVar2 = rVar4;
                    }
                    if (rVar4 != null) {
                        rVar4.f11319i = false;
                        if (rVar3 != null) {
                            rVar3.f11319i = true;
                            rVar = i(rVar, rVar3);
                        }
                    }
                } else {
                    rVar5.f11319i = false;
                    rVar4.f11319i = false;
                    rVar3.f11319i = true;
                    rVar2 = rVar3;
                }
            } else if (rVar5 == null || !rVar5.f11319i) {
                if (rVar2 == rVar4.f11316f) {
                    rVar = i(rVar, rVar4);
                    r rVar7 = rVar4.f11315e;
                    rVar3 = rVar7 == null ? null : rVar7.f11315e;
                    rVar4 = rVar7;
                    rVar2 = rVar4;
                }
                if (rVar4 != null) {
                    rVar4.f11319i = false;
                    if (rVar3 != null) {
                        rVar3.f11319i = true;
                        rVar = h(rVar, rVar3);
                    }
                }
            } else {
                rVar5.f11319i = false;
                rVar4.f11319i = false;
                rVar3.f11319i = true;
                rVar2 = rVar3;
            }
        }
        return rVar;
    }

    private final void d() {
        boolean z5 = false;
        while (true) {
            int i6 = this.lockState;
            if ((i6 & (-3)) == 0) {
                if (f11310h.compareAndSwapInt(this, f11311i, i6, 1)) {
                    break;
                }
            } else if ((i6 & 2) == 0) {
                if (f11310h.compareAndSwapInt(this, f11311i, i6, i6 | 2)) {
                    this.f11314g = Thread.currentThread();
                    z5 = true;
                }
            } else if (z5) {
                LockSupport.park(this);
            }
        }
        if (z5) {
            this.f11314g = null;
        }
    }

    private final void e() {
        if (f11310h.compareAndSwapInt(this, f11311i, 0, 1)) {
            return;
        }
        d();
    }

    static r h(r rVar, r rVar2) {
        r rVar3 = rVar2.f11317g;
        if (rVar3 != null) {
            r rVar4 = rVar3.f11316f;
            rVar2.f11317g = rVar4;
            if (rVar4 != null) {
                rVar4.f11315e = rVar2;
            }
            r rVar5 = rVar2.f11315e;
            rVar3.f11315e = rVar5;
            if (rVar5 == null) {
                rVar3.f11319i = false;
                rVar = rVar3;
            } else if (rVar5.f11316f == rVar2) {
                rVar5.f11316f = rVar3;
            } else {
                rVar5.f11317g = rVar3;
            }
            rVar3.f11316f = rVar2;
            rVar2.f11315e = rVar3;
        }
        return rVar;
    }

    static r i(r rVar, r rVar2) {
        r rVar3 = rVar2.f11316f;
        if (rVar3 != null) {
            r rVar4 = rVar3.f11317g;
            rVar2.f11316f = rVar4;
            if (rVar4 != null) {
                rVar4.f11315e = rVar2;
            }
            r rVar5 = rVar2.f11315e;
            rVar3.f11315e = rVar5;
            if (rVar5 == null) {
                rVar3.f11319i = false;
                rVar = rVar3;
            } else if (rVar5.f11317g == rVar2) {
                rVar5.f11317g = rVar3;
            } else {
                rVar5.f11316f = rVar3;
            }
            rVar3.f11317g = rVar2;
            rVar2.f11315e = rVar3;
        }
        return rVar;
    }

    static int j(Object obj, Object obj2) {
        int iCompareTo;
        return (obj == null || obj2 == null || (iCompareTo = obj.getClass().getName().compareTo(obj2.getClass().getName())) == 0) ? System.identityHashCode(obj) <= System.identityHashCode(obj2) ? -1 : 1 : iCompareTo;
    }

    @Override // j$.util.concurrent.l
    final l a(int i6, Object obj) {
        Object obj2;
        Thread thread;
        Thread thread2;
        r rVarB = null;
        if (obj != null) {
            l lVar = this.f11313f;
            while (lVar != null) {
                int i7 = this.lockState;
                if ((i7 & 3) == 0) {
                    Unsafe unsafe = f11310h;
                    long j6 = f11311i;
                    if (unsafe.compareAndSwapInt(this, j6, i7, i7 + 4)) {
                        try {
                            r rVar = this.f11312e;
                            if (rVar != null) {
                                rVarB = rVar.b(i6, obj, null);
                            }
                            if (u.a(unsafe, this, j6) == 6 && (thread2 = this.f11314g) != null) {
                                LockSupport.unpark(thread2);
                            }
                            return rVarB;
                        } catch (Throwable th) {
                            if (u.a(f11310h, this, f11311i) == 6 && (thread = this.f11314g) != null) {
                                LockSupport.unpark(thread);
                            }
                            throw th;
                        }
                    }
                } else {
                    if (lVar.f11294a == i6 && ((obj2 = lVar.f11295b) == obj || (obj2 != null && obj.equals(obj2)))) {
                        return lVar;
                    }
                    lVar = lVar.f11297d;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0060, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a3, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00ab, code lost:
    
        return r10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final r f(int i6, Object obj, Object obj2) {
        int iD;
        int iJ;
        r rVar;
        r rVar2 = this.f11312e;
        Class clsC = null;
        boolean z5 = false;
        while (true) {
            if (rVar2 == null) {
                r rVar3 = new r(i6, obj, obj2, null, null);
                this.f11312e = rVar3;
                this.f11313f = rVar3;
                break;
            }
            int i7 = rVar2.f11294a;
            if (i7 > i6) {
                iJ = -1;
            } else if (i7 < i6) {
                iJ = 1;
            } else {
                Object obj3 = rVar2.f11295b;
                if (obj3 == obj || (obj3 != null && obj.equals(obj3))) {
                    break;
                }
                if ((clsC == null && (clsC = ConcurrentHashMap.c(obj)) == null) || (iD = ConcurrentHashMap.d(clsC, obj, obj3)) == 0) {
                    if (!z5) {
                        r rVar4 = rVar2.f11316f;
                        if ((rVar4 != null && (r3 = rVar4.b(i6, obj, clsC)) != null) || ((rVar = rVar2.f11317g) != null && (r3 = rVar.b(i6, obj, clsC)) != null)) {
                            break;
                        }
                        z5 = true;
                    }
                    iJ = j(obj, obj3);
                } else {
                    iJ = iD;
                }
            }
            r rVar5 = iJ <= 0 ? rVar2.f11316f : rVar2.f11317g;
            if (rVar5 == null) {
                r rVar6 = this.f11313f;
                r rVar7 = new r(i6, obj, obj2, rVar6, rVar2);
                this.f11313f = rVar7;
                if (rVar6 != null) {
                    rVar6.f11318h = rVar7;
                }
                if (iJ <= 0) {
                    rVar2.f11316f = rVar7;
                } else {
                    rVar2.f11317g = rVar7;
                }
                if (rVar2.f11319i) {
                    e();
                    try {
                        this.f11312e = c(this.f11312e, rVar7);
                    } finally {
                        this.lockState = 0;
                    }
                } else {
                    rVar7.f11319i = true;
                }
            } else {
                rVar2 = rVar5;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x008b A[PHI: r0
      0x008b: PHI (r0v4 j$.util.concurrent.r) = (r0v3 j$.util.concurrent.r), (r0v12 j$.util.concurrent.r) binds: [B:53:0x0087, B:49:0x0080] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final boolean g(r rVar) {
        r rVar2;
        r rVar3;
        r rVar4 = (r) rVar.f11297d;
        r rVar5 = rVar.f11318h;
        if (rVar5 == null) {
            this.f11313f = rVar4;
        } else {
            rVar5.f11297d = rVar4;
        }
        if (rVar4 != null) {
            rVar4.f11318h = rVar5;
        }
        if (this.f11313f == null) {
            this.f11312e = null;
            return true;
        }
        r rVarB = this.f11312e;
        if (rVarB == null || rVarB.f11317g == null || (rVar2 = rVarB.f11316f) == null || rVar2.f11316f == null) {
            return true;
        }
        e();
        try {
            r rVar6 = rVar.f11316f;
            r rVar7 = rVar.f11317g;
            if (rVar6 != null && rVar7 != null) {
                r rVar8 = rVar7;
                while (true) {
                    r rVar9 = rVar8.f11316f;
                    if (rVar9 == null) {
                        break;
                    }
                    rVar8 = rVar9;
                }
                boolean z5 = rVar8.f11319i;
                rVar8.f11319i = rVar.f11319i;
                rVar.f11319i = z5;
                r rVar10 = rVar8.f11317g;
                r rVar11 = rVar.f11315e;
                if (rVar8 == rVar7) {
                    rVar.f11315e = rVar8;
                    rVar8.f11317g = rVar;
                } else {
                    r rVar12 = rVar8.f11315e;
                    rVar.f11315e = rVar12;
                    if (rVar12 != null) {
                        if (rVar8 == rVar12.f11316f) {
                            rVar12.f11316f = rVar;
                        } else {
                            rVar12.f11317g = rVar;
                        }
                    }
                    rVar8.f11317g = rVar7;
                    rVar7.f11315e = rVar8;
                }
                rVar.f11316f = null;
                rVar.f11317g = rVar10;
                if (rVar10 != null) {
                    rVar10.f11315e = rVar;
                }
                rVar8.f11316f = rVar6;
                rVar6.f11315e = rVar8;
                rVar8.f11315e = rVar11;
                if (rVar11 == null) {
                    rVarB = rVar8;
                } else if (rVar == rVar11.f11316f) {
                    rVar11.f11316f = rVar8;
                } else {
                    rVar11.f11317g = rVar8;
                }
                if (rVar10 != null) {
                    rVar6 = rVar10;
                }
            } else if (rVar6 == null) {
                rVar6 = rVar7 != null ? rVar7 : rVar;
            }
            if (rVar6 != rVar) {
                r rVar13 = rVar.f11315e;
                rVar6.f11315e = rVar13;
                if (rVar13 == null) {
                    rVarB = rVar6;
                } else if (rVar == rVar13.f11316f) {
                    rVar13.f11316f = rVar6;
                } else {
                    rVar13.f11317g = rVar6;
                }
                rVar.f11315e = null;
                rVar.f11317g = null;
                rVar.f11316f = null;
            }
            if (!rVar.f11319i) {
                rVarB = b(rVarB, rVar6);
            }
            this.f11312e = rVarB;
            if (rVar == rVar6 && (rVar3 = rVar.f11315e) != null) {
                if (rVar == rVar3.f11316f) {
                    rVar3.f11316f = null;
                } else if (rVar == rVar3.f11317g) {
                    rVar3.f11317g = null;
                }
                rVar.f11315e = null;
            }
            return false;
        } finally {
            this.lockState = 0;
        }
    }
}
