package s2;

import java.util.ArrayList;
import k2.r;
import k2.t1;
import k2.z;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    public static final StackTraceElement[] f8473a = new StackTraceElement[0];

    /* renamed from: b, reason: collision with root package name */
    public static final k f8474b = new k(0, new long[0], new Object[0]);

    public static final int a(int i10, int i11) {
        return i10 << (((i11 % 10) * 3) + 1);
    }

    public static final long b() {
        return Thread.currentThread().getId();
    }

    public static final d c(int i10, c8.e eVar, r rVar) {
        Object Q = rVar.Q();
        boolean z3 = true;
        if (Q == k2.m.f5607a) {
            Q = new d(eVar, true, i10);
            rVar.m0(Q);
        }
        d dVar = (d) Q;
        if (!s8.j.b(dVar.R, eVar)) {
            if (dVar.R != null) {
                z3 = false;
            }
            dVar.R = eVar;
            if (!z3 && dVar.Q) {
                t1 t1Var = dVar.S;
                if (t1Var != null) {
                    z zVar = t1Var.f5676a;
                    if (zVar != null) {
                        zVar.s(t1Var, null);
                    }
                    dVar.S = null;
                }
                ArrayList arrayList = dVar.T;
                if (arrayList != null) {
                    int size = arrayList.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        t1 t1Var2 = (t1) arrayList.get(i11);
                        z zVar2 = t1Var2.f5676a;
                        if (zVar2 != null) {
                            zVar2.s(t1Var2, null);
                        }
                    }
                    arrayList.clear();
                }
            }
        }
        return dVar;
    }

    public static final boolean d(t1 t1Var, t1 t1Var2) {
        if (t1Var != null) {
            if (t1Var instanceof t1) {
                if (t1Var.b() && !t1Var.equals(t1Var2) && !s8.j.b(t1Var.f5678c, t1Var2.f5678c)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }
}
