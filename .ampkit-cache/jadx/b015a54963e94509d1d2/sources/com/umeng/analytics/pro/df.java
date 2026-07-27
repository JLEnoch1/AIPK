package com.umeng.analytics.pro;

import com.umeng.analytics.pro.dv;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class df {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final eb f18407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final eo f18408b;

    public df() {
        this(new dv.a());
    }

    private dw j(byte[] bArr, dj djVar, dj... djVarArr) throws di {
        this.f18408b.a(bArr);
        int length = djVarArr.length + 1;
        dj[] djVarArr2 = new dj[length];
        int i = 0;
        djVarArr2[0] = djVar;
        int i2 = 0;
        while (i2 < djVarArr.length) {
            int i3 = i2 + 1;
            djVarArr2[i3] = djVarArr[i2];
            i2 = i3;
        }
        this.f18407a.j();
        dw dwVarL = null;
        while (i < length) {
            dwVarL = this.f18407a.l();
            if (dwVarL.f18445b == 0 || dwVarL.f18446c > djVarArr2[i].a()) {
                return null;
            }
            if (dwVarL.f18446c != djVarArr2[i].a()) {
                ee.a(this.f18407a, dwVarL.f18445b);
                this.f18407a.m();
            } else {
                i++;
                if (i < length) {
                    this.f18407a.j();
                }
            }
        }
        return dwVarL;
    }

    public void a(dc dcVar, byte[] bArr) throws di {
        try {
            this.f18408b.a(bArr);
            dcVar.read(this.f18407a);
        } finally {
            this.f18408b.e();
            this.f18407a.B();
        }
    }

    public Byte b(byte[] bArr, dj djVar, dj... djVarArr) throws di {
        return (Byte) a((byte) 3, bArr, djVar, djVarArr);
    }

    public Double c(byte[] bArr, dj djVar, dj... djVarArr) throws di {
        return (Double) a((byte) 4, bArr, djVar, djVarArr);
    }

    public Short d(byte[] bArr, dj djVar, dj... djVarArr) throws di {
        return (Short) a((byte) 6, bArr, djVar, djVarArr);
    }

    public Integer e(byte[] bArr, dj djVar, dj... djVarArr) throws di {
        return (Integer) a((byte) 8, bArr, djVar, djVarArr);
    }

    public Long f(byte[] bArr, dj djVar, dj... djVarArr) throws di {
        return (Long) a((byte) 10, bArr, djVar, djVarArr);
    }

    public String g(byte[] bArr, dj djVar, dj... djVarArr) throws di {
        return (String) a((byte) 11, bArr, djVar, djVarArr);
    }

    public ByteBuffer h(byte[] bArr, dj djVar, dj... djVarArr) throws di {
        return (ByteBuffer) a((byte) 100, bArr, djVar, djVarArr);
    }

    public Short i(byte[] bArr, dj djVar, dj... djVarArr) throws di {
        try {
            try {
                if (j(bArr, djVar, djVarArr) != null) {
                    this.f18407a.j();
                    return Short.valueOf(this.f18407a.l().f18446c);
                }
                this.f18408b.e();
                this.f18407a.B();
                return null;
            } catch (Exception e) {
                throw new di(e);
            }
        } finally {
            this.f18408b.e();
            this.f18407a.B();
        }
        this.f18408b.e();
        this.f18407a.B();
    }

    public df(ed edVar) {
        eo eoVar = new eo();
        this.f18408b = eoVar;
        this.f18407a = edVar.a(eoVar);
    }

    public void a(dc dcVar, String str, String str2) throws di {
        try {
            try {
                a(dcVar, str.getBytes(str2));
            } catch (UnsupportedEncodingException unused) {
                throw new di("JVM DOES NOT SUPPORT ENCODING: " + str2);
            }
        } finally {
            this.f18407a.B();
        }
    }

    public void a(dc dcVar, byte[] bArr, dj djVar, dj... djVarArr) throws di {
        try {
            try {
                if (j(bArr, djVar, djVarArr) != null) {
                    dcVar.read(this.f18407a);
                }
            } catch (Exception e) {
                throw new di(e);
            }
        } finally {
            this.f18408b.e();
            this.f18407a.B();
        }
    }

    public Boolean a(byte[] bArr, dj djVar, dj... djVarArr) throws di {
        return (Boolean) a((byte) 2, bArr, djVar, djVarArr);
    }

    private Object a(byte b2, byte[] bArr, dj djVar, dj... djVarArr) throws di {
        try {
            try {
                dw dwVarJ = j(bArr, djVar, djVarArr);
                if (dwVarJ != null) {
                    if (b2 != 2) {
                        if (b2 != 3) {
                            if (b2 != 4) {
                                if (b2 != 6) {
                                    if (b2 != 8) {
                                        if (b2 != 100) {
                                            if (b2 != 10) {
                                                if (b2 == 11 && dwVarJ.f18445b == 11) {
                                                    return this.f18407a.z();
                                                }
                                            } else if (dwVarJ.f18445b == 10) {
                                                return Long.valueOf(this.f18407a.x());
                                            }
                                        } else if (dwVarJ.f18445b == 11) {
                                            return this.f18407a.A();
                                        }
                                    } else if (dwVarJ.f18445b == 8) {
                                        return Integer.valueOf(this.f18407a.w());
                                    }
                                } else if (dwVarJ.f18445b == 6) {
                                    return Short.valueOf(this.f18407a.v());
                                }
                            } else if (dwVarJ.f18445b == 4) {
                                return Double.valueOf(this.f18407a.y());
                            }
                        } else if (dwVarJ.f18445b == 3) {
                            return Byte.valueOf(this.f18407a.u());
                        }
                    } else if (dwVarJ.f18445b == 2) {
                        return Boolean.valueOf(this.f18407a.t());
                    }
                }
                this.f18408b.e();
                this.f18407a.B();
                return null;
            } catch (Exception e) {
                throw new di(e);
            }
        } finally {
            this.f18408b.e();
            this.f18407a.B();
        }
    }

    public void a(dc dcVar, String str) throws di {
        a(dcVar, str.getBytes());
    }
}
