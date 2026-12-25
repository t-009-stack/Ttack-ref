package q9;

import java.util.Iterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class a implements m9.a {
    @Override // m9.a
    public Object c(p9.b bVar) {
        return i(bVar);
    }

    public abstract Object e();

    public abstract int f(Object obj);

    public abstract Iterator g(Object obj);

    public abstract int h(Object obj);

    public final Object i(p9.b bVar) {
        Object e = e();
        int f10 = f(e);
        p9.a n9 = bVar.n(d());
        while (true) {
            int x10 = n9.x(d());
            if (x10 != -1) {
                j(n9, x10 + f10, e);
            } else {
                n9.y(d());
                return l(e);
            }
        }
    }

    public abstract void j(p9.a aVar, int i10, Object obj);

    public abstract Object k(Object obj);

    public abstract Object l(Object obj);
}
