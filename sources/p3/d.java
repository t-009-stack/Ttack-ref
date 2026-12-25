package p3;

import x3.w0;
import y2.q;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d extends w0 {

    /* renamed from: a, reason: collision with root package name */
    public final r8.c f7570a;

    /* renamed from: b, reason: collision with root package name */
    public final r8.c f7571b;

    public d(r8.c cVar, r8.c cVar2) {
        this.f7570a = cVar;
        this.f7571b = cVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f7570a == dVar.f7570a && this.f7571b == dVar.f7571b) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [p3.f, y2.q] */
    @Override // x3.w0
    public final q g() {
        ?? qVar = new q();
        qVar.f7572d0 = this.f7570a;
        qVar.f7573e0 = this.f7571b;
        return qVar;
    }

    @Override // x3.w0
    public final void h(q qVar) {
        f fVar = (f) qVar;
        fVar.f7572d0 = this.f7570a;
        fVar.f7573e0 = this.f7571b;
    }

    public final int hashCode() {
        int i10;
        int i11 = 0;
        r8.c cVar = this.f7570a;
        if (cVar != null) {
            i10 = cVar.hashCode();
        } else {
            i10 = 0;
        }
        int i12 = i10 * 31;
        r8.c cVar2 = this.f7571b;
        if (cVar2 != null) {
            i11 = cVar2.hashCode();
        }
        return i12 + i11;
    }
}
