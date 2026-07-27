package com.netease.mobsec.grow;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import com.icinfo.fastjson.parser.JSONLexer;
import java.io.File;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f14156a = a(new char[]{'>', 'b', 201}, "˕ʃͤ́ʧ\u0382");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set<String> f14157b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w f14158c;
    public final v d;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f14159a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f14160b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f14161c;
        public final /* synthetic */ x d;

        public a(Context context, String str, String str2, x xVar) {
            this.f14159a = context;
            this.f14160b = str;
            this.f14161c = str2;
            this.d = xVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                y.this.b(this.f14159a, this.f14160b, this.f14161c);
                this.d.a();
            } catch (u | UnsatisfiedLinkError e) {
                this.d.a(e);
            }
        }
    }

    public y(w wVar, v vVar) {
        this.f14158c = wVar;
        this.d = vVar;
    }

    public static String a(char[] cArr, String str) {
        int length = str.length();
        for (int i = 0; i < cArr.length; i++) {
            char c2 = cArr[i];
            if (c2 > 255) {
                cArr[i] = (char) ((c2 ^ (255 & str.charAt(i % length))) & 65535);
            } else {
                int i2 = ((((((((c2 << 7) | (c2 >> 1)) & 255) + i) & 255) ^ i) & 255) + 212) & 255;
                int i3 = (((((i2 << 7) & 255) ^ ((i2 >> 1) & 255)) & 255) - 44) & 255;
                cArr[i] = (char) ((((((i3 << 5) & 255) | ((i3 >> 3) & 255)) & 255) ^ str.charAt(i % length)) & 255 & 255);
            }
        }
        return new String(cArr);
    }

    public File a(Context context) {
        return context.getDir(f14156a, 0);
    }

    public File a(Context context, String str, String str2) {
        String strA = ((a0) this.f14158c).a(str);
        if (h.a(str2)) {
            return new File(a(context), strA);
        }
        return new File(a(context), strA + a(new char[]{219}, "ʸ̴̦̣̈́͐") + str2);
    }

    public void a(Context context, String str, String str2, x xVar) throws Throwable {
        if (context == null) {
            throw new IllegalArgumentException(a(new char[]{137, '0', 208, '{', '=', 238, 244, 238, 177, 'e', '$', 231, 223, 248, 17, 189, 150, 232, 199, 142, 145}, "̨̠̓ʖ͌ͯ"));
        }
        if (h.a(str)) {
            throw new IllegalArgumentException(a(new char[]{'b', 186, 232, 139, 212, '.', '=', 162, 'j', 'U', 15, 'f', 167, 165, 248, '-', 15, 136, ']', 19, 216, 147, 'M', 239, 133, 218, 'i', 'L', 254, 183, 252, ']', 138, 148, '\r', 166, 167}, "ʍ˄ͩ̑̐ɹ"));
        }
        String.format(Locale.US, a(new char[]{23, 195, '+', 254, 128, 22, 'p', 220, '+', 185, 'B', 6, 'S', 163, 179, '@', 131, 175, 171, '}', 18, '\b', '('}, "̲ʐͶʦʵͷ"), str);
        if (xVar == null) {
            b(context, str, str2);
        } else {
            new Thread(new a(context, str, str2, xVar)).start();
        }
    }

    public final void b(Context context, String str, String str2) throws Throwable {
        String[] strArr;
        if (this.f14157b.contains(str)) {
            String.format(Locale.US, a(new char[]{141, 207, 193, 253, 215, 'b', 141, 145, 25, 5, 'F', 155, 182, 'q', '\t', '}', 212, JSONLexer.EOI, 238, 175, '\t', 226, '/', 251, 'w', 175, 217, 252, 28}, "̥́˥ʆ̚ʘ"), str);
            return;
        }
        try {
            ((a0) this.f14158c).getClass();
            System.loadLibrary(str);
            this.f14157b.add(str);
            String.format(Locale.US, a(new char[]{'p', '{', 'a', 171, 142, JSONLexer.EOI, 243, 29, 155, 140, '\\', ',', ';', 202, 'I', 18, 'f', 202, 208, 210, 'j', 154, ']', 18, 'K', 'z', 24, 'l'}, ";ˀˢɝʉ͊"), str, str2);
        } catch (UnsatisfiedLinkError e) {
            String strA = a(new char[]{236, 'Y', 211, 152, 29, 200, '{', 190, 'Q', 246, 166, 31, 216, 'i', 147, '&', 237, 'Y', 'H', 190, 243, 167, '6', 'h', 'K', 216, 16, 216, 245, 167, ';', 'i', 241, 184, 134, 223, 242, ' ', 145}, "ɳ˭̷˸͈˰");
            Object[] objArr = {Log.getStackTraceString(e)};
            Locale locale = Locale.US;
            String.format(locale, strA, objArr);
            String.format(locale, a(new char[]{6, 4, 25, 150, 130, 'g', '|', 131, 2, 193, 152, '!', 'l', 132, 163, 'i', 'Y', 182, '7', 218, 193, 224, 162, 198, '\\', 165, 194, 193, ')', 'f', 6, 227, 25, '_', 251, '>', 'L', 'D', 'b', 254, 'Y', '6', 151, 181, '*', 167}, "˒ʔʠʤˮˠ"), str, str2);
            File fileA = a(context, str, str2);
            if (!fileA.exists()) {
                File fileA2 = a(context);
                File fileA3 = a(context, str, str2);
                File[] fileArrListFiles = fileA2.listFiles(new z(this, ((a0) this.f14158c).a(str)));
                if (fileArrListFiles != null) {
                    for (File file : fileArrListFiles) {
                        if (!file.getAbsolutePath().equals(fileA3.getAbsolutePath())) {
                            file.delete();
                        }
                    }
                }
                v vVar = this.d;
                ((a0) this.f14158c).getClass();
                String[] strArr2 = Build.SUPPORTED_ABIS;
                if (strArr2.length > 0) {
                    strArr = strArr2;
                    ((t) vVar).a(context, strArr, ((a0) this.f14158c).a(str), fileA, this);
                } else {
                    String str3 = Build.CPU_ABI2;
                    if (h.a(str3)) {
                        strArr2 = new String[]{Build.CPU_ABI};
                        strArr = strArr2;
                        ((t) vVar).a(context, strArr, ((a0) this.f14158c).a(str), fileA, this);
                    } else {
                        strArr = new String[]{Build.CPU_ABI, str3};
                        ((t) vVar).a(context, strArr, ((a0) this.f14158c).a(str), fileA, this);
                    }
                }
            }
            w wVar = this.f14158c;
            String absolutePath = fileA.getAbsolutePath();
            ((a0) wVar).getClass();
            System.load(absolutePath);
            this.f14157b.add(str);
            String.format(Locale.US, a(new char[]{29, 212, 152, 20, 'b', 204, 134, 146, 130, 'E', 'x', 186, 6, 245, 11, 154, 217, '=', 158, '\f', 227, 236}, "ʅ̍ʼ\u0380˯ˍ"), str, str2);
        }
    }
}
