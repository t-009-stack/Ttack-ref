package f0;

import android.util.ArrayMap;
import android.util.Range;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class q0 implements g1 {
    public int P;
    public boolean Q;
    public final Object R;
    public Object S;
    public final Object T;
    public Object U;
    public Object V;

    public q0(g1 g1Var) {
        this.R = new Object();
        this.P = 0;
        this.Q = false;
        this.V = new z.l0(1, this);
        this.S = g1Var;
        this.T = g1Var.getSurface();
    }

    @Override // f0.g1
    public z.x0 A() {
        z.m0 m0Var;
        synchronized (this.R) {
            z.x0 A = ((g1) this.S).A();
            if (A != null) {
                this.P++;
                m0Var = new z.m0(A);
                m0Var.c((z.l0) this.V);
            } else {
                m0Var = null;
            }
        }
        return m0Var;
    }

    @Override // f0.g1
    public int a() {
        int a10;
        synchronized (this.R) {
            a10 = ((g1) this.S).a();
        }
        return a10;
    }

    @Override // f0.g1
    public int b() {
        int b10;
        synchronized (this.R) {
            b10 = ((g1) this.S).b();
        }
        return b10;
    }

    public void c(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            d((n) it.next());
        }
    }

    @Override // f0.g1
    public void close() {
        synchronized (this.R) {
            try {
                Surface surface = (Surface) this.T;
                if (surface != null) {
                    surface.release();
                }
                ((g1) this.S).close();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d(n nVar) {
        ArrayList arrayList = (ArrayList) this.T;
        if (arrayList.contains(nVar)) {
            return;
        }
        arrayList.add(nVar);
    }

    public void e(t0 t0Var) {
        for (g gVar : t0Var.e()) {
            ((o1) this.S).i(gVar, null);
            ((o1) this.S).q(gVar, t0Var.f(gVar), t0Var.b(gVar));
        }
    }

    public r0 f() {
        ArrayList arrayList = new ArrayList((HashSet) this.R);
        t1 g5 = t1.g((o1) this.S);
        int i10 = this.P;
        ArrayList arrayList2 = new ArrayList((ArrayList) this.T);
        boolean z3 = this.Q;
        q1 q1Var = (q1) this.U;
        q2 q2Var = q2.f3266b;
        ArrayMap arrayMap = new ArrayMap();
        for (String str : q1Var.f3267a.keySet()) {
            arrayMap.put(str, q1Var.f3267a.get(str));
        }
        return new r0(arrayList, g5, i10, arrayList2, z3, new q2(arrayMap), (t) this.V);
    }

    @Override // f0.g1
    public z.x0 g() {
        z.m0 m0Var;
        synchronized (this.R) {
            z.x0 g5 = ((g1) this.S).g();
            if (g5 != null) {
                this.P++;
                m0Var = new z.m0(g5);
                m0Var.c((z.l0) this.V);
            } else {
                m0Var = null;
            }
        }
        return m0Var;
    }

    @Override // f0.g1
    public Surface getSurface() {
        Surface surface;
        synchronized (this.R) {
            surface = ((g1) this.S).getSurface();
        }
        return surface;
    }

    @Override // f0.g1
    public int h() {
        int h6;
        synchronized (this.R) {
            h6 = ((g1) this.S).h();
        }
        return h6;
    }

    @Override // f0.g1
    public void i(f1 f1Var, Executor executor) {
        synchronized (this.R) {
            ((g1) this.S).i(new e0.h(11, this, f1Var), executor);
        }
    }

    public Range j() {
        return (Range) ((o1) this.S).i(r0.f3270j, l.f3224h);
    }

    @Override // f0.g1
    public void k() {
        synchronized (this.R) {
            ((g1) this.S).k();
        }
    }

    public void l() {
        synchronized (this.R) {
            try {
                this.Q = true;
                ((g1) this.S).k();
                if (this.P == 0) {
                    close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // f0.g1
    public int x() {
        int x10;
        synchronized (this.R) {
            x10 = ((g1) this.S).x();
        }
        return x10;
    }

    public q0() {
        this.R = new HashSet();
        this.S = o1.m();
        this.P = -1;
        this.T = new ArrayList();
        this.Q = false;
        this.U = q1.a();
    }

    public q0(r0 r0Var) {
        HashSet hashSet = new HashSet();
        this.R = hashSet;
        this.S = o1.m();
        this.P = -1;
        ArrayList arrayList = new ArrayList();
        this.T = arrayList;
        this.Q = false;
        this.U = q1.a();
        hashSet.addAll(r0Var.f3271a);
        this.S = o1.p(r0Var.f3272b);
        this.P = r0Var.f3273c;
        arrayList.addAll(r0Var.f3274d);
        this.Q = r0Var.e;
        q2 q2Var = r0Var.f3275f;
        ArrayMap arrayMap = new ArrayMap();
        for (String str : q2Var.f3267a.keySet()) {
            arrayMap.put(str, q2Var.f3267a.get(str));
        }
        this.U = new q2(arrayMap);
    }
}
