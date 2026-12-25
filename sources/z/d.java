package z;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final int f10440a;

    /* renamed from: b, reason: collision with root package name */
    public final e f10441b;

    public d(int i10, e eVar) {
        if (i10 != 0) {
            this.f10440a = i10;
            this.f10441b = eVar;
            return;
        }
        throw new NullPointerException("Null type");
    }

    public final boolean equals(Object obj) {
        boolean z3;
        if (obj != this) {
            if (obj instanceof d) {
                d dVar = (d) obj;
                e eVar = dVar.f10441b;
                int i10 = dVar.f10440a;
                int i11 = this.f10440a;
                if (i11 != 0) {
                    if (i11 == i10) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        e eVar2 = this.f10441b;
                        if (eVar2 == null) {
                            if (eVar == null) {
                                return true;
                            }
                            return false;
                        }
                        if (eVar2.equals(eVar)) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                throw null;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode;
        int h6 = (s.y.h(this.f10440a) ^ 1000003) * 1000003;
        e eVar = this.f10441b;
        if (eVar == null) {
            hashCode = 0;
        } else {
            hashCode = eVar.hashCode();
        }
        return hashCode ^ h6;
    }

    public final String toString() {
        return "CameraState{type=" + e2.a.u(this.f10440a) + ", error=" + this.f10441b + "}";
    }
}
