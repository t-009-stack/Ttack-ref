package p2;

import java.util.NoSuchElementException;
import k3.e0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b extends a implements t8.c {
    public final e0 S;
    public Object T;

    public b(e0 e0Var, Object obj, Object obj2) {
        super(0, obj, obj2);
        this.S = e0Var;
        this.T = obj2;
    }

    @Override // p2.a, java.util.Map.Entry
    public final Object getValue() {
        return this.T;
    }

    @Override // p2.a, java.util.Map.Entry
    public final Object setValue(Object obj) {
        int i10;
        Object obj2 = this.T;
        this.T = obj;
        f fVar = (f) this.S.Q;
        e eVar = fVar.S;
        Object obj3 = this.Q;
        if (!eVar.containsKey(obj3)) {
            return obj2;
        }
        boolean z3 = fVar.R;
        if (z3) {
            if (z3) {
                l lVar = fVar.P[fVar.Q];
                Object obj4 = lVar.P[lVar.R];
                eVar.put(obj3, obj);
                if (obj4 != null) {
                    i10 = obj4.hashCode();
                } else {
                    i10 = 0;
                }
                fVar.c(i10, eVar.R, obj4, 0);
            } else {
                throw new NoSuchElementException();
            }
        } else {
            eVar.put(obj3, obj);
        }
        fVar.V = eVar.T;
        return obj2;
    }
}
