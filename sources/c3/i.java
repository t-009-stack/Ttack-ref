package c3;

import x3.w0;
import y2.q;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
final class i extends w0 {

    /* renamed from: a, reason: collision with root package name */
    public final r8.c f1316a;

    public i(r8.c cVar) {
        this.f1316a = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        if (this.f1316a == ((i) obj).f1316a) {
            return true;
        }
        return false;
    }

    @Override // x3.w0
    public final q g() {
        return new c(new d(), this.f1316a);
    }

    @Override // x3.w0
    public final void h(q qVar) {
        c cVar = (c) qVar;
        cVar.f1313f0 = this.f1316a;
        cVar.O0();
    }

    public final int hashCode() {
        return this.f1316a.hashCode();
    }
}
