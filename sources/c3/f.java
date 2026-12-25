package c3;

import x3.w0;
import y2.q;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f extends w0 {

    /* renamed from: a, reason: collision with root package name */
    public final r8.c f1315a;

    public f(r8.c cVar) {
        this.f1315a = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        if (this.f1315a == ((f) obj).f1315a) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [c3.e, y2.q] */
    @Override // x3.w0
    public final q g() {
        ?? qVar = new q();
        qVar.f1314d0 = this.f1315a;
        return qVar;
    }

    @Override // x3.w0
    public final void h(q qVar) {
        ((e) qVar).f1314d0 = this.f1315a;
    }

    public final int hashCode() {
        return this.f1315a.hashCode();
    }
}
