package e8;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import p2.l;
import p2.m;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i extends AbstractCollection implements Collection, t8.b {
    public final /* synthetic */ int P;
    public final Object Q;

    public /* synthetic */ i(int i10, Object obj) {
        this.P = i10;
        this.Q = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.P) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection collection) {
        switch (this.P) {
            case 0:
                j.f("elements", collection);
                throw new UnsupportedOperationException();
            default:
                return super.addAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        switch (this.P) {
            case 0:
                ((g) this.Q).clear();
                return;
            default:
                ((p2.e) this.Q).clear();
                return;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        switch (this.P) {
            case 0:
                return ((g) this.Q).containsValue(obj);
            default:
                return ((p2.e) this.Q).containsValue(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        switch (this.P) {
            case 0:
                return ((g) this.Q).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.P) {
            case 0:
                g gVar = (g) this.Q;
                gVar.getClass();
                return new d(gVar, 2);
            default:
                p2.e eVar = (p2.e) this.Q;
                l[] lVarArr = new l[8];
                for (int i10 = 0; i10 < 8; i10++) {
                    lVarArr[i10] = new m(2);
                }
                return new p2.f(eVar, lVarArr);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        switch (this.P) {
            case 0:
                g gVar = (g) this.Q;
                gVar.b();
                int h6 = gVar.h(obj);
                if (h6 < 0) {
                    return false;
                }
                gVar.k(h6);
                return true;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        switch (this.P) {
            case 0:
                j.f("elements", collection);
                ((g) this.Q).b();
                return super.removeAll(collection);
            default:
                return super.removeAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        switch (this.P) {
            case 0:
                j.f("elements", collection);
                ((g) this.Q).b();
                return super.retainAll(collection);
            default:
                return super.retainAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        switch (this.P) {
            case 0:
                return ((g) this.Q).X;
            default:
                p2.e eVar = (p2.e) this.Q;
                eVar.getClass();
                return eVar.U;
        }
    }
}
