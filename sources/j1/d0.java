package j1;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d0 extends x3.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final c0 f4951a;

    /* renamed from: b, reason: collision with root package name */
    public final float f4952b;

    public d0(c0 c0Var, float f10) {
        this.f4951a = c0Var;
        this.f4952b = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        if (this.f4951a == d0Var.f4951a && this.f4952b == d0Var.f4952b) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [y2.q, j1.e0] */
    @Override // x3.w0
    public final y2.q g() {
        ?? qVar = new y2.q();
        qVar.f4958d0 = this.f4951a;
        qVar.f4959e0 = this.f4952b;
        return qVar;
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        e0 e0Var = (e0) qVar;
        e0Var.f4958d0 = this.f4951a;
        e0Var.f4959e0 = this.f4952b;
    }

    public final int hashCode() {
        return Float.hashCode(this.f4952b) + (this.f4951a.hashCode() * 31);
    }
}
