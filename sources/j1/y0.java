package j1;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class y0 extends x3.w0 {
    public final boolean equals(Object obj) {
        y0 y0Var;
        if (this == obj) {
            return true;
        }
        if (obj instanceof y0) {
            y0Var = (y0) obj;
        } else {
            y0Var = null;
        }
        if (y0Var == null) {
            return false;
        }
        x0 x0Var = x0.P;
        return true;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [j1.z0, y2.q] */
    @Override // x3.w0
    public final y2.q g() {
        x0 x0Var = x0.Q;
        ?? qVar = new y2.q();
        qVar.f5092d0 = x0Var;
        qVar.f5093e0 = true;
        return qVar;
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        z0 z0Var = (z0) qVar;
        z0Var.f5092d0 = x0.Q;
        z0Var.f5093e0 = true;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (x0.Q.hashCode() * 31);
    }
}
