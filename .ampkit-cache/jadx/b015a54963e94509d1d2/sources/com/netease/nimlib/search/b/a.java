package com.netease.nimlib.search.b;

import android.text.TextUtils;
import android.util.Pair;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f16625a;

    /* JADX INFO: renamed from: com.netease.nimlib.search.b.a$a, reason: collision with other inner class name */
    public static class C0574a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f16626a = new a();
    }

    public a() {
        b();
    }

    private void b() {
        if (this.f16625a != null) {
            return;
        }
        this.f16625a = new int[128];
        for (int i = 0; i <= 32; i++) {
            this.f16625a[i] = 4;
        }
        for (int i2 = 33; i2 <= 47; i2++) {
            this.f16625a[i2] = 3;
        }
        this.f16625a[39] = 0;
        for (int i3 = 48; i3 <= 57; i3++) {
            this.f16625a[i3] = 2;
        }
        for (int i4 = 58; i4 <= 64; i4++) {
            this.f16625a[i4] = 3;
        }
        for (int i5 = 65; i5 <= 90; i5++) {
            this.f16625a[i5] = 0;
        }
        for (int i6 = 91; i6 <= 96; i6++) {
            this.f16625a[i6] = 3;
        }
        for (int i7 = 97; i7 <= 122; i7++) {
            this.f16625a[i7] = 0;
        }
        for (int i8 = 123; i8 <= 126; i8++) {
            this.f16625a[i8] = 3;
        }
        this.f16625a[127] = 4;
    }

    int a(char c2) {
        if (c2 >= 128) {
            return 1;
        }
        return this.f16625a[c2];
    }

    public List<Pair<String, Boolean>> a(String str) {
        ArrayList arrayList = new ArrayList();
        for (String str2 : a(str, false)) {
            int iA = a(str2.charAt(0));
            boolean z = true;
            if (iA != 1 && iA != 2) {
                z = false;
            }
            arrayList.add(new Pair(str2, Boolean.valueOf(z)));
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x004f, code lost:
    
        r5 = r3 + 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0073 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ArrayList<String> a(String str, boolean z) {
        int i;
        ArrayList<String> arrayList = new ArrayList<>();
        if (TextUtils.isEmpty(str)) {
            return arrayList;
        }
        int length = str.length();
        int i2 = 0;
        while (i2 < length) {
            int i3 = -1;
            byte b2 = -1;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                char cCharAt = str.charAt(i2);
                if (cCharAt < 128) {
                    int i4 = this.f16625a[cCharAt];
                    if (i4 != 0) {
                        if (i4 != 2) {
                            if (i4 != 3) {
                                if (i3 != -1) {
                                    break;
                                }
                                i2++;
                            } else if (i3 == -1) {
                            }
                        } else if (!z) {
                            if (i3 == -1) {
                                i3 = i2;
                                b2 = 2;
                            }
                            if (b2 == 0 || b2 == 1) {
                                break;
                            }
                            i2++;
                        } else if (i3 == -1) {
                        }
                    } else {
                        if (i3 == -1) {
                            i3 = i2;
                            b2 = 0;
                        }
                        if (b2 == 1 || b2 == 2) {
                            break;
                        }
                        i2++;
                    }
                } else if (!z) {
                    if (i3 == -1) {
                        i3 = i2;
                        b2 = 1;
                    }
                    if (b2 == 0 || b2 == 2) {
                        break;
                    }
                    i2++;
                } else if (i3 == -1) {
                }
                if (i2 == -1) {
                    arrayList.add(new String(str.substring(i2, i).toLowerCase()));
                }
                i2 = i;
            }
            int i5 = i3;
            i = i2;
            i2 = i5;
            if (i2 == -1) {
            }
            i2 = i;
        }
        return arrayList;
    }

    public static a a() {
        return C0574a.f16626a;
    }
}
