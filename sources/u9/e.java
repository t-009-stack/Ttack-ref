package u9;

import java.util.ArrayList;
import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e {

    /* renamed from: c, reason: collision with root package name */
    public static final e f8846c = new e(d8.o.K0(new ArrayList()), null);

    /* renamed from: a, reason: collision with root package name */
    public final Set f8847a;

    /* renamed from: b, reason: collision with root package name */
    public final f2.f f8848b;

    public e(Set set, f2.f fVar) {
        this.f8847a = set;
        this.f8848b = fVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (s8.j.b(eVar.f8847a, this.f8847a) && s8.j.b(eVar.f8848b, this.f8848b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int hashCode = (this.f8847a.hashCode() + 1517) * 41;
        f2.f fVar = this.f8848b;
        if (fVar != null) {
            i10 = fVar.hashCode();
        } else {
            i10 = 0;
        }
        return hashCode + i10;
    }
}
