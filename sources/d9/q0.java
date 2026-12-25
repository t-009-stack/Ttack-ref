package d9;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class q0 implements Runnable, Comparable, l0 {
    public long P;
    public int Q = -1;
    private volatile Object _heap;

    public q0(long j7) {
        this.P = j7;
    }

    @Override // d9.l0
    public final void a() {
        r0 r0Var;
        synchronized (this) {
            try {
                Object obj = this._heap;
                i9.t tVar = z.f2972b;
                if (obj == tVar) {
                    return;
                }
                i9.v vVar = null;
                if (obj instanceof r0) {
                    r0Var = (r0) obj;
                } else {
                    r0Var = null;
                }
                if (r0Var != null) {
                    synchronized (r0Var) {
                        Object obj2 = this._heap;
                        if (obj2 instanceof i9.v) {
                            vVar = (i9.v) obj2;
                        }
                        if (vVar != null) {
                            r0Var.b(this.Q);
                        }
                    }
                }
                this._heap = tVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int c(long j7, r0 r0Var, s0 s0Var) {
        q0 q0Var;
        boolean z3;
        synchronized (this) {
            if (this._heap == z.f2972b) {
                return 2;
            }
            synchronized (r0Var) {
                try {
                    q0[] q0VarArr = r0Var.f4886a;
                    if (q0VarArr != null) {
                        q0Var = q0VarArr[0];
                    } else {
                        q0Var = null;
                    }
                    if (s0.X.get(s0Var) == 1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        return 1;
                    }
                    if (q0Var == null) {
                        r0Var.f2969c = j7;
                    } else {
                        long j9 = q0Var.P;
                        if (j9 - j7 < 0) {
                            j7 = j9;
                        }
                        if (j7 - r0Var.f2969c > 0) {
                            r0Var.f2969c = j7;
                        }
                    }
                    long j10 = this.P;
                    long j11 = r0Var.f2969c;
                    if (j10 - j11 < 0) {
                        this.P = j11;
                    }
                    r0Var.a(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j7 = this.P - ((q0) obj).P;
        if (j7 > 0) {
            return 1;
        }
        if (j7 < 0) {
            return -1;
        }
        return 0;
    }

    public final void d(r0 r0Var) {
        if (this._heap != z.f2972b) {
            this._heap = r0Var;
            return;
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    public String toString() {
        return "Delayed[nanos=" + this.P + ']';
    }
}
