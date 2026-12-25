package w2;

import com.github.luben.zstd.BuildConfig;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m implements Set, t8.e {
    public final s P;
    public final /* synthetic */ int Q;

    public m(s sVar, int i10) {
        this.Q = i10;
        this.P = sVar;
    }

    private final boolean a(Collection collection) {
        n2.d dVar;
        int i10;
        f j7;
        boolean b10;
        Set K0 = d8.o.K0(collection);
        s sVar = this.P;
        boolean z3 = false;
        do {
            synchronized (q.f9166b) {
                r rVar = sVar.P;
                s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>", rVar);
                r rVar2 = (r) l.h(rVar);
                dVar = rVar2.f9167c;
                i10 = rVar2.f9168d;
            }
            s8.j.c(dVar);
            n2.c builder = dVar.builder();
            Iterator it = sVar.Q.iterator();
            while (((x) it).hasNext()) {
                Map.Entry entry = (Map.Entry) ((x) it).next();
                if (!K0.contains(entry.getKey())) {
                    builder.remove(entry.getKey());
                    z3 = true;
                }
            }
            n2.d build = builder.build();
            if (s8.j.b(build, dVar)) {
                break;
            }
            r rVar3 = sVar.P;
            s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>", rVar3);
            synchronized (l.f9156c) {
                j7 = l.j();
                b10 = s.b(sVar, (r) l.w(rVar3, sVar, j7), i10, build);
            }
            l.n(j7, sVar);
        } while (!b10);
        return z3;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.Q) {
            case 0:
                q.l();
                throw null;
            case BuildConfig.VERSION_CODE /* 1 */:
                q.l();
                throw null;
            default:
                q.l();
                throw null;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.Q) {
            case 0:
                q.l();
                throw null;
            case BuildConfig.VERSION_CODE /* 1 */:
                q.l();
                throw null;
            default:
                q.l();
                throw null;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.P.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.Q) {
            case 0:
                if ((obj instanceof Map.Entry) && (!(obj instanceof t8.a) || (obj instanceof t8.c))) {
                    Map.Entry entry = (Map.Entry) obj;
                    return s8.j.b(this.P.get(entry.getKey()), entry.getValue());
                }
                return false;
            case BuildConfig.VERSION_CODE /* 1 */:
                return this.P.containsKey(obj);
            default:
                return this.P.containsValue(obj);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        switch (this.Q) {
            case 0:
                Collection collection2 = collection;
                if ((collection2 instanceof Collection) && collection2.isEmpty()) {
                    return true;
                }
                Iterator it = collection2.iterator();
                while (it.hasNext()) {
                    if (!contains((Map.Entry) it.next())) {
                        return false;
                    }
                }
                return true;
            case BuildConfig.VERSION_CODE /* 1 */:
                Collection collection3 = collection;
                if ((collection3 instanceof Collection) && collection3.isEmpty()) {
                    return true;
                }
                Iterator it2 = collection3.iterator();
                while (it2.hasNext()) {
                    if (!this.P.containsKey(it2.next())) {
                        return false;
                    }
                }
                return true;
            default:
                Collection collection4 = collection;
                if ((collection4 instanceof Collection) && collection4.isEmpty()) {
                    return true;
                }
                Iterator it3 = collection4.iterator();
                while (it3.hasNext()) {
                    if (!this.P.containsValue(it3.next())) {
                        return false;
                    }
                }
                return true;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.P.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.Q) {
            case 0:
                s sVar = this.P;
                return new x(sVar, ((n2.b) ((d8.f) sVar.e().f9167c).entrySet()).iterator(), 0);
            case BuildConfig.VERSION_CODE /* 1 */:
                s sVar2 = this.P;
                return new x(sVar2, ((n2.b) ((d8.f) sVar2.e().f9167c).entrySet()).iterator(), 1);
            default:
                s sVar3 = this.P;
                return new x(sVar3, ((n2.b) ((d8.f) sVar3.e().f9167c).entrySet()).iterator(), 2);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        Object obj2;
        switch (this.Q) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                if (((obj instanceof t8.a) && !(obj instanceof t8.c)) || this.P.remove(((Map.Entry) obj).getKey()) == null) {
                    return false;
                }
                return true;
            case BuildConfig.VERSION_CODE /* 1 */:
                if (this.P.remove(obj) != null) {
                    return true;
                }
                return false;
            default:
                s sVar = this.P;
                Iterator it = sVar.Q.iterator();
                while (true) {
                    if (((x) it).hasNext()) {
                        obj2 = ((x) it).next();
                        if (s8.j.b(((Map.Entry) obj2).getValue(), obj)) {
                        }
                    } else {
                        obj2 = null;
                    }
                }
                Map.Entry entry = (Map.Entry) obj2;
                if (entry != null) {
                    sVar.remove(entry.getKey());
                    return true;
                }
                return false;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        n2.d dVar;
        int i10;
        f j7;
        boolean b10;
        switch (this.Q) {
            case 0:
                Iterator it = collection.iterator();
                while (true) {
                    boolean z3 = false;
                    while (it.hasNext()) {
                        if (this.P.remove(((Map.Entry) it.next()).getKey()) != null || z3) {
                            z3 = true;
                        }
                    }
                    return z3;
                    break;
                }
                break;
            case BuildConfig.VERSION_CODE /* 1 */:
                Iterator it2 = collection.iterator();
                while (true) {
                    boolean z10 = false;
                    while (it2.hasNext()) {
                        if (this.P.remove(it2.next()) != null || z10) {
                            z10 = true;
                        }
                    }
                    return z10;
                    break;
                }
            default:
                Set K0 = d8.o.K0(collection);
                s sVar = this.P;
                boolean z11 = false;
                do {
                    synchronized (q.f9166b) {
                        r rVar = sVar.P;
                        s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>", rVar);
                        r rVar2 = (r) l.h(rVar);
                        dVar = rVar2.f9167c;
                        i10 = rVar2.f9168d;
                    }
                    s8.j.c(dVar);
                    n2.c builder = dVar.builder();
                    Iterator it3 = sVar.Q.iterator();
                    while (((x) it3).hasNext()) {
                        Map.Entry entry = (Map.Entry) ((x) it3).next();
                        if (K0.contains(entry.getValue())) {
                            builder.remove(entry.getKey());
                            z11 = true;
                        }
                    }
                    n2.d build = builder.build();
                    if (!s8.j.b(build, dVar)) {
                        r rVar3 = sVar.P;
                        s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>", rVar3);
                        synchronized (l.f9156c) {
                            j7 = l.j();
                            b10 = s.b(sVar, (r) l.w(rVar3, sVar, j7), i10, build);
                        }
                        l.n(j7, sVar);
                    }
                    return z11;
                } while (!b10);
                return z11;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        n2.d dVar;
        int i10;
        f j7;
        boolean b10;
        n2.d dVar2;
        int i11;
        f j9;
        boolean b11;
        switch (this.Q) {
            case 0:
                Collection<Map.Entry> collection2 = collection;
                int G = d8.c0.G(d8.p.T(collection2, 10));
                if (G < 16) {
                    G = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(G);
                for (Map.Entry entry : collection2) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
                s sVar = this.P;
                boolean z3 = false;
                do {
                    synchronized (q.f9166b) {
                        r rVar = sVar.P;
                        s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>", rVar);
                        r rVar2 = (r) l.h(rVar);
                        dVar = rVar2.f9167c;
                        i10 = rVar2.f9168d;
                    }
                    s8.j.c(dVar);
                    n2.c builder = dVar.builder();
                    Iterator it = sVar.Q.iterator();
                    while (((x) it).hasNext()) {
                        Map.Entry entry2 = (Map.Entry) ((x) it).next();
                        if (!linkedHashMap.containsKey(entry2.getKey()) || !s8.j.b(linkedHashMap.get(entry2.getKey()), entry2.getValue())) {
                            builder.remove(entry2.getKey());
                            z3 = true;
                        }
                    }
                    n2.d build = builder.build();
                    if (!s8.j.b(build, dVar)) {
                        r rVar3 = sVar.P;
                        s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>", rVar3);
                        synchronized (l.f9156c) {
                            j7 = l.j();
                            b10 = s.b(sVar, (r) l.w(rVar3, sVar, j7), i10, build);
                        }
                        l.n(j7, sVar);
                    }
                    return z3;
                } while (!b10);
                return z3;
            case BuildConfig.VERSION_CODE /* 1 */:
                return a(collection);
            default:
                Set K0 = d8.o.K0(collection);
                s sVar2 = this.P;
                boolean z10 = false;
                do {
                    synchronized (q.f9166b) {
                        r rVar4 = sVar2.P;
                        s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>", rVar4);
                        r rVar5 = (r) l.h(rVar4);
                        dVar2 = rVar5.f9167c;
                        i11 = rVar5.f9168d;
                    }
                    s8.j.c(dVar2);
                    n2.c builder2 = dVar2.builder();
                    Iterator it2 = sVar2.Q.iterator();
                    while (((x) it2).hasNext()) {
                        Map.Entry entry3 = (Map.Entry) ((x) it2).next();
                        if (!K0.contains(entry3.getValue())) {
                            builder2.remove(entry3.getKey());
                            z10 = true;
                        }
                    }
                    n2.d build2 = builder2.build();
                    if (!s8.j.b(build2, dVar2)) {
                        r rVar6 = sVar2.P;
                        s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>", rVar6);
                        synchronized (l.f9156c) {
                            j9 = l.j();
                            b11 = s.b(sVar2, (r) l.w(rVar6, sVar2, j9), i11, build2);
                        }
                        l.n(j9, sVar2);
                    }
                    return z10;
                } while (!b11);
                return z10;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.P.size();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return s8.i.a(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return s8.i.b(this, objArr);
    }
}
