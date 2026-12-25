package p1;

import s8.j;
import x3.w0;
import y2.q;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
final class a extends w0 {

    /* renamed from: a, reason: collision with root package name */
    public final c f7535a;

    public a(c cVar) {
        this.f7535a = cVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof a) {
                if (!j.b(this.f7535a, ((a) obj).f7535a)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [y2.q, p1.e] */
    @Override // x3.w0
    public final q g() {
        ?? qVar = new q();
        qVar.f7537d0 = this.f7535a;
        return qVar;
    }

    @Override // x3.w0
    public final void h(q qVar) {
        e eVar = (e) qVar;
        c cVar = eVar.f7537d0;
        if (cVar != null) {
            cVar.f7536a.j(eVar);
        }
        c cVar2 = this.f7535a;
        if (cVar2 != null) {
            cVar2.f7536a.b(eVar);
        }
        eVar.f7537d0 = cVar2;
    }

    public final int hashCode() {
        return this.f7535a.hashCode();
    }
}
