package com.google.android.exoplayer2.util;

import android.opengl.GLES20;
import com.google.android.exoplayer2.util.GlUtil;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a[] f10190b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C0441b[] f10191c;
    private final Map<String, a> d;
    private final Map<String, C0441b> e;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f10192a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f10193b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f10194c;

        private a(String str, int i, int i2) {
            this.f10192a = str;
            this.f10193b = i;
            this.f10194c = i2;
        }

        public static a a(int i, int i2) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(i, 35722, iArr, 0);
            int i3 = iArr[0];
            byte[] bArr = new byte[i3];
            GLES20.glGetActiveAttrib(i, i2, i3, new int[1], 0, new int[1], 0, new int[1], 0, bArr, 0);
            String str = new String(bArr, 0, b.h(bArr));
            return new a(str, i2, b.f(i, str));
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.util.b$b, reason: collision with other inner class name */
    private static final class C0441b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f10195a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f10196b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f10197c;
        private final float[] d = new float[16];

        private C0441b(String str, int i, int i2) {
            this.f10195a = str;
            this.f10196b = i;
            this.f10197c = i2;
        }

        public static C0441b a(int i, int i2) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(i, 35719, iArr, 0);
            int[] iArr2 = new int[1];
            int i3 = iArr[0];
            byte[] bArr = new byte[i3];
            GLES20.glGetActiveUniform(i, i2, i3, new int[1], 0, new int[1], 0, iArr2, 0, bArr, 0);
            String str = new String(bArr, 0, b.h(bArr));
            return new C0441b(str, b.i(i, str), iArr2[0]);
        }
    }

    public b(String str, String str2) throws GlUtil.GlException {
        int iGlCreateProgram = GLES20.glCreateProgram();
        this.f10189a = iGlCreateProgram;
        GlUtil.b();
        d(iGlCreateProgram, 35633, str);
        d(iGlCreateProgram, 35632, str2);
        GLES20.glLinkProgram(iGlCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        GlUtil.c(iArr[0] == 1, "Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(iGlCreateProgram));
        GLES20.glUseProgram(iGlCreateProgram);
        this.d = new HashMap();
        int[] iArr2 = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35721, iArr2, 0);
        this.f10190b = new a[iArr2[0]];
        for (int i = 0; i < iArr2[0]; i++) {
            a aVarA = a.a(this.f10189a, i);
            this.f10190b[i] = aVarA;
            this.d.put(aVarA.f10192a, aVarA);
        }
        this.e = new HashMap();
        int[] iArr3 = new int[1];
        GLES20.glGetProgramiv(this.f10189a, 35718, iArr3, 0);
        this.f10191c = new C0441b[iArr3[0]];
        for (int i2 = 0; i2 < iArr3[0]; i2++) {
            C0441b c0441bA = C0441b.a(this.f10189a, i2);
            this.f10191c[i2] = c0441bA;
            this.e.put(c0441bA.f10195a, c0441bA);
        }
        GlUtil.b();
    }

    private static void d(int i, int i2, String str) throws GlUtil.GlException {
        int iGlCreateShader = GLES20.glCreateShader(i2);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        GlUtil.c(iArr[0] == 1, GLES20.glGetShaderInfoLog(iGlCreateShader) + ", source: " + str);
        GLES20.glAttachShader(i, iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader);
        GlUtil.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int f(int i, String str) {
        return GLES20.glGetAttribLocation(i, str);
    }

    private int g(String str) {
        return f(this.f10189a, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int h(byte[] bArr) {
        for (int i = 0; i < bArr.length; i++) {
            if (bArr[i] == 0) {
                return i;
            }
        }
        return bArr.length;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int i(int i, String str) {
        return GLES20.glGetUniformLocation(i, str);
    }

    public void delete() throws GlUtil.GlException {
        GLES20.glDeleteProgram(this.f10189a);
        GlUtil.b();
    }

    public int e(String str) throws GlUtil.GlException {
        int iG = g(str);
        GLES20.glEnableVertexAttribArray(iG);
        GlUtil.b();
        return iG;
    }

    public int j(String str) {
        return i(this.f10189a, str);
    }
}
