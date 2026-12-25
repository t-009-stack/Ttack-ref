package w2;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class s implements y, Map, t8.d {
    public r P;
    public final m Q;
    public final m R;
    public final m S;

    public s() {
        p2.c cVar = p2.c.R;
        f j7 = l.j();
        r rVar = new r(j7.g(), cVar);
        if (!(j7 instanceof a)) {
            rVar.f9124b = new r(1, cVar);
        }
        this.P = rVar;
        this.Q = new m(this, 0);
        this.R = new m(this, 1);
        this.S = new m(this, 2);
    }

    public static final boolean b(s sVar, r rVar, int i10, n2.d dVar) {
        boolean z3;
        synchronized (q.f9166b) {
            int i11 = rVar.f9168d;
            if (i11 == i10) {
                rVar.f9167c = dVar;
                z3 = true;
                rVar.f9168d = i11 + 1;
            } else {
                z3 = false;
            }
        }
        return z3;
    }

    @Override // w2.y
    public final a0 a() {
        return this.P;
    }

    @Override // java.util.Map
    public final void clear() {
        f j7;
        r rVar = this.P;
        s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>", rVar);
        r rVar2 = (r) l.h(rVar);
        p2.c cVar = p2.c.R;
        if (cVar != rVar2.f9167c) {
            r rVar3 = this.P;
            s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>", rVar3);
            synchronized (l.f9156c) {
                j7 = l.j();
                r rVar4 = (r) l.w(rVar3, this, j7);
                synchronized (q.f9166b) {
                    rVar4.f9167c = cVar;
                    rVar4.f9168d++;
                }
            }
            l.n(j7, this);
        }
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return e().f9167c.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return e().f9167c.containsValue(obj);
    }

    @Override // w2.y
    public final void d(a0 a0Var) {
        s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>", a0Var);
        this.P = (r) a0Var;
    }

    public final r e() {
        r rVar = this.P;
        s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>", rVar);
        return (r) l.t(rVar, this);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return this.Q;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return e().f9167c.get(obj);
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return ((d8.f) e().f9167c).isEmpty();
    }

    @Override // java.util.Map
    public final Set keySet() {
        return this.R;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        n2.d dVar;
        int i10;
        Object put;
        f j7;
        boolean b10;
        do {
            synchronized (q.f9166b) {
                r rVar = this.P;
                s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>", rVar);
                r rVar2 = (r) l.h(rVar);
                dVar = rVar2.f9167c;
                i10 = rVar2.f9168d;
            }
            s8.j.c(dVar);
            p2.e eVar = (p2.e) dVar.builder();
            put = eVar.put(obj, obj2);
            n2.d build = eVar.build();
            if (s8.j.b(build, dVar)) {
                break;
            }
            r rVar3 = this.P;
            s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>", rVar3);
            synchronized (l.f9156c) {
                j7 = l.j();
                b10 = b(this, (r) l.w(rVar3, this, j7), i10, build);
            }
            l.n(j7, this);
        } while (!b10);
        return put;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        n2.d dVar;
        int i10;
        f j7;
        boolean b10;
        do {
            synchronized (q.f9166b) {
                r rVar = this.P;
                s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>", rVar);
                r rVar2 = (r) l.h(rVar);
                dVar = rVar2.f9167c;
                i10 = rVar2.f9168d;
            }
            s8.j.c(dVar);
            p2.e eVar = (p2.e) dVar.builder();
            eVar.putAll(map);
            n2.d build = eVar.build();
            if (!s8.j.b(build, dVar)) {
                r rVar3 = this.P;
                s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>", rVar3);
                synchronized (l.f9156c) {
                    j7 = l.j();
                    b10 = b(this, (r) l.w(rVar3, this, j7), i10, build);
                }
                l.n(j7, this);
            } else {
                return;
            }
        } while (!b10);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        n2.d dVar;
        int i10;
        Object remove;
        f j7;
        boolean b10;
        do {
            synchronized (q.f9166b) {
                r rVar = this.P;
                s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>", rVar);
                r rVar2 = (r) l.h(rVar);
                dVar = rVar2.f9167c;
                i10 = rVar2.f9168d;
            }
            s8.j.c(dVar);
            n2.c builder = dVar.builder();
            remove = builder.remove(obj);
            n2.d build = builder.build();
            if (s8.j.b(build, dVar)) {
                break;
            }
            r rVar3 = this.P;
            s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>", rVar3);
            synchronized (l.f9156c) {
                j7 = l.j();
                b10 = b(this, (r) l.w(rVar3, this, j7), i10, build);
            }
            l.n(j7, this);
        } while (!b10);
        return remove;
    }

    @Override // java.util.Map
    public final int size() {
        d8.f fVar = (d8.f) e().f9167c;
        fVar.getClass();
        return ((p2.c) fVar).Q;
    }

    public final String toString() {
        r rVar = this.P;
        s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>", rVar);
        return "SnapshotStateMap(value=" + ((r) l.h(rVar)).f9167c + ")@" + hashCode();
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.S;
    }
}
