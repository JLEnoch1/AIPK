package w;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import b0.f;
import java.io.IOException;
import v.c;

/* JADX INFO: loaded from: classes.dex */
public class m0 extends n0 {
    @Override // w.n0
    public Typeface a(Context context, c.b bVar, Resources resources, int i6) {
        try {
            c.C0218c[] c0218cArrA = bVar.a();
            int length = c0218cArrA.length;
            FontFamily.Builder builderA = null;
            int i7 = 0;
            while (true) {
                int i8 = 1;
                if (i7 >= length) {
                    break;
                }
                c.C0218c c0218c = c0218cArrA[i7];
                try {
                    z.a();
                    Font.Builder weight = u.a(resources, c0218c.b()).setWeight(c0218c.e());
                    if (!c0218c.f()) {
                        i8 = 0;
                    }
                    Font fontBuild = weight.setSlant(i8).setTtcIndex(c0218c.c()).setFontVariationSettings(c0218c.d()).build();
                    if (builderA == null) {
                        b0.a();
                        builderA = x.a(fontBuild);
                    } else {
                        builderA.addFont(fontBuild);
                    }
                } catch (IOException unused) {
                }
                i7++;
            }
            if (builderA == null) {
                return null;
            }
            y.a();
            FontStyle fontStyleA = v.a((i6 & 1) != 0 ? 700 : 400, (i6 & 2) != 0 ? 1 : 0);
            a0.a();
            return w.a(builderA.build()).setStyle(fontStyleA).build();
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // w.n0
    public Typeface b(Context context, CancellationSignal cancellationSignal, f.b[] bVarArr, int i6) {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        ContentResolver contentResolver = context.getContentResolver();
        try {
            int length = bVarArr.length;
            FontFamily.Builder builderA = null;
            int i7 = 0;
            while (true) {
                int i8 = 1;
                if (i7 >= length) {
                    if (builderA == null) {
                        return null;
                    }
                    y.a();
                    FontStyle fontStyleA = v.a((i6 & 1) != 0 ? 700 : 400, (i6 & 2) != 0 ? 1 : 0);
                    a0.a();
                    return w.a(builderA.build()).setStyle(fontStyleA).build();
                }
                f.b bVar = bVarArr[i7];
                try {
                    parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(bVar.d(), "r", cancellationSignal);
                } catch (IOException unused) {
                }
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                    }
                    i7++;
                } else {
                    try {
                        z.a();
                        Font.Builder weight = c0.a(parcelFileDescriptorOpenFileDescriptor).setWeight(bVar.e());
                        if (!bVar.f()) {
                            i8 = 0;
                        }
                        Font fontBuild = weight.setSlant(i8).setTtcIndex(bVar.c()).build();
                        if (builderA == null) {
                            b0.a();
                            builderA = x.a(fontBuild);
                        } else {
                            builderA.addFont(fontBuild);
                        }
                    } catch (Throwable th) {
                        try {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                parcelFileDescriptorOpenFileDescriptor.close();
                i7++;
            }
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // w.n0
    public Typeface d(Context context, Resources resources, int i6, String str, int i7) {
        try {
            z.a();
            Font fontBuild = u.a(resources, i6).build();
            b0.a();
            FontFamily fontFamilyBuild = x.a(fontBuild).build();
            a0.a();
            return w.a(fontFamilyBuild).setStyle(fontBuild.getStyle()).build();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // w.n0
    protected f.b f(f.b[] bVarArr, int i6) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }
}
