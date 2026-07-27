package b5;

import e5.i;
import e5.p;
import i5.g0;
import i5.i0;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static String a(byte[] bArr, boolean z5, Charset charset) {
        if (charset != null) {
            return new String(bArr, charset);
        }
        if (z5) {
            return new String(bArr, g0.f11245b);
        }
        try {
            return new String(bArr, "Cp437");
        } catch (UnsupportedEncodingException unused) {
            return new String(bArr);
        }
    }

    public static byte[] b(String str, Charset charset) {
        return charset == null ? str.getBytes(g0.f11246c) : str.getBytes(charset);
    }

    public static i c(p pVar, String str) throws a5.a {
        i iVarD = d(pVar, str);
        if (iVarD != null) {
            return iVarD;
        }
        String strReplaceAll = str.replaceAll("\\\\", "/");
        i iVarD2 = d(pVar, strReplaceAll);
        return iVarD2 == null ? d(pVar, strReplaceAll.replaceAll("/", "\\\\")) : iVarD2;
    }

    private static i d(p pVar, String str) throws a5.a {
        if (pVar == null) {
            throw new a5.a("zip model is null, cannot determine file header with exact match for fileName: " + str);
        }
        if (!i0.d(str)) {
            throw new a5.a("file name is null, cannot determine file header with exact match for fileName: " + str);
        }
        if (pVar.a() == null) {
            throw new a5.a("central directory is null, cannot determine file header with exact match for fileName: " + str);
        }
        if (pVar.a().a() == null) {
            throw new a5.a("file Headers are null, cannot determine file header with exact match for fileName: " + str);
        }
        if (pVar.a().a().size() == 0) {
            return null;
        }
        for (i iVar : pVar.a().a()) {
            String strJ = iVar.j();
            if (i0.d(strJ) && str.equalsIgnoreCase(strJ)) {
                return iVar;
            }
        }
        return null;
    }

    public static long e(p pVar) {
        return pVar.i() ? pVar.f().e() : pVar.b().g();
    }
}
