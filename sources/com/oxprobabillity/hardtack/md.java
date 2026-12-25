package com.oxprobabillity.hardtack;

import android.content.Context;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class md {

    /* renamed from: a, reason: collision with root package name */
    public static final List f1917a = z.c.K("mappin", "house.fill", "person.3.fill", "shippingbox.fill", "drop.fill", "tent.fill", "car.fill", "exclamationmark.triangle.fill", "leaf.fill", "antenna.radiowaves.left.and.right");

    public static final void a(int i10, int i11, k2.r rVar, boolean z3) {
        int i12;
        int i13;
        boolean z10;
        boolean z11;
        rVar.d0(1740931409);
        if (rVar.h(z3)) {
            i12 = 4;
        } else {
            i12 = 2;
        }
        int i14 = i12 | i11;
        if (rVar.e(i10)) {
            i13 = 32;
        } else {
            i13 = 16;
        }
        int i15 = i14 | i13;
        boolean z12 = true;
        if ((i15 & 19) != 18) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (rVar.T(i15 & 1, z10)) {
            androidx.lifecycle.t tVar = (androidx.lifecycle.t) rVar.k(x5.e.f9490a);
            Context context = (Context) rVar.k(y3.k0.f9746b);
            Object Q = rVar.Q();
            Object obj = k2.m.f5607a;
            Object obj2 = Q;
            if (Q == obj) {
                id idVar = new id(context);
                org.maplibre.android.maps.f0 f0Var = idVar.f1780h;
                f0Var.getClass();
                dd ddVar = new dd(idVar, i10);
                org.maplibre.android.maps.v vVar = f0Var.T;
                if (vVar == null) {
                    f0Var.Q.f7329a.add(ddVar);
                } else {
                    ddVar.a(vVar);
                }
                rVar.m0(idVar);
                obj2 = idVar;
            }
            id idVar2 = (id) obj2;
            Object Q2 = rVar.Q();
            if (Q2 == obj) {
                Q2 = k2.s.x(tVar.g().f495c);
                rVar.m0(Q2);
            }
            k2.z0 z0Var = (k2.z0) Q2;
            boolean i16 = rVar.i(tVar) | rVar.i(idVar2);
            Object Q3 = rVar.Q();
            if (i16 || Q3 == obj) {
                Q3 = new q2(tVar, idVar2, z0Var, 1);
                rVar.m0(Q3);
            }
            k2.s.d(tVar, (r8.c) Q3, rVar);
            if (z3 && ((androidx.lifecycle.o) z0Var.getValue()).compareTo(androidx.lifecycle.o.S) >= 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            Boolean valueOf = Boolean.valueOf(z11);
            boolean h6 = rVar.h(z11) | rVar.i(idVar2);
            Object Q4 = rVar.Q();
            if (h6 || Q4 == obj) {
                Q4 = new c.d(z11, idVar2, 4);
                rVar.m0(Q4);
            }
            k2.s.d(valueOf, (r8.c) Q4, rVar);
            Boolean valueOf2 = Boolean.valueOf(z11);
            boolean h10 = rVar.h(z11) | rVar.i(idVar2);
            Object Q5 = rVar.Q();
            if (h10 || Q5 == obj) {
                Q5 = new kd(z11, idVar2, (h8.c) null);
                rVar.m0(Q5);
            }
            k2.s.g(idVar2, valueOf2, (r8.e) Q5, rVar);
            boolean i17 = rVar.i(idVar2);
            Object Q6 = rVar.Q();
            if (i17 || Q6 == obj) {
                Q6 = new a8.m(13, idVar2);
                rVar.m0(Q6);
            }
            r8.c cVar = (r8.c) Q6;
            j1.d0 d0Var = j1.u1.f5064c;
            if ((i15 & 14) != 4) {
                z12 = false;
            }
            Object Q7 = rVar.Q();
            if (z12 || Q7 == obj) {
                Q7 = new h(5, z3);
                rVar.m0(Q7);
            }
            x4.j.b(cVar, d0Var, (r8.c) Q7, rVar, 48, 0);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new q5(i10, i11, 1, z3);
        }
    }
}
