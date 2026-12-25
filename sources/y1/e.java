package y1;

import x3.w0;
import y2.q;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e extends w0 {

    /* renamed from: a, reason: collision with root package name */
    public final j8.i f9630a;

    /* JADX WARN: Multi-variable type inference failed */
    public e(r8.e eVar) {
        this.f9630a = (j8.i) eVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof e) {
                if (this.f9630a != ((e) obj).f9630a) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [j8.i, r8.e] */
    @Override // x3.w0
    public final q g() {
        return new g(this.f9630a);
    }

    @Override // x3.w0
    public final void h(q qVar) {
        ((g) qVar).f9631f0 = this.f9630a;
    }

    public final int hashCode() {
        return this.f9630a.hashCode();
    }
}
