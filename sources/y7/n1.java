package y7;

import java.util.Comparator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n1 implements Comparator {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;

    public /* synthetic */ n1(int i10, Object obj) {
        this.P = i10;
        this.Q = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                v0 v0Var = (v0) this.Q;
                return f2.d.k(Byte.valueOf(v0Var.e[((u0) obj).f10214c]), Byte.valueOf(v0Var.e[((u0) obj2).f10214c]));
            default:
                int compare = ((n1) this.Q).compare(obj, obj2);
                if (compare == 0) {
                    return f2.d.k(Long.valueOf(((u0) obj).f10212a), Long.valueOf(((u0) obj2).f10212a));
                }
                return compare;
        }
    }
}
