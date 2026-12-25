package y0;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d implements Collection {
    public final /* synthetic */ e P;

    public d(e eVar) {
        this.P = eVar;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        this.P.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        if (this.P.a(obj) >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.P.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new a(this.P, 1);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        e eVar = this.P;
        int a10 = eVar.a(obj);
        if (a10 >= 0) {
            eVar.f(a10);
            return true;
        }
        return false;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        e eVar = this.P;
        int i10 = eVar.R;
        int i11 = 0;
        boolean z3 = false;
        while (i11 < i10) {
            if (collection.contains(eVar.h(i11))) {
                eVar.f(i11);
                i11--;
                i10--;
                z3 = true;
            }
            i11++;
        }
        return z3;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        e eVar = this.P;
        int i10 = eVar.R;
        int i11 = 0;
        boolean z3 = false;
        while (i11 < i10) {
            if (!collection.contains(eVar.h(i11))) {
                eVar.f(i11);
                i11--;
                i10--;
                z3 = true;
            }
            i11++;
        }
        return z3;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.P.R;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        e eVar = this.P;
        int i10 = eVar.R;
        Object[] objArr = new Object[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = eVar.h(i11);
        }
        return objArr;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        e eVar = this.P;
        int i10 = eVar.R;
        if (objArr.length < i10) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i10);
        }
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = eVar.h(i11);
        }
        if (objArr.length > i10) {
            objArr[i10] = null;
        }
        return objArr;
    }
}
