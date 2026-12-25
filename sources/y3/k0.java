package y3;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Vibrator;
import android.view.View;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class k0 {

    /* renamed from: a, reason: collision with root package name */
    public static final k2.c0 f9745a = new k2.c0(g0.R);

    /* renamed from: b, reason: collision with root package name */
    public static final k2.v2 f9746b = new k2.r1(g0.S);

    /* renamed from: c, reason: collision with root package name */
    public static final k2.c0 f9747c = new k2.c0(n.T);

    /* renamed from: d, reason: collision with root package name */
    public static final k2.v2 f9748d = new k2.r1(g0.T);
    public static final k2.v2 e = new k2.r1(g0.U);

    /* renamed from: f, reason: collision with root package name */
    public static final k2.v2 f9749f = new k2.r1(g0.V);

    public static final void a(t tVar, r8.e eVar, k2.r rVar, int i10) {
        int i11;
        int i12;
        boolean z3;
        boolean areAllPrimitivesSupported;
        String str;
        boolean z10;
        rVar.d0(-520299287);
        if (rVar.i(tVar)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i13 = i11 | i10;
        if (rVar.i(eVar)) {
            i12 = 32;
        } else {
            i12 = 16;
        }
        int i14 = i13 | i12;
        if ((i14 & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i14 & 1, z3)) {
            Context context = tVar.getContext();
            Object Q = rVar.Q();
            Object obj = k2.m.f5607a;
            if (Q == obj) {
                Q = new r0(context);
                rVar.m0(Q);
            }
            r0 r0Var = (r0) Q;
            l viewTreeOwners = tVar.getViewTreeOwners();
            if (viewTreeOwners != null) {
                e6.e eVar2 = viewTreeOwners.f9753b;
                Object Q2 = rVar.Q();
                if (Q2 == obj) {
                    Object parent = tVar.getParent();
                    s8.j.d("null cannot be cast to non-null type android.view.View", parent);
                    View view = (View) parent;
                    Object tag = view.getTag(2131296340);
                    LinkedHashMap linkedHashMap = null;
                    if (tag instanceof String) {
                        str = (String) tag;
                    } else {
                        str = null;
                    }
                    if (str == null) {
                        str = String.valueOf(view.getId());
                    }
                    String str2 = v2.g.class.getSimpleName() + ':' + str;
                    b2.s b10 = eVar2.b();
                    Bundle g5 = b10.g(str2);
                    if (g5 != null) {
                        linkedHashMap = new LinkedHashMap();
                        for (String str3 : g5.keySet()) {
                            ArrayList parcelableArrayList = g5.getParcelableArrayList(str3);
                            s8.j.d("null cannot be cast to non-null type java.util.ArrayList<kotlin.Any?>", parcelableArrayList);
                            linkedHashMap.put(str3, parcelableArrayList);
                        }
                    }
                    n nVar = n.U;
                    k2.v2 v2Var = v2.j.f8996a;
                    v2.i iVar = new v2.i(linkedHashMap, nVar);
                    try {
                        b10.D(str2, new b.f(1, iVar));
                        z10 = true;
                    } catch (IllegalArgumentException unused) {
                        z10 = false;
                    }
                    Object h1Var = new h1(iVar, new i1(z10, b10, str2));
                    rVar.m0(h1Var);
                    Q2 = h1Var;
                }
                Object obj2 = (h1) Q2;
                boolean i15 = rVar.i(obj2);
                Object Q3 = rVar.Q();
                if (i15 || Q3 == obj) {
                    Q3 = new a1.h(24, obj2);
                    rVar.m0(Q3);
                }
                k2.s.d(c8.a0.f1343a, (r8.c) Q3, rVar);
                Object Q4 = rVar.Q();
                if (Q4 == obj) {
                    if (Build.VERSION.SDK_INT >= 31) {
                        areAllPrimitivesSupported = ((Vibrator) context.getSystemService(Vibrator.class)).areAllPrimitivesSupported(1, 7, 2);
                        if (areAllPrimitivesSupported) {
                            Q4 = new m3.b(tVar.getView(), 1);
                            rVar.m0(Q4);
                        }
                    }
                    Q4 = new Object();
                    rVar.m0(Q4);
                }
                m3.a aVar = (m3.a) Q4;
                Configuration configuration = tVar.getConfiguration();
                Object Q5 = rVar.Q();
                if (Q5 == obj) {
                    Q5 = new d4.c();
                    rVar.m0(Q5);
                }
                d4.c cVar = (d4.c) Q5;
                Object Q6 = rVar.Q();
                Object obj3 = Q6;
                if (Q6 == obj) {
                    Configuration configuration2 = new Configuration();
                    if (configuration != null) {
                        configuration2.setTo(configuration);
                    }
                    rVar.m0(configuration2);
                    obj3 = configuration2;
                }
                Configuration configuration3 = (Configuration) obj3;
                Object Q7 = rVar.Q();
                if (Q7 == obj) {
                    Q7 = new i0(configuration3, cVar);
                    rVar.m0(Q7);
                }
                i0 i0Var = (i0) Q7;
                boolean i16 = rVar.i(context);
                Object Q8 = rVar.Q();
                if (i16 || Q8 == obj) {
                    Q8 = new a1.f(6, context, i0Var);
                    rVar.m0(Q8);
                }
                k2.s.d(cVar, (r8.c) Q8, rVar);
                Object Q9 = rVar.Q();
                if (Q9 == obj) {
                    Q9 = new d4.d();
                    rVar.m0(Q9);
                }
                d4.d dVar = (d4.d) Q9;
                Object Q10 = rVar.Q();
                if (Q10 == obj) {
                    Q10 = new j0(dVar);
                    rVar.m0(Q10);
                }
                j0 j0Var = (j0) Q10;
                boolean i17 = rVar.i(context);
                Object Q11 = rVar.Q();
                if (i17 || Q11 == obj) {
                    Q11 = new a1.f(7, context, j0Var);
                    rVar.m0(Q11);
                }
                k2.s.d(dVar, (r8.c) Q11, rVar);
                k2.r1 r1Var = e1.f9713v;
                k2.s.b(new k2.s1[]{f9745a.a(tVar.getConfiguration()), f9746b.a(context), x5.e.f9490a.a(viewTreeOwners.f9752a), f6.a.f3709a.a(eVar2), v2.j.f8996a.a(obj2), f9749f.a(tVar.getView()), f9748d.a(cVar), e.a(dVar), r1Var.a(Boolean.valueOf(((Boolean) rVar.k(r1Var)).booleanValue() | tVar.getScrollCaptureInProgress$ui())), e1.f9703l.a(aVar)}, s2.i.c(1059770793, new h0(tVar, r0Var, eVar), rVar), rVar, 56);
            } else {
                throw new IllegalStateException("Called when the ViewTreeOwnersAvailability is not yet in Available state");
            }
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new a3.g(tVar, eVar, i10);
        }
    }

    public static final void b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }
}
