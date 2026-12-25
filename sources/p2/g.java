package p2;

import java.util.Iterator;
import java.util.Map;
import k3.e0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g extends d8.h {
    public final /* synthetic */ int P;
    public final e Q;

    public /* synthetic */ g(int i10, e eVar) {
        this.P = i10;
        this.Q = eVar;
    }

    @Override // d8.h
    public final int a() {
        switch (this.P) {
            case 0:
                e eVar = this.Q;
                eVar.getClass();
                return eVar.U;
            default:
                e eVar2 = this.Q;
                eVar2.getClass();
                return eVar2.U;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.P) {
            case 0:
                throw new UnsupportedOperationException();
            default:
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
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                e eVar = this.Q;
                Object obj2 = eVar.get(key);
                if (obj2 != null) {
                    return obj2.equals(entry.getValue());
                }
                if (entry.getValue() != null || !eVar.containsKey(entry.getKey())) {
                    return false;
                }
                return true;
            default:
                return this.Q.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.P) {
            case 0:
                return new e0(this.Q);
            default:
                l[] lVarArr = new l[8];
                for (int i10 = 0; i10 < 8; i10++) {
                    lVarArr[i10] = new m(1);
                }
                return new f(this.Q, lVarArr);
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
                return this.Q.remove(entry.getKey(), entry.getValue());
            default:
                e eVar = this.Q;
                if (eVar.containsKey(obj)) {
                    eVar.remove(obj);
                    return true;
                }
                return false;
        }
    }
}
