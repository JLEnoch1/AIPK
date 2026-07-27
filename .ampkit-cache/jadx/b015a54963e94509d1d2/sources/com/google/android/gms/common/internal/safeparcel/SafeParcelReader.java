package com.google.android.gms.common.internal.safeparcel;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.core.internal.view.SupportMenu;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class SafeParcelReader {

    public static class ParseException extends RuntimeException {
        public ParseException(@NonNull String str, @NonNull Parcel parcel) {
            super(str + " Parcel: pos=" + parcel.dataPosition() + " size=" + parcel.dataSize());
        }
    }

    public static int A(@NonNull Parcel parcel, int i) {
        I(parcel, i, 4);
        return parcel.readInt();
    }

    public static long B(@NonNull Parcel parcel, int i) {
        I(parcel, i, 8);
        return parcel.readLong();
    }

    @NonNull
    public static Long C(@NonNull Parcel parcel, int i) {
        int iE = E(parcel, i);
        if (iE == 0) {
            return null;
        }
        H(parcel, i, iE, 8);
        return Long.valueOf(parcel.readLong());
    }

    public static short D(@NonNull Parcel parcel, int i) {
        I(parcel, i, 4);
        return (short) parcel.readInt();
    }

    public static int E(@NonNull Parcel parcel, int i) {
        return (i & SupportMenu.CATEGORY_MASK) != -65536 ? (char) (i >> 16) : parcel.readInt();
    }

    public static void F(@NonNull Parcel parcel, int i) {
        parcel.setDataPosition(parcel.dataPosition() + E(parcel, i));
    }

    public static int G(@NonNull Parcel parcel) {
        int iY = y(parcel);
        int iE = E(parcel, iY);
        int iU = u(iY);
        int iDataPosition = parcel.dataPosition();
        if (iU != 20293) {
            throw new ParseException("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(iY))), parcel);
        }
        int i = iE + iDataPosition;
        if (i >= iDataPosition && i <= parcel.dataSize()) {
            return i;
        }
        throw new ParseException("Size read is invalid start=" + iDataPosition + " end=" + i, parcel);
    }

    private static void H(Parcel parcel, int i, int i2, int i3) {
        if (i2 == i3) {
            return;
        }
        throw new ParseException("Expected size " + i3 + " got " + i2 + " (0x" + Integer.toHexString(i2) + ")", parcel);
    }

    private static void I(Parcel parcel, int i, int i2) {
        int iE = E(parcel, i);
        if (iE == i2) {
            return;
        }
        throw new ParseException("Expected size " + i2 + " got " + iE + " (0x" + Integer.toHexString(iE) + ")", parcel);
    }

    @NonNull
    public static BigDecimal a(@NonNull Parcel parcel, int i) {
        int iE = E(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        int i2 = parcel.readInt();
        parcel.setDataPosition(iDataPosition + iE);
        return new BigDecimal(new BigInteger(bArrCreateByteArray), i2);
    }

    @NonNull
    public static BigDecimal[] b(@NonNull Parcel parcel, int i) {
        int iE = E(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        int i2 = parcel.readInt();
        BigDecimal[] bigDecimalArr = new BigDecimal[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            byte[] bArrCreateByteArray = parcel.createByteArray();
            bigDecimalArr[i3] = new BigDecimal(new BigInteger(bArrCreateByteArray), parcel.readInt());
        }
        parcel.setDataPosition(iDataPosition + iE);
        return bigDecimalArr;
    }

    @NonNull
    public static BigInteger c(@NonNull Parcel parcel, int i) {
        int iE = E(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        parcel.setDataPosition(iDataPosition + iE);
        return new BigInteger(bArrCreateByteArray);
    }

    @NonNull
    public static BigInteger[] d(@NonNull Parcel parcel, int i) {
        int iE = E(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        int i2 = parcel.readInt();
        BigInteger[] bigIntegerArr = new BigInteger[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            bigIntegerArr[i3] = new BigInteger(parcel.createByteArray());
        }
        parcel.setDataPosition(iDataPosition + iE);
        return bigIntegerArr;
    }

    @NonNull
    public static boolean[] e(@NonNull Parcel parcel, int i) {
        int iE = E(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        boolean[] zArrCreateBooleanArray = parcel.createBooleanArray();
        parcel.setDataPosition(iDataPosition + iE);
        return zArrCreateBooleanArray;
    }

    @NonNull
    public static Bundle f(@NonNull Parcel parcel, int i) {
        int iE = E(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(iDataPosition + iE);
        return bundle;
    }

    @NonNull
    public static byte[] g(@NonNull Parcel parcel, int i) {
        int iE = E(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        parcel.setDataPosition(iDataPosition + iE);
        return bArrCreateByteArray;
    }

    @NonNull
    public static double[] h(@NonNull Parcel parcel, int i) {
        int iE = E(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        double[] dArrCreateDoubleArray = parcel.createDoubleArray();
        parcel.setDataPosition(iDataPosition + iE);
        return dArrCreateDoubleArray;
    }

    @NonNull
    public static float[] i(@NonNull Parcel parcel, int i) {
        int iE = E(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        float[] fArrCreateFloatArray = parcel.createFloatArray();
        parcel.setDataPosition(iDataPosition + iE);
        return fArrCreateFloatArray;
    }

    @NonNull
    public static int[] j(@NonNull Parcel parcel, int i) {
        int iE = E(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        int[] iArrCreateIntArray = parcel.createIntArray();
        parcel.setDataPosition(iDataPosition + iE);
        return iArrCreateIntArray;
    }

    @NonNull
    public static long[] k(@NonNull Parcel parcel, int i) {
        int iE = E(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        long[] jArrCreateLongArray = parcel.createLongArray();
        parcel.setDataPosition(iDataPosition + iE);
        return jArrCreateLongArray;
    }

    @NonNull
    public static Parcel l(@NonNull Parcel parcel, int i) {
        int iE = E(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.appendFrom(parcel, iDataPosition, iE);
        parcel.setDataPosition(iDataPosition + iE);
        return parcelObtain;
    }

    @NonNull
    public static Parcel[] m(@NonNull Parcel parcel, int i) {
        int iE = E(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        int i2 = parcel.readInt();
        Parcel[] parcelArr = new Parcel[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = parcel.readInt();
            if (i4 != 0) {
                int iDataPosition2 = parcel.dataPosition();
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.appendFrom(parcel, iDataPosition2, i4);
                parcelArr[i3] = parcelObtain;
                parcel.setDataPosition(iDataPosition2 + i4);
            } else {
                parcelArr[i3] = null;
            }
        }
        parcel.setDataPosition(iDataPosition + iE);
        return parcelArr;
    }

    @NonNull
    public static <T extends Parcelable> T n(@NonNull Parcel parcel, int i, @NonNull Parcelable.Creator<T> creator) {
        int iE = E(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        T tCreateFromParcel = creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iE);
        return tCreateFromParcel;
    }

    @NonNull
    public static String o(@NonNull Parcel parcel, int i) {
        int iE = E(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iE);
        return string;
    }

    @NonNull
    public static String[] p(@NonNull Parcel parcel, int i) {
        int iE = E(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        String[] strArrCreateStringArray = parcel.createStringArray();
        parcel.setDataPosition(iDataPosition + iE);
        return strArrCreateStringArray;
    }

    @NonNull
    public static ArrayList<String> q(@NonNull Parcel parcel, int i) {
        int iE = E(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(iDataPosition + iE);
        return arrayListCreateStringArrayList;
    }

    @NonNull
    public static <T> T[] r(@NonNull Parcel parcel, int i, @NonNull Parcelable.Creator<T> creator) {
        int iE = E(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        T[] tArr = (T[]) parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iE);
        return tArr;
    }

    @NonNull
    public static <T> ArrayList<T> s(@NonNull Parcel parcel, int i, @NonNull Parcelable.Creator<T> creator) {
        int iE = E(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        ArrayList<T> arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(iDataPosition + iE);
        return arrayListCreateTypedArrayList;
    }

    public static void t(@NonNull Parcel parcel, int i) {
        if (parcel.dataPosition() == i) {
            return;
        }
        throw new ParseException("Overread allowed size end=" + i, parcel);
    }

    public static int u(int i) {
        return (char) i;
    }

    public static boolean v(@NonNull Parcel parcel, int i) {
        I(parcel, i, 4);
        return parcel.readInt() != 0;
    }

    public static double w(@NonNull Parcel parcel, int i) {
        I(parcel, i, 8);
        return parcel.readDouble();
    }

    public static float x(@NonNull Parcel parcel, int i) {
        I(parcel, i, 4);
        return parcel.readFloat();
    }

    public static int y(@NonNull Parcel parcel) {
        return parcel.readInt();
    }

    @NonNull
    public static IBinder z(@NonNull Parcel parcel, int i) {
        int iE = E(parcel, i);
        int iDataPosition = parcel.dataPosition();
        if (iE == 0) {
            return null;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(iDataPosition + iE);
        return strongBinder;
    }
}
