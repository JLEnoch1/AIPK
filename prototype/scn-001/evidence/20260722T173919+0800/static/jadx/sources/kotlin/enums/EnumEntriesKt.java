package kotlin.enums;

import defpackage.c31;
import defpackage.pn1;
import defpackage.xo0;

/* JADX INFO: loaded from: classes5.dex */
public final class EnumEntriesKt {
    public static final <E extends Enum<E>> xo0<E> a(final E[] eArr) {
        pn1.f(eArr, "entries");
        EnumEntriesList enumEntriesList = new EnumEntriesList(new c31<E[]>() { // from class: kotlin.enums.EnumEntriesKt$enumEntries$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Incorrect types in method signature: ([TE;)V */
            {
                super(0);
            }

            /* JADX WARN: Incorrect return type in method signature: ()[TE; */
            @Override // defpackage.c31
            public final Enum[] invoke() {
                return eArr;
            }
        });
        enumEntriesList.size();
        return enumEntriesList;
    }
}
