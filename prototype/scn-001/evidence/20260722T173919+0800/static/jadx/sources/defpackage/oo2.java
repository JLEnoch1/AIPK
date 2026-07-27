package defpackage;

import java.io.IOException;
import java.util.List;
import java.util.RandomAccess;
import kotlin.collections.b;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class oo2 extends b<ByteString> implements RandomAccess {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f24883c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteString[] f24884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f24885b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }

        private final void a(long j, xp xpVar, int i, List<? extends ByteString> list, int i2, int i3, List<Integer> list2) throws IOException {
            int i4;
            int i5;
            int i6;
            int i7;
            xp xpVar2;
            int i8 = i;
            if (!(i2 < i3)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            for (int i9 = i2; i9 < i3; i9++) {
                if (!(list.get(i9).size() >= i8)) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
            }
            ByteString byteString = list.get(i2);
            ByteString byteString2 = list.get(i3 - 1);
            if (i8 == byteString.size()) {
                int iIntValue = list2.get(i2).intValue();
                int i10 = i2 + 1;
                ByteString byteString3 = list.get(i10);
                i4 = i10;
                i5 = iIntValue;
                byteString = byteString3;
            } else {
                i4 = i2;
                i5 = -1;
            }
            if (byteString.getByte(i8) == byteString2.getByte(i8)) {
                int iMin = Math.min(byteString.size(), byteString2.size());
                int i11 = 0;
                for (int i12 = i8; i12 < iMin && byteString.getByte(i12) == byteString2.getByte(i12); i12++) {
                    i11++;
                }
                long jC = j + c(xpVar) + ((long) 2) + ((long) i11) + 1;
                xpVar.writeInt(-i11);
                xpVar.writeInt(i5);
                int i13 = i8 + i11;
                while (i8 < i13) {
                    xpVar.writeInt(byteString.getByte(i8) & 255);
                    i8++;
                }
                if (i4 + 1 == i3) {
                    if (!(i13 == list.get(i4).size())) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    xpVar.writeInt(list2.get(i4).intValue());
                    return;
                } else {
                    xp xpVar3 = new xp();
                    xpVar.writeInt(((int) (c(xpVar3) + jC)) * (-1));
                    a(jC, xpVar3, i13, list, i4, i3, list2);
                    xpVar.h0(xpVar3);
                    return;
                }
            }
            int i14 = 1;
            for (int i15 = i4 + 1; i15 < i3; i15++) {
                if (list.get(i15 - 1).getByte(i8) != list.get(i15).getByte(i8)) {
                    i14++;
                }
            }
            long jC2 = j + c(xpVar) + ((long) 2) + ((long) (i14 * 2));
            xpVar.writeInt(i14);
            xpVar.writeInt(i5);
            for (int i16 = i4; i16 < i3; i16++) {
                byte b2 = list.get(i16).getByte(i8);
                if (i16 == i4 || b2 != list.get(i16 - 1).getByte(i8)) {
                    xpVar.writeInt(b2 & 255);
                }
            }
            xp xpVar4 = new xp();
            while (i4 < i3) {
                byte b3 = list.get(i4).getByte(i8);
                int i17 = i4 + 1;
                int i18 = i17;
                while (true) {
                    if (i18 >= i3) {
                        i6 = i3;
                        break;
                    } else {
                        if (b3 != list.get(i18).getByte(i8)) {
                            i6 = i18;
                            break;
                        }
                        i18++;
                    }
                }
                if (i17 == i6 && i8 + 1 == list.get(i4).size()) {
                    xpVar.writeInt(list2.get(i4).intValue());
                    i7 = i6;
                    xpVar2 = xpVar4;
                } else {
                    xpVar.writeInt(((int) (jC2 + c(xpVar4))) * (-1));
                    i7 = i6;
                    xpVar2 = xpVar4;
                    a(jC2, xpVar4, i8 + 1, list, i4, i6, list2);
                }
                xpVar4 = xpVar2;
                i4 = i7;
            }
            xpVar.h0(xpVar4);
        }

        static /* synthetic */ void b(a aVar, long j, xp xpVar, int i, List list, int i2, int i3, List list2, int i4, Object obj) throws IOException {
            aVar.a((i4 & 1) != 0 ? 0L : j, xpVar, (i4 & 4) != 0 ? 0 : i, list, (i4 & 16) != 0 ? 0 : i2, (i4 & 32) != 0 ? list.size() : i3, list2);
        }

        private final long c(xp xpVar) {
            return xpVar.size() / ((long) 4);
        }

        /* JADX WARN: Code restructure failed: missing block: B:59:0x00ee, code lost:
        
            continue;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final defpackage.oo2 d(okio.ByteString... r17) throws java.io.IOException {
            /*
                Method dump skipped, instruction units count: 336
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: oo2.a.d(okio.ByteString[]):oo2");
        }
    }

    public /* synthetic */ oo2(ByteString[] byteStringArr, int[] iArr, ce0 ce0Var) {
        this(byteStringArr, iArr);
    }

    public static final oo2 l(ByteString... byteStringArr) {
        return f24883c.d(byteStringArr);
    }

    public /* bridge */ boolean a(ByteString byteString) {
        return super.contains(byteString);
    }

    @Override // kotlin.collections.b, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public ByteString get(int i) {
        return this.f24884a[i];
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof ByteString) {
            return a((ByteString) obj);
        }
        return false;
    }

    public final ByteString[] f() {
        return this.f24884a;
    }

    @Override // kotlin.collections.b, kotlin.collections.AbstractCollection
    public int getSize() {
        return this.f24884a.length;
    }

    public final int[] i() {
        return this.f24885b;
    }

    @Override // kotlin.collections.b, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof ByteString) {
            return j((ByteString) obj);
        }
        return -1;
    }

    public /* bridge */ int j(ByteString byteString) {
        return super.indexOf(byteString);
    }

    public /* bridge */ int k(ByteString byteString) {
        return super.lastIndexOf(byteString);
    }

    @Override // kotlin.collections.b, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof ByteString) {
            return k((ByteString) obj);
        }
        return -1;
    }

    private oo2(ByteString[] byteStringArr, int[] iArr) {
        this.f24884a = byteStringArr;
        this.f24885b = iArr;
    }
}
