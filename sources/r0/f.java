package r0;

import b1.z;
import f0.a0;
import f0.c0;
import f0.s1;
import java.util.ArrayList;
import java.util.Collection;
import z.p1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f implements c0 {
    public final c0 P;
    public final f0.b Q;
    public final i R;
    public final g S;

    public f(c0 c0Var, g gVar, z zVar) {
        this.P = c0Var;
        this.S = gVar;
        this.Q = new f0.b(c0Var.q());
        this.R = new i(c0Var.o());
    }

    @Override // f0.c0
    public final q6.a a() {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // f0.c0
    public final s1 c() {
        return this.P.c();
    }

    @Override // z.o1
    public final void f(p1 p1Var) {
        f2.a.e();
        this.S.f(p1Var);
    }

    @Override // z.o1
    public final void g(p1 p1Var) {
        f2.a.e();
        this.S.g(p1Var);
    }

    @Override // f0.c0
    public final void h(Collection collection) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // f0.c0
    public final void j(ArrayList arrayList) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // f0.c0
    public final boolean l() {
        return false;
    }

    @Override // z.o1
    public final void m(p1 p1Var) {
        f2.a.e();
        this.S.m(p1Var);
    }

    @Override // f0.c0
    public final a0 o() {
        return this.R;
    }

    @Override // z.o1
    public final void p(p1 p1Var) {
        f2.a.e();
        this.S.p(p1Var);
    }

    @Override // f0.c0
    public final f0.z q() {
        return this.Q;
    }
}
