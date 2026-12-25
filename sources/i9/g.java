package i9;

import d9.i0;
import d9.t0;
import d9.t1;
import d9.z;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g extends i0 implements j8.d, h8.c {
    public static final /* synthetic */ AtomicReferenceFieldUpdater W = AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "_reusableCancellableContinuation$volatile");
    public final d9.t S;
    public final j8.c T;
    public Object U;
    public final Object V;
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    public g(d9.t tVar, j8.c cVar) {
        super(-1);
        this.S = tVar;
        this.T = cVar;
        this.U = b.f4863b;
        this.V = b.m(cVar.h());
    }

    @Override // j8.d
    public final j8.d f() {
        return this.T;
    }

    @Override // h8.c
    public final h8.h h() {
        return this.T.h();
    }

    @Override // d9.i0
    public final Object j() {
        Object obj = this.U;
        this.U = b.f4863b;
        return obj;
    }

    @Override // h8.c
    public final void q(Object obj) {
        Object rVar;
        Throwable a10 = c8.m.a(obj);
        if (a10 == null) {
            rVar = obj;
        } else {
            rVar = new d9.r(a10, false);
        }
        j8.c cVar = this.T;
        h8.h h6 = cVar.h();
        d9.t tVar = this.S;
        if (b.j(tVar, h6)) {
            this.U = rVar;
            this.R = 0;
            b.i(tVar, cVar.h(), this);
            return;
        }
        t0 a11 = t1.a();
        if (a11.R >= 4294967296L) {
            this.U = rVar;
            this.R = 0;
            a11.N(this);
            return;
        }
        a11.P(true);
        try {
            h8.h h10 = cVar.h();
            Object n9 = b.n(h10, this.V);
            try {
                cVar.q(obj);
                do {
                } while (a11.R());
            } finally {
                b.g(h10, n9);
            }
        } catch (Throwable th) {
            try {
                i(th);
            } finally {
                a11.M(true);
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.S + ", " + z.w(this.T) + ']';
    }

    @Override // d9.i0
    public final h8.c c() {
        return this;
    }
}
