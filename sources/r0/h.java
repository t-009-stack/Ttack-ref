package r0;

import f0.q;
import f0.q2;
import f0.r;
import f0.s;
import f0.t;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h implements t {
    public long P;
    public final Object Q;
    public final Object R;

    public h() {
        s3.c cVar = s3.c.P;
        this.Q = new s3.d();
        this.R = new s3.d();
    }

    @Override // f0.t
    public q2 a() {
        return (q2) this.R;
    }

    @Override // f0.t
    public int b() {
        t tVar = (t) this.Q;
        if (tVar != null) {
            return tVar.b();
        }
        return 1;
    }

    @Override // f0.t
    public long c() {
        t tVar = (t) this.Q;
        if (tVar != null) {
            return tVar.c();
        }
        long j7 = this.P;
        if (j7 != -1) {
            return j7;
        }
        throw new IllegalStateException("No timestamp is available.");
    }

    public void d(long j7, long j9) {
        ((s3.d) this.Q).a(Float.intBitsToFloat((int) (j9 >> 32)), j7);
        ((s3.d) this.R).a(Float.intBitsToFloat((int) (j9 & 4294967295L)), j7);
    }

    @Override // f0.t
    public q g() {
        t tVar = (t) this.Q;
        if (tVar != null) {
            return tVar.g();
        }
        return q.P;
    }

    @Override // f0.t
    public s i() {
        t tVar = (t) this.Q;
        if (tVar != null) {
            return tVar.i();
        }
        return s.P;
    }

    @Override // f0.t
    public r m() {
        t tVar = (t) this.Q;
        if (tVar != null) {
            return tVar.m();
        }
        return r.P;
    }

    public h(t tVar, q2 q2Var, long j7) {
        this.Q = tVar;
        this.R = q2Var;
        this.P = j7;
    }
}
