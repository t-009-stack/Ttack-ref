package y0;

import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e extends q0 implements Map {
    public t6.l S;
    public b T;
    public d U;

    @Override // java.util.Map
    public final Set entrySet() {
        t6.l lVar = this.S;
        if (lVar == null) {
            t6.l lVar2 = new t6.l(2, this);
            this.S = lVar2;
            return lVar2;
        }
        return lVar;
    }

    public final boolean i(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final boolean j(Collection collection) {
        int i10 = this.R;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        if (i10 != this.R) {
            return true;
        }
        return false;
    }

    @Override // java.util.Map
    public final Set keySet() {
        b bVar = this.T;
        if (bVar == null) {
            b bVar2 = new b(this);
            this.T = bVar2;
            return bVar2;
        }
        return bVar;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        int size = map.size() + this.R;
        int i10 = this.R;
        int[] iArr = this.P;
        if (iArr.length < size) {
            int[] copyOf = Arrays.copyOf(iArr, size);
            s8.j.e("copyOf(...)", copyOf);
            this.P = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.Q, size * 2);
            s8.j.e("copyOf(...)", copyOf2);
            this.Q = copyOf2;
        }
        if (this.R == i10) {
            for (Map.Entry entry : map.entrySet()) {
                put(entry.getKey(), entry.getValue());
            }
            return;
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Map
    public final Collection values() {
        d dVar = this.U;
        if (dVar == null) {
            d dVar2 = new d(this);
            this.U = dVar2;
            return dVar2;
        }
        return dVar;
    }
}
