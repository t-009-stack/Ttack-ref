package i4;

import java.util.Comparator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f implements Comparator {
    public final /* synthetic */ int P;

    public /* synthetic */ f(int i10) {
        this.P = i10;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                return f2.d.k(Integer.valueOf(((e) obj).f4693b), Integer.valueOf(((e) obj2).f4693b));
            default:
                return f2.d.k(Integer.valueOf(((e) obj).f4693b), Integer.valueOf(((e) obj2).f4693b));
        }
    }
}
