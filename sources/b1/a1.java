package b1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a1 implements a2 {
    public final a2 P;
    public final long Q;

    public a1(a2 a2Var, long j7) {
        this.P = a2Var;
        this.Q = j7;
    }

    @Override // b1.a2
    public final boolean c() {
        return this.P.c();
    }

    @Override // b1.a2
    public final long d(s sVar, s sVar2, s sVar3) {
        return this.P.d(sVar, sVar2, sVar3) + this.Q;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a1)) {
            return false;
        }
        a1 a1Var = (a1) obj;
        if (a1Var.Q != this.Q || !s8.j.b(a1Var.P, this.P)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Long.hashCode(this.Q) + (this.P.hashCode() * 31);
    }

    @Override // b1.a2
    public final s q(long j7, s sVar, s sVar2, s sVar3) {
        long j9 = this.Q;
        if (j7 < j9) {
            return sVar;
        }
        return this.P.q(j7 - j9, sVar, sVar2, sVar3);
    }

    @Override // b1.a2
    public final s r(long j7, s sVar, s sVar2, s sVar3) {
        long j9 = this.Q;
        if (j7 < j9) {
            return sVar3;
        }
        return this.P.r(j7 - j9, sVar, sVar2, sVar3);
    }
}
