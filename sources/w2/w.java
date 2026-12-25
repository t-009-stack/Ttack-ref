package w2;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class w implements Map.Entry, t8.c {
    public final Object P;
    public Object Q;
    public final /* synthetic */ x R;

    public w(x xVar) {
        this.R = xVar;
        Map.Entry entry = xVar.S;
        s8.j.c(entry);
        this.P = entry.getKey();
        Map.Entry entry2 = xVar.S;
        s8.j.c(entry2);
        this.Q = entry2.getValue();
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.P;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.Q;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        x xVar = this.R;
        if (xVar.P.e().f9168d == xVar.R) {
            Object obj2 = this.Q;
            xVar.P.put(this.P, obj);
            this.Q = obj;
            return obj2;
        }
        throw new ConcurrentModificationException();
    }
}
