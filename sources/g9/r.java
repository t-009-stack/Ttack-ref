package g9;

import d9.l0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r implements l0 {
    public final t P;
    public final long Q;
    public final Object R;
    public final d9.k S;

    public r(t tVar, long j7, Object obj, d9.k kVar) {
        this.P = tVar;
        this.Q = j7;
        this.R = obj;
        this.S = kVar;
    }

    @Override // d9.l0
    public final void a() {
        t tVar = this.P;
        synchronized (tVar) {
            if (this.Q < tVar.n()) {
                return;
            }
            Object[] objArr = tVar.W;
            s8.j.c(objArr);
            long j7 = this.Q;
            if (objArr[((int) j7) & (objArr.length - 1)] != this) {
                return;
            }
            u.c(objArr, j7, u.f3932a);
            tVar.h();
        }
    }
}
