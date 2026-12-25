package s;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class q0 implements z4.j {
    public final /* synthetic */ t0 P;

    public /* synthetic */ q0(t0 t0Var) {
        this.P = t0Var;
    }

    public void a() {
        t0 t0Var = this.P;
        synchronized (t0Var.f8237a) {
            try {
                if (t0Var.f8245j == 8) {
                    t0Var.k(t0Var.f8241f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // z4.j
    public Object b(z4.i iVar) {
        boolean z3;
        String str;
        t0 t0Var = this.P;
        synchronized (t0Var.f8237a) {
            if (t0Var.f8247l == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            f2.c.m("Release completer expected to be null", z3);
            t0Var.f8247l = iVar;
            str = "Release[session=" + t0Var + "]";
        }
        return str;
    }
}
