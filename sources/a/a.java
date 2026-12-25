package a;

import a8.u;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.View;
import b.b0;
import b.d0;
import b1.e2;
import b1.v1;
import b6.c;
import c.h;
import com.oxprobabillity.hardtack.i1;
import d.b;
import f0.j2;
import f0.l2;
import f0.n2;
import f0.o2;
import f2.f;
import f3.q0;
import f3.s;
import java.util.ArrayList;
import k2.m;
import k2.r;
import k2.t1;
import k3.d;
import k3.e;
import k3.g0;
import k3.i;
import k3.o;
import k3.q;
import k3.w;
import k3.y;
import k3.z;
import s8.j;
import y3.k0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static e f0a;

    /* renamed from: b, reason: collision with root package name */
    public static e f1b;

    /* renamed from: c, reason: collision with root package name */
    public static e f2c;

    /* renamed from: d, reason: collision with root package name */
    public static e f3d;
    public static e e;

    /* renamed from: f, reason: collision with root package name */
    public static e f4f;

    /* renamed from: g, reason: collision with root package name */
    public static e f5g;

    /* renamed from: h, reason: collision with root package name */
    public static e f6h;

    /* renamed from: i, reason: collision with root package name */
    public static e f7i;

    /* renamed from: j, reason: collision with root package name */
    public static e f8j;

    /* renamed from: k, reason: collision with root package name */
    public static e f9k;

    /* renamed from: l, reason: collision with root package name */
    public static e f10l;

    /* renamed from: m, reason: collision with root package name */
    public static e f11m;

    /* renamed from: n, reason: collision with root package name */
    public static e f12n;

    /* renamed from: o, reason: collision with root package name */
    public static e f13o;

    /* renamed from: p, reason: collision with root package name */
    public static e f14p;

    /* renamed from: q, reason: collision with root package name */
    public static e f15q;

    /* renamed from: r, reason: collision with root package name */
    public static e f16r;

    /* renamed from: s, reason: collision with root package name */
    public static e f17s;

    /* renamed from: t, reason: collision with root package name */
    public static e f18t;

    /* renamed from: u, reason: collision with root package name */
    public static e f19u;

    /* renamed from: v, reason: collision with root package name */
    public static e f20v;

    public static final e A() {
        e eVar = f1b;
        if (eVar != null) {
            return eVar;
        }
        d dVar = new d("AutoMirrored.Rounded.WrapText", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 d10 = e2.a.d(5.0f, 7.0f, 14.0f);
        d10.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        d10.s(-0.45f, -1.0f, -1.0f, -1.0f);
        d10.o(5.0f, 5.0f);
        d10.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        d10.s(0.45f, 1.0f, 1.0f, 1.0f);
        a1.a.u(d10, 16.83f, 11.0f, 5.0f, 11.0f);
        d10.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        d10.s(0.45f, 1.0f, 1.0f, 1.0f);
        d10.m(12.13f);
        d10.i(1.0f, 0.0f, 1.93f, 0.67f, 2.09f, 1.66f);
        d10.i(0.21f, 1.25f, -0.76f, 2.34f, -1.97f, 2.34f);
        d10.o(15.0f, 17.0f);
        d10.w(-0.79f);
        d10.i(0.0f, -0.45f, -0.54f, -0.67f, -0.85f, -0.35f);
        d10.p(-1.79f, 1.79f);
        d10.i(-0.2f, 0.2f, -0.2f, 0.51f, 0.0f, 0.71f);
        d10.p(1.79f, 1.79f);
        d10.i(0.32f, 0.32f, 0.85f, 0.09f, 0.85f, -0.35f);
        d10.o(15.0f, 19.0f);
        d10.m(2.0f);
        d10.i(2.34f, 0.0f, 4.21f, -2.01f, 3.98f, -4.39f);
        d10.i(-0.2f, -2.08f, -2.06f, -3.61f, -4.15f, -3.61f);
        a1.a.u(d10, 9.0f, 17.0f, 5.0f, 17.0f);
        d10.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        d10.s(0.45f, 1.0f, 1.0f, 1.0f);
        d10.m(4.0f);
        d10.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        d10.s(-0.45f, -1.0f, -1.0f, -1.0f);
        d10.e();
        d.a(dVar, d10.P, q0Var);
        e b10 = dVar.b();
        f1b = b10;
        return b10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00d4, code lost:
    
        if (r4 <= (r6.getHeight() * r6.getWidth())) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static f0.o2 B(int r5, android.util.Size r6, f0.m r7, int r8, f0.m2 r9, f0.j2 r10) {
        /*
            java.lang.String r0 = "size"
            s8.j.f(r0, r6)
            java.lang.String r0 = "surfaceSizeDefinition"
            s8.j.f(r0, r7)
            java.util.HashMap r0 = r7.f3249f
            java.lang.String r1 = "configSource"
            s8.j.f(r1, r9)
            java.lang.String r1 = "streamUseCase"
            s8.j.f(r1, r10)
            java.util.LinkedHashMap r1 = f0.o2.f3257h
            java.lang.Integer r2 = java.lang.Integer.valueOf(r5)
            java.lang.Object r1 = r1.get(r2)
            f0.n2 r1 = (f0.n2) r1
            if (r1 != 0) goto L26
            f0.n2 r1 = f0.n2.P
        L26:
            f0.l2 r2 = f0.l2.f3243f0
            android.util.Size r3 = m0.a.f6457a
            int r3 = r6.getWidth()
            int r4 = r6.getHeight()
            int r4 = r4 * r3
            r3 = 1
            if (r8 != r3) goto L62
            java.util.HashMap r6 = r7.f3246b
            java.lang.Integer r8 = java.lang.Integer.valueOf(r5)
            java.lang.Object r6 = r6.get(r8)
            android.util.Size r6 = (android.util.Size) r6
            int r6 = m0.a.a(r6)
            if (r4 > r6) goto L4c
            f0.l2 r2 = f0.l2.T
            goto Leb
        L4c:
            java.util.HashMap r6 = r7.f3248d
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Object r5 = r6.get(r5)
            android.util.Size r5 = (android.util.Size) r5
            int r5 = m0.a.a(r5)
            if (r4 > r5) goto Leb
            f0.l2 r2 = f0.l2.X
            goto Leb
        L62:
            f0.m2 r3 = f0.m2.P
            if (r9 != r3) goto L92
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Object r5 = r0.get(r5)
            android.util.Size r5 = (android.util.Size) r5
            f0.l2[] r7 = f0.o2.f3255f
            int r8 = r7.length
            r9 = 0
        L74:
            if (r9 >= r8) goto L85
            r0 = r7[r9]
            android.util.Size r3 = r0.Q
            boolean r3 = r6.equals(r3)
            if (r3 == 0) goto L82
            r2 = r0
            goto L85
        L82:
            int r9 = r9 + 1
            goto L74
        L85:
            f0.l2 r7 = f0.l2.f3243f0
            if (r2 != r7) goto Leb
            boolean r5 = r6.equals(r5)
            if (r5 == 0) goto Leb
            f0.l2 r2 = f0.l2.f3239b0
            goto Leb
        L92:
            android.util.Size r6 = r7.f3245a
            int r6 = m0.a.a(r6)
            if (r4 > r6) goto L9d
            f0.l2 r2 = f0.l2.R
            goto Leb
        L9d:
            android.util.Size r6 = r7.f3247c
            int r6 = m0.a.a(r6)
            if (r4 > r6) goto La8
            f0.l2 r2 = f0.l2.U
            goto Leb
        La8:
            android.util.Size r6 = r7.e
            int r6 = m0.a.a(r6)
            if (r4 > r6) goto Lb3
            f0.l2 r2 = f0.l2.f3238a0
            goto Leb
        Lb3:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r5)
            java.lang.Object r6 = r0.get(r6)
            android.util.Size r6 = (android.util.Size) r6
            java.util.HashMap r7 = r7.f3252i
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Object r5 = r7.get(r5)
            android.util.Size r5 = (android.util.Size) r5
            if (r6 == 0) goto Ld6
            int r7 = r6.getWidth()
            int r6 = r6.getHeight()
            int r6 = r6 * r7
            if (r4 > r6) goto Ldc
        Ld6:
            r6 = 2
            if (r8 == r6) goto Ldc
            f0.l2 r2 = f0.l2.f3239b0
            goto Leb
        Ldc:
            if (r5 == 0) goto Leb
            int r6 = r5.getWidth()
            int r5 = r5.getHeight()
            int r5 = r5 * r6
            if (r4 > r5) goto Leb
            f0.l2 r2 = f0.l2.f3242e0
        Leb:
            f0.o2 r5 = c(r1, r2, r10)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: a.a.B(int, android.util.Size, f0.m, int, f0.m2, f0.j2):f0.o2");
    }

    public static final double C(long j7) {
        return ((j7 >>> 11) * 2048) + (j7 & 2047);
    }

    public static final void a(boolean z3, r8.a aVar, r rVar, int i10, int i11) {
        boolean z10;
        int i12;
        int i13;
        boolean z11;
        boolean z12;
        c cVar;
        e2 e2Var;
        d0 d0Var;
        boolean z13;
        boolean z14;
        Object obj;
        Object obj2;
        int i14;
        rVar.d0(-361453782);
        int i15 = i11 & 1;
        if (i15 != 0) {
            i13 = i10 | 6;
            z10 = z3;
        } else {
            z10 = z3;
            if (rVar.h(z10)) {
                i12 = 4;
            } else {
                i12 = 2;
            }
            i13 = i12 | i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar.i(aVar)) {
                i14 = 32;
            } else {
                i14 = 16;
            }
            i13 |= i14;
        }
        if ((i13 & 19) != 18) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (rVar.T(i13 & 1, z11)) {
            if (i15 != 0) {
                z12 = true;
            } else {
                z12 = z10;
            }
            Object obj3 = (c) rVar.k(c6.a.f1335a);
            b0 b0Var = null;
            if (obj3 == null) {
                rVar.c0(950836184);
                View view = (View) rVar.k(k0.f9749f);
                j.f("<this>", view);
                while (true) {
                    if (view != null) {
                        Object tag = view.getTag(2131296489);
                        if (tag instanceof c) {
                            obj2 = (c) tag;
                        } else {
                            obj2 = null;
                        }
                        if (obj2 != null) {
                            obj3 = obj2;
                            break;
                        }
                        Object q8 = f.q(view);
                        if (q8 instanceof View) {
                            view = (View) q8;
                        } else {
                            view = null;
                        }
                    } else {
                        obj3 = null;
                        break;
                    }
                }
                rVar.q(false);
            } else {
                rVar.c0(950834231);
                rVar.q(false);
            }
            if (obj3 == null) {
                rVar.c0(535274673);
                obj3 = (d0) rVar.k(c.j.f1172a);
                if (obj3 == null) {
                    rVar.c0(1208426157);
                    View view2 = (View) rVar.k(k0.f9749f);
                    j.f("<this>", view2);
                    while (true) {
                        if (view2 != null) {
                            Object tag2 = view2.getTag(2131296490);
                            if (tag2 instanceof d0) {
                                obj = (d0) tag2;
                            } else {
                                obj = null;
                            }
                            if (obj != null) {
                                obj3 = obj;
                                break;
                            }
                            Object q10 = f.q(view2);
                            if (q10 instanceof View) {
                                view2 = (View) q10;
                            } else {
                                view2 = null;
                            }
                        } else {
                            obj3 = null;
                            break;
                        }
                    }
                    rVar.q(false);
                } else {
                    rVar.c0(1208423708);
                    rVar.q(false);
                }
                if (obj3 == null) {
                    rVar.c0(1208428160);
                    Object obj4 = (Context) rVar.k(k0.f9746b);
                    while (true) {
                        if (obj4 instanceof ContextWrapper) {
                            if (obj4 instanceof d0) {
                                break;
                            } else {
                                obj4 = ((ContextWrapper) obj4).getBaseContext();
                            }
                        } else {
                            obj4 = null;
                            break;
                        }
                    }
                    obj3 = (d0) obj4;
                    rVar.q(false);
                } else {
                    rVar.c0(1208423789);
                    rVar.q(false);
                }
                rVar.q(false);
            } else {
                rVar.c0(535271790);
                rVar.q(false);
            }
            if (obj3 != null) {
                boolean g5 = rVar.g(obj3);
                Object Q = rVar.Q();
                Object obj5 = m.f5607a;
                if (g5 || Q == obj5) {
                    if (obj3 instanceof c) {
                        cVar = (c) obj3;
                    } else {
                        cVar = null;
                    }
                    if (cVar != null) {
                        e2Var = cVar.c();
                    } else {
                        e2Var = null;
                    }
                    if (obj3 instanceof d0) {
                        d0Var = (d0) obj3;
                    } else {
                        d0Var = null;
                    }
                    if (d0Var != null) {
                        b0Var = d0Var.a();
                    }
                    Q = new b(e2Var, b0Var);
                    rVar.m0(Q);
                }
                Object obj6 = (b) Q;
                long j7 = rVar.T;
                boolean g10 = rVar.g(obj6) | rVar.f(j7);
                Object Q2 = rVar.Q();
                Object obj7 = Q2;
                if (g10 || Q2 == obj5) {
                    h hVar = new h(new c.c(j7, obj3));
                    hVar.f1170c = new v1(2);
                    rVar.m0(hVar);
                    obj7 = hVar;
                }
                Object obj8 = (h) obj7;
                rVar.c0(-585307852);
                boolean i16 = rVar.i(obj8);
                if ((i13 & 112) == 32) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                boolean z15 = i16 | z13;
                Object Q3 = rVar.Q();
                if (z15 || Q3 == obj5) {
                    Q3 = new u(8, obj8, aVar);
                    rVar.m0(Q3);
                }
                k2.s.i((r8.a) Q3, rVar);
                Boolean valueOf = Boolean.valueOf(z12);
                boolean i17 = rVar.i(obj8);
                int i18 = i13 & 14;
                if (i18 == 4) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                boolean z16 = i17 | z14;
                Object Q4 = rVar.Q();
                if (z16 || Q4 == obj5) {
                    Q4 = new c.d(obj8, z12, 0);
                    rVar.m0(Q4);
                }
                f2.d.d(valueOf, obj8, null, (r8.c) Q4, rVar, i18);
                boolean i19 = rVar.i(obj6) | rVar.i(obj8);
                Object Q5 = rVar.Q();
                if (i19 || Q5 == obj5) {
                    Q5 = new b1.k0(6, obj6, obj8);
                    rVar.m0(Q5);
                }
                k2.s.c(obj6, obj8, (r8.c) Q5, rVar);
                rVar.q(false);
                z10 = z12;
            } else {
                throw new IllegalStateException("No NavigationEventDispatcherOwner was provided via LocalNavigationEventDispatcherOwner and no OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner. Please provide one of the two.");
            }
        } else {
            rVar.W();
        }
        t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new c.e(z10, aVar, i10, i11);
        }
    }

    public static void b(StringBuilder sb2, Object obj, r8.c cVar) {
        boolean z3;
        if (cVar != null) {
            sb2.append((CharSequence) cVar.g(obj));
            return;
        }
        if (obj == null) {
            z3 = true;
        } else {
            z3 = obj instanceof CharSequence;
        }
        if (z3) {
            sb2.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            sb2.append(((Character) obj).charValue());
        } else {
            sb2.append((CharSequence) obj.toString());
        }
    }

    public static o2 c(n2 n2Var, l2 l2Var, j2 j2Var) {
        j.f("size", l2Var);
        j.f("streamUseCase", j2Var);
        return new o2(n2Var, l2Var, j2Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0015, code lost:
    
        r4 = r4.getValue("android:text");
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x001b, code lost:
    
        r4 = r4.getText();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void d(a3.h r6, android.util.LongSparseArray r7) {
        /*
            int r0 = r7.size()
            r1 = 0
        L5:
            if (r1 >= r0) goto L5b
            long r2 = r7.keyAt(r1)
            java.lang.Object r4 = r7.get(r2)
            android.view.translation.ViewTranslationResponse r4 = a3.c.p(r4)
            if (r4 == 0) goto L58
            android.view.translation.TranslationResponseValue r4 = a3.c.m(r4)
            if (r4 == 0) goto L58
            java.lang.CharSequence r4 = a3.c.q(r4)
            if (r4 == 0) goto L58
            y0.k r5 = r6.c()
            int r2 = (int) r2
            java.lang.Object r2 = r5.b(r2)
            f4.s r2 = (f4.s) r2
            if (r2 == 0) goto L58
            f4.r r2 = r2.f3670a
            if (r2 == 0) goto L58
            f4.n r2 = r2.f3667d
            f4.z r3 = f4.m.f3647l
            y0.h0 r2 = r2.P
            java.lang.Object r2 = r2.g(r3)
            if (r2 != 0) goto L3f
            r2 = 0
        L3f:
            f4.a r2 = (f4.a) r2
            if (r2 == 0) goto L58
            c8.e r2 = r2.f3605b
            r8.c r2 = (r8.c) r2
            if (r2 == 0) goto L58
            i4.g r3 = new i4.g
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            java.lang.Object r2 = r2.g(r3)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
        L58:
            int r1 = r1 + 1
            goto L5
        L5b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: a.a.d(a3.h, android.util.LongSparseArray):void");
    }

    public static final e e() {
        e eVar = f2c;
        if (eVar != null) {
            return eVar;
        }
        d dVar = new d("Rounded.Air", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 h6 = a1.a.h(14.35f, 17.95f);
        h6.i(-0.28f, 0.89f, -1.01f, 1.62f, -1.9f, 1.9f);
        h6.i(-1.51f, 0.48f, -2.94f, -0.23f, -3.59f, -1.42f);
        h6.h(8.51f, 17.78f, 9.03f, 17.0f, 9.77f, 17.0f);
        h6.m(0.01f);
        h6.i(0.34f, 0.0f, 0.68f, 0.16f, 0.84f, 0.46f);
        h6.i(0.17f, 0.32f, 0.5f, 0.54f, 0.89f, 0.54f);
        h6.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        h6.s(-0.45f, -1.0f, -1.0f, -1.0f);
        h6.l(3.0f);
        h6.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        h6.w(0.0f);
        h6.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        h6.m(8.5f);
        h6.h(13.46f, 14.0f, 15.0f, 15.9f, 14.35f, 17.95f);
        h6.e();
        h6.q(18.91f, 5.67f);
        h6.i(-0.29f, -1.26f, -1.32f, -2.29f, -2.58f, -2.58f);
        h6.i(-1.76f, -0.4f, -3.37f, 0.53f, -4.02f, 1.98f);
        h6.h(12.0f, 5.74f, 12.48f, 6.5f, 13.21f, 6.5f);
        h6.m(0.0f);
        h6.i(0.39f, 0.0f, 0.75f, -0.22f, 0.9f, -0.57f);
        h6.h(14.34f, 5.38f, 14.87f, 5.0f, 15.5f, 5.0f);
        h6.h(16.33f, 5.0f, 17.0f, 5.67f, 17.0f, 6.5f);
        h6.r(16.33f, 8.0f, 15.5f, 8.0f);
        h6.l(3.0f);
        h6.h(2.45f, 8.0f, 2.0f, 8.45f, 2.0f, 9.0f);
        h6.w(0.0f);
        h6.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        h6.m(12.5f);
        h6.h(17.7f, 10.0f, 19.43f, 7.96f, 18.91f, 5.67f);
        a1.a.u(h6, 18.4f, 11.0f, 3.0f, 11.0f);
        h6.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        h6.w(0.0f);
        h6.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        h6.m(15.5f);
        h6.i(0.83f, 0.0f, 1.5f, 0.67f, 1.5f, 1.5f);
        h6.i(0.0f, 0.63f, -0.38f, 1.16f, -0.93f, 1.39f);
        h6.i(-0.36f, 0.15f, -0.57f, 0.51f, -0.57f, 0.9f);
        h6.w(0.0f);
        h6.i(0.0f, 0.73f, 0.76f, 1.21f, 1.43f, 0.91f);
        h6.i(1.43f, -0.64f, 2.35f, -2.21f, 2.0f, -3.93f);
        h6.h(21.59f, 12.13f, 20.07f, 11.0f, 18.4f, 11.0f);
        h6.e();
        d.a(dVar, h6.P, q0Var);
        e b10 = dVar.b();
        f2c = b10;
        return b10;
    }

    public static final e f() {
        e eVar = f3d;
        if (eVar != null) {
            return eVar;
        }
        d dVar = new d("Rounded.Backpack", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i1Var = new i1(3);
        i1Var.q(20.0f, 8.0f);
        i1Var.w(12.0f);
        i1Var.i(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        i1Var.l(6.0f);
        i1Var.i(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        i1Var.v(8.0f);
        i1Var.i(0.0f, -1.86f, 1.28f, -3.41f, 3.0f, -3.86f);
        i1Var.v(3.5f);
        i1Var.h(7.0f, 2.67f, 7.67f, 2.0f, 8.5f, 2.0f);
        i1Var.m(0.0f);
        i1Var.h(9.33f, 2.0f, 10.0f, 2.67f, 10.0f, 3.5f);
        i1Var.v(4.0f);
        i1Var.m(4.0f);
        i1Var.v(3.5f);
        i1Var.h(14.0f, 2.67f, 14.67f, 2.0f, 15.5f, 2.0f);
        i1Var.m(0.0f);
        i1Var.h(16.33f, 2.0f, 17.0f, 2.67f, 17.0f, 3.5f);
        i1Var.w(0.64f);
        i1Var.h(18.72f, 4.59f, 20.0f, 6.14f, 20.0f, 8.0f);
        a1.a.u(i1Var, 6.0f, 13.0f, 6.0f, 13.0f);
        i1Var.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        i1Var.m(9.0f);
        i1Var.w(1.0f);
        i1Var.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        i1Var.m(0.0f);
        i1Var.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        i1Var.w(-2.0f);
        i1Var.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        i1Var.l(7.0f);
        i1Var.h(6.45f, 12.0f, 6.0f, 12.45f, 6.0f, 13.0f);
        i1Var.e();
        d.a(dVar, i1Var.P, q0Var);
        e b10 = dVar.b();
        f3d = b10;
        return b10;
    }

    public static final e g() {
        e eVar = e;
        if (eVar != null) {
            return eVar;
        }
        d dVar = new d("Rounded.Bolt", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i11 = a1.a.i(10.67f, 21.0f, 10.67f, 21.0f);
        i11.i(-0.35f, 0.0f, -0.62f, -0.31f, -0.57f, -0.66f);
        i11.o(11.0f, 14.0f);
        i11.l(7.5f);
        i11.i(-0.88f, 0.0f, -0.33f, -0.75f, -0.31f, -0.78f);
        i11.i(1.26f, -2.23f, 3.15f, -5.53f, 5.65f, -9.93f);
        i11.i(0.1f, -0.18f, 0.3f, -0.29f, 0.5f, -0.29f);
        i11.m(0.0f);
        i11.i(0.35f, 0.0f, 0.62f, 0.31f, 0.57f, 0.66f);
        i11.o(13.01f, 10.0f);
        i11.m(3.51f);
        i11.i(0.4f, 0.0f, 0.62f, 0.19f, 0.4f, 0.66f);
        i11.i(-3.29f, 5.74f, -5.2f, 9.09f, -5.75f, 10.05f);
        i11.h(11.07f, 20.89f, 10.88f, 21.0f, 10.67f, 21.0f);
        i11.e();
        d.a(dVar, i11.P, q0Var);
        e b10 = dVar.b();
        e = b10;
        return b10;
    }

    public static final e h() {
        e eVar = f4f;
        if (eVar != null) {
            return eVar;
        }
        d dVar = new d("Rounded.Campaign", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        long j7 = s.f3582b;
        q0 q0Var = new q0(j7);
        i1 i11 = a1.a.i(18.0f, 12.0f, 18.0f, 12.0f);
        i11.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        i11.m(2.0f);
        i11.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        i11.w(0.0f);
        i11.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        i11.m(-2.0f);
        i11.h(18.45f, 11.0f, 18.0f, 11.45f, 18.0f, 12.0f);
        i11.e();
        q0 f10 = e2.a.f(dVar, i11.P, q0Var, j7);
        i1 h6 = a1.a.h(16.59f, 16.82f);
        h6.i(-0.33f, 0.44f, -0.24f, 1.05f, 0.2f, 1.37f);
        h6.i(0.53f, 0.39f, 1.09f, 0.81f, 1.62f, 1.21f);
        h6.i(0.44f, 0.33f, 1.06f, 0.24f, 1.38f, -0.2f);
        h6.i(0.0f, -0.01f, 0.01f, -0.01f, 0.01f, -0.02f);
        h6.i(0.33f, -0.44f, 0.24f, -1.06f, -0.2f, -1.38f);
        h6.i(-0.53f, -0.4f, -1.09f, -0.82f, -1.61f, -1.21f);
        h6.i(-0.44f, -0.33f, -1.06f, -0.23f, -1.39f, 0.21f);
        h6.h(16.6f, 16.81f, 16.59f, 16.82f, 16.59f, 16.82f);
        h6.e();
        q0 f11 = e2.a.f(dVar, h6.P, f10, j7);
        i1 h10 = a1.a.h(19.81f, 4.81f);
        h10.i(0.0f, -0.01f, -0.01f, -0.01f, -0.01f, -0.02f);
        h10.i(-0.33f, -0.44f, -0.95f, -0.53f, -1.38f, -0.2f);
        h10.i(-0.53f, 0.4f, -1.1f, 0.82f, -1.62f, 1.22f);
        h10.i(-0.44f, 0.33f, -0.52f, 0.95f, -0.19f, 1.38f);
        h10.i(0.0f, 0.01f, 0.01f, 0.01f, 0.01f, 0.02f);
        h10.i(0.33f, 0.44f, 0.94f, 0.53f, 1.38f, 0.2f);
        h10.i(0.53f, -0.39f, 1.09f, -0.82f, 1.62f, -1.22f);
        h10.h(20.05f, 5.87f, 20.13f, 5.25f, 19.81f, 4.81f);
        h10.e();
        q0 f12 = e2.a.f(dVar, h10.P, f11, j7);
        i1 i1Var = new i1(3);
        i1Var.q(8.0f, 9.0f);
        i1Var.l(4.0f);
        i1Var.i(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        i1Var.w(2.0f);
        i1Var.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        i1Var.m(1.0f);
        i1Var.w(3.0f);
        i1Var.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        i1Var.m(0.0f);
        i1Var.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        i1Var.w(-3.0f);
        i1Var.m(1.0f);
        i1Var.p(5.0f, 3.0f);
        i1Var.v(6.0f);
        i1Var.o(8.0f, 9.0f);
        i1Var.e();
        q0 f13 = e2.a.f(dVar, i1Var.P, f12, j7);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new k3.m(15.5f, 12.0f));
        arrayList.add(new k3.r(0.0f, -1.33f, -0.58f, -2.53f, -1.5f, -3.35f));
        arrayList.add(new y(6.69f));
        arrayList.add(new k3.j(14.92f, 14.53f, 15.5f, 13.33f, 15.5f, 12.0f));
        arrayList.add(i.f5820c);
        d.a(dVar, arrayList, f13);
        e b10 = dVar.b();
        f4f = b10;
        return b10;
    }

    public static final e i() {
        e eVar = f5g;
        if (eVar != null) {
            return eVar;
        }
        d dVar = new d("Rounded.CleanHands", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 e10 = e2.a.e(14.99f, 7.0f, 1.37f, -0.63f);
        e10.o(16.99f, 5.0f);
        e10.p(0.63f, 1.37f);
        e10.o(18.99f, 7.0f);
        e10.p(-1.37f, 0.63f);
        e10.o(16.99f, 9.0f);
        e10.p(-0.63f, -1.37f);
        e10.o(14.99f, 7.0f);
        e10.e();
        e10.q(20.0f, 14.0f);
        e10.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        e10.i(0.0f, -0.78f, -0.99f, -2.44f, -1.58f, -3.36f);
        e10.i(-0.2f, -0.31f, -0.64f, -0.31f, -0.84f, 0.0f);
        e10.h(18.99f, 9.56f, 18.0f, 11.22f, 18.0f, 12.0f);
        e10.h(18.0f, 13.1f, 18.9f, 14.0f, 20.0f, 14.0f);
        a1.a.u(e10, 9.24f, 9.5f, 15.0f, 11.65f);
        e10.v(11.0f);
        e10.i(0.0f, -2.42f, -1.72f, -4.44f, -4.0f, -4.9f);
        e10.v(4.0f);
        e10.m(2.0f);
        e10.i(0.35f, 0.0f, 0.68f, 0.06f, 1.0f, 0.18f);
        e10.i(0.37f, 0.13f, 0.78f, 0.05f, 1.05f, -0.22f);
        e10.p(0.0f, 0.0f);
        e10.i(0.51f, -0.51f, 0.34f, -1.39f, -0.33f, -1.64f);
        e10.h(14.19f, 2.11f, 13.61f, 2.0f, 13.0f, 2.0f);
        e10.l(8.5f);
        e10.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        e10.w(0.0f);
        e10.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        e10.l(9.0f);
        e10.w(2.11f);
        e10.h(7.22f, 6.48f, 5.8f, 7.79f, 5.25f, 9.5f);
        e10.l(9.24f);
        e10.e();
        e10.q(3.0f, 11.0f);
        e10.o(3.0f, 11.0f);
        e10.i(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        e10.w(7.0f);
        e10.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        e10.m(0.0f);
        e10.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        e10.w(-7.0f);
        e10.h(5.0f, 11.9f, 4.1f, 11.0f, 3.0f, 11.0f);
        a1.a.t(e10, 19.99f, 17.0f, -6.83f);
        e10.i(-0.11f, 0.0f, -0.22f, -0.02f, -0.33f, -0.06f);
        e10.p(-1.47f, -0.51f);
        e10.i(-0.26f, -0.09f, -0.39f, -0.37f, -0.3f, -0.63f);
        e10.p(0.0f, 0.0f);
        e10.i(0.09f, -0.26f, 0.38f, -0.4f, 0.64f, -0.3f);
        e10.p(1.12f, 0.43f);
        e10.i(0.11f, 0.04f, 0.24f, 0.07f, 0.36f, 0.07f);
        e10.m(2.63f);
        e10.i(0.65f, 0.0f, 1.18f, -0.53f, 1.18f, -1.18f);
        e10.w(0.0f);
        e10.i(0.0f, -0.49f, -0.31f, -0.93f, -0.77f, -1.11f);
        e10.o(9.3f, 11.13f);
        e10.h(9.08f, 11.04f, 8.84f, 11.0f, 8.6f, 11.0f);
        e10.l(7.0f);
        e10.w(9.02f);
        e10.p(6.37f, 1.81f);
        e10.i(0.41f, 0.12f, 0.85f, 0.1f, 1.25f, -0.05f);
        e10.o(22.0f, 19.0f);
        e10.p(0.0f, 0.0f);
        e10.h(22.0f, 17.89f, 21.1f, 17.0f, 19.99f, 17.0f);
        e10.e();
        d.a(dVar, e10.P, q0Var);
        e b10 = dVar.b();
        f5g = b10;
        return b10;
    }

    public static final e j() {
        e eVar = f6h;
        if (eVar != null) {
            return eVar;
        }
        d dVar = new d("Rounded.CreateNewFolder", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i1Var = new i1(3);
        i1Var.q(20.0f, 6.0f);
        i1Var.m(-8.0f);
        i1Var.p(-1.41f, -1.41f);
        i1Var.h(10.21f, 4.21f, 9.7f, 4.0f, 9.17f, 4.0f);
        i1Var.o(4.0f, 4.0f);
        i1Var.i(-1.11f, 0.0f, -1.99f, 0.89f, -1.99f, 2.0f);
        i1Var.o(2.0f, 18.0f);
        i1Var.i(0.0f, 1.11f, 0.89f, 2.0f, 2.0f, 2.0f);
        i1Var.m(16.0f);
        i1Var.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        i1Var.o(22.0f, 8.0f);
        i1Var.i(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        a1.a.z(i1Var, 18.0f, 14.0f, -2.0f, 2.0f);
        i1Var.i(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        i1Var.s(-1.0f, -0.45f, -1.0f, -1.0f);
        i1Var.w(-2.0f);
        i1Var.m(-2.0f);
        i1Var.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        i1Var.s(0.45f, -1.0f, 1.0f, -1.0f);
        i1Var.m(2.0f);
        i1Var.w(-2.0f);
        i1Var.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        i1Var.s(1.0f, 0.45f, 1.0f, 1.0f);
        i1Var.w(2.0f);
        i1Var.m(2.0f);
        i1Var.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        i1Var.s(-0.45f, 1.0f, -1.0f, 1.0f);
        i1Var.e();
        d.a(dVar, i1Var.P, q0Var);
        e b10 = dVar.b();
        f6h = b10;
        return b10;
    }

    public static final e k() {
        e eVar = f7i;
        if (eVar != null) {
            return eVar;
        }
        d dVar = new d("Rounded.DeviceThermostat", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i1Var = new i1(3);
        i1Var.q(15.0f, 13.0f);
        i1Var.v(5.0f);
        i1Var.i(0.0f, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f);
        i1Var.r(9.0f, 3.34f, 9.0f, 5.0f);
        i1Var.w(8.0f);
        i1Var.i(-1.21f, 0.91f, -2.0f, 2.37f, -2.0f, 4.0f);
        i1Var.i(0.0f, 2.76f, 2.24f, 5.0f, 5.0f, 5.0f);
        i1Var.s(5.0f, -2.24f, 5.0f, -5.0f);
        i1Var.h(17.0f, 15.37f, 16.21f, 13.91f, 15.0f, 13.0f);
        i1Var.e();
        i1Var.q(11.0f, 11.0f);
        i1Var.v(5.0f);
        i1Var.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        i1Var.s(1.0f, 0.45f, 1.0f, 1.0f);
        i1Var.w(1.0f);
        i1Var.m(-1.0f);
        i1Var.w(1.0f);
        i1Var.m(1.0f);
        i1Var.w(1.0f);
        i1Var.w(1.0f);
        i1Var.m(-1.0f);
        i1Var.w(1.0f);
        i1Var.m(1.0f);
        i1Var.w(1.0f);
        i1Var.l(11.0f);
        i1Var.e();
        d.a(dVar, i1Var.P, q0Var);
        e b10 = dVar.b();
        f7i = b10;
        return b10;
    }

    public static final e l() {
        e eVar = f0a;
        if (eVar != null) {
            return eVar;
        }
        d dVar = new d("AutoMirrored.Rounded.DirectionsWalk", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 h6 = a1.a.h(13.5f, 5.5f);
        h6.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        h6.s(-0.9f, -2.0f, -2.0f, -2.0f);
        h6.s(-2.0f, 0.9f, -2.0f, 2.0f);
        h6.s(0.9f, 2.0f, 2.0f, 2.0f);
        a1.a.u(h6, 9.8f, 8.9f, 7.24f, 21.81f);
        h6.i(-0.13f, 0.61f, 0.35f, 1.19f, 0.98f, 1.19f);
        h6.m(0.08f);
        h6.i(0.47f, 0.0f, 0.87f, -0.32f, 0.98f, -0.78f);
        h6.o(10.9f, 15.0f);
        h6.p(2.1f, 2.0f);
        h6.w(5.0f);
        h6.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        h6.s(1.0f, -0.45f, 1.0f, -1.0f);
        h6.w(-5.64f);
        h6.i(0.0f, -0.55f, -0.22f, -1.07f, -0.62f, -1.45f);
        h6.o(12.9f, 13.5f);
        h6.p(0.6f, -3.0f);
        h6.i(1.07f, 1.24f, 2.62f, 2.13f, 4.36f, 2.41f);
        h6.i(0.6f, 0.09f, 1.14f, -0.39f, 1.14f, -1.0f);
        h6.i(0.0f, -0.49f, -0.36f, -0.9f, -0.85f, -0.98f);
        h6.i(-1.52f, -0.25f, -2.78f, -1.15f, -3.45f, -2.33f);
        h6.p(-1.0f, -1.6f);
        h6.i(-0.56f, -0.89f, -1.68f, -1.25f, -2.65f, -0.84f);
        h6.o(7.22f, 7.78f);
        h6.h(6.48f, 8.1f, 6.0f, 8.82f, 6.0f, 9.63f);
        h6.v(12.0f);
        h6.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        h6.s(1.0f, -0.45f, 1.0f, -1.0f);
        h6.v(9.6f);
        h6.p(1.8f, -0.7f);
        d.a(dVar, h6.P, q0Var);
        e b10 = dVar.b();
        f0a = b10;
        return b10;
    }

    public static final e m() {
        e eVar = f8j;
        if (eVar != null) {
            return eVar;
        }
        d dVar = new d("Rounded.EditNote", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 h6 = a1.a.h(14.0f, 11.0f);
        h6.i(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        h6.l(4.0f);
        h6.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        h6.s(0.45f, -1.0f, 1.0f, -1.0f);
        h6.m(9.0f);
        h6.h(13.55f, 10.0f, 14.0f, 10.45f, 14.0f, 11.0f);
        h6.e();
        h6.q(3.0f, 7.0f);
        h6.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        h6.m(9.0f);
        h6.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        h6.s(-0.45f, -1.0f, -1.0f, -1.0f);
        h6.l(4.0f);
        h6.h(3.45f, 6.0f, 3.0f, 6.45f, 3.0f, 7.0f);
        h6.e();
        h6.q(10.0f, 15.0f);
        h6.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        h6.l(4.0f);
        h6.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        h6.s(0.45f, 1.0f, 1.0f, 1.0f);
        h6.m(5.0f);
        h6.h(9.55f, 16.0f, 10.0f, 15.55f, 10.0f, 15.0f);
        a1.a.A(h6, 18.01f, 12.87f, 0.71f, -0.71f);
        h6.i(0.39f, -0.39f, 1.02f, -0.39f, 1.41f, 0.0f);
        h6.p(0.71f, 0.71f);
        h6.i(0.39f, 0.39f, 0.39f, 1.02f, 0.0f, 1.41f);
        h6.p(-0.71f, 0.71f);
        h6.o(18.01f, 12.87f);
        h6.e();
        h6.q(17.3f, 13.58f);
        h6.p(-5.16f, 5.16f);
        h6.h(12.05f, 18.83f, 12.0f, 18.95f, 12.0f, 19.09f);
        h6.w(1.41f);
        h6.i(0.0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f);
        h6.m(1.41f);
        h6.i(0.13f, 0.0f, 0.26f, -0.05f, 0.35f, -0.15f);
        h6.p(5.16f, -5.16f);
        h6.o(17.3f, 13.58f);
        h6.e();
        d.a(dVar, h6.P, q0Var);
        e b10 = dVar.b();
        f8j = b10;
        return b10;
    }

    public static final e n() {
        e eVar = f9k;
        if (eVar != null) {
            return eVar;
        }
        d dVar = new d("Rounded.Festival", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i1Var = new i1(3);
        i1Var.q(23.0f, 11.0f);
        i1Var.w(-0.61f);
        i1Var.i(0.0f, -0.8f, -0.48f, -1.54f, -1.23f, -1.84f);
        i1Var.i(-3.65f, -1.48f, -6.81f, -3.93f, -8.48f, -5.37f);
        i1Var.i(-0.74f, -0.64f, -1.84f, -0.64f, -2.58f, 0.0f);
        i1Var.h(9.03f, 4.62f, 5.88f, 7.06f, 2.23f, 8.55f);
        i1Var.h(1.48f, 8.85f, 1.0f, 9.58f, 1.0f, 10.39f);
        i1Var.v(11.0f);
        i1Var.i(0.0f, 1.49f, 0.93f, 2.75f, 2.24f, 3.26f);
        i1Var.i(-0.03f, 1.68f, -0.16f, 3.55f, -0.52f, 5.29f);
        i1Var.h(2.46f, 20.81f, 3.38f, 22.0f, 4.67f, 22.0f);
        i1Var.m(14.67f);
        i1Var.i(1.29f, 0.0f, 2.21f, -1.19f, 1.95f, -2.45f);
        i1Var.i(-0.36f, -1.75f, -0.5f, -3.62f, -0.52f, -5.29f);
        i1Var.h(22.07f, 13.75f, 23.0f, 12.49f, 23.0f, 11.0f);
        i1Var.e();
        i1Var.q(12.0f, 4.71f);
        i1Var.i(1.33f, 1.14f, 3.49f, 2.84f, 6.11f, 4.29f);
        i1Var.l(5.89f);
        i1Var.h(8.51f, 7.55f, 10.67f, 5.85f, 12.0f, 4.71f);
        a1.a.t(i1Var, 13.0f, 11.0f, 3.0f);
        i1Var.i(0.0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f);
        i1Var.r(13.0f, 11.83f, 13.0f, 11.0f);
        i1Var.e();
        i1Var.q(9.5f, 12.5f);
        i1Var.h(8.67f, 12.5f, 8.0f, 11.83f, 8.0f, 11.0f);
        i1Var.m(3.0f);
        i1Var.h(11.0f, 11.83f, 10.33f, 12.5f, 9.5f, 12.5f);
        i1Var.e();
        i1Var.q(6.0f, 11.0f);
        i1Var.i(0.0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f);
        i1Var.r(3.0f, 11.83f, 3.0f, 11.0f);
        i1Var.l(6.0f);
        i1Var.e();
        i1Var.q(4.66f, 20.0f);
        i1Var.i(0.39f, -1.86f, 0.54f, -3.82f, 0.57f, -5.58f);
        i1Var.i(0.68f, -0.15f, 1.29f, -0.49f, 1.76f, -0.98f);
        i1Var.i(0.25f, 0.25f, 0.54f, 0.45f, 0.85f, 0.62f);
        i1Var.i(-0.1f, 1.87f, -0.26f, 4.0f, -0.52f, 5.93f);
        i1Var.l(4.66f);
        i1Var.e();
        i1Var.q(9.35f, 20.0f);
        i1Var.i(0.24f, -1.83f, 0.39f, -3.78f, 0.48f, -5.53f);
        i1Var.i(0.84f, -0.08f, 1.61f, -0.45f, 2.17f, -1.02f);
        i1Var.i(0.56f, 0.57f, 1.32f, 0.94f, 2.17f, 1.02f);
        i1Var.i(0.1f, 1.75f, 0.24f, 3.7f, 0.48f, 5.53f);
        i1Var.l(9.35f);
        i1Var.e();
        i1Var.q(16.67f, 20.0f);
        i1Var.i(-0.27f, -1.94f, -0.43f, -4.07f, -0.52f, -5.93f);
        i1Var.i(0.31f, -0.17f, 0.61f, -0.37f, 0.85f, -0.62f);
        i1Var.i(0.47f, 0.48f, 1.08f, 0.83f, 1.76f, 0.98f);
        i1Var.i(0.03f, 1.76f, 0.18f, 3.72f, 0.57f, 5.58f);
        i1Var.l(16.67f);
        i1Var.e();
        i1Var.q(19.5f, 12.5f);
        i1Var.i(-0.83f, 0.0f, -1.5f, -0.67f, -1.5f, -1.5f);
        i1Var.m(3.0f);
        i1Var.h(21.0f, 11.83f, 20.33f, 12.5f, 19.5f, 12.5f);
        i1Var.e();
        d.a(dVar, i1Var.P, q0Var);
        e b10 = dVar.b();
        f9k = b10;
        return b10;
    }

    public static final e o() {
        e eVar = f10l;
        if (eVar != null) {
            return eVar;
        }
        d dVar = new d("Rounded.Forest", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        long j7 = s.f3582b;
        q0 q0Var = new q0(j7);
        i1 d10 = e2.a.d(14.14f, 12.0f, -0.06f);
        d10.i(0.81f, 0.0f, 1.28f, -0.91f, 0.82f, -1.57f);
        d10.o(9.82f, 3.17f);
        d10.i(-0.4f, -0.57f, -1.24f, -0.57f, -1.64f, 0.0f);
        d10.o(3.1f, 10.43f);
        d10.h(2.64f, 11.09f, 3.11f, 12.0f, 3.92f, 12.0f);
        d10.l(3.86f);
        d10.p(-2.87f, 4.46f);
        d10.h(0.56f, 17.12f, 1.04f, 18.0f, 1.83f, 18.0f);
        d10.l(7.0f);
        d10.w(2.0f);
        d10.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        d10.s(2.0f, -0.9f, 2.0f, -2.0f);
        d10.w(-2.0f);
        d10.m(5.17f);
        d10.i(0.79f, 0.0f, 1.27f, -0.88f, 0.84f, -1.54f);
        d10.o(14.14f, 12.0f);
        d10.e();
        q0 f10 = e2.a.f(dVar, d10.P, q0Var, j7);
        i1 i1Var = new i1(3);
        i1Var.q(23.01f, 16.46f);
        i1Var.o(20.14f, 12.0f);
        i1Var.m(-0.06f);
        i1Var.i(0.81f, 0.0f, 1.28f, -0.91f, 0.82f, -1.57f);
        i1Var.p(-5.08f, -7.26f);
        i1Var.i(-0.4f, -0.57f, -1.24f, -0.57f, -1.64f, 0.0f);
        i1Var.p(-1.57f, 2.24f);
        i1Var.p(3.11f, 4.44f);
        i1Var.i(0.43f, 0.61f, 0.48f, 1.41f, 0.14f, 2.07f);
        i1Var.i(-0.08f, 0.16f, -0.18f, 0.3f, -0.3f, 0.43f);
        i1Var.p(2.29f, 3.57f);
        i1Var.i(0.4f, 0.62f, 0.42f, 1.4f, 0.07f, 2.04f);
        i1Var.i(-0.01f, 0.02f, -0.02f, 0.03f, -0.03f, 0.04f);
        i1Var.m(4.28f);
        i1Var.h(22.96f, 18.0f, 23.44f, 17.12f, 23.01f, 16.46f);
        i1Var.e();
        q0 f11 = e2.a.f(dVar, i1Var.P, f10, j7);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new k3.m(13.0f, 20.0f));
        arrayList.add(new k3.r(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f));
        arrayList.add(new w(2.0f, -0.9f, 2.0f, -2.0f));
        arrayList.add(new y(-1.0f));
        arrayList.add(new k3.s(-4.0f));
        arrayList.add(new z(20.0f));
        arrayList.add(i.f5820c);
        d.a(dVar, arrayList, f11);
        e b10 = dVar.b();
        f10l = b10;
        return b10;
    }

    public static final e p() {
        e eVar = f11m;
        if (eVar != null) {
            return eVar;
        }
        d dVar = new d("Rounded.Handyman", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        long j7 = s.f3582b;
        q0 q0Var = new q0(j7);
        i1 e10 = e2.a.e(21.67f, 18.17f, -4.72f, -4.72f);
        e10.i(-0.48f, -0.48f, -0.99f, -0.59f, -1.58f, -0.59f);
        e10.p(-2.54f, 2.54f);
        e10.i(0.0f, 0.59f, 0.11f, 1.11f, 0.59f, 1.58f);
        e10.p(4.72f, 4.72f);
        e10.i(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        e10.p(2.12f, -2.12f);
        e10.h(22.06f, 19.2f, 22.06f, 18.56f, 21.67f, 18.17f);
        e10.e();
        q0 f10 = e2.a.f(dVar, e10.P, q0Var, j7);
        i1 h6 = a1.a.h(16.63f, 9.49f);
        h6.i(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        h6.p(0.71f, -0.71f);
        h6.p(2.12f, 2.12f);
        h6.i(1.17f, -1.17f, 1.17f, -3.07f, 0.0f, -4.24f);
        h6.p(-2.83f, -2.83f);
        h6.i(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        h6.p(-0.71f, 0.71f);
        h6.v(2.0f);
        h6.i(0.0f, -0.62f, -0.76f, -0.95f, -1.21f, -0.5f);
        h6.p(-2.54f, 2.54f);
        h6.i(-0.45f, 0.45f, -0.12f, 1.21f, 0.5f, 1.21f);
        h6.m(2.54f);
        h6.p(-0.71f, 0.71f);
        h6.i(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        h6.p(0.35f, 0.35f);
        h6.p(-2.89f, 2.89f);
        h6.o(7.85f, 6.48f);
        h6.w(-1.0f);
        h6.i(0.0f, -0.27f, -0.11f, -0.52f, -0.29f, -0.71f);
        h6.o(5.54f, 2.74f);
        h6.i(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        h6.o(2.71f, 4.16f);
        h6.i(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        h6.o(4.73f, 7.6f);
        h6.i(0.19f, 0.19f, 0.44f, 0.29f, 0.71f, 0.29f);
        h6.m(1.0f);
        h6.p(4.13f, 4.13f);
        h6.p(-0.85f, 0.85f);
        h6.l(8.42f);
        h6.i(-0.53f, 0.0f, -1.04f, 0.21f, -1.41f, 0.59f);
        h6.p(-4.72f, 4.72f);
        h6.i(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        h6.p(2.12f, 2.12f);
        h6.i(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        h6.p(4.72f, -4.72f);
        h6.i(0.38f, -0.38f, 0.59f, -0.88f, 0.59f, -1.41f);
        h6.w(-1.29f);
        h6.p(5.15f, -5.15f);
        h6.o(16.63f, 9.49f);
        h6.e();
        d.a(dVar, h6.P, f10);
        e b10 = dVar.b();
        f11m = b10;
        return b10;
    }

    public static final e q() {
        e eVar = f12n;
        if (eVar != null) {
            return eVar;
        }
        d dVar = new d("Rounded.Info", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 h6 = a1.a.h(12.0f, 2.0f);
        h6.h(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        h6.s(4.48f, 10.0f, 10.0f, 10.0f);
        h6.s(10.0f, -4.48f, 10.0f, -10.0f);
        h6.r(17.52f, 2.0f, 12.0f, 2.0f);
        h6.e();
        h6.q(12.0f, 17.0f);
        h6.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        h6.w(-4.0f);
        h6.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        h6.s(1.0f, 0.45f, 1.0f, 1.0f);
        h6.w(4.0f);
        h6.i(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        a1.a.t(h6, 13.0f, 9.0f, -2.0f);
        h6.o(11.0f, 7.0f);
        h6.m(2.0f);
        h6.w(2.0f);
        h6.e();
        d.a(dVar, h6.P, q0Var);
        e b10 = dVar.b();
        f12n = b10;
        return b10;
    }

    public static final e r() {
        e eVar = f13o;
        if (eVar != null) {
            return eVar;
        }
        d dVar = new d("Rounded.Lightbulb", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        long j7 = s.f3582b;
        q0 q0Var = new q0(j7);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new k3.m(12.0f, 22.0f));
        arrayList.add(new k3.r(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f));
        arrayList.add(new k3.s(-4.0f));
        arrayList.add(new k3.j(10.0f, 21.1f, 10.9f, 22.0f, 12.0f, 22.0f));
        i iVar = i.f5820c;
        arrayList.add(iVar);
        d.a(dVar, arrayList, q0Var);
        q0 q0Var2 = new q0(j7);
        i1 d10 = e2.a.d(9.0f, 19.0f, 6.0f);
        d10.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        d10.w(0.0f);
        d10.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        d10.l(9.0f);
        d10.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        d10.w(0.0f);
        d10.h(8.0f, 18.55f, 8.45f, 19.0f, 9.0f, 19.0f);
        d10.e();
        q0 f10 = e2.a.f(dVar, d10.P, q0Var2, j7);
        ArrayList arrayList2 = new ArrayList(32);
        arrayList2.add(new k3.m(12.0f, 2.0f));
        arrayList2.add(new k3.j(7.86f, 2.0f, 4.5f, 5.36f, 4.5f, 9.5f));
        arrayList2.add(new k3.r(0.0f, 3.82f, 2.66f, 5.86f, 3.77f, 6.5f));
        arrayList2.add(new k3.s(7.46f));
        arrayList2.add(new k3.r(1.11f, -0.64f, 3.77f, -2.68f, 3.77f, -6.5f));
        arrayList2.add(new k3.j(19.5f, 5.36f, 16.14f, 2.0f, 12.0f, 2.0f));
        arrayList2.add(iVar);
        d.a(dVar, arrayList2, f10);
        e b10 = dVar.b();
        f13o = b10;
        return b10;
    }

    public static final e s() {
        e eVar = f14p;
        if (eVar != null) {
            return eVar;
        }
        d dVar = new d("Rounded.Lock", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i1Var = new i1(3);
        i1Var.q(18.0f, 8.0f);
        i1Var.m(-1.0f);
        i1Var.o(17.0f, 6.0f);
        i1Var.i(0.0f, -2.76f, -2.24f, -5.0f, -5.0f, -5.0f);
        i1Var.r(7.0f, 3.24f, 7.0f, 6.0f);
        i1Var.w(2.0f);
        i1Var.o(6.0f, 8.0f);
        i1Var.i(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        i1Var.w(10.0f);
        i1Var.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        i1Var.m(12.0f);
        i1Var.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        i1Var.o(20.0f, 10.0f);
        i1Var.i(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        i1Var.e();
        i1Var.q(12.0f, 17.0f);
        i1Var.i(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        i1Var.s(0.9f, -2.0f, 2.0f, -2.0f);
        i1Var.s(2.0f, 0.9f, 2.0f, 2.0f);
        i1Var.s(-0.9f, 2.0f, -2.0f, 2.0f);
        a1.a.u(i1Var, 9.0f, 8.0f, 9.0f, 6.0f);
        i1Var.i(0.0f, -1.66f, 1.34f, -3.0f, 3.0f, -3.0f);
        i1Var.s(3.0f, 1.34f, 3.0f, 3.0f);
        i1Var.w(2.0f);
        i1Var.o(9.0f, 8.0f);
        i1Var.e();
        d.a(dVar, i1Var.P, q0Var);
        e b10 = dVar.b();
        f14p = b10;
        return b10;
    }

    public static final e t() {
        e eVar = f15q;
        if (eVar != null) {
            return eVar;
        }
        d dVar = new d("Rounded.Memory", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 d10 = e2.a.d(14.0f, 9.0f, -4.0f);
        d10.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        d10.w(4.0f);
        d10.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        d10.m(4.0f);
        d10.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        d10.w(-4.0f);
        d10.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        a1.a.z(d10, 13.0f, 13.0f, -2.0f, -2.0f);
        d10.m(2.0f);
        d10.w(2.0f);
        d10.e();
        d10.q(21.0f, 10.0f);
        d10.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        d10.m(-1.0f);
        d10.o(19.0f, 7.0f);
        d10.i(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        d10.m(-2.0f);
        d10.o(15.0f, 4.0f);
        d10.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        d10.s(-1.0f, 0.45f, -1.0f, 1.0f);
        d10.w(1.0f);
        d10.m(-2.0f);
        d10.o(11.0f, 4.0f);
        d10.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        d10.s(-1.0f, 0.45f, -1.0f, 1.0f);
        d10.w(1.0f);
        d10.o(7.0f, 5.0f);
        d10.i(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        d10.w(2.0f);
        d10.o(4.0f, 9.0f);
        d10.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        d10.s(0.45f, 1.0f, 1.0f, 1.0f);
        d10.m(1.0f);
        d10.w(2.0f);
        d10.o(4.0f, 13.0f);
        d10.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        d10.s(0.45f, 1.0f, 1.0f, 1.0f);
        d10.m(1.0f);
        d10.w(2.0f);
        d10.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        d10.m(2.0f);
        d10.w(1.0f);
        d10.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        d10.s(1.0f, -0.45f, 1.0f, -1.0f);
        d10.w(-1.0f);
        d10.m(2.0f);
        d10.w(1.0f);
        d10.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        d10.s(1.0f, -0.45f, 1.0f, -1.0f);
        d10.w(-1.0f);
        d10.m(2.0f);
        d10.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        d10.w(-2.0f);
        d10.m(1.0f);
        d10.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        d10.s(-0.45f, -1.0f, -1.0f, -1.0f);
        d10.m(-1.0f);
        d10.w(-2.0f);
        d10.m(1.0f);
        d10.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        a1.a.u(d10, 16.0f, 17.0f, 8.0f, 17.0f);
        d10.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        d10.o(7.0f, 8.0f);
        d10.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        d10.m(8.0f);
        d10.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        d10.w(8.0f);
        d10.i(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        d10.e();
        d.a(dVar, d10.P, q0Var);
        e b10 = dVar.b();
        f15q = b10;
        return b10;
    }

    public static final e u() {
        e eVar = f16r;
        if (eVar != null) {
            return eVar;
        }
        d dVar = new d("Rounded.NorthEast", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i11 = a1.a.i(9.0f, 6.0f, 9.0f, 6.0f);
        i11.i(0.0f, 0.56f, 0.45f, 1.0f, 1.0f, 1.0f);
        i11.m(5.59f);
        i11.o(4.7f, 17.89f);
        i11.i(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        i11.m(0.0f);
        i11.i(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        i11.o(17.0f, 8.41f);
        i11.v(14.0f);
        i11.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        i11.l(18.0f);
        i11.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        i11.v(6.0f);
        i11.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        i11.l(10.0f);
        i11.h(9.45f, 5.0f, 9.0f, 5.45f, 9.0f, 6.0f);
        i11.e();
        d.a(dVar, i11.P, q0Var);
        e b10 = dVar.b();
        f16r = b10;
        return b10;
    }

    public static final e v() {
        e eVar = f17s;
        if (eVar != null) {
            return eVar;
        }
        d dVar = new d("Rounded.Pets", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        long j7 = s.f3582b;
        q0 q0Var = new q0(j7);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new k3.m(4.5f, 9.5f));
        arrayList.add(new k3.u(-2.5f, 0.0f));
        arrayList.add(new q(2.5f, 2.5f, 0.0f, true, true, 5.0f, 0.0f));
        arrayList.add(new q(2.5f, 2.5f, 0.0f, true, true, -5.0f, 0.0f));
        d.a(dVar, arrayList, q0Var);
        q0 q0Var2 = new q0(j7);
        ArrayList arrayList2 = new ArrayList(32);
        arrayList2.add(new k3.m(9.0f, 5.5f));
        arrayList2.add(new k3.u(-2.5f, 0.0f));
        arrayList2.add(new q(2.5f, 2.5f, 0.0f, true, true, 5.0f, 0.0f));
        arrayList2.add(new q(2.5f, 2.5f, 0.0f, true, true, -5.0f, 0.0f));
        d.a(dVar, arrayList2, q0Var2);
        q0 q0Var3 = new q0(j7);
        ArrayList arrayList3 = new ArrayList(32);
        arrayList3.add(new k3.m(15.0f, 5.5f));
        arrayList3.add(new k3.u(-2.5f, 0.0f));
        arrayList3.add(new q(2.5f, 2.5f, 0.0f, true, true, 5.0f, 0.0f));
        arrayList3.add(new q(2.5f, 2.5f, 0.0f, true, true, -5.0f, 0.0f));
        d.a(dVar, arrayList3, q0Var3);
        q0 q0Var4 = new q0(j7);
        ArrayList arrayList4 = new ArrayList(32);
        arrayList4.add(new k3.m(19.5f, 9.5f));
        arrayList4.add(new k3.u(-2.5f, 0.0f));
        arrayList4.add(new q(2.5f, 2.5f, 0.0f, true, true, 5.0f, 0.0f));
        arrayList4.add(new q(2.5f, 2.5f, 0.0f, true, true, -5.0f, 0.0f));
        d.a(dVar, arrayList4, q0Var4);
        q0 q0Var5 = new q0(j7);
        i1 h6 = a1.a.h(17.34f, 14.86f);
        h6.i(-0.87f, -1.02f, -1.6f, -1.89f, -2.48f, -2.91f);
        h6.i(-0.46f, -0.54f, -1.05f, -1.08f, -1.75f, -1.32f);
        h6.i(-0.11f, -0.04f, -0.22f, -0.07f, -0.33f, -0.09f);
        h6.i(-0.25f, -0.04f, -0.52f, -0.04f, -0.78f, -0.04f);
        h6.s(-0.53f, 0.0f, -0.79f, 0.05f);
        h6.i(-0.11f, 0.02f, -0.22f, 0.05f, -0.33f, 0.09f);
        h6.i(-0.7f, 0.24f, -1.28f, 0.78f, -1.75f, 1.32f);
        h6.i(-0.87f, 1.02f, -1.6f, 1.89f, -2.48f, 2.91f);
        h6.i(-1.31f, 1.31f, -2.92f, 2.76f, -2.62f, 4.79f);
        h6.i(0.29f, 1.02f, 1.02f, 2.03f, 2.33f, 2.32f);
        h6.i(0.73f, 0.15f, 3.06f, -0.44f, 5.54f, -0.44f);
        h6.m(0.18f);
        h6.i(2.48f, 0.0f, 4.81f, 0.58f, 5.54f, 0.44f);
        h6.i(1.31f, -0.29f, 2.04f, -1.31f, 2.33f, -2.32f);
        h6.i(0.31f, -2.04f, -1.3f, -3.49f, -2.61f, -4.8f);
        h6.e();
        d.a(dVar, h6.P, q0Var5);
        e b10 = dVar.b();
        f17s = b10;
        return b10;
    }

    public static final e w() {
        e eVar = f18t;
        if (eVar != null) {
            return eVar;
        }
        d dVar = new d("Rounded.Psychology", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        long j7 = s.f3582b;
        q0 q0Var = new q0(j7);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new k3.m(13.0f, 8.57f));
        arrayList.add(new k3.r(-0.79f, 0.0f, -1.43f, 0.64f, -1.43f, 1.43f));
        arrayList.add(new w(0.64f, 1.43f, 1.43f, 1.43f));
        arrayList.add(new w(1.43f, -0.64f, 1.43f, -1.43f));
        arrayList.add(new o(13.79f, 8.57f, 13.0f, 8.57f));
        arrayList.add(i.f5820c);
        d.a(dVar, arrayList, q0Var);
        q0 q0Var2 = new q0(j7);
        i1 h6 = a1.a.h(13.21f, 3.0f);
        h6.i(-3.84f, -0.11f, -7.0f, 2.87f, -7.19f, 6.64f);
        h6.o(4.1f, 12.2f);
        h6.h(3.85f, 12.53f, 4.09f, 13.0f, 4.5f, 13.0f);
        h6.l(6.0f);
        h6.w(3.0f);
        h6.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        h6.m(1.0f);
        h6.w(2.0f);
        h6.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        h6.m(5.0f);
        h6.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        h6.w(-3.68f);
        h6.i(2.44f, -1.16f, 4.1f, -3.68f, 4.0f, -6.58f);
        h6.h(19.86f, 6.12f, 16.82f, 3.11f, 13.21f, 3.0f);
        h6.e();
        h6.q(16.0f, 10.0f);
        h6.i(0.0f, 0.13f, -0.01f, 0.26f, -0.02f, 0.39f);
        h6.p(0.83f, 0.66f);
        h6.i(0.08f, 0.06f, 0.1f, 0.16f, 0.05f, 0.25f);
        h6.p(-0.8f, 1.39f);
        h6.i(-0.05f, 0.09f, -0.16f, 0.12f, -0.24f, 0.09f);
        h6.p(-0.99f, -0.4f);
        h6.i(-0.21f, 0.16f, -0.43f, 0.29f, -0.67f, 0.39f);
        h6.o(14.0f, 13.83f);
        h6.i(-0.01f, 0.1f, -0.1f, 0.17f, -0.2f, 0.17f);
        h6.m(-1.6f);
        h6.i(-0.1f, 0.0f, -0.18f, -0.07f, -0.2f, -0.17f);
        h6.p(-0.15f, -1.06f);
        h6.i(-0.25f, -0.1f, -0.47f, -0.23f, -0.68f, -0.39f);
        h6.p(-0.99f, 0.4f);
        h6.i(-0.09f, 0.03f, -0.2f, 0.0f, -0.25f, -0.09f);
        h6.p(-0.8f, -1.39f);
        h6.i(-0.05f, -0.08f, -0.03f, -0.19f, 0.05f, -0.25f);
        h6.p(0.84f, -0.66f);
        h6.h(10.01f, 10.26f, 10.0f, 10.13f, 10.0f, 10.0f);
        h6.i(0.0f, -0.13f, 0.02f, -0.27f, 0.04f, -0.39f);
        h6.o(9.19f, 8.95f);
        h6.i(-0.08f, -0.06f, -0.1f, -0.16f, -0.05f, -0.26f);
        h6.p(0.8f, -1.38f);
        h6.i(0.05f, -0.09f, 0.15f, -0.12f, 0.24f, -0.09f);
        h6.p(1.0f, 0.4f);
        h6.i(0.2f, -0.15f, 0.43f, -0.29f, 0.67f, -0.39f);
        h6.p(0.15f, -1.06f);
        h6.h(12.02f, 6.07f, 12.1f, 6.0f, 12.2f, 6.0f);
        h6.m(1.6f);
        h6.i(0.1f, 0.0f, 0.18f, 0.07f, 0.2f, 0.17f);
        h6.p(0.15f, 1.06f);
        h6.i(0.24f, 0.1f, 0.46f, 0.23f, 0.67f, 0.39f);
        h6.p(1.0f, -0.4f);
        h6.i(0.09f, -0.03f, 0.2f, 0.0f, 0.24f, 0.09f);
        h6.p(0.8f, 1.38f);
        h6.i(0.05f, 0.09f, 0.03f, 0.2f, -0.05f, 0.26f);
        h6.p(-0.85f, 0.66f);
        h6.h(15.99f, 9.73f, 16.0f, 9.86f, 16.0f, 10.0f);
        h6.e();
        d.a(dVar, h6.P, q0Var2);
        e b10 = dVar.b();
        f18t = b10;
        return b10;
    }

    public static final e x() {
        e eVar = f19u;
        if (eVar != null) {
            return eVar;
        }
        d dVar = new d("Rounded.RemoveCircleOutline", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 h6 = a1.a.h(7.0f, 12.0f);
        h6.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        h6.m(8.0f);
        h6.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        h6.s(-0.45f, -1.0f, -1.0f, -1.0f);
        h6.o(8.0f, 11.0f);
        h6.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        h6.e();
        h6.q(12.0f, 2.0f);
        h6.h(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        h6.s(4.48f, 10.0f, 10.0f, 10.0f);
        h6.s(10.0f, -4.48f, 10.0f, -10.0f);
        h6.r(17.52f, 2.0f, 12.0f, 2.0f);
        h6.e();
        h6.q(12.0f, 20.0f);
        h6.i(-4.41f, 0.0f, -8.0f, -3.59f, -8.0f, -8.0f);
        h6.s(3.59f, -8.0f, 8.0f, -8.0f);
        h6.s(8.0f, 3.59f, 8.0f, 8.0f);
        h6.s(-3.59f, 8.0f, -8.0f, 8.0f);
        h6.e();
        d.a(dVar, h6.P, q0Var);
        e b10 = dVar.b();
        f19u = b10;
        return b10;
    }

    public static final Bundle y(String str, Bundle bundle) {
        j.f("key", str);
        Bundle bundle2 = bundle.getBundle(str);
        if (bundle2 != null) {
            return bundle2;
        }
        throw new IllegalArgumentException(e2.a.t("No valid saved state was found for the key '", str, "'. It may be missing, null, or not of the expected type. This can occur if the value was saved with a different type or if the saved state was modified unexpectedly."));
    }

    public static final e z() {
        e eVar = f20v;
        if (eVar != null) {
            return eVar;
        }
        d dVar = new d("Rounded.School", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i1Var = new i1(3);
        i1Var.q(5.0f, 13.18f);
        i1Var.w(2.81f);
        i1Var.i(0.0f, 0.73f, 0.4f, 1.41f, 1.04f, 1.76f);
        i1Var.p(5.0f, 2.73f);
        i1Var.i(0.6f, 0.33f, 1.32f, 0.33f, 1.92f, 0.0f);
        i1Var.p(5.0f, -2.73f);
        i1Var.i(0.64f, -0.35f, 1.04f, -1.03f, 1.04f, -1.76f);
        i1Var.w(-2.81f);
        i1Var.p(-6.04f, 3.3f);
        i1Var.i(-0.6f, 0.33f, -1.32f, 0.33f, -1.92f, 0.0f);
        a1.a.B(i1Var, 5.0f, 13.18f, 11.04f, 3.52f);
        i1Var.p(-8.43f, 4.6f);
        i1Var.i(-0.69f, 0.38f, -0.69f, 1.38f, 0.0f, 1.76f);
        i1Var.p(8.43f, 4.6f);
        i1Var.i(0.6f, 0.33f, 1.32f, 0.33f, 1.92f, 0.0f);
        i1Var.o(21.0f, 10.09f);
        i1Var.o(21.0f, 16.0f);
        i1Var.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        i1Var.s(1.0f, -0.45f, 1.0f, -1.0f);
        i1Var.o(23.0f, 9.59f);
        i1Var.i(0.0f, -0.37f, -0.2f, -0.7f, -0.52f, -0.88f);
        i1Var.p(-9.52f, -5.19f);
        i1Var.i(-0.6f, -0.32f, -1.32f, -0.32f, -1.92f, 0.0f);
        i1Var.e();
        d.a(dVar, i1Var.P, q0Var);
        e b10 = dVar.b();
        f20v = b10;
        return b10;
    }
}
