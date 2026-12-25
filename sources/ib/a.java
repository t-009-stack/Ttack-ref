package ib;

import com.oxprobabillity.hardtack.k7;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final long f4891a;

    public a(k7 k7Var) {
        this.f4891a = k7Var.f1865a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (Float.compare(0.0f, 0.0f) == 0 && this.f4891a == aVar.f4891a) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i10 = ((((int) 1000) * 29791) + ((int) 0)) * 31;
        long j7 = this.f4891a;
        return i10 + ((int) (j7 ^ (j7 >>> 32)));
    }
}
