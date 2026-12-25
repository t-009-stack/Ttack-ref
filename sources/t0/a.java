package t0;

import z.o;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f8548a;

    /* renamed from: b, reason: collision with root package name */
    public final o f8549b;

    public a(int i10, o oVar) {
        this.f8548a = i10;
        if (oVar != null) {
            this.f8549b = oVar;
            return;
        }
        throw new NullPointerException("Null cameraIdentifier");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f8548a == aVar.f8548a && this.f8549b.equals(aVar.f8549b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f8549b.hashCode() ^ ((this.f8548a ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "Key{lifecycleOwnerHash=" + this.f8548a + ", cameraIdentifier=" + this.f8549b + "}";
    }
}
