package f0;

import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p1 implements s1 {
    public int P;
    public boolean Q;
    public Object R;
    public Object S;
    public Object T;
    public final Object U;

    public p1(Object obj) {
        this.R = new Object();
        this.P = 0;
        this.Q = false;
        this.T = new HashMap();
        this.U = new CopyOnWriteArraySet();
        this.S = new AtomicReference(obj);
    }

    @Override // f0.s1
    public void a(r1 r1Var) {
        synchronized (this.R) {
            i2 i2Var = (i2) ((HashMap) this.T).remove(r1Var);
            if (i2Var != null) {
                i2Var.R.set(false);
                ((CopyOnWriteArraySet) this.U).remove(i2Var);
            }
        }
    }

    public boolean b(int i10, int i11) {
        m2.e eVar = (m2.e) this.S;
        int i12 = this.P;
        y2.p pVar = (y2.p) eVar.P[i10 + i12];
        y2.p pVar2 = (y2.p) ((m2.e) this.T).P[i12 + i11];
        if (s8.j.b(pVar, pVar2) || pVar.getClass() == pVar2.getClass()) {
            return true;
        }
        return false;
    }

    @Override // f0.s1
    public void c(Executor executor, r1 r1Var) {
        i2 i2Var;
        synchronized (this.R) {
            i2 i2Var2 = (i2) ((HashMap) this.T).remove(r1Var);
            if (i2Var2 != null) {
                i2Var2.R.set(false);
                ((CopyOnWriteArraySet) this.U).remove(i2Var2);
            }
            i2Var = new i2((AtomicReference) this.S, executor, r1Var);
            ((HashMap) this.T).put(r1Var, i2Var);
            ((CopyOnWriteArraySet) this.U).add(i2Var);
        }
        i2Var.a(0);
    }

    public p1(x3.z0 z0Var, y2.q qVar, int i10, m2.e eVar, m2.e eVar2, boolean z3) {
        this.U = z0Var;
        this.R = qVar;
        this.P = i10;
        this.S = eVar;
        this.T = eVar2;
        this.Q = z3;
    }
}
