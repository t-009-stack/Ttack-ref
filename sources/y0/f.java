package y0;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f implements Collection, Set, t8.b, t8.e {
    public int[] P = z0.a.f10572a;
    public Object[] Q = z0.a.f10574c;
    public int R;

    public final Object a(int i10) {
        int i11 = this.R;
        Object[] objArr = this.Q;
        Object obj = objArr[i10];
        if (i11 <= 1) {
            clear();
            return obj;
        }
        int i12 = i11 - 1;
        int[] iArr = this.P;
        int i13 = 8;
        if (iArr.length > 8 && i11 < iArr.length / 3) {
            if (i11 > 8) {
                i13 = i11 + (i11 >> 1);
            }
            int[] iArr2 = new int[i13];
            this.P = iArr2;
            this.Q = new Object[i13];
            if (i10 > 0) {
                d8.l.W(0, i10, 6, iArr, iArr2);
                d8.l.Y(objArr, this.Q, 0, i10, 6);
            }
            if (i10 < i12) {
                int i14 = i10 + 1;
                d8.l.S(i10, i14, i11, iArr, this.P);
                d8.l.V(objArr, this.Q, i10, i14, i11);
            }
        } else {
            if (i10 < i12) {
                int i15 = i10 + 1;
                d8.l.S(i10, i15, i11, iArr, iArr);
                Object[] objArr2 = this.Q;
                d8.l.V(objArr2, objArr2, i10, i15, i11);
            }
            this.Q[i12] = null;
        }
        if (i11 == this.R) {
            this.R = i12;
            return obj;
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i10;
        int a10;
        int i11 = this.R;
        if (obj == null) {
            a10 = r.a(this, null, 0);
            i10 = 0;
        } else {
            int hashCode = obj.hashCode();
            i10 = hashCode;
            a10 = r.a(this, obj, hashCode);
        }
        if (a10 >= 0) {
            return false;
        }
        int i12 = ~a10;
        int[] iArr = this.P;
        if (i11 >= iArr.length) {
            int i13 = 8;
            if (i11 >= 8) {
                i13 = (i11 >> 1) + i11;
            } else if (i11 < 4) {
                i13 = 4;
            }
            Object[] objArr = this.Q;
            int[] iArr2 = new int[i13];
            this.P = iArr2;
            this.Q = new Object[i13];
            if (i11 == this.R) {
                if (iArr2.length != 0) {
                    d8.l.W(0, iArr.length, 6, iArr, iArr2);
                    d8.l.Y(objArr, this.Q, 0, objArr.length, 6);
                }
            } else {
                throw new ConcurrentModificationException();
            }
        }
        if (i12 < i11) {
            int[] iArr3 = this.P;
            int i14 = i12 + 1;
            d8.l.S(i14, i12, i11, iArr3, iArr3);
            Object[] objArr2 = this.Q;
            d8.l.V(objArr2, objArr2, i14, i12, i11);
        }
        int i15 = this.R;
        if (i11 == i15) {
            int[] iArr4 = this.P;
            if (i12 < iArr4.length) {
                iArr4[i12] = i10;
                this.Q[i12] = obj;
                this.R = i15 + 1;
                return true;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        s8.j.f("elements", collection);
        int size = collection.size() + this.R;
        int i10 = this.R;
        int[] iArr = this.P;
        boolean z3 = false;
        if (iArr.length < size) {
            Object[] objArr = this.Q;
            int[] iArr2 = new int[size];
            this.P = iArr2;
            this.Q = new Object[size];
            if (i10 > 0) {
                d8.l.W(0, i10, 6, iArr, iArr2);
                d8.l.Y(objArr, this.Q, 0, this.R, 6);
            }
        }
        if (this.R == i10) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                z3 |= add(it.next());
            }
            return z3;
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        if (this.R != 0) {
            this.P = z0.a.f10572a;
            this.Q = z0.a.f10574c;
            this.R = 0;
        }
        if (this.R == 0) {
        } else {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        int a10;
        if (obj == null) {
            a10 = r.a(this, null, 0);
        } else {
            a10 = r.a(this, obj, obj.hashCode());
        }
        if (a10 < 0) {
            return false;
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        s8.j.f("elements", collection);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set) || this.R != ((Set) obj).size()) {
            return false;
        }
        try {
            int i10 = this.R;
            for (int i11 = 0; i11 < i10; i11++) {
                if (!((Set) obj).contains(this.Q[i11])) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.P;
        int i10 = this.R;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 += iArr[i12];
        }
        return i11;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        if (this.R <= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new a(this);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int a10;
        if (obj == null) {
            a10 = r.a(this, null, 0);
        } else {
            a10 = r.a(this, obj, obj.hashCode());
        }
        if (a10 < 0) {
            return false;
        }
        a(a10);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        s8.j.f("elements", collection);
        Iterator it = collection.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= remove(it.next());
        }
        return z3;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        s8.j.f("elements", collection);
        boolean z3 = false;
        for (int i10 = this.R - 1; -1 < i10; i10--) {
            if (!d8.o.d0(collection, this.Q[i10])) {
                a(i10);
                z3 = true;
            }
        }
        return z3;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.R;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return d8.l.a0(this.Q, 0, this.R);
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.R * 14);
        sb2.append('{');
        int i10 = this.R;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            Object obj = this.Q[i11];
            if (obj != this) {
                sb2.append(obj);
            } else {
                sb2.append("(this Set)");
            }
        }
        sb2.append('}');
        String sb3 = sb2.toString();
        s8.j.e("toString(...)", sb3);
        return sb3;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        s8.j.f("array", objArr);
        int i10 = this.R;
        if (objArr.length < i10) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i10);
        } else if (objArr.length > i10) {
            objArr[i10] = null;
        }
        d8.l.V(this.Q, objArr, 0, 0, this.R);
        return objArr;
    }
}
