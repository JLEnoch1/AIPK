package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.core.internal.view.SupportMenu;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class jb3 {
    public static int a(@NonNull Parcel parcel) {
        return v(parcel, 20293);
    }

    public static void b(@NonNull Parcel parcel, int i) {
        w(parcel, i);
    }

    public static void c(@NonNull Parcel parcel, int i, boolean z) {
        x(parcel, i, 4);
        parcel.writeInt(z ? 1 : 0);
    }

    public static void d(@NonNull Parcel parcel, int i, @NonNull Bundle bundle, boolean z) {
        if (bundle == null) {
            if (z) {
                x(parcel, i, 0);
            }
        } else {
            int iV = v(parcel, i);
            parcel.writeBundle(bundle);
            w(parcel, iV);
        }
    }

    public static void e(@NonNull Parcel parcel, int i, @NonNull byte[] bArr, boolean z) {
        if (bArr == null) {
            if (z) {
                x(parcel, i, 0);
            }
        } else {
            int iV = v(parcel, i);
            parcel.writeByteArray(bArr);
            w(parcel, iV);
        }
    }

    public static void f(@NonNull Parcel parcel, int i, double d) {
        x(parcel, i, 8);
        parcel.writeDouble(d);
    }

    public static void g(@NonNull Parcel parcel, int i, float f) {
        x(parcel, i, 4);
        parcel.writeFloat(f);
    }

    public static void h(@NonNull Parcel parcel, int i, @NonNull float[] fArr, boolean z) {
        if (fArr == null) {
            if (z) {
                x(parcel, i, 0);
            }
        } else {
            int iV = v(parcel, i);
            parcel.writeFloatArray(fArr);
            w(parcel, iV);
        }
    }

    public static void i(@NonNull Parcel parcel, int i, @NonNull IBinder iBinder, boolean z) {
        if (iBinder == null) {
            if (z) {
                x(parcel, i, 0);
            }
        } else {
            int iV = v(parcel, i);
            parcel.writeStrongBinder(iBinder);
            w(parcel, iV);
        }
    }

    public static void j(@NonNull Parcel parcel, int i, int i2) {
        x(parcel, i, 4);
        parcel.writeInt(i2);
    }

    public static void k(@NonNull Parcel parcel, int i, @NonNull int[] iArr, boolean z) {
        if (iArr == null) {
            if (z) {
                x(parcel, i, 0);
            }
        } else {
            int iV = v(parcel, i);
            parcel.writeIntArray(iArr);
            w(parcel, iV);
        }
    }

    public static void l(@NonNull Parcel parcel, int i, long j) {
        x(parcel, i, 8);
        parcel.writeLong(j);
    }

    public static void m(@NonNull Parcel parcel, int i, @NonNull Long l, boolean z) {
        if (l != null) {
            x(parcel, i, 8);
            parcel.writeLong(l.longValue());
        } else if (z) {
            x(parcel, i, 0);
        }
    }

    public static void n(@NonNull Parcel parcel, int i, @NonNull Parcel parcel2, boolean z) {
        if (parcel2 == null) {
            if (z) {
                x(parcel, i, 0);
            }
        } else {
            int iV = v(parcel, i);
            parcel.appendFrom(parcel2, 0, parcel2.dataSize());
            w(parcel, iV);
        }
    }

    public static void o(@NonNull Parcel parcel, int i, @NonNull Parcelable parcelable, int i2, boolean z) {
        if (parcelable == null) {
            if (z) {
                x(parcel, i, 0);
            }
        } else {
            int iV = v(parcel, i);
            parcelable.writeToParcel(parcel, i2);
            w(parcel, iV);
        }
    }

    public static void p(@NonNull Parcel parcel, int i, short s) {
        x(parcel, i, 4);
        parcel.writeInt(s);
    }

    public static void q(@NonNull Parcel parcel, int i, @NonNull String str, boolean z) {
        if (str == null) {
            if (z) {
                x(parcel, i, 0);
            }
        } else {
            int iV = v(parcel, i);
            parcel.writeString(str);
            w(parcel, iV);
        }
    }

    public static void r(@NonNull Parcel parcel, int i, @NonNull String[] strArr, boolean z) {
        if (strArr == null) {
            if (z) {
                x(parcel, i, 0);
            }
        } else {
            int iV = v(parcel, i);
            parcel.writeStringArray(strArr);
            w(parcel, iV);
        }
    }

    public static void s(@NonNull Parcel parcel, int i, @NonNull List<String> list, boolean z) {
        if (list == null) {
            if (z) {
                x(parcel, i, 0);
            }
        } else {
            int iV = v(parcel, i);
            parcel.writeStringList(list);
            w(parcel, iV);
        }
    }

    public static <T extends Parcelable> void t(@NonNull Parcel parcel, int i, @NonNull T[] tArr, int i2, boolean z) {
        if (tArr == null) {
            if (z) {
                x(parcel, i, 0);
                return;
            }
            return;
        }
        int iV = v(parcel, i);
        parcel.writeInt(tArr.length);
        for (T t : tArr) {
            if (t == null) {
                parcel.writeInt(0);
            } else {
                y(parcel, t, i2);
            }
        }
        w(parcel, iV);
    }

    public static <T extends Parcelable> void u(@NonNull Parcel parcel, int i, @NonNull List<T> list, boolean z) {
        if (list == null) {
            if (z) {
                x(parcel, i, 0);
                return;
            }
            return;
        }
        int iV = v(parcel, i);
        int size = list.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            T t = list.get(i2);
            if (t == null) {
                parcel.writeInt(0);
            } else {
                y(parcel, t, 0);
            }
        }
        w(parcel, iV);
    }

    private static int v(Parcel parcel, int i) {
        parcel.writeInt(i | SupportMenu.CATEGORY_MASK);
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    private static void w(Parcel parcel, int i) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i - 4);
        parcel.writeInt(iDataPosition - i);
        parcel.setDataPosition(iDataPosition);
    }

    private static void x(Parcel parcel, int i, int i2) {
        parcel.writeInt(i | (i2 << 16));
    }

    private static void y(Parcel parcel, Parcelable parcelable, int i) {
        int iDataPosition = parcel.dataPosition();
        parcel.writeInt(1);
        int iDataPosition2 = parcel.dataPosition();
        parcelable.writeToParcel(parcel, i);
        int iDataPosition3 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition3 - iDataPosition2);
        parcel.setDataPosition(iDataPosition3);
    }
}
