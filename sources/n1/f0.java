package n1;

import java.util.List;
import java.util.Map;
import v3.n1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f0 implements v3.p0 {
    public final z P;
    public final n1 Q;
    public final a0 R;
    public final y0.w S;

    public f0(z zVar, n1 n1Var) {
        this.P = zVar;
        this.Q = n1Var;
        this.R = (a0) zVar.f6814b.a();
        y0.l.a();
        this.S = new y0.w();
    }

    @Override // u4.c
    public final float J(long j7) {
        return this.Q.J(j7);
    }

    @Override // u4.c
    public final int P(float f10) {
        return this.Q.P(f10);
    }

    @Override // v3.p0
    public final v3.o0 Q(int i10, int i11, Map map, r8.c cVar, r8.c cVar2) {
        return this.Q.Q(i10, i11, map, cVar, cVar2);
    }

    @Override // u4.c
    public final long Y(long j7) {
        return this.Q.Y(j7);
    }

    public final List a(int i10) {
        y0.w wVar = this.S;
        List list = (List) wVar.b(i10);
        if (list != null) {
            return list;
        }
        a0 a0Var = this.R;
        Object b10 = a0Var.b(i10);
        List E = this.Q.E(b10, this.P.a(i10, b10, a0Var.c(i10)));
        wVar.i(i10, E);
        return E;
    }

    @Override // u4.c
    public final float b() {
        return this.Q.b();
    }

    @Override // u4.c
    public final float b0(long j7) {
        return this.Q.b0(j7);
    }

    @Override // v3.p
    public final u4.m getLayoutDirection() {
        return this.Q.getLayoutDirection();
    }

    @Override // u4.c
    public final float j() {
        return this.Q.j();
    }

    @Override // u4.c
    public final long l0(float f10) {
        return this.Q.l0(f10);
    }

    @Override // v3.p
    public final boolean o() {
        return this.Q.o();
    }

    @Override // u4.c
    public final float t0(int i10) {
        return this.Q.t0(i10);
    }

    @Override // u4.c
    public final long v(float f10) {
        return this.Q.v(f10);
    }

    @Override // u4.c
    public final long x(long j7) {
        return this.Q.x(j7);
    }

    @Override // v3.p0
    public final v3.o0 x0(int i10, int i11, Map map, r8.c cVar) {
        return this.Q.x0(i10, i11, map, cVar);
    }

    @Override // u4.c
    public final float z(float f10) {
        return this.Q.z(f10);
    }

    @Override // u4.c
    public final float z0(float f10) {
        return this.Q.z0(f10);
    }
}
