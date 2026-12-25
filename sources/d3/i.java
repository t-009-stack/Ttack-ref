package d3;

import a8.c1;
import y0.i0;
import y0.p0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final p f2823a;

    /* renamed from: b, reason: collision with root package name */
    public final y3.t f2824b;

    /* renamed from: c, reason: collision with root package name */
    public final i0 f2825c;

    /* renamed from: d, reason: collision with root package name */
    public final i0 f2826d;
    public boolean e;

    public i(p pVar, y3.t tVar) {
        this.f2823a = pVar;
        this.f2824b = tVar;
        i0 i0Var = p0.f9598a;
        this.f2825c = new i0();
        this.f2826d = new i0();
    }

    public final void a() {
        if (!this.e) {
            c1 c1Var = new c1(0, this, i.class, "invalidateNodes", "invalidateNodes()V", 0, 0, 12);
            y0.d0 d0Var = this.f2824b.f9813m1;
            if (d0Var.g(c1Var) < 0) {
                d0Var.a(c1Var);
            }
            this.e = true;
        }
    }
}
