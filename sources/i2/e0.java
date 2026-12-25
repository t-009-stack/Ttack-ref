package i2;

import f1.n1;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e0<T> extends x3.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final o f4578a;

    /* renamed from: b, reason: collision with root package name */
    public final r8.e f4579b;

    public e0(o oVar, r8.e eVar) {
        n1 n1Var = n1.P;
        this.f4578a = oVar;
        this.f4579b = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e0) {
            e0 e0Var = (e0) obj;
            if (!s8.j.b(this.f4578a, e0Var.f4578a) || this.f4579b != e0Var.f4579b) {
                return false;
            }
            n1 n1Var = n1.P;
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [i2.f0, y2.q] */
    @Override // x3.w0
    public final y2.q g() {
        n1 n1Var = n1.P;
        ?? qVar = new y2.q();
        qVar.f4580d0 = this.f4578a;
        qVar.f4581e0 = this.f4579b;
        qVar.f4582f0 = n1Var;
        return qVar;
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        f0 f0Var = (f0) qVar;
        f0Var.f4580d0 = this.f4578a;
        f0Var.f4581e0 = this.f4579b;
        f0Var.f4582f0 = n1.P;
    }

    public final int hashCode() {
        return n1.P.hashCode() + ((this.f4579b.hashCode() + (this.f4578a.hashCode() * 31)) * 31);
    }
}
