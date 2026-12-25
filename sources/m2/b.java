package m2;

import d8.l;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import s8.i;
import s8.j;
import y0.d0;
import y0.m0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b implements List, t8.b {
    public final /* synthetic */ int P;
    public final Object Q;

    public /* synthetic */ b(int i10, Object obj) {
        this.P = i10;
        this.Q = obj;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.P) {
            case 0:
                ((e) this.Q).b(obj);
                return true;
            default:
                ((d0) this.Q).a(obj);
                return true;
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i10, Collection collection) {
        switch (this.P) {
            case 0:
                return ((e) this.Q).e(i10, collection);
            default:
                j.f("elements", collection);
                d0 d0Var = (d0) this.Q;
                if (i10 >= 0 && i10 <= d0Var.f9560b) {
                    int i11 = 0;
                    if (collection.isEmpty()) {
                        return false;
                    }
                    int size = collection.size() + d0Var.f9560b;
                    Object[] objArr = d0Var.f9559a;
                    if (objArr.length < size) {
                        d0Var.m(size, objArr);
                    }
                    Object[] objArr2 = d0Var.f9559a;
                    if (i10 != d0Var.f9560b) {
                        l.V(objArr2, objArr2, collection.size() + i10, i10, d0Var.f9560b);
                    }
                    for (Object obj : collection) {
                        int i12 = i11 + 1;
                        if (i11 >= 0) {
                            objArr2[i11 + i10] = obj;
                            i11 = i12;
                        } else {
                            z.c.P();
                            throw null;
                        }
                    }
                    d0Var.f9560b = collection.size() + d0Var.f9560b;
                    return true;
                }
                StringBuilder l10 = e2.a.l(i10, "Index ", " must be in 0..");
                l10.append(d0Var.f9560b);
                z0.a.d(l10.toString());
                throw null;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        switch (this.P) {
            case 0:
                ((e) this.Q).g();
                return;
            default:
                ((d0) this.Q).d();
                return;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.P) {
            case 0:
                return ((e) this.Q).h(obj);
            default:
                if (((d0) this.Q).g(obj) >= 0) {
                    return true;
                }
                return false;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        switch (this.P) {
            case 0:
                e eVar = (e) this.Q;
                eVar.getClass();
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    if (!eVar.h(it.next())) {
                        return false;
                    }
                }
                return true;
            default:
                j.f("elements", collection);
                d0 d0Var = (d0) this.Q;
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    if (d0Var.g(it2.next()) < 0) {
                        return false;
                    }
                }
                return true;
        }
    }

    @Override // java.util.List
    public final Object get(int i10) {
        switch (this.P) {
            case 0:
                f.a(this, i10);
                return ((e) this.Q).P[i10];
            default:
                m0.a(this, i10);
                return ((d0) this.Q).f(i10);
        }
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        switch (this.P) {
            case 0:
                return ((e) this.Q).i(obj);
            default:
                return ((d0) this.Q).g(obj);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        switch (this.P) {
            case 0:
                if (((e) this.Q).R == 0) {
                    return true;
                }
                return false;
            default:
                return ((d0) this.Q).h();
        }
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.P) {
            case 0:
                return new d(this, 0, 0);
            default:
                return new d(this, 0, 1);
        }
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        int i10;
        switch (this.P) {
            case 0:
                e eVar = (e) this.Q;
                Object[] objArr = eVar.P;
                for (int i11 = eVar.R - 1; i11 >= 0; i11--) {
                    if (j.b(obj, objArr[i11])) {
                        return i11;
                    }
                }
                return -1;
            default:
                d0 d0Var = (d0) this.Q;
                if (obj == null) {
                    Object[] objArr2 = d0Var.f9559a;
                    i10 = d0Var.f9560b - 1;
                    while (-1 < i10) {
                        if (objArr2[i10] != null) {
                            i10--;
                        }
                    }
                    return -1;
                }
                Object[] objArr3 = d0Var.f9559a;
                i10 = d0Var.f9560b - 1;
                while (-1 < i10) {
                    if (!obj.equals(objArr3[i10])) {
                        i10--;
                    }
                }
                return -1;
                return i10;
        }
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        switch (this.P) {
            case 0:
                return new d(this, 0, 0);
            default:
                return new d(this, 0, 1);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        switch (this.P) {
            case 0:
                return ((e) this.Q).j(obj);
            default:
                return ((d0) this.Q).j(obj);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        switch (this.P) {
            case 0:
                e eVar = (e) this.Q;
                eVar.getClass();
                if (!collection.isEmpty()) {
                    int i10 = eVar.R;
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        eVar.j(it.next());
                    }
                    if (i10 != eVar.R) {
                        return true;
                    }
                }
                return false;
            default:
                j.f("elements", collection);
                d0 d0Var = (d0) this.Q;
                d0Var.getClass();
                int i11 = d0Var.f9560b;
                Iterator it2 = collection.iterator();
                while (it2.hasNext()) {
                    d0Var.j(it2.next());
                }
                if (i11 != d0Var.f9560b) {
                    return true;
                }
                return false;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        switch (this.P) {
            case 0:
                e eVar = (e) this.Q;
                int i10 = eVar.R;
                for (int i11 = i10 - 1; -1 < i11; i11--) {
                    if (!collection.contains(eVar.P[i11])) {
                        eVar.k(i11);
                    }
                }
                if (i10 != eVar.R) {
                    return true;
                }
                return false;
            default:
                j.f("elements", collection);
                d0 d0Var = (d0) this.Q;
                d0Var.getClass();
                int i12 = d0Var.f9560b;
                Object[] objArr = d0Var.f9559a;
                for (int i13 = i12 - 1; -1 < i13; i13--) {
                    if (!collection.contains(objArr[i13])) {
                        d0Var.k(i13);
                    }
                }
                if (i12 != d0Var.f9560b) {
                    return true;
                }
                return false;
        }
    }

    @Override // java.util.List
    public final Object set(int i10, Object obj) {
        switch (this.P) {
            case 0:
                f.a(this, i10);
                Object[] objArr = ((e) this.Q).P;
                Object obj2 = objArr[i10];
                objArr[i10] = obj;
                return obj2;
            default:
                m0.a(this, i10);
                d0 d0Var = (d0) this.Q;
                if (i10 >= 0 && i10 < d0Var.f9560b) {
                    Object[] objArr2 = d0Var.f9559a;
                    Object obj3 = objArr2[i10];
                    objArr2[i10] = obj;
                    return obj3;
                }
                d0Var.n(i10);
                throw null;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        switch (this.P) {
            case 0:
                return ((e) this.Q).R;
            default:
                return ((d0) this.Q).f9560b;
        }
    }

    @Override // java.util.List
    public final List subList(int i10, int i11) {
        switch (this.P) {
            case 0:
                f.b(this, i10, i11);
                return new c(this, i10, i11, 0);
            default:
                m0.b(this, i10, i11);
                return new c(this, i10, i11, 1);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        switch (this.P) {
            case 0:
                return i.a(this);
            default:
                return i.a(this);
        }
    }

    @Override // java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        switch (this.P) {
            case 0:
                ((e) this.Q).a(i10, obj);
                return;
            default:
                d0 d0Var = (d0) this.Q;
                if (i10 >= 0 && i10 <= (i11 = d0Var.f9560b)) {
                    int i12 = i11 + 1;
                    Object[] objArr = d0Var.f9559a;
                    if (objArr.length < i12) {
                        d0Var.m(i12, objArr);
                    }
                    Object[] objArr2 = d0Var.f9559a;
                    int i13 = d0Var.f9560b;
                    if (i10 != i13) {
                        l.V(objArr2, objArr2, i10 + 1, i10, i13);
                    }
                    objArr2[i10] = obj;
                    d0Var.f9560b++;
                    return;
                }
                StringBuilder l10 = e2.a.l(i10, "Index ", " must be in 0..");
                l10.append(d0Var.f9560b);
                z0.a.d(l10.toString());
                throw null;
        }
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i10) {
        switch (this.P) {
            case 0:
                return new d(this, i10, 0);
            default:
                return new d(this, i10, 1);
        }
    }

    @Override // java.util.List
    public final Object remove(int i10) {
        switch (this.P) {
            case 0:
                f.a(this, i10);
                return ((e) this.Q).k(i10);
            default:
                m0.a(this, i10);
                return ((d0) this.Q).k(i10);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        switch (this.P) {
            case 0:
                return i.b(this, objArr);
            default:
                j.f("array", objArr);
                return i.b(this, objArr);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.P) {
            case 0:
                e eVar = (e) this.Q;
                return eVar.e(eVar.R, collection);
            default:
                j.f("elements", collection);
                d0 d0Var = (d0) this.Q;
                int i10 = d0Var.f9560b;
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    d0Var.a(it.next());
                }
                return i10 != d0Var.f9560b;
        }
    }
}
