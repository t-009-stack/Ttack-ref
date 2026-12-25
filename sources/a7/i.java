package a7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i implements l {

    /* renamed from: c, reason: collision with root package name */
    public static final l[] f144c = new l[0];

    /* renamed from: a, reason: collision with root package name */
    public Map f145a;

    /* renamed from: b, reason: collision with root package name */
    public l[] f146b;

    @Override // a7.l
    public final n a(b bVar, Map map) {
        c(map);
        return b(bVar);
    }

    public final n b(b bVar) {
        l[] lVarArr = this.f146b;
        if (lVarArr != null) {
            for (l lVar : lVarArr) {
                if (!Thread.currentThread().isInterrupted()) {
                    try {
                        return lVar.a(bVar, this.f145a);
                    } catch (m unused) {
                    }
                } else {
                    throw j.a();
                }
            }
            Map map = this.f145a;
            if (map != null && map.containsKey(d.Z)) {
                e7.b a10 = bVar.a();
                int length = a10.S.length;
                for (int i10 = 0; i10 < length; i10++) {
                    int[] iArr = a10.S;
                    iArr[i10] = ~iArr[i10];
                }
                for (l lVar2 : this.f146b) {
                    if (!Thread.currentThread().isInterrupted()) {
                        try {
                            return lVar2.a(bVar, this.f145a);
                        } catch (m unused2) {
                        }
                    } else {
                        throw j.a();
                    }
                }
            }
        }
        throw j.a();
    }

    public final void c(Map map) {
        boolean z3;
        Collection collection;
        this.f145a = map;
        boolean z10 = false;
        if (map != null && map.containsKey(d.R)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (map == null) {
            collection = null;
        } else {
            collection = (Collection) map.get(d.Q);
        }
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(a.f134d0) || collection.contains(a.f135e0) || collection.contains(a.W) || collection.contains(a.V) || collection.contains(a.Q) || collection.contains(a.R) || collection.contains(a.S) || collection.contains(a.T) || collection.contains(a.X) || collection.contains(a.f132b0) || collection.contains(a.f133c0)) {
                z10 = true;
            }
            if (z10 && !z3) {
                arrayList.add(new m7.g(0, map));
            }
            if (collection.contains(a.f131a0)) {
                arrayList.add(new u7.a());
            }
            if (collection.contains(a.U)) {
                arrayList.add(new h7.a());
            }
            if (collection.contains(a.P)) {
                arrayList.add(new Object());
            }
            if (collection.contains(a.Z)) {
                arrayList.add(new Object());
            }
            if (collection.contains(a.Y)) {
                arrayList.add(new k7.a());
            }
            if (z10 && z3) {
                arrayList.add(new m7.g(0, map));
            }
        }
        if (arrayList.isEmpty()) {
            if (!z3) {
                arrayList.add(new m7.g(0, map));
            }
            arrayList.add(new u7.a());
            arrayList.add(new h7.a());
            arrayList.add(new Object());
            arrayList.add(new Object());
            arrayList.add(new k7.a());
            if (z3) {
                arrayList.add(new m7.g(0, map));
            }
        }
        this.f146b = (l[]) arrayList.toArray(f144c);
    }

    @Override // a7.l
    public final void reset() {
        l[] lVarArr = this.f146b;
        if (lVarArr != null) {
            for (l lVar : lVarArr) {
                lVar.reset();
            }
        }
    }
}
