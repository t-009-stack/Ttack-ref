package e8;

import d8.l;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c extends d8.g implements RandomAccess, Serializable {
    public static final c S;
    public Object[] P;
    public int Q;
    public boolean R;

    static {
        c cVar = new c(0);
        cVar.R = true;
        S = cVar;
    }

    public c(int i10) {
        if (i10 >= 0) {
            this.P = new Object[i10];
            return;
        }
        throw new IllegalArgumentException("capacity must be non-negative.");
    }

    public static final /* synthetic */ int c(c cVar) {
        return ((AbstractList) cVar).modCount;
    }

    @Override // d8.g
    public final int a() {
        return this.Q;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        f();
        int i10 = this.Q;
        ((AbstractList) this).modCount++;
        g(i10, 1);
        this.P[i10] = obj;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        j.f("elements", collection);
        f();
        int size = collection.size();
        d(this.Q, collection, size);
        return size > 0;
    }

    @Override // d8.g
    public final Object b(int i10) {
        f();
        int i11 = this.Q;
        if (i10 >= 0 && i10 < i11) {
            return h(i10);
        }
        throw new IndexOutOfBoundsException(e2.a.g(i10, i11, "index: ", ", size: "));
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        f();
        i(0, this.Q);
    }

    public final void d(int i10, Collection collection, int i11) {
        ((AbstractList) this).modCount++;
        g(i10, i11);
        Iterator it = collection.iterator();
        for (int i12 = 0; i12 < i11; i12++) {
            this.P[i10 + i12] = it.next();
        }
    }

    public final void e(int i10, Object obj) {
        ((AbstractList) this).modCount++;
        g(i10, 1);
        this.P[i10] = obj;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof List) {
                List list = (List) obj;
                Object[] objArr = this.P;
                int i10 = this.Q;
                if (i10 == list.size()) {
                    for (int i11 = 0; i11 < i10; i11++) {
                        if (j.b(objArr[i11], list.get(i11))) {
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
        if (!this.R) {
        } else {
            throw new UnsupportedOperationException();
        }
    }

    public final void g(int i10, int i11) {
        int i12 = this.Q + i11;
        if (i12 >= 0) {
            Object[] objArr = this.P;
            if (i12 > objArr.length) {
                int length = objArr.length;
                int i13 = length + (length >> 1);
                if (i13 - i12 < 0) {
                    i13 = i12;
                }
                if (i13 - 2147483639 > 0) {
                    if (i12 > 2147483639) {
                        i13 = Integer.MAX_VALUE;
                    } else {
                        i13 = 2147483639;
                    }
                }
                Object[] copyOf = Arrays.copyOf(objArr, i13);
                j.e("copyOf(...)", copyOf);
                this.P = copyOf;
            }
            Object[] objArr2 = this.P;
            l.V(objArr2, objArr2, i10 + i11, i10, this.Q);
            this.Q += i11;
            return;
        }
        throw new OutOfMemoryError();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        int i11 = this.Q;
        if (i10 >= 0 && i10 < i11) {
            return this.P[i10];
        }
        throw new IndexOutOfBoundsException(e2.a.g(i10, i11, "index: ", ", size: "));
    }

    public final Object h(int i10) {
        ((AbstractList) this).modCount++;
        Object[] objArr = this.P;
        Object obj = objArr[i10];
        l.V(objArr, objArr, i10, i10 + 1, this.Q);
        Object[] objArr2 = this.P;
        int i11 = this.Q - 1;
        j.f("<this>", objArr2);
        objArr2[i11] = null;
        this.Q--;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10;
        Object[] objArr = this.P;
        int i11 = this.Q;
        int i12 = 1;
        for (int i13 = 0; i13 < i11; i13++) {
            Object obj = objArr[i13];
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
        Object[] objArr = this.P;
        l.V(objArr, objArr, i10, i10 + i11, this.Q);
        Object[] objArr2 = this.P;
        int i12 = this.Q;
        g0.d.E(objArr2, i12 - i11, i12);
        this.Q -= i11;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        for (int i10 = 0; i10 < this.Q; i10++) {
            if (j.b(this.P[i10], obj)) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        if (this.Q == 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final int j(int i10, int i11, Collection collection, boolean z3) {
        int i12 = 0;
        int i13 = 0;
        while (i12 < i11) {
            int i14 = i10 + i12;
            if (collection.contains(this.P[i14]) == z3) {
                Object[] objArr = this.P;
                i12++;
                objArr[i13 + i10] = objArr[i14];
                i13++;
            } else {
                i12++;
            }
        }
        int i15 = i11 - i13;
        Object[] objArr2 = this.P;
        l.V(objArr2, objArr2, i10 + i13, i11 + i10, this.Q);
        Object[] objArr3 = this.P;
        int i16 = this.Q;
        g0.d.E(objArr3, i16 - i15, i16);
        if (i15 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.Q -= i15;
        return i15;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        for (int i10 = this.Q - 1; i10 >= 0; i10--) {
            if (j.b(this.P[i10], obj)) {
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
        f();
        if (j(0, this.Q, collection, false) <= 0) {
            return false;
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        j.f("elements", collection);
        f();
        if (j(0, this.Q, collection, true) <= 0) {
            return false;
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        f();
        int i11 = this.Q;
        if (i10 >= 0 && i10 < i11) {
            Object[] objArr = this.P;
            Object obj2 = objArr[i10];
            objArr[i10] = obj;
            return obj2;
        }
        throw new IndexOutOfBoundsException(e2.a.g(i10, i11, "index: ", ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i10, int i11) {
        h0.j.c(i10, i11, this.Q);
        return new b(this.P, i10, i11 - i10, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        j.f("array", objArr);
        int length = objArr.length;
        int i10 = this.Q;
        if (length < i10) {
            Object[] copyOfRange = Arrays.copyOfRange(this.P, 0, i10, objArr.getClass());
            j.e("copyOfRange(...)", copyOfRange);
            return copyOfRange;
        }
        l.V(this.P, objArr, 0, 0, i10);
        int i11 = this.Q;
        if (i11 < objArr.length) {
            objArr[i11] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return g0.d.b(this.P, 0, this.Q, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i10) {
        int i11 = this.Q;
        if (i10 >= 0 && i10 <= i11) {
            return new a(this, i10);
        }
        throw new IndexOutOfBoundsException(e2.a.g(i10, i11, "index: ", ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i10, Collection collection) {
        j.f("elements", collection);
        f();
        int i11 = this.Q;
        if (i10 >= 0 && i10 <= i11) {
            int size = collection.size();
            d(i10, collection, size);
            return size > 0;
        }
        throw new IndexOutOfBoundsException(e2.a.g(i10, i11, "index: ", ", size: "));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        f();
        int i11 = this.Q;
        if (i10 >= 0 && i10 <= i11) {
            ((AbstractList) this).modCount++;
            g(i10, 1);
            this.P[i10] = obj;
            return;
        }
        throw new IndexOutOfBoundsException(e2.a.g(i10, i11, "index: ", ", size: "));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return l.a0(this.P, 0, this.Q);
    }
}
