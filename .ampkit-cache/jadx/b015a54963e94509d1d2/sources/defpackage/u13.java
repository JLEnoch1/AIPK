package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public class u13 {
    private boolean g;
    private final wq h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f26668c = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f26667b = 0;
    private int d = 0;
    private int f = 0;
    private int e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f26666a = 0;

    public u13(wq wqVar) {
        this.h = (wq) kz2.g(wqVar);
    }

    private boolean a(InputStream inputStream) {
        int i;
        int i2 = this.e;
        while (this.f26666a != 6 && (i = inputStream.read()) != -1) {
            try {
                int i3 = this.f26668c + 1;
                this.f26668c = i3;
                if (this.g) {
                    this.f26666a = 6;
                    this.g = false;
                    return false;
                }
                int i4 = this.f26666a;
                if (i4 != 0) {
                    if (i4 != 1) {
                        if (i4 != 2) {
                            if (i4 != 3) {
                                if (i4 == 4) {
                                    this.f26666a = 5;
                                } else if (i4 != 5) {
                                    kz2.i(false);
                                } else {
                                    int i5 = ((this.f26667b << 8) + i) - 2;
                                    bq3.a(inputStream, i5);
                                    this.f26668c += i5;
                                    this.f26666a = 2;
                                }
                            } else if (i == 255) {
                                this.f26666a = 3;
                            } else if (i == 0) {
                                this.f26666a = 2;
                            } else if (i == 217) {
                                this.g = true;
                                f(i3 - 2);
                                this.f26666a = 2;
                            } else {
                                if (i == 218) {
                                    f(i3 - 2);
                                }
                                if (b(i)) {
                                    this.f26666a = 4;
                                } else {
                                    this.f26666a = 2;
                                }
                            }
                        } else if (i == 255) {
                            this.f26666a = 3;
                        }
                    } else if (i == 216) {
                        this.f26666a = 2;
                    } else {
                        this.f26666a = 6;
                    }
                } else if (i == 255) {
                    this.f26666a = 1;
                } else {
                    this.f26666a = 6;
                }
                this.f26667b = i;
            } catch (IOException e) {
                zw3.a(e);
            }
            return (this.f26666a == 6 || this.e == i2) ? false : true;
        }
        if (this.f26666a == 6) {
            return false;
        }
    }

    private static boolean b(int i) {
        if (i == 1) {
            return false;
        }
        return ((i >= 208 && i <= 215) || i == 217 || i == 216) ? false : true;
    }

    private void f(int i) {
        int i2 = this.d;
        if (i2 > 0) {
            this.f = i;
        }
        this.d = i2 + 1;
        this.e = i2;
    }

    public int c() {
        return this.f;
    }

    public int d() {
        return this.e;
    }

    public boolean e() {
        return this.g;
    }

    public boolean g(io0 io0Var) {
        if (this.f26666a == 6 || io0Var.M() <= this.f26668c) {
            return false;
        }
        cy2 cy2Var = new cy2(io0Var.getInputStream(), this.h.get(16384), this.h);
        try {
            bq3.a(cy2Var, this.f26668c);
            return a(cy2Var);
        } catch (IOException e) {
            zw3.a(e);
            return false;
        } finally {
            ay.b(cy2Var);
        }
    }
}
