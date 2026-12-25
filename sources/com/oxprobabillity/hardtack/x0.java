package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.text.Collator;
import java.util.Comparator;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class x0 implements Comparator {
    public final /* synthetic */ int P;
    public final /* synthetic */ Collator Q;

    public /* synthetic */ x0(Collator collator, int i10) {
        this.P = i10;
        this.Q = collator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                return this.Q.compare((String) ((c8.j) obj).Q, (String) ((c8.j) obj2).Q);
            case BuildConfig.VERSION_CODE /* 1 */:
                return this.Q.compare((String) ((c8.j) obj).Q, (String) ((c8.j) obj2).Q);
            case Logger.VERBOSE /* 2 */:
                return this.Q.compare((String) ((c8.j) obj).Q, (String) ((c8.j) obj2).Q);
            default:
                return this.Q.compare((String) ((c8.j) obj).Q, (String) ((c8.j) obj2).Q);
        }
    }
}
