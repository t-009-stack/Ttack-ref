package x2;

import java.util.List;
import k2.r;
import l2.k0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d implements k0, h8.f {
    public static final t6.e Q = new t6.e(18);
    public final r P;

    public d(r rVar) {
        this.P = rVar;
    }

    @Override // h8.h
    public final /* bridge */ h8.f C(h8.g gVar) {
        return f2.f.m(this, gVar);
    }

    @Override // h8.h
    public final /* bridge */ h8.h G(h8.h hVar) {
        return f2.f.H(this, hVar);
    }

    @Override // l2.k0
    public final List f(Integer num) {
        return this.P.J();
    }

    @Override // h8.f
    public final h8.g getKey() {
        return Q;
    }

    @Override // h8.h
    public final /* bridge */ h8.h l(h8.g gVar) {
        return f2.f.D(this, gVar);
    }

    @Override // h8.h
    public final Object n(Object obj, r8.e eVar) {
        return eVar.e(obj, this);
    }
}
