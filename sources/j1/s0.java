package j1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class s0 extends y2.q implements x3.a2 {

    /* renamed from: d0, reason: collision with root package name */
    public e2 f5050d0;

    /* renamed from: e0, reason: collision with root package name */
    public e2 f5051e0;

    public s0() {
        f0 f0Var = d.f4946c;
        this.f5050d0 = f0Var;
        this.f5051e0 = f0Var;
    }

    @Override // y2.q
    public void G0() {
        x3.l.y(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new r0(this, 1));
        P0();
    }

    @Override // y2.q
    public void H0() {
        this.f5051e0 = this.f5050d0;
        x3.l.A(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new r0(this, 0));
    }

    @Override // y2.q
    public final void I0() {
        this.f5050d0 = d.f4946c;
    }

    public abstract y1 O0(e2 e2Var);

    public void P0() {
        this.f5051e0 = O0(this.f5050d0);
        x3.l.A(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new r0(this, 0));
    }

    @Override // x3.a2
    public final Object l() {
        return "androidx.compose.foundation.layout.ConsumedInsetsProvider";
    }
}
