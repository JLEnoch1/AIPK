package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.a1;
import com.google.common.collect.ImmutableList;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.umeng.analytics.pro.ei;
import defpackage.mf;
import defpackage.p54;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class TextInformationFrame extends Id3Frame {
    public static final Parcelable.Creator<TextInformationFrame> CREATOR = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f9599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public final String f9600c;
    public final ImmutableList<String> d;

    class a implements Parcelable.Creator<TextInformationFrame> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public TextInformationFrame createFromParcel(Parcel parcel) {
            return new TextInformationFrame(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public TextInformationFrame[] newArray(int i) {
            return new TextInformationFrame[i];
        }
    }

    /* synthetic */ TextInformationFrame(Parcel parcel, a aVar) {
        this(parcel);
    }

    private static List<Integer> a(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
            } else if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
            } else if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame, com.google.android.exoplayer2.metadata.Metadata.Entry
    public void P(a1.b bVar) {
        String str = this.f9592a;
        str.hashCode();
        byte b2 = -1;
        switch (str.hashCode()) {
            case 82815:
                if (str.equals("TAL")) {
                    b2 = 0;
                }
                break;
            case 82878:
                if (str.equals("TCM")) {
                    b2 = 1;
                }
                break;
            case 82897:
                if (str.equals("TDA")) {
                    b2 = 2;
                }
                break;
            case 83253:
                if (str.equals("TP1")) {
                    b2 = 3;
                }
                break;
            case 83254:
                if (str.equals("TP2")) {
                    b2 = 4;
                }
                break;
            case 83255:
                if (str.equals("TP3")) {
                    b2 = 5;
                }
                break;
            case 83341:
                if (str.equals("TRK")) {
                    b2 = 6;
                }
                break;
            case 83378:
                if (str.equals("TT2")) {
                    b2 = 7;
                }
                break;
            case 83536:
                if (str.equals("TXT")) {
                    b2 = 8;
                }
                break;
            case 83552:
                if (str.equals("TYE")) {
                    b2 = 9;
                }
                break;
            case 2567331:
                if (str.equals("TALB")) {
                    b2 = 10;
                }
                break;
            case 2569357:
                if (str.equals("TCOM")) {
                    b2 = 11;
                }
                break;
            case 2569891:
                if (str.equals("TDAT")) {
                    b2 = 12;
                }
                break;
            case 2570401:
                if (str.equals("TDRC")) {
                    b2 = ei.k;
                }
                break;
            case 2570410:
                if (str.equals("TDRL")) {
                    b2 = ei.l;
                }
                break;
            case 2571565:
                if (str.equals("TEXT")) {
                    b2 = ei.m;
                }
                break;
            case 2575251:
                if (str.equals("TIT2")) {
                    b2 = 16;
                }
                break;
            case 2581512:
                if (str.equals("TPE1")) {
                    b2 = 17;
                }
                break;
            case 2581513:
                if (str.equals("TPE2")) {
                    b2 = 18;
                }
                break;
            case 2581514:
                if (str.equals("TPE3")) {
                    b2 = 19;
                }
                break;
            case 2583398:
                if (str.equals("TRCK")) {
                    b2 = 20;
                }
                break;
            case 2590194:
                if (str.equals("TYER")) {
                    b2 = 21;
                }
                break;
        }
        try {
            switch (b2) {
                case 0:
                case 10:
                    bVar.N(this.d.get(0));
                    break;
                case 1:
                case 11:
                    bVar.S(this.d.get(0));
                    break;
                case 2:
                case 12:
                    String str2 = this.d.get(0);
                    bVar.f0(Integer.valueOf(Integer.parseInt(str2.substring(2, 4)))).e0(Integer.valueOf(Integer.parseInt(str2.substring(0, 2))));
                    break;
                case 3:
                case 17:
                    bVar.O(this.d.get(0));
                    break;
                case 4:
                case 18:
                    bVar.M(this.d.get(0));
                    break;
                case 5:
                case 19:
                    bVar.T(this.d.get(0));
                    break;
                case 6:
                case 20:
                    String[] strArrW0 = p54.W0(this.d.get(0), HXBridgeUtil.SPLIT_MARK);
                    bVar.p0(Integer.valueOf(Integer.parseInt(strArrW0[0]))).o0(strArrW0.length > 1 ? Integer.valueOf(Integer.parseInt(strArrW0[1])) : null);
                    break;
                case 7:
                case 16:
                    bVar.m0(this.d.get(0));
                    break;
                case 8:
                case 15:
                    bVar.r0(this.d.get(0));
                    break;
                case 9:
                case 21:
                    bVar.g0(Integer.valueOf(Integer.parseInt(this.d.get(0))));
                    break;
                case 13:
                    List<Integer> listA = a(this.d.get(0));
                    int size = listA.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                bVar.e0(listA.get(2));
                            }
                        }
                        bVar.f0(listA.get(1));
                    }
                    bVar.g0(listA.get(0));
                    break;
                case 14:
                    List<Integer> listA2 = a(this.d.get(0));
                    int size2 = listA2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                bVar.h0(listA2.get(2));
                            }
                        }
                        bVar.i0(listA2.get(1));
                    }
                    bVar.j0(listA2.get(0));
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TextInformationFrame.class != obj.getClass()) {
            return false;
        }
        TextInformationFrame textInformationFrame = (TextInformationFrame) obj;
        return p54.c(this.f9592a, textInformationFrame.f9592a) && p54.c(this.f9599b, textInformationFrame.f9599b) && this.d.equals(textInformationFrame.d);
    }

    public int hashCode() {
        int iHashCode = (527 + this.f9592a.hashCode()) * 31;
        String str = this.f9599b;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.d.hashCode();
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame
    public String toString() {
        return this.f9592a + ": description=" + this.f9599b + ": values=" + this.d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9592a);
        parcel.writeString(this.f9599b);
        parcel.writeStringArray((String[]) this.d.toArray(new String[0]));
    }

    public TextInformationFrame(String str, @Nullable String str2, List<String> list) {
        super(str);
        mf.a(!list.isEmpty());
        this.f9599b = str2;
        ImmutableList<String> immutableListCopyOf = ImmutableList.copyOf((Collection) list);
        this.d = immutableListCopyOf;
        this.f9600c = immutableListCopyOf.get(0);
    }

    private TextInformationFrame(Parcel parcel) {
        this((String) mf.e(parcel.readString()), parcel.readString(), ImmutableList.copyOf((String[]) mf.e(parcel.createStringArray())));
    }
}
