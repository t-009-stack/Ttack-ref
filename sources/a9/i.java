package a9;

import java.util.Iterator;
import java.util.regex.Matcher;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i extends d8.a {
    public final /* synthetic */ int P;
    public final Object Q;

    public /* synthetic */ i(int i10, Object obj) {
        this.P = i10;
        this.Q = obj;
    }

    @Override // d8.a
    public final int a() {
        switch (this.P) {
            case 0:
                return ((j) this.Q).f272a.groupCount() + 1;
            default:
                p2.c cVar = (p2.c) this.Q;
                cVar.getClass();
                return cVar.Q;
        }
    }

    public g b(int i10) {
        Matcher matcher = ((j) this.Q).f272a;
        x8.d T = f2.e.T(matcher.start(i10), matcher.end(i10));
        if (T.P >= 0) {
            String group = matcher.group(i10);
            s8.j.e("group(...)", group);
            return new g(group, T);
        }
        return null;
    }

    @Override // d8.a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        boolean z3;
        switch (this.P) {
            case 0:
                if (obj == null) {
                    z3 = true;
                } else {
                    z3 = obj instanceof g;
                }
                if (!z3) {
                    return false;
                }
                return super.contains((g) obj);
            default:
                return ((p2.c) this.Q).containsValue(obj);
        }
    }

    @Override // d8.a, java.util.Collection
    public boolean isEmpty() {
        switch (this.P) {
            case 0:
                return false;
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.P) {
            case 0:
                return new z8.o(z8.j.J(new d8.n(1, z.c.u(this)), new a8.m(2, this)));
            default:
                p2.k kVar = ((p2.c) this.Q).P;
                p2.l[] lVarArr = new p2.l[8];
                for (int i10 = 0; i10 < 8; i10++) {
                    lVarArr[i10] = new p2.m(2);
                }
                return new p2.d(kVar, lVarArr);
        }
    }
}
