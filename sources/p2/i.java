package p2;

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i extends d8.i implements n2.b {
    public final /* synthetic */ int P;
    public final c Q;

    public /* synthetic */ i(c cVar, int i10) {
        this.P = i10;
        this.Q = cVar;
    }

    @Override // d8.a
    public final int a() {
        switch (this.P) {
            case 0:
                c cVar = this.Q;
                cVar.getClass();
                return cVar.Q;
            default:
                c cVar2 = this.Q;
                cVar2.getClass();
                return cVar2.Q;
        }
    }

    @Override // d8.a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        switch (this.P) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                c cVar = this.Q;
                Object obj2 = cVar.get(key);
                if (obj2 != null) {
                    return obj2.equals(entry.getValue());
                }
                if (entry.getValue() != null || !cVar.containsKey(entry.getKey())) {
                    return false;
                }
                return true;
            default:
                return this.Q.containsKey(obj);
        }
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.P) {
            case 0:
                k kVar = this.Q.P;
                l[] lVarArr = new l[8];
                for (int i10 = 0; i10 < 8; i10++) {
                    lVarArr[i10] = new m(0);
                }
                return new d(kVar, lVarArr);
            default:
                k kVar2 = this.Q.P;
                l[] lVarArr2 = new l[8];
                for (int i11 = 0; i11 < 8; i11++) {
                    lVarArr2[i11] = new m(1);
                }
                return new d(kVar2, lVarArr2);
        }
    }
}
