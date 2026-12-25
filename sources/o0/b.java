package o0;

import java.util.ArrayList;
import n0.k;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final k f6925a;

    /* renamed from: b, reason: collision with root package name */
    public final k f6926b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f6927c;

    public b(k kVar, k kVar2, ArrayList arrayList) {
        if (kVar != null) {
            this.f6925a = kVar;
            if (kVar2 != null) {
                this.f6926b = kVar2;
                this.f6927c = arrayList;
                return;
            }
            throw new NullPointerException("Null secondarySurfaceEdge");
        }
        throw new NullPointerException("Null primarySurfaceEdge");
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f6925a.equals(bVar.f6925a) && this.f6926b.equals(bVar.f6926b) && this.f6927c.equals(bVar.f6927c)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f6927c.hashCode() ^ ((((this.f6925a.hashCode() ^ 1000003) * 1000003) ^ this.f6926b.hashCode()) * 1000003);
    }

    public final String toString() {
        return "In{primarySurfaceEdge=" + this.f6925a + ", secondarySurfaceEdge=" + this.f6926b + ", outConfigs=" + this.f6927c + "}";
    }
}
