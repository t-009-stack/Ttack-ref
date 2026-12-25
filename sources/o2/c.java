package o2;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class c extends d8.e implements List, Collection, t8.a {
    public abstract c b(int i10, Object obj);

    public abstract c c(Object obj);

    @Override // d8.a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (indexOf(obj) != -1) {
            return true;
        }
        return false;
    }

    @Override // d8.a, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public c d(Collection collection) {
        f e = e();
        e.addAll(collection);
        return e.c();
    }

    public abstract f e();

    public abstract c f(b bVar);

    public abstract c g(int i10);

    public abstract c h(int i10, Object obj);

    @Override // d8.e, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // d8.e, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // d8.e, java.util.List
    public final List subList(int i10, int i11) {
        return new n2.a(this, i10, i11);
    }
}
