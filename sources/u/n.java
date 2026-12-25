package u;

import java.util.ArrayList;
import s.k0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final m f8630a;

    public n(int i10, ArrayList arrayList, h0.k kVar, k0 k0Var) {
        this.f8630a = new m(i10, arrayList, kVar, k0Var);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof n)) {
            return false;
        }
        return this.f8630a.equals(((n) obj).f8630a);
    }

    public final int hashCode() {
        return this.f8630a.f8629a.hashCode();
    }
}
