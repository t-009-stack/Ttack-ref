package e8;

import d8.l;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b extends d8.g implements RandomAccess, Serializable {
    public Object[] P;
    public final int Q;
    public int R;
    public final b S;
    public final c T;

    public b(Object[] objArr, int i10, int i11, b bVar, c cVar) {
        j.f("backing", objArr);
        j.f("root", cVar);
        this.P = objArr;
        this.Q = i10;
        this.R = i11;
        this.S = bVar;
        this.T = cVar;
        ((AbstractList) this).modCount = c.c(cVar);
    }

    @Override // d8.g
    public final int a() {
        f();
        return this.R;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        g();
        f();
        e(this.Q + this.R, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        j.f("elements", collection);
        g();
        f();
        int size = collection.size();
        d(this.Q + this.R, collection, size);
        return size > 0;
    }

    @Override // d8.g
    public final Object b(int i10) {
        g();
        f();
        int i11 = this.R;
        if (i10 >= 0 && i10 < i11) {
            return h(this.Q + i10);
        }
        throw new IndexOutOfBoundsException(e2.a.g(i10, i11, "index: ", ", size: "));
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        g();
        f();
        i(this.Q, this.R);
    }

    public final void d(int i10, Collection collection, int i11) {
        ((AbstractList) this).modCount++;
        c cVar = this.T;
        b bVar = this.S;
        if (bVar != null) {
            bVar.d(i10, collection, i11);
        } else {
            c cVar2 = c.S;
            cVar.d(i10, collection, i11);
        }
        this.P = cVar.P;
        this.R += i11;
    }

    public final void e(int i10, Object obj) {
        ((AbstractList) this).modCount++;
        c cVar = this.T;
        b bVar = this.S;
        if (bVar != null) {
            bVar.e(i10, obj);
        } else {
            c cVar2 = c.S;
            cVar.e(i10, obj);
        }
        this.P = cVar.P;
        this.R++;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        f();
        if (obj != this) {
            if (obj instanceof List) {
                List list = (List) obj;
                Object[] objArr = this.P;
                int i10 = this.R;
                if (i10 == list.size()) {
                    for (int i11 = 0; i11 < i10; i11++) {
                        if (j.b(objArr[this.Q + i11], list.get(i11))) {
                        }
                    }
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public final void f() {
        if (c.c(this.T) == ((AbstractList) this).modCount) {
        } else {
            throw new ConcurrentModificationException();
        }
    }

    public final void g() {
        if (!this.T.R) {
        } else {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        f();
        int i11 = this.R;
        if (i10 >= 0 && i10 < i11) {
            return this.P[this.Q + i10];
        }
        throw new IndexOutOfBoundsException(e2.a.g(i10, i11, "index: ", ", size: "));
    }

    public final Object h(int i10) {
        Object h6;
        ((AbstractList) this).modCount++;
        b bVar = this.S;
        if (bVar != null) {
            h6 = bVar.h(i10);
        } else {
            c cVar = c.S;
            h6 = this.T.h(i10);
        }
        this.R--;
        return h6;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10;
        f();
        Object[] objArr = this.P;
        int i11 = this.R;
        int i12 = 1;
        for (int i13 = 0; i13 < i11; i13++) {
            Object obj = objArr[this.Q + i13];
            int i14 = i12 * 31;
            if (obj != null) {
                i10 = obj.hashCode();
            } else {
                i10 = 0;
            }
            i12 = i14 + i10;
        }
        return i12;
    }

    public final void i(int i10, int i11) {
        if (i11 > 0) {
            ((AbstractList) this).modCount++;
        }
        b bVar = this.S;
        if (bVar != null) {
            bVar.i(i10, i11);
        } else {
            c cVar = c.S;
            this.T.i(i10, i11);
        }
        this.R -= i11;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        f();
        for (int i10 = 0; i10 < this.R; i10++) {
            if (j.b(this.P[this.Q + i10], obj)) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        f();
        if (this.R == 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final int j(int i10, int i11, Collection collection, boolean z3) {
        int j7;
        b bVar = this.S;
        if (bVar != null) {
            j7 = bVar.j(i10, i11, collection, z3);
        } else {
            c cVar = c.S;
            j7 = this.T.j(i10, i11, collection, z3);
        }
        if (j7 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.R -= j7;
        return j7;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        f();
        for (int i10 = this.R - 1; i10 >= 0; i10--) {
            if (j.b(this.P[this.Q + i10], obj)) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        g();
        f();
        int indexOf = indexOf(obj);
        if (indexOf >= 0) {
            b(indexOf);
        }
        if (indexOf >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        j.f("elements", collection);
        g();
        f();
        if (j(this.Q, this.R, collection, false) <= 0) {
            return false;
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        j.f("elements", collection);
        g();
        f();
        if (j(this.Q, this.R, collection, true) > 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        g();
        f();
        int i11 = this.R;
        if (i10 >= 0 && i10 < i11) {
            Object[] objArr = this.P;
            int i12 = this.Q;
            Object obj2 = objArr[i12 + i10];
            objArr[i12 + i10] = obj;
            return obj2;
        }
        throw new IndexOutOfBoundsException(e2.a.g(i10, i11, "index: ", ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i10, int i11) {
        h0.j.c(i10, i11, this.R);
        return new b(this.P, this.Q + i10, i11 - i10, this, this.T);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        j.f("array", objArr);
        f();
        int length = objArr.length;
        int i10 = this.R;
        int i11 = this.Q;
        if (length < i10) {
            Object[] copyOfRange = Arrays.copyOfRange(this.P, i11, i10 + i11, objArr.getClass());
            j.e("copyOfRange(...)", copyOfRange);
            return copyOfRange;
        }
        l.V(this.P, objArr, 0, i11, i10 + i11);
        int i12 = this.R;
        if (i12 < objArr.length) {
            objArr[i12] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        f();
        return g0.d.b(this.P, this.Q, this.R, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i10) {
        f();
        int i11 = this.R;
        if (i10 >= 0 && i10 <= i11) {
            return new a(this, i10);
        }
        throw new IndexOutOfBoundsException(e2.a.g(i10, i11, "index: ", ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        g();
        f();
        int i11 = this.R;
        if (i10 >= 0 && i10 <= i11) {
            e(this.Q + i10, obj);
            return;
        }
        throw new IndexOutOfBoundsException(e2.a.g(i10, i11, "index: ", ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i10, Collection collection) {
        j.f("elements", collection);
        g();
        f();
        int i11 = this.R;
        if (i10 >= 0 && i10 <= i11) {
            int size = collection.size();
            d(this.Q + i10, collection, size);
            return size > 0;
        }
        throw new IndexOutOfBoundsException(e2.a.g(i10, i11, "index: ", ", size: "));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        f();
        Object[] objArr = this.P;
        int i10 = this.R;
        int i11 = this.Q;
        return l.a0(objArr, i11, i10 + i11);
    }
}
