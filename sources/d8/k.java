package d8;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k extends g {
    public static final Object[] S = new Object[0];
    public int P;
    public Object[] Q;
    public int R;

    public k() {
        this.Q = S;
    }

    @Override // d8.g
    public final int a() {
        return this.R;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        int i12 = this.R;
        if (i10 < 0 || i10 > i12) {
            throw new IndexOutOfBoundsException(e2.a.g(i10, i12, "index: ", ", size: "));
        }
        if (i10 == i12) {
            addLast(obj);
            return;
        }
        if (i10 == 0) {
            addFirst(obj);
            return;
        }
        j();
        d(this.R + 1);
        int i13 = i(this.P + i10);
        int i14 = this.R;
        if (i10 < ((i14 + 1) >> 1)) {
            if (i13 == 0) {
                Object[] objArr = this.Q;
                s8.j.f("<this>", objArr);
                i13 = objArr.length;
            }
            int i15 = i13 - 1;
            int i16 = this.P;
            if (i16 == 0) {
                Object[] objArr2 = this.Q;
                s8.j.f("<this>", objArr2);
                i11 = objArr2.length - 1;
            } else {
                i11 = i16 - 1;
            }
            int i17 = this.P;
            if (i15 >= i17) {
                Object[] objArr3 = this.Q;
                objArr3[i11] = objArr3[i17];
                l.V(objArr3, objArr3, i17, i17 + 1, i15 + 1);
            } else {
                Object[] objArr4 = this.Q;
                l.V(objArr4, objArr4, i17 - 1, i17, objArr4.length);
                Object[] objArr5 = this.Q;
                objArr5[objArr5.length - 1] = objArr5[0];
                l.V(objArr5, objArr5, 0, 1, i15 + 1);
            }
            this.Q[i15] = obj;
            this.P = i11;
        } else {
            int i18 = i(i14 + this.P);
            if (i13 < i18) {
                Object[] objArr6 = this.Q;
                l.V(objArr6, objArr6, i13 + 1, i13, i18);
            } else {
                Object[] objArr7 = this.Q;
                l.V(objArr7, objArr7, 1, 0, i18);
                Object[] objArr8 = this.Q;
                objArr8[0] = objArr8[objArr8.length - 1];
                l.V(objArr8, objArr8, i13 + 1, i13, objArr8.length - 1);
            }
            this.Q[i13] = obj;
        }
        this.R++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i10, Collection collection) {
        s8.j.f("elements", collection);
        int i11 = this.R;
        if (i10 >= 0 && i10 <= i11) {
            if (collection.isEmpty()) {
                return false;
            }
            if (i10 == this.R) {
                return addAll(collection);
            }
            j();
            d(collection.size() + this.R);
            int i12 = i(this.R + this.P);
            int i13 = i(this.P + i10);
            int size = collection.size();
            if (i10 < ((this.R + 1) >> 1)) {
                int i14 = this.P;
                int i15 = i14 - size;
                if (i13 < i14) {
                    Object[] objArr = this.Q;
                    l.V(objArr, objArr, i15, i14, objArr.length);
                    if (size >= i13) {
                        Object[] objArr2 = this.Q;
                        l.V(objArr2, objArr2, objArr2.length - size, 0, i13);
                    } else {
                        Object[] objArr3 = this.Q;
                        l.V(objArr3, objArr3, objArr3.length - size, 0, size);
                        Object[] objArr4 = this.Q;
                        l.V(objArr4, objArr4, 0, size, i13);
                    }
                } else if (i15 >= 0) {
                    Object[] objArr5 = this.Q;
                    l.V(objArr5, objArr5, i15, i14, i13);
                } else {
                    Object[] objArr6 = this.Q;
                    i15 += objArr6.length;
                    int i16 = i13 - i14;
                    int length = objArr6.length - i15;
                    if (length >= i16) {
                        l.V(objArr6, objArr6, i15, i14, i13);
                    } else {
                        l.V(objArr6, objArr6, i15, i14, i14 + length);
                        Object[] objArr7 = this.Q;
                        l.V(objArr7, objArr7, 0, this.P + length, i13);
                    }
                }
                this.P = i15;
                c(g(i13 - size), collection);
                return true;
            }
            int i17 = i13 + size;
            if (i13 < i12) {
                int i18 = size + i12;
                Object[] objArr8 = this.Q;
                if (i18 <= objArr8.length) {
                    l.V(objArr8, objArr8, i17, i13, i12);
                } else if (i17 >= objArr8.length) {
                    l.V(objArr8, objArr8, i17 - objArr8.length, i13, i12);
                } else {
                    int length2 = i12 - (i18 - objArr8.length);
                    l.V(objArr8, objArr8, 0, length2, i12);
                    Object[] objArr9 = this.Q;
                    l.V(objArr9, objArr9, i17, i13, length2);
                }
            } else {
                Object[] objArr10 = this.Q;
                l.V(objArr10, objArr10, size, 0, i12);
                Object[] objArr11 = this.Q;
                if (i17 >= objArr11.length) {
                    l.V(objArr11, objArr11, i17 - objArr11.length, i13, objArr11.length);
                } else {
                    l.V(objArr11, objArr11, 0, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.Q;
                    l.V(objArr12, objArr12, i17, i13, objArr12.length - size);
                }
            }
            c(i13, collection);
            return true;
        }
        throw new IndexOutOfBoundsException(e2.a.g(i10, i11, "index: ", ", size: "));
    }

    public final void addFirst(Object obj) {
        j();
        d(this.R + 1);
        int i10 = this.P;
        if (i10 == 0) {
            Object[] objArr = this.Q;
            s8.j.f("<this>", objArr);
            i10 = objArr.length;
        }
        int i11 = i10 - 1;
        this.P = i11;
        this.Q[i11] = obj;
        this.R++;
    }

    public final void addLast(Object obj) {
        j();
        d(a() + 1);
        this.Q[i(a() + this.P)] = obj;
        this.R = a() + 1;
    }

    @Override // d8.g
    public final Object b(int i10) {
        int i11 = this.R;
        if (i10 >= 0 && i10 < i11) {
            if (i10 == z.c.v(this)) {
                return removeLast();
            }
            if (i10 == 0) {
                return removeFirst();
            }
            j();
            int i12 = i(this.P + i10);
            Object[] objArr = this.Q;
            Object obj = objArr[i12];
            if (i10 < (this.R >> 1)) {
                int i13 = this.P;
                if (i12 >= i13) {
                    l.V(objArr, objArr, i13 + 1, i13, i12);
                } else {
                    l.V(objArr, objArr, 1, 0, i12);
                    Object[] objArr2 = this.Q;
                    objArr2[0] = objArr2[objArr2.length - 1];
                    int i14 = this.P;
                    l.V(objArr2, objArr2, i14 + 1, i14, objArr2.length - 1);
                }
                Object[] objArr3 = this.Q;
                int i15 = this.P;
                objArr3[i15] = null;
                this.P = e(i15);
            } else {
                int i16 = i(z.c.v(this) + this.P);
                if (i12 <= i16) {
                    Object[] objArr4 = this.Q;
                    l.V(objArr4, objArr4, i12, i12 + 1, i16 + 1);
                } else {
                    Object[] objArr5 = this.Q;
                    l.V(objArr5, objArr5, i12, i12 + 1, objArr5.length);
                    Object[] objArr6 = this.Q;
                    objArr6[objArr6.length - 1] = objArr6[0];
                    l.V(objArr6, objArr6, 0, 1, i16 + 1);
                }
                this.Q[i16] = null;
            }
            this.R--;
            return obj;
        }
        throw new IndexOutOfBoundsException(e2.a.g(i10, i11, "index: ", ", size: "));
    }

    public final void c(int i10, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.Q.length;
        while (i10 < length && it.hasNext()) {
            this.Q[i10] = it.next();
            i10++;
        }
        int i11 = this.P;
        for (int i12 = 0; i12 < i11 && it.hasNext(); i12++) {
            this.Q[i12] = it.next();
        }
        this.R = collection.size() + this.R;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            j();
            h(this.P, i(a() + this.P));
        }
        this.P = 0;
        this.R = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (indexOf(obj) != -1) {
            return true;
        }
        return false;
    }

    public final void d(int i10) {
        if (i10 >= 0) {
            Object[] objArr = this.Q;
            if (i10 <= objArr.length) {
                return;
            }
            if (objArr == S) {
                if (i10 < 10) {
                    i10 = 10;
                }
                this.Q = new Object[i10];
                return;
            }
            int length = objArr.length;
            int i11 = length + (length >> 1);
            if (i11 - i10 < 0) {
                i11 = i10;
            }
            if (i11 - 2147483639 > 0) {
                if (i10 > 2147483639) {
                    i11 = Integer.MAX_VALUE;
                } else {
                    i11 = 2147483639;
                }
            }
            Object[] objArr2 = new Object[i11];
            l.V(objArr, objArr2, 0, this.P, objArr.length);
            Object[] objArr3 = this.Q;
            int length2 = objArr3.length;
            int i12 = this.P;
            l.V(objArr3, objArr2, length2 - i12, 0, i12);
            this.P = 0;
            this.Q = objArr2;
            return;
        }
        throw new IllegalStateException("Deque is too big.");
    }

    public final int e(int i10) {
        s8.j.f("<this>", this.Q);
        if (i10 == r1.length - 1) {
            return 0;
        }
        return i10 + 1;
    }

    public final Object f() {
        if (isEmpty()) {
            return null;
        }
        return this.Q[i(z.c.v(this) + this.P)];
    }

    public final Object first() {
        if (!isEmpty()) {
            return this.Q[this.P];
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    public final int g(int i10) {
        if (i10 < 0) {
            return i10 + this.Q.length;
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        int a10 = a();
        if (i10 >= 0 && i10 < a10) {
            return this.Q[i(this.P + i10)];
        }
        throw new IndexOutOfBoundsException(e2.a.g(i10, a10, "index: ", ", size: "));
    }

    public final void h(int i10, int i11) {
        if (i10 < i11) {
            l.b0(this.Q, i10, i11);
            return;
        }
        Object[] objArr = this.Q;
        l.b0(objArr, i10, objArr.length);
        l.b0(this.Q, 0, i11);
    }

    public final int i(int i10) {
        Object[] objArr = this.Q;
        if (i10 >= objArr.length) {
            return i10 - objArr.length;
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i10;
        int i11 = i(a() + this.P);
        int i12 = this.P;
        if (i12 < i11) {
            while (i12 < i11) {
                if (s8.j.b(obj, this.Q[i12])) {
                    i10 = this.P;
                } else {
                    i12++;
                }
            }
            return -1;
        }
        if (!isEmpty() && (i12 = this.P) >= i11) {
            int length = this.Q.length;
            while (true) {
                if (i12 < length) {
                    if (s8.j.b(obj, this.Q[i12])) {
                        i10 = this.P;
                        break;
                    }
                    i12++;
                } else {
                    for (int i13 = 0; i13 < i11; i13++) {
                        if (s8.j.b(obj, this.Q[i13])) {
                            i12 = i13 + this.Q.length;
                            i10 = this.P;
                        }
                    }
                    return -1;
                }
            }
        } else {
            return -1;
        }
        return i12 - i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        if (a() == 0) {
            return true;
        }
        return false;
    }

    public final void j() {
        ((AbstractList) this).modCount++;
    }

    public final Object last() {
        if (!isEmpty()) {
            return this.Q[i(z.c.v(this) + this.P)];
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i10;
        int i11 = i(this.R + this.P);
        int i12 = this.P;
        if (i12 < i11) {
            length = i11 - 1;
            if (i12 <= length) {
                while (!s8.j.b(obj, this.Q[length])) {
                    if (length != i12) {
                        length--;
                    }
                }
                i10 = this.P;
                return length - i10;
            }
            return -1;
        }
        if (!isEmpty() && this.P >= i11) {
            int i13 = i11 - 1;
            while (true) {
                if (-1 < i13) {
                    if (s8.j.b(obj, this.Q[i13])) {
                        length = i13 + this.Q.length;
                        i10 = this.P;
                        break;
                    }
                    i13--;
                } else {
                    Object[] objArr = this.Q;
                    s8.j.f("<this>", objArr);
                    length = objArr.length - 1;
                    int i14 = this.P;
                    if (i14 <= length) {
                        while (!s8.j.b(obj, this.Q[length])) {
                            if (length != i14) {
                                length--;
                            }
                        }
                        i10 = this.P;
                    }
                }
            }
            return length - i10;
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf == -1) {
            return false;
        }
        b(indexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int i10;
        s8.j.f("elements", collection);
        boolean z3 = false;
        z3 = false;
        z3 = false;
        if (!isEmpty() && this.Q.length != 0) {
            int i11 = i(this.R + this.P);
            int i12 = this.P;
            if (i12 < i11) {
                i10 = i12;
                while (i12 < i11) {
                    Object obj = this.Q[i12];
                    if (!collection.contains(obj)) {
                        this.Q[i10] = obj;
                        i10++;
                    } else {
                        z3 = true;
                    }
                    i12++;
                }
                l.b0(this.Q, i10, i11);
            } else {
                int length = this.Q.length;
                boolean z10 = false;
                int i13 = i12;
                while (i12 < length) {
                    Object[] objArr = this.Q;
                    Object obj2 = objArr[i12];
                    objArr[i12] = null;
                    if (!collection.contains(obj2)) {
                        this.Q[i13] = obj2;
                        i13++;
                    } else {
                        z10 = true;
                    }
                    i12++;
                }
                i10 = i(i13);
                for (int i14 = 0; i14 < i11; i14++) {
                    Object[] objArr2 = this.Q;
                    Object obj3 = objArr2[i14];
                    objArr2[i14] = null;
                    if (!collection.contains(obj3)) {
                        this.Q[i10] = obj3;
                        i10 = e(i10);
                    } else {
                        z10 = true;
                    }
                }
                z3 = z10;
            }
            if (z3) {
                j();
                this.R = g(i10 - this.P);
            }
        }
        return z3;
    }

    public final Object removeFirst() {
        if (!isEmpty()) {
            j();
            Object[] objArr = this.Q;
            int i10 = this.P;
            Object obj = objArr[i10];
            objArr[i10] = null;
            this.P = e(i10);
            this.R = a() - 1;
            return obj;
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    public final Object removeLast() {
        if (!isEmpty()) {
            j();
            int i10 = i(z.c.v(this) + this.P);
            Object[] objArr = this.Q;
            Object obj = objArr[i10];
            objArr[i10] = null;
            this.R = a() - 1;
            return obj;
        }
        throw new NoSuchElementException("ArrayDeque is empty.");
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        h0.j.c(i10, i11, this.R);
        int i12 = i11 - i10;
        if (i12 == 0) {
            return;
        }
        if (i12 == this.R) {
            clear();
            return;
        }
        if (i12 == 1) {
            b(i10);
            return;
        }
        j();
        if (i10 < this.R - i11) {
            int i13 = i(this.P + (i10 - 1));
            int i14 = i(this.P + (i11 - 1));
            while (i10 > 0) {
                int i15 = i13 + 1;
                int min = Math.min(i10, Math.min(i15, i14 + 1));
                Object[] objArr = this.Q;
                int i16 = i14 - min;
                int i17 = i13 - min;
                l.V(objArr, objArr, i16 + 1, i17 + 1, i15);
                i13 = g(i17);
                i14 = g(i16);
                i10 -= min;
            }
            int i18 = i(this.P + i12);
            h(this.P, i18);
            this.P = i18;
        } else {
            int i19 = i(this.P + i11);
            int i20 = i(this.P + i10);
            int i21 = this.R;
            while (true) {
                i21 -= i11;
                if (i21 <= 0) {
                    break;
                }
                Object[] objArr2 = this.Q;
                i11 = Math.min(i21, Math.min(objArr2.length - i19, objArr2.length - i20));
                Object[] objArr3 = this.Q;
                int i22 = i19 + i11;
                l.V(objArr3, objArr3, i20, i19, i22);
                i19 = i(i22);
                i20 = i(i20 + i11);
            }
            int i23 = i(this.R + this.P);
            h(g(i23 - i12), i23);
        }
        this.R -= i12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int i10;
        s8.j.f("elements", collection);
        boolean z3 = false;
        z3 = false;
        z3 = false;
        if (!isEmpty() && this.Q.length != 0) {
            int i11 = i(this.R + this.P);
            int i12 = this.P;
            if (i12 < i11) {
                i10 = i12;
                while (i12 < i11) {
                    Object obj = this.Q[i12];
                    if (collection.contains(obj)) {
                        this.Q[i10] = obj;
                        i10++;
                    } else {
                        z3 = true;
                    }
                    i12++;
                }
                l.b0(this.Q, i10, i11);
            } else {
                int length = this.Q.length;
                boolean z10 = false;
                int i13 = i12;
                while (i12 < length) {
                    Object[] objArr = this.Q;
                    Object obj2 = objArr[i12];
                    objArr[i12] = null;
                    if (collection.contains(obj2)) {
                        this.Q[i13] = obj2;
                        i13++;
                    } else {
                        z10 = true;
                    }
                    i12++;
                }
                i10 = i(i13);
                for (int i14 = 0; i14 < i11; i14++) {
                    Object[] objArr2 = this.Q;
                    Object obj3 = objArr2[i14];
                    objArr2[i14] = null;
                    if (collection.contains(obj3)) {
                        this.Q[i10] = obj3;
                        i10 = e(i10);
                    } else {
                        z10 = true;
                    }
                }
                z3 = z10;
            }
            if (z3) {
                j();
                this.R = g(i10 - this.P);
            }
        }
        return z3;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        int a10 = a();
        if (i10 >= 0 && i10 < a10) {
            int i11 = i(this.P + i10);
            Object[] objArr = this.Q;
            Object obj2 = objArr[i11];
            objArr[i11] = obj;
            return obj2;
        }
        throw new IndexOutOfBoundsException(e2.a.g(i10, a10, "index: ", ", size: "));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[a()]);
    }

    public k(List list) {
        Object[] array = list.toArray(new Object[0]);
        this.Q = array;
        this.R = array.length;
        if (array.length == 0) {
            this.Q = S;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        s8.j.f("array", objArr);
        int length = objArr.length;
        int i10 = this.R;
        if (length < i10) {
            Object newInstance = Array.newInstance(objArr.getClass().getComponentType(), i10);
            s8.j.d("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>", newInstance);
            objArr = (Object[]) newInstance;
        }
        int i11 = i(this.R + this.P);
        int i12 = this.P;
        if (i12 < i11) {
            l.Y(this.Q, objArr, i12, i11, 2);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.Q;
            l.V(objArr2, objArr, 0, this.P, objArr2.length);
            Object[] objArr3 = this.Q;
            l.V(objArr3, objArr, objArr3.length - this.P, 0, i11);
        }
        int i13 = this.R;
        if (i13 < objArr.length) {
            objArr[i13] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        s8.j.f("elements", collection);
        if (collection.isEmpty()) {
            return false;
        }
        j();
        d(collection.size() + a());
        c(i(a() + this.P), collection);
        return true;
    }
}
