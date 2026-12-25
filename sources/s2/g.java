package s2;

import k2.r1;
import k2.x2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g extends p2.e {
    public h V;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [r2.b, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2, types: [p2.c] */
    @Override // p2.e, n2.c
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final h build() {
        p2.k kVar = this.R;
        h hVar = this.V;
        p2.k kVar2 = hVar.P;
        h hVar2 = hVar;
        if (kVar != kVar2) {
            this.Q = new Object();
            hVar2 = new p2.c(this.R, this.U);
        }
        this.V = hVar2;
        return hVar2;
    }

    @Override // p2.e, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (!(obj instanceof r1)) {
            return false;
        }
        return super.containsKey((r1) obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (!(obj instanceof x2)) {
            return false;
        }
        return super.containsValue((x2) obj);
    }

    @Override // p2.e, java.util.AbstractMap, java.util.Map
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

    @Override // p2.e, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (!(obj instanceof r1)) {
            return null;
        }
        return (x2) super.remove((r1) obj);
    }
}
