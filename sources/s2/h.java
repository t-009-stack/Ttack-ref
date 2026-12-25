package s2;

import k2.o1;
import k2.r1;
import k2.x2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h extends p2.c implements o1 {
    public static final h S = new p2.c(p2.k.e, 0);

    /* JADX WARN: Type inference failed for: r0v0, types: [p2.e, s2.g] */
    @Override // p2.c
    /* renamed from: a */
    public final p2.e builder() {
        ?? eVar = new p2.e(this);
        eVar.V = this;
        return eVar;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [p2.e, n2.c, s2.g] */
    @Override // p2.c, n2.d
    public final n2.c builder() {
        ?? eVar = new p2.e(this);
        eVar.V = this;
        return eVar;
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [p2.c, s2.h] */
    public final h c(r1 r1Var, x2 x2Var) {
        d5.d u10 = this.P.u(r1Var, r1Var.hashCode(), x2Var, 0);
        if (u10 == null) {
            return this;
        }
        return new p2.c((p2.k) u10.f2871c, this.Q + u10.f2870b);
    }

    @Override // p2.c, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (!(obj instanceof r1)) {
            return false;
        }
        return super.containsKey((r1) obj);
    }

    @Override // d8.f, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (!(obj instanceof x2)) {
            return false;
        }
        return super.containsValue((x2) obj);
    }

    @Override // p2.c, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (!(obj instanceof r1)) {
            return null;
        }
        return (x2) super.get((r1) obj);
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof r1)) {
            return obj2;
        }
        return (x2) super.getOrDefault((r1) obj, (x2) obj2);
    }
}
