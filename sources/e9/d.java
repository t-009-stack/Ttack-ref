package e9;

import android.os.Handler;
import android.os.Looper;
import d2.d0;
import d9.b1;
import d9.e0;
import d9.j0;
import d9.k;
import d9.l0;
import d9.m1;
import d9.t;
import d9.u;
import d9.v1;
import h8.h;
import i9.n;
import java.util.concurrent.CancellationException;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d extends t implements e0 {
    public final Handler R;
    public final String S;
    public final boolean T;
    public final d U;

    public d(Handler handler, String str, boolean z3) {
        this.R = handler;
        this.S = str;
        this.T = z3;
        this.U = z3 ? this : new d(handler, str, true);
    }

    @Override // d9.e0
    public final l0 E(long j7, final v1 v1Var, h hVar) {
        if (j7 > 4611686018427387903L) {
            j7 = 4611686018427387903L;
        }
        if (this.R.postDelayed(v1Var, j7)) {
            return new l0() { // from class: e9.c
                @Override // d9.l0
                public final void a() {
                    d.this.R.removeCallbacks(v1Var);
                }
            };
        }
        M(hVar, v1Var);
        return m1.P;
    }

    @Override // d9.t
    public final void I(h hVar, Runnable runnable) {
        if (!this.R.post(runnable)) {
            M(hVar, runnable);
        }
    }

    @Override // d9.t
    public final boolean K(h hVar) {
        if (this.T && j.b(Looper.myLooper(), this.R.getLooper())) {
            return false;
        }
        return true;
    }

    public final void M(h hVar, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        b1 b1Var = (b1) hVar.C(u.Q);
        if (b1Var != null) {
            b1Var.e(cancellationException);
        }
        k9.e eVar = j0.f2961a;
        k9.d.R.I(hVar, runnable);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (dVar.R == this.R && dVar.T == this.T) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int identityHashCode = System.identityHashCode(this.R);
        if (this.T) {
            i10 = 1231;
        } else {
            i10 = 1237;
        }
        return i10 ^ identityHashCode;
    }

    @Override // d9.t
    public final String toString() {
        d dVar;
        String str;
        k9.e eVar = j0.f2961a;
        d dVar2 = n.f4879a;
        if (this == dVar2) {
            str = "Dispatchers.Main";
        } else {
            try {
                dVar = dVar2.U;
            } catch (UnsupportedOperationException unused) {
                dVar = null;
            }
            if (this == dVar) {
                str = "Dispatchers.Main.immediate";
            } else {
                str = null;
            }
        }
        if (str == null) {
            String str2 = this.S;
            if (str2 == null) {
                str2 = this.R.toString();
            }
            if (this.T) {
                return e2.a.i(str2, ".immediate");
            }
            return str2;
        }
        return str;
    }

    @Override // d9.e0
    public final void z(long j7, k kVar) {
        a3.d dVar = new a3.d(4, kVar, this);
        if (j7 > 4611686018427387903L) {
            j7 = 4611686018427387903L;
        }
        if (this.R.postDelayed(dVar, j7)) {
            kVar.v(new d0(3, this, dVar));
        } else {
            M(kVar.T, dVar);
        }
    }

    public d(Handler handler) {
        this(handler, null, false);
    }
}
