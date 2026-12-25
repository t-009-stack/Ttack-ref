package h9;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o implements h8.c, j8.d {
    public final h8.c P;
    public final h8.h Q;

    public o(h8.c cVar, h8.h hVar) {
        this.P = cVar;
        this.Q = hVar;
    }

    @Override // j8.d
    public final j8.d f() {
        h8.c cVar = this.P;
        if (cVar instanceof j8.d) {
            return (j8.d) cVar;
        }
        return null;
    }

    @Override // h8.c
    public final h8.h h() {
        return this.Q;
    }

    @Override // h8.c
    public final void q(Object obj) {
        this.P.q(obj);
    }
}
