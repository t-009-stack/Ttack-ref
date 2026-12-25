package h9;

import c8.a0;
import g9.t;
import java.util.Arrays;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class b {
    public d[] P;
    public int Q;
    public int R;
    public p S;

    public final d a() {
        d dVar;
        p pVar;
        synchronized (this) {
            try {
                d[] dVarArr = this.P;
                if (dVarArr == null) {
                    dVarArr = c();
                    this.P = dVarArr;
                } else if (this.Q >= dVarArr.length) {
                    Object[] copyOf = Arrays.copyOf(dVarArr, dVarArr.length * 2);
                    s8.j.e("copyOf(...)", copyOf);
                    this.P = (d[]) copyOf;
                    dVarArr = (d[]) copyOf;
                }
                int i10 = this.R;
                do {
                    dVar = dVarArr[i10];
                    if (dVar == null) {
                        dVar = b();
                        dVarArr[i10] = dVar;
                    }
                    i10++;
                    if (i10 >= dVarArr.length) {
                        i10 = 0;
                    }
                } while (!dVar.a(this));
                this.R = i10;
                this.Q++;
                pVar = this.S;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (pVar != null) {
            pVar.v(1);
        }
        return dVar;
    }

    public abstract d b();

    public abstract d[] c();

    public final void d(d dVar) {
        p pVar;
        int i10;
        h8.c[] b10;
        synchronized (this) {
            try {
                int i11 = this.Q - 1;
                this.Q = i11;
                pVar = this.S;
                if (i11 == 0) {
                    this.R = 0;
                }
                s8.j.d("null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>", dVar);
                b10 = dVar.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (h8.c cVar : b10) {
            if (cVar != null) {
                cVar.q(a0.f1343a);
            }
        }
        if (pVar != null) {
            pVar.v(-1);
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [h9.p, g9.t] */
    public final p f() {
        p pVar;
        synchronized (this) {
            p pVar2 = this.S;
            pVar = pVar2;
            if (pVar2 == null) {
                int i10 = this.Q;
                ?? tVar = new t(1, Integer.MAX_VALUE, f9.a.Q);
                tVar.p(Integer.valueOf(i10));
                this.S = tVar;
                pVar = tVar;
            }
        }
        return pVar;
    }
}
