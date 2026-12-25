package d9;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class t0 extends t {
    public static final /* synthetic */ int U = 0;
    public long R;
    public boolean S;
    public d8.k T;

    public final void M(boolean z3) {
        long j7;
        long j9 = this.R;
        if (z3) {
            j7 = 4294967296L;
        } else {
            j7 = 1;
        }
        long j10 = j9 - j7;
        this.R = j10;
        if (j10 <= 0 && this.S) {
            shutdown();
        }
    }

    public final void N(i0 i0Var) {
        d8.k kVar = this.T;
        if (kVar == null) {
            kVar = new d8.k();
            this.T = kVar;
        }
        kVar.addLast(i0Var);
    }

    public abstract Thread O();

    public final void P(boolean z3) {
        long j7;
        long j9 = this.R;
        if (z3) {
            j7 = 4294967296L;
        } else {
            j7 = 1;
        }
        this.R = j7 + j9;
        if (!z3) {
            this.S = true;
        }
    }

    public abstract long Q();

    public final boolean R() {
        Object removeFirst;
        d8.k kVar = this.T;
        if (kVar != null) {
            if (kVar.isEmpty()) {
                removeFirst = null;
            } else {
                removeFirst = kVar.removeFirst();
            }
            i0 i0Var = (i0) removeFirst;
            if (i0Var == null) {
                return false;
            }
            i0Var.run();
            return true;
        }
        return false;
    }

    public void S(long j7, q0 q0Var) {
        a0.Y.X(j7, q0Var);
    }

    public abstract void shutdown();
}
