package y0;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k0 implements t8.e, Set, t8.a {
    public final i0 P;
    public final i0 Q;

    public k0(i0 i0Var) {
        this.P = i0Var;
        this.Q = i0Var;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        return this.Q.a(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        s8.j.f("elements", collection);
        i0 i0Var = this.Q;
        int i10 = i0Var.f9579d;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            i0Var.j(it.next());
        }
        if (i10 != i0Var.f9579d) {
            return true;
        }
        return false;
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.Q.b();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.P.c(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        s8.j.f("elements", collection);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!this.P.c(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && k0.class == obj.getClass()) {
            return s8.j.b(this.P, ((k0) obj).P);
        }
        return false;
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        return this.P.hashCode();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.P.g();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new q2.c(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        return this.Q.l(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        s8.j.f("elements", collection);
        i0 i0Var = this.Q;
        i0Var.getClass();
        int i10 = i0Var.f9579d;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            i0Var.i(it.next());
        }
        if (i10 != i0Var.f9579d) {
            return true;
        }
        return false;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        s8.j.f("elements", collection);
        i0 i0Var = this.Q;
        i0Var.getClass();
        Object[] objArr = i0Var.f9577b;
        int i10 = i0Var.f9579d;
        long[] jArr = i0Var.f9576a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i11 = 0;
            while (true) {
                long j7 = jArr[i11];
                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                    for (int i13 = 0; i13 < i12; i13++) {
                        if ((255 & j7) < 128) {
                            int i14 = (i11 << 3) + i13;
                            if (!d8.o.d0(collection, objArr[i14])) {
                                i0Var.m(i14);
                            }
                        }
                        j7 >>= 8;
                    }
                    if (i12 != 8) {
                        break;
                    }
                }
                if (i11 == length) {
                    break;
                }
                i11++;
            }
        }
        if (i10 == i0Var.f9579d) {
            return false;
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.P.f9579d;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return s8.i.a(this);
    }

    public final String toString() {
        return this.P.toString();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        s8.j.f("array", objArr);
        return s8.i.b(this, objArr);
    }
}
