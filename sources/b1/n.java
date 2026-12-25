package b1;

import k2.u2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n implements u2 {
    public final z1 P;
    public final k2.j1 Q;
    public s R;
    public long S;
    public long T;
    public boolean U;

    public /* synthetic */ n(z1 z1Var, Object obj, s sVar, int i10) {
        this(z1Var, obj, (i10 & 4) != 0 ? null : sVar, Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    public final Object a() {
        return this.P.f717b.g(this.R);
    }

    @Override // k2.u2
    public final Object getValue() {
        return this.Q.getValue();
    }

    public final String toString() {
        return "AnimationState(value=" + this.Q.getValue() + ", velocity=" + a() + ", isRunning=" + this.U + ", lastFrameTimeNanos=" + this.S + ", finishedTimeNanos=" + this.T + ')';
    }

    public n(z1 z1Var, Object obj, s sVar, long j7, long j9, boolean z3) {
        s sVar2;
        this.P = z1Var;
        this.Q = k2.s.x(obj);
        if (sVar != null) {
            sVar2 = e.j(sVar);
        } else {
            sVar2 = (s) z1Var.f716a.g(obj);
            sVar2.d();
        }
        this.R = sVar2;
        this.S = j7;
        this.T = j9;
        this.U = z3;
    }
}
