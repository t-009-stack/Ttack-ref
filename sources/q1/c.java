package q1;

import d1.y0;
import f4.j;
import h1.k;
import h2.i5;
import y2.o;
import y2.r;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class c {
    public static r a(r rVar, boolean z3, k kVar, i5 i5Var, boolean z10, r8.a aVar) {
        r a10;
        if (i5Var != null) {
            a10 = new a(z3, kVar, i5Var, z10, aVar);
        } else if (i5Var == null) {
            a10 = new a(z3, kVar, null, z10, aVar);
        } else {
            o oVar = o.f9663a;
            if (kVar != null) {
                a10 = y0.a(oVar, kVar, i5Var).e(new a(z3, kVar, null, z10, aVar));
            } else {
                a10 = y2.a.a(oVar, new b(i5Var, z3, z10, aVar));
            }
        }
        return rVar.e(a10);
    }

    public static final r b(r rVar, boolean z3, k kVar, boolean z10, j jVar, r8.c cVar) {
        return rVar.e(new e(z3, kVar, z10, jVar, cVar));
    }
}
