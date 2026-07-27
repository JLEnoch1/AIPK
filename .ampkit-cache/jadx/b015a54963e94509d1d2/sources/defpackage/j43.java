package defpackage;

import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public interface j43 {
    g83 a(vl vlVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException;

    g83 b(vl vlVar) throws NotFoundException, ChecksumException, FormatException;

    void reset();
}
