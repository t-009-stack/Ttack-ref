package p2;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class e extends AbstractMap implements n2.c, Map, t8.d {
    public c P;
    public r2.b Q = new Object();
    public k R;
    public Object S;
    public int T;
    public int U;

    /* JADX WARN: Type inference failed for: r0v0, types: [r2.b, java.lang.Object] */
    public e(c cVar) {
        this.P = cVar;
        this.R = cVar.P;
        this.U = cVar.Q;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [r2.b, java.lang.Object] */
    @Override // n2.c
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public c build() {
        k kVar = this.R;
        c cVar = this.P;
        if (kVar != cVar.P) {
            this.Q = new Object();
            cVar = new c(this.R, this.U);
        }
        this.P = cVar;
        return cVar;
    }

    public final void b(int i10) {
        this.U = i10;
        this.T++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.R = k.e;
        b(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        int i10;
        k kVar = this.R;
        if (obj != null) {
            i10 = obj.hashCode();
        } else {
            i10 = 0;
        }
        return kVar.d(i10, obj, 0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new g(0, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        int i10;
        k kVar = this.R;
        if (obj != null) {
            i10 = obj.hashCode();
        } else {
            i10 = 0;
        }
        return kVar.g(i10, obj, 0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return new g(1, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        int i10;
        this.S = null;
        k kVar = this.R;
        if (obj != null) {
            i10 = obj.hashCode();
        } else {
            i10 = 0;
        }
        this.R = kVar.l(i10, obj, obj2, 0, this);
        return this.S;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [r2.a, java.lang.Object] */
    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        c cVar;
        e eVar;
        c cVar2 = null;
        if (map instanceof c) {
            cVar = (c) map;
        } else {
            cVar = null;
        }
        if (cVar == null) {
            if (map instanceof e) {
                eVar = (e) map;
            } else {
                eVar = null;
            }
            if (eVar != null) {
                cVar2 = eVar.build();
            }
        } else {
            cVar2 = cVar;
        }
        if (cVar2 != null) {
            ?? obj = new Object();
            obj.f7868a = 0;
            int i10 = this.U;
            k kVar = this.R;
            k kVar2 = cVar2.P;
            s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>", kVar2);
            this.R = kVar.m(kVar2, 0, obj, this);
            int i11 = (cVar2.Q + i10) - obj.f7868a;
            if (i10 != i11) {
                b(i11);
                return;
            }
            return;
        }
        super.putAll(map);
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int i10 = this.U;
        k o10 = this.R.o(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (o10 == null) {
            o10 = k.e;
        }
        this.R = o10;
        return i10 != this.U;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.U;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        return new e8.i(1, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        this.S = null;
        k n9 = this.R.n(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (n9 == null) {
            n9 = k.e;
        }
        this.R = n9;
        return this.S;
    }
}
