package y0;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;
import v3.o1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t implements Map, t8.a {
    public final h0 P;
    public g Q;
    public g R;
    public o1 S;

    public t(h0 h0Var) {
        s8.j.f("parent", h0Var);
        this.P = h0Var;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object compute(Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object computeIfAbsent(Object obj, Function function) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object computeIfPresent(Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return this.P.c(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return this.P.d(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        g gVar = this.Q;
        if (gVar != null) {
            return gVar;
        }
        g gVar2 = new g(this.P, 0);
        this.Q = gVar2;
        return gVar2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && t.class == obj.getClass()) {
            return s8.j.b(this.P, ((t) obj).P);
        }
        return false;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return this.P.g(obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.P.hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.P.i();
    }

    @Override // java.util.Map
    public final Set keySet() {
        g gVar = this.R;
        if (gVar != null) {
            return gVar;
        }
        g gVar2 = new g(this.P, 1);
        this.R = gVar2;
        return gVar2;
    }

    @Override // java.util.Map
    public final Object merge(Object obj, Object obj2, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object putIfAbsent(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final Object replace(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void replaceAll(BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final int size() {
        return this.P.e;
    }

    public final String toString() {
        return this.P.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        o1 o1Var = this.S;
        if (o1Var != null) {
            return o1Var;
        }
        o1 o1Var2 = new o1(this.P);
        this.S = o1Var2;
        return o1Var2;
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
