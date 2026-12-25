package c3;

import v3.t0;
import x3.w0;
import y2.q;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m extends w0 {

    /* renamed from: a, reason: collision with root package name */
    public final j3.b f1319a;

    /* renamed from: b, reason: collision with root package name */
    public final y2.e f1320b;

    /* renamed from: c, reason: collision with root package name */
    public final t0 f1321c;

    /* renamed from: d, reason: collision with root package name */
    public final float f1322d;
    public final f3.m e;

    public m(j3.b bVar, y2.e eVar, t0 t0Var, float f10, f3.m mVar) {
        this.f1319a = bVar;
        this.f1320b = eVar;
        this.f1321c = t0Var;
        this.f1322d = f10;
        this.e = mVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof m) {
                m mVar = (m) obj;
                if (!s8.j.b(this.f1319a, mVar.f1319a) || !s8.j.b(this.f1320b, mVar.f1320b) || !s8.j.b(this.f1321c, mVar.f1321c) || Float.compare(this.f1322d, mVar.f1322d) != 0 || !s8.j.b(this.e, mVar.e)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [y2.q, c3.n] */
    @Override // x3.w0
    public final q g() {
        ?? qVar = new q();
        qVar.f1323d0 = this.f1319a;
        qVar.f1324e0 = true;
        qVar.f1325f0 = this.f1320b;
        qVar.f1326g0 = this.f1321c;
        qVar.f1327h0 = this.f1322d;
        qVar.f1328i0 = this.e;
        return qVar;
    }

    @Override // x3.w0
    public final void h(q qVar) {
        boolean z3;
        n nVar = (n) qVar;
        boolean z10 = nVar.f1324e0;
        j3.b bVar = this.f1319a;
        if (z10 && e3.e.a(nVar.f1323d0.d(), bVar.d())) {
            z3 = false;
        } else {
            z3 = true;
        }
        nVar.f1323d0 = bVar;
        nVar.f1324e0 = true;
        nVar.f1325f0 = this.f1320b;
        nVar.f1326g0 = this.f1321c;
        nVar.f1327h0 = this.f1322d;
        nVar.f1328i0 = this.e;
        if (z3) {
            x3.l.l(nVar);
        }
        x3.l.k(nVar);
    }

    public final int hashCode() {
        int hashCode;
        int b10 = a1.a.b(this.f1322d, (this.f1321c.hashCode() + ((this.f1320b.hashCode() + a1.a.f(this.f1319a.hashCode() * 31, 31, true)) * 31)) * 31, 31);
        f3.m mVar = this.e;
        if (mVar == null) {
            hashCode = 0;
        } else {
            hashCode = mVar.hashCode();
        }
        return b10 + hashCode;
    }

    public final String toString() {
        return "PainterElement(painter=" + this.f1319a + ", sizeToIntrinsics=true, alignment=" + this.f1320b + ", contentScale=" + this.f1321c + ", alpha=" + this.f1322d + ", colorFilter=" + this.e + ')';
    }
}
