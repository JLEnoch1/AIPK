package defpackage;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class tu1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<? extends su1> f26590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f26591b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f26592c;
    public int d;

    public tu1(ArrayList<? extends su1> arrayList) {
        this.f26590a = arrayList;
        this.f26592c = arrayList.size();
    }

    public static tu1 c(BufferedReader bufferedReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                return new tu1(arrayList);
            }
            i++;
            arrayList.add(new su1(i, line));
        }
    }

    public boolean a() {
        return this.d < this.f26592c;
    }

    public su1 b() {
        int i = this.d;
        if (i < this.f26591b || i >= this.f26592c) {
            return null;
        }
        ArrayList<? extends su1> arrayList = this.f26590a;
        this.d = i + 1;
        return arrayList.get(i);
    }

    public void d() {
        this.d--;
    }
}
