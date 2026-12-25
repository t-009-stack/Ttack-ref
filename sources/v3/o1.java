package v3;

import java.util.Collection;
import java.util.Iterator;
import java.util.function.Predicate;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o1 implements Collection, t8.a {
    public final /* synthetic */ int P = 0;
    public final Object Q;

    public o1() {
        int i10 = y0.n0.f9594a;
        this.Q = new y0.e0(6);
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        switch (this.P) {
            case 0:
                return ((y0.e0) this.Q).a(obj);
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.P) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final void clear() {
        switch (this.P) {
            case 0:
                ((y0.e0) this.Q).b();
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.P) {
            case 0:
                return ((y0.e0) this.Q).c(obj);
            default:
                return ((y0.h0) this.Q).d(obj);
        }
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        switch (this.P) {
            case 0:
                Iterator it = collection.iterator();
                while (it.hasNext()) {
                    if (!((y0.e0) this.Q).c(it.next())) {
                        return false;
                    }
                }
                return true;
            default:
                s8.j.f("elements", collection);
                Collection collection2 = collection;
                if (collection2.isEmpty()) {
                    return true;
                }
                Iterator it2 = collection2.iterator();
                while (it2.hasNext()) {
                    if (!((y0.h0) this.Q).d(it2.next())) {
                        return false;
                    }
                }
                return true;
        }
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        switch (this.P) {
            case 0:
                if (((y0.e0) this.Q).f9567g == 0) {
                    return true;
                }
                return false;
            default:
                return ((y0.h0) this.Q).i();
        }
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.P) {
            case 0:
                y0.e0 e0Var = (y0.e0) this.Q;
                e0Var.getClass();
                return new q2.c(new y0.g0(e0Var));
            default:
                return f2.b.x(new m2.g(this, null, 3));
        }
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        switch (this.P) {
            case 0:
                return ((y0.e0) this.Q).g(obj);
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        switch (this.P) {
            case 0:
                return ((y0.e0) this.Q).g(collection);
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final boolean removeIf(Predicate predicate) {
        switch (this.P) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        switch (this.P) {
            case 0:
                return ((y0.e0) this.Q).i(collection);
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Collection
    public final int size() {
        switch (this.P) {
            case 0:
                return ((y0.e0) this.Q).f9567g;
            default:
                return ((y0.h0) this.Q).e;
        }
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        switch (this.P) {
            case 0:
                return s8.i.a(this);
            default:
                return s8.i.a(this);
        }
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        switch (this.P) {
            case 0:
                return s8.i.b(this, objArr);
            default:
                s8.j.f("array", objArr);
                return s8.i.b(this, objArr);
        }
    }

    public o1(y0.h0 h0Var) {
        s8.j.f("parent", h0Var);
        this.Q = h0Var;
    }
}
