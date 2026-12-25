package a1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class x0 extends s8.k implements r8.c {
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ r8.a R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(boolean z3, r8.a aVar) {
        super(1);
        this.Q = z3;
        this.R = aVar;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        boolean z3;
        f3.l0 l0Var = (f3.l0) obj;
        if (!this.Q && ((Boolean) this.R.a()).booleanValue()) {
            z3 = true;
        } else {
            z3 = false;
        }
        l0Var.f(z3);
        return c8.a0.f1343a;
    }
}
