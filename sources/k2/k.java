package k2;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k extends RuntimeException {
    public final y0.d0 P;
    public final y0.d0 Q;
    public final y0.v R;
    public final int S;

    public k(y0.d0 d0Var, y0.d0 d0Var2, y0.v vVar, int i10, Exception exc) {
        super(exc);
        this.P = d0Var;
        this.Q = d0Var2;
        this.R = vVar;
        this.S = i10;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        List list;
        StringBuilder sb2 = new StringBuilder("\n            |Failed to execute op number ");
        sb2.append(this.S);
        sb2.append(":\n            |");
        z8.i x10 = f2.b.x(new j(this, null));
        if (!x10.hasNext()) {
            list = d8.v.P;
        } else {
            Object next = x10.next();
            if (!x10.hasNext()) {
                list = z.c.J(next);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(next);
                while (x10.hasNext()) {
                    arrayList.add(x10.next());
                }
                list = arrayList;
            }
        }
        sb2.append(d8.o.n0(d8.o.D0(list, 50), "\n", null, null, null, 62));
        sb2.append("\n            ");
        return a9.o.E(sb2.toString());
    }
}
