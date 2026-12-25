package e8;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h extends d8.h {
    public final /* synthetic */ int P;
    public final g Q;

    public /* synthetic */ h(g gVar, int i10) {
        this.P = i10;
        this.Q = gVar;
    }

    @Override // d8.h
    public final int a() {
        switch (this.P) {
            case 0:
                return this.Q.X;
            default:
                return this.Q.X;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.P) {
            case 0:
                j.f("element", (Map.Entry) obj);
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        switch (this.P) {
            case 0:
                j.f("elements", collection);
                throw new UnsupportedOperationException();
            default:
                j.f("elements", collection);
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.P) {
            case 0:
                this.Q.clear();
                return;
            default:
                this.Q.clear();
                return;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.P) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                return this.Q.e((Map.Entry) obj);
            default:
                return this.Q.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.P) {
            case 0:
                j.f("elements", collection);
                return this.Q.d(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        switch (this.P) {
            case 0:
                return this.Q.isEmpty();
            default:
                return this.Q.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.P) {
            case 0:
                g gVar = this.Q;
                gVar.getClass();
                return new d(gVar, 0);
            default:
                g gVar2 = this.Q;
                gVar2.getClass();
                return new d(gVar2, 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.P) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                g gVar = this.Q;
                gVar.getClass();
                gVar.b();
                int g5 = gVar.g(entry.getKey());
                if (g5 < 0) {
                    return false;
                }
                Object[] objArr = gVar.Q;
                j.c(objArr);
                if (!j.b(objArr[g5], entry.getValue())) {
                    return false;
                }
                gVar.k(g5);
                return true;
            default:
                g gVar2 = this.Q;
                gVar2.b();
                int g10 = gVar2.g(obj);
                if (g10 < 0) {
                    return false;
                }
                gVar2.k(g10);
                return true;
        }
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        switch (this.P) {
            case 0:
                j.f("elements", collection);
                this.Q.b();
                return super.removeAll(collection);
            default:
                j.f("elements", collection);
                this.Q.b();
                return super.removeAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        switch (this.P) {
            case 0:
                j.f("elements", collection);
                this.Q.b();
                return super.retainAll(collection);
            default:
                j.f("elements", collection);
                this.Q.b();
                return super.retainAll(collection);
        }
    }
}
