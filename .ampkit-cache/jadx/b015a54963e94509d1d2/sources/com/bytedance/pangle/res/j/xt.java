package com.bytedance.pangle.res.j;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    private int[] av;
    private int az;
    private final byte[] g;
    private int i;
    private ae oq;
    private final tl tl;
    private int[] vl;
    private boolean ws;
    HashMap<Integer, Integer> j = new HashMap<>();
    boolean xt = false;
    private boolean qv = false;
    private final j jy = new j();
    int cw = 0;
    int r = 1;
    int up = 2;
    int m = 3;
    int ae = 4;

    public xt(byte[] bArr, tl tlVar) {
        this.tl = tlVar;
        this.g = bArr;
        r();
    }

    private void r() {
        this.az = -1;
        this.av = null;
        this.i = -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e7, code lost:
    
        throw new java.io.IOException("Invalid resource ids size (" + r2 + ").");
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0215, code lost:
    
        throw new java.io.IOException("Invalid chunk type (" + r2 + ").");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void up() throws IOException {
        int[] iArr;
        if (!this.qv) {
            this.oq.j(524291, 524289);
            this.oq.j();
            vl.j(this.oq);
            this.jy.up();
            this.qv = true;
        }
        int i = this.az;
        if (i == this.r) {
            return;
        }
        r();
        while (true) {
            int i2 = 0;
            if (this.ws) {
                this.ws = false;
                this.jy.m();
            }
            if (i == this.m && this.jy.r() == 1 && this.jy.xt() == 0) {
                this.az = this.r;
                return;
            }
            int i3 = i == this.cw ? 1048834 : this.oq.readInt();
            if (i3 == 524672) {
                this.j.clear();
                int i4 = this.oq.readInt();
                if (i4 < 8 || i4 % 4 != 0) {
                    break;
                }
                int iJ = qv.j(this.oq);
                this.vl = this.oq.j((i4 / 4) - 2);
                ArrayList arrayList = new ArrayList();
                while (true) {
                    int[] iArr2 = this.vl;
                    if (i2 >= iArr2.length) {
                        break;
                    }
                    int iJ2 = qv.j(this.g, iArr2[i2], (i2 * 4) + iJ, this.tl);
                    if (iJ2 >= 2130706432) {
                        this.j.put(Integer.valueOf(i2), Integer.valueOf(iJ2));
                        arrayList.add(Integer.valueOf(iJ2));
                    }
                    i2++;
                }
                ArrayList arrayList2 = new ArrayList(arrayList);
                Collections.sort(arrayList2);
                if (!arrayList.equals(arrayList2)) {
                    this.xt = true;
                }
            } else {
                if (i3 < 1048832 || i3 > 1048836) {
                    break;
                }
                if (i3 == 1048834 && i == -1) {
                    this.az = this.cw;
                    return;
                }
                this.oq.j();
                this.oq.readInt();
                this.oq.j();
                if (i3 == 1048832 || i3 == 1048833) {
                    if (i3 == 1048832) {
                        this.jy.j(this.oq.readInt(), this.oq.readInt());
                    } else {
                        this.oq.j();
                        this.oq.j();
                        this.jy.cw();
                    }
                } else {
                    if (i3 == 1048834) {
                        this.oq.readInt();
                        this.oq.readInt();
                        this.oq.j();
                        int i5 = this.oq.readInt() & 65535;
                        this.i = (65535 & this.oq.readInt()) - 1;
                        int iJ3 = qv.j(this.oq);
                        int i6 = i5 * 5;
                        this.av = this.oq.j(i6);
                        int i7 = 3;
                        while (true) {
                            iArr = this.av;
                            if (i7 >= iArr.length) {
                                break;
                            }
                            iArr[i7] = iArr[i7] >>> 24;
                            i7 += 5;
                        }
                        if (iArr.length != i6) {
                            throw new RuntimeException();
                        }
                        boolean z = false;
                        while (i2 < i5) {
                            int i8 = i2 * 5;
                            if (this.j.containsKey(Integer.valueOf(this.av[i8 + 1]))) {
                                z = true;
                            }
                            int[] iArr3 = this.av;
                            int i9 = iArr3[i8 + 3];
                            if (i9 == 1 || i9 == 2) {
                                int i10 = i8 + 4;
                                qv.j(this.g, iArr3[i10], (i10 * 4) + iJ3, this.tl);
                            }
                            i2++;
                        }
                        if (z && this.xt) {
                            qv.j(iJ3, this.g, this.av, i5, this.j);
                        }
                        this.jy.up();
                        this.az = this.up;
                        return;
                    }
                    if (i3 == 1048835) {
                        this.oq.readInt();
                        this.oq.readInt();
                        this.az = this.m;
                        this.ws = true;
                        return;
                    }
                    if (i3 == 1048836) {
                        this.oq.readInt();
                        this.oq.j();
                        this.oq.j();
                        this.az = this.ae;
                        return;
                    }
                }
            }
        }
    }

    public int cw() throws IOException {
        return xt();
    }

    public void j(InputStream inputStream) {
        j();
        if (inputStream != null) {
            this.oq = new ae(new g(new up(inputStream)));
        }
    }

    public int xt() throws IOException {
        if (this.oq == null) {
            throw new RuntimeException("Parser is not opened.");
        }
        try {
            up();
            return this.az;
        } catch (IOException e) {
            j();
            throw e;
        }
    }

    private static final class j {
        private int cw;
        private int[] j = new int[32];
        private int xt;

        public boolean cw() {
            int i;
            int[] iArr;
            int i2;
            int i3 = this.xt;
            if (i3 == 0 || (i2 = (iArr = this.j)[i3 - 1]) == 0) {
                return false;
            }
            int i4 = i2 - 1;
            int i5 = i - 2;
            iArr[i5] = i4;
            iArr[i5 - ((i4 * 2) + 1)] = i4;
            this.xt = i3 - 2;
            return true;
        }

        public void j() {
            this.xt = 0;
            this.cw = 0;
        }

        public void m() {
            int i = this.xt;
            if (i == 0) {
                return;
            }
            int i2 = i - 1;
            int i3 = this.j[i2] * 2;
            if ((i2 - 1) - i3 == 0) {
                return;
            }
            this.xt = i - (i3 + 2);
            this.cw--;
        }

        public int r() {
            return this.cw;
        }

        public void up() {
            j(2);
            int i = this.xt;
            int[] iArr = this.j;
            iArr[i] = 0;
            iArr[i + 1] = 0;
            this.xt = i + 2;
            this.cw++;
        }

        public int xt() {
            int i = this.xt;
            if (i == 0) {
                return 0;
            }
            return this.j[i - 1];
        }

        public void j(int i, int i2) {
            if (this.cw == 0) {
                up();
            }
            j(2);
            int i3 = this.xt;
            int i4 = i3 - 1;
            int[] iArr = this.j;
            int i5 = iArr[i4];
            int i6 = (i4 - 1) - (i5 * 2);
            int i7 = i5 + 1;
            iArr[i6] = i7;
            iArr[i4] = i;
            iArr[i4 + 1] = i2;
            iArr[i4 + 2] = i7;
            this.xt = i3 + 2;
        }

        private void j(int i) {
            int[] iArr = this.j;
            int length = iArr.length;
            int i2 = this.xt;
            int i3 = length - i2;
            if (i3 > i) {
                return;
            }
            int[] iArr2 = new int[(iArr.length + i3) * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            this.j = iArr2;
        }
    }

    public void j() {
        if (this.qv) {
            this.qv = false;
            this.oq = null;
            this.vl = null;
            this.jy.j();
            r();
        }
    }

    public void xt(InputStream inputStream) {
        j(inputStream);
    }
}
