package com.secret.prettyhezi.controls;

import android.text.InputFilter;
import android.text.Spanned;
import android.widget.EditText;
import java.util.ArrayList;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    public static class a implements InputFilter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8482a;

        public a(int i6) {
            this.f8482a = i6;
        }

        @Override // android.text.InputFilter
        public CharSequence filter(CharSequence charSequence, int i6, int i7, Spanned spanned, int i8, int i9) {
            if (charSequence.length() > 0) {
                for (int i10 = 0; i10 < charSequence.length(); i10++) {
                    char cCharAt = charSequence.charAt(i10);
                    if ((this.f8482a & 1) <= 0 || !g4.h.Q(cCharAt)) {
                        int i11 = this.f8482a;
                        if (((i11 & 4) <= 0 || ((cCharAt < 'a' || cCharAt > 'z') && (cCharAt < 'A' || cCharAt > 'Z'))) && (((i11 & 2) <= 0 || cCharAt < '0' || cCharAt > '9') && (((i11 & 8) <= 0 || ",;.?!()[]\"、，。；“”（）！?？【】<>《》-=+".indexOf(cCharAt) < 0) && ((this.f8482a & 16) <= 0 || "-_ ".indexOf(cCharAt) < 0)))) {
                            return HttpUrl.FRAGMENT_ENCODE_SET;
                        }
                    }
                }
            }
            return null;
        }
    }

    public static void a(EditText editText, int i6, int i7) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new a(i7));
        if (i6 > 0) {
            arrayList.add(new InputFilter.LengthFilter(i6));
        }
        editText.setFilters((InputFilter[]) arrayList.toArray(new InputFilter[arrayList.size()]));
    }

    public static void b(EditText editText, int i6) {
        editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(i6)});
    }
}
