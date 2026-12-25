package i9;

import d9.z;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class q extends d9.a implements j8.d {
    public final h8.c S;

    public q(h8.c cVar, h8.h hVar) {
        super(hVar, true);
        this.S = cVar;
    }

    @Override // d9.i1
    public final boolean V() {
        return true;
    }

    @Override // j8.d
    public final j8.d f() {
        h8.c cVar = this.S;
        if (cVar instanceof j8.d) {
            return (j8.d) cVar;
        }
        return null;
    }

    @Override // d9.i1
    public void s(Object obj) {
        b.h(f2.f.B(this.S), z.t(obj));
    }

    @Override // d9.i1
    public void x(Object obj) {
        this.S.q(z.t(obj));
    }

    public void m0() {
    }
}
