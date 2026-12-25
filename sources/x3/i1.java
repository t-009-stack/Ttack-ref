package x3;

import java.util.Comparator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i1 implements Comparator {
    public static final i1 Q = new i1(0);
    public final /* synthetic */ int P;

    public /* synthetic */ i1(int i10) {
        this.P = i10;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                f0 f0Var = (f0) obj;
                f0 f0Var2 = (f0) obj2;
                int g5 = s8.j.g(f0Var2.f9296f0, f0Var.f9296f0);
                if (g5 == 0) {
                    return s8.j.g(f0Var.hashCode(), f0Var2.hashCode());
                }
                return g5;
            default:
                f0 f0Var3 = (f0) obj;
                f0 f0Var4 = (f0) obj2;
                int g10 = s8.j.g(f0Var3.f9296f0, f0Var4.f9296f0);
                if (g10 == 0) {
                    return s8.j.g(f0Var3.hashCode(), f0Var4.hashCode());
                }
                return g10;
        }
    }
}
