package t0;

import android.util.Range;
import androidx.lifecycle.d0;
import androidx.lifecycle.n;
import androidx.lifecycle.o;
import androidx.lifecycle.s;
import androidx.lifecycle.t;
import f0.a0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import s8.j;
import z.k;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b implements s, k {
    public final t Q;
    public final j0.g R;
    public final Object P = new Object();
    public boolean S = false;
    public d6.a T = null;

    public b(t tVar, j0.g gVar) {
        this.Q = tVar;
        this.R = gVar;
        if (tVar.g().f495c.compareTo(o.S) >= 0) {
            gVar.p();
        } else {
            gVar.v();
        }
        tVar.g().a(this);
    }

    @Override // z.k
    public final a0 b() {
        return this.R.P.Q;
    }

    public final void f(d6.a aVar) {
        synchronized (this.P) {
            try {
                d6.a aVar2 = this.T;
                if (aVar2 == null) {
                    this.T = aVar;
                } else if (aVar.P) {
                    if (aVar2.P) {
                        ArrayList arrayList = new ArrayList((List) this.T.U);
                        arrayList.addAll((List) aVar.U);
                        this.T = new d6.a(arrayList, (List) aVar.Q);
                    } else {
                        throw new IllegalStateException("Cannot bind use cases when a SessionConfig is already bound to this LifecycleOwner. Please unbind first");
                    }
                } else if (!aVar2.P) {
                    this.T = aVar;
                    j0.g gVar = this.R;
                    gVar.C((ArrayList) gVar.z());
                } else {
                    throw new IllegalStateException("Cannot bind the SessionConfig when use cases are bound to this LifecycleOwner already. Please unbind first");
                }
                synchronized (this.R.Z) {
                }
                j0.g gVar2 = this.R;
                List list = (List) aVar.Q;
                synchronized (gVar2.Z) {
                    gVar2.W = list;
                }
                synchronized (this.R.Z) {
                }
                j0.g gVar3 = this.R;
                Range range = (Range) aVar.R;
                synchronized (gVar3.Z) {
                    gVar3.X = range;
                }
                a0 b10 = b();
                j.f("cameraInfoInternal", b10);
                b0.c p5 = a4.a.p(aVar, b10);
                ((h0.e) aVar.W).execute(new a3.d(28, p5, aVar));
                this.R.f((List) aVar.U, p5);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final t m() {
        t tVar;
        synchronized (this.P) {
            tVar = this.Q;
        }
        return tVar;
    }

    @d0(n.ON_DESTROY)
    public void onDestroy(t tVar) {
        synchronized (this.P) {
            j0.g gVar = this.R;
            gVar.C((ArrayList) gVar.z());
        }
    }

    @d0(n.ON_PAUSE)
    public void onPause(t tVar) {
        this.R.P.e(false);
    }

    @d0(n.ON_RESUME)
    public void onResume(t tVar) {
        this.R.P.e(true);
    }

    @d0(n.ON_START)
    public void onStart(t tVar) {
        synchronized (this.P) {
            try {
                if (!this.S) {
                    this.R.p();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @d0(n.ON_STOP)
    public void onStop(t tVar) {
        synchronized (this.P) {
            try {
                if (!this.S) {
                    this.R.v();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final List p() {
        List unmodifiableList;
        synchronized (this.P) {
            unmodifiableList = Collections.unmodifiableList(this.R.z());
        }
        return unmodifiableList;
    }

    public final void s() {
        synchronized (this.P) {
            try {
                if (this.S) {
                    return;
                }
                onStop(this.Q);
                this.S = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void t() {
        synchronized (this.P) {
            j0.g gVar = this.R;
            gVar.C((ArrayList) gVar.z());
            this.T = null;
        }
    }

    public final void u() {
        synchronized (this.P) {
            try {
                if (!this.S) {
                    return;
                }
                boolean z3 = false;
                this.S = false;
                if (this.Q.g().f495c.compareTo(o.S) >= 0) {
                    z3 = true;
                }
                if (z3) {
                    onStart(this.Q);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
