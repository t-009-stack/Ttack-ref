package f0;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o2 {
    public static final j2 e = j2.Q;

    /* renamed from: f, reason: collision with root package name */
    public static final l2[] f3255f = {l2.T, l2.V, l2.W, l2.Y, l2.Z, l2.S};

    /* renamed from: g, reason: collision with root package name */
    public static final Object f3256g;

    /* renamed from: h, reason: collision with root package name */
    public static final LinkedHashMap f3257h;

    /* renamed from: a, reason: collision with root package name */
    public final n2 f3258a;

    /* renamed from: b, reason: collision with root package name */
    public final l2 f3259b;

    /* renamed from: c, reason: collision with root package name */
    public final j2 f3260c;

    /* renamed from: d, reason: collision with root package name */
    public final int f3261d;

    static {
        Map I = d8.c0.I(new c8.j(n2.Q, 35), new c8.j(n2.R, 256), new c8.j(n2.S, 4101), new c8.j(n2.T, 32), new c8.j(n2.P, 34));
        f3256g = I;
        Set<Map.Entry> entrySet = I.entrySet();
        int G = d8.c0.G(d8.p.T(entrySet, 10));
        if (G < 16) {
            G = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(G);
        for (Map.Entry entry : entrySet) {
            linkedHashMap.put(Integer.valueOf(((Number) entry.getValue()).intValue()), (n2) entry.getKey());
        }
        f3257h = linkedHashMap;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.Map, java.lang.Object] */
    public o2(n2 n2Var, l2 l2Var, j2 j2Var) {
        int i10;
        s8.j.f("configSize", l2Var);
        s8.j.f("streamUseCase", j2Var);
        this.f3258a = n2Var;
        this.f3259b = l2Var;
        this.f3260c = j2Var;
        Integer num = (Integer) f3256g.get(n2Var);
        if (num != null) {
            i10 = num.intValue();
        } else {
            i10 = 0;
        }
        this.f3261d = i10;
    }

    public static final o2 a(n2 n2Var, l2 l2Var) {
        s8.j.f("size", l2Var);
        return a.a.c(n2Var, l2Var, e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o2)) {
            return false;
        }
        o2 o2Var = (o2) obj;
        if (this.f3258a == o2Var.f3258a && this.f3259b == o2Var.f3259b && this.f3260c == o2Var.f3260c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f3260c.hashCode() + ((this.f3259b.hashCode() + (this.f3258a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SurfaceConfig(configType=" + this.f3258a + ", configSize=" + this.f3259b + ", streamUseCase=" + this.f3260c + ')';
    }
}
