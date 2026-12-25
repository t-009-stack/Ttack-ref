package com.oxprobabillity.hardtack;

import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l6 implements v3.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ fo f1889a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1890b;

    public l6(fo foVar, int i10) {
        this.f1889a = foVar;
        this.f1890b = i10;
    }

    @Override // v3.n0
    public final v3.o0 c(v3.p0 p0Var, List list, long j7) {
        int i10;
        boolean z3;
        int i11;
        boolean z10;
        s8.j.f("$this$Layout", p0Var);
        s8.j.f("m", list);
        boolean z11 = true;
        v3.c1 e = ((v3.m0) list.get(1)).e(u4.a.a(j7, 0, 0, 0, 0, 11));
        fo foVar = fo.S;
        fo foVar2 = this.f1889a;
        if (foVar2 == foVar) {
            i10 = 390;
        } else {
            i10 = 330;
        }
        int P = p0Var.P(i10);
        if (foVar2 != fo.Q && foVar2 != fo.R) {
            z3 = false;
        } else {
            z3 = true;
        }
        int P2 = (this.f1890b - e.Q) - p0Var.P(22);
        if (z3) {
            i11 = ((v3.m0) list.get(0)).f(u4.a.h(j7));
        } else {
            i11 = 0;
        }
        int max = Math.max(P2, Math.max(P, i11));
        v3.m0 m0Var = (v3.m0) list.get(0);
        int h6 = u4.a.h(j7);
        if (h6 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (max < 0) {
            z11 = false;
        }
        if (!(z11 & z10)) {
            u4.i.a("width and height must be >= 0");
        }
        v3.c1 e10 = m0Var.e(u4.b.h(h6, h6, max, max));
        return p0Var.x0(u4.a.h(j7), e10.Q + e.Q, d8.w.P, new b1.k0(10, e10, e));
    }
}
