package c3;

import x3.w0;
import y2.q;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j extends w0 {

    /* renamed from: a, reason: collision with root package name */
    public final r8.c f1317a;

    public j(r8.c cVar) {
        this.f1317a = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        if (this.f1317a == ((j) obj).f1317a) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [c3.k, y2.q] */
    @Override // x3.w0
    public final q g() {
        ?? qVar = new q();
        qVar.f1318d0 = this.f1317a;
        return qVar;
    }

    @Override // x3.w0
    public final void h(q qVar) {
        ((k) qVar).f1318d0 = this.f1317a;
    }

    public final int hashCode() {
        return this.f1317a.hashCode();
    }
}
