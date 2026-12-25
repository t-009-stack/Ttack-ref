package y1;

import h2.k1;
import x3.w0;
import y2.q;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b extends w0 {

    /* renamed from: a, reason: collision with root package name */
    public final r8.e f9627a;

    public b(r8.e eVar) {
        this.f9627a = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        if (this.f9627a == ((b) obj).f9627a) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [y1.c, java.lang.Object, y2.q, x3.k] */
    /* JADX WARN: Type inference failed for: r3v2, types: [x3.j, y2.q, y1.a] */
    @Override // x3.w0
    public final q g() {
        ?? kVar = new x3.k();
        kVar.f9628f0 = this.f9627a;
        k1 k1Var = new k1(26, kVar);
        ?? qVar = new q();
        qVar.f9626d0 = k1Var;
        kVar.O0(qVar);
        return kVar;
    }

    @Override // x3.w0
    public final void h(q qVar) {
        ((c) qVar).f9628f0 = this.f9627a;
    }

    public final int hashCode() {
        return this.f9627a.hashCode();
    }
}
