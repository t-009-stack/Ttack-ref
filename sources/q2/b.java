package q2;

import d8.i;
import java.util.Iterator;
import n2.e;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b extends i implements e {
    public static final b S;
    public final Object P;
    public final Object Q;
    public final p2.c R;

    static {
        r2.b bVar = r2.b.f7869a;
        S = new b(bVar, bVar, p2.c.R);
    }

    public b(Object obj, Object obj2, p2.c cVar) {
        this.P = obj;
        this.Q = obj2;
        this.R = cVar;
    }

    @Override // d8.a
    public final int a() {
        p2.c cVar = this.R;
        cVar.getClass();
        return cVar.Q;
    }

    @Override // d8.a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.R.containsKey(obj);
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new c(this.P, this.R);
    }
}
