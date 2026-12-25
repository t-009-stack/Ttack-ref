package q9;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h0 extends a {

    /* renamed from: a, reason: collision with root package name */
    public final m9.a f7736a;

    /* renamed from: b, reason: collision with root package name */
    public final m9.a f7737b;

    /* renamed from: c, reason: collision with root package name */
    public final g0 f7738c;

    public h0(m9.a aVar, m9.a aVar2) {
        s8.j.f("vSerializer", aVar2);
        this.f7736a = aVar;
        this.f7737b = aVar2;
        this.f7738c = new g0(aVar.d(), aVar2.d());
    }

    @Override // m9.a
    public final void a(s9.o oVar, Object obj) {
        h(obj);
        g0 g0Var = this.f7738c;
        s8.j.f("descriptor", g0Var);
        s9.o a10 = oVar.a(g0Var);
        Iterator g5 = g(obj);
        int i10 = 0;
        while (g5.hasNext()) {
            Map.Entry entry = (Map.Entry) g5.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i11 = i10 + 1;
            a10.r(g0Var, i10, this.f7736a, key);
            i10 += 2;
            a10.r(g0Var, i11, this.f7737b, value);
        }
        a10.w(g0Var);
    }

    @Override // m9.a
    public final o9.e d() {
        return this.f7738c;
    }

    @Override // q9.a
    public final Object e() {
        return new LinkedHashMap();
    }

    @Override // q9.a
    public final int f(Object obj) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
        s8.j.f("<this>", linkedHashMap);
        return linkedHashMap.size() * 2;
    }

    @Override // q9.a
    public final Iterator g(Object obj) {
        Map map = (Map) obj;
        s8.j.f("<this>", map);
        return map.entrySet().iterator();
    }

    @Override // q9.a
    public final int h(Object obj) {
        Map map = (Map) obj;
        s8.j.f("<this>", map);
        return map.size();
    }

    @Override // q9.a
    public final void j(p9.a aVar, int i10, Object obj) {
        Object l10;
        Map map = (Map) obj;
        s8.j.f("builder", map);
        m9.a aVar2 = this.f7736a;
        g0 g0Var = this.f7738c;
        Object l11 = aVar.l(g0Var, i10, aVar2, null);
        int x10 = aVar.x(g0Var);
        if (x10 == i10 + 1) {
            boolean containsKey = map.containsKey(l11);
            m9.a aVar3 = this.f7737b;
            if (containsKey && !(aVar3.d().c() instanceof o9.d)) {
                l10 = aVar.l(g0Var, x10, aVar3, d8.c0.E(l11, map));
            } else {
                l10 = aVar.l(g0Var, x10, aVar3, null);
            }
            map.put(l11, l10);
            return;
        }
        throw new IllegalArgumentException(e2.a.g(i10, x10, "Value must follow key in a map, index for key: ", ", returned index for value: ").toString());
    }

    @Override // q9.a
    public final Object k(Object obj) {
        s8.j.f("<this>", null);
        return new LinkedHashMap((Map) null);
    }

    @Override // q9.a
    public final Object l(Object obj) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) obj;
        s8.j.f("<this>", linkedHashMap);
        return linkedHashMap;
    }
}
