package b1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static final o f577a = new o(Float.POSITIVE_INFINITY);

    /* renamed from: b, reason: collision with root package name */
    public static final p f578b = new p(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* renamed from: c, reason: collision with root package name */
    public static final q f579c = new q(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* renamed from: d, reason: collision with root package name */
    public static final r f580d = new r(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final o e = new o(Float.NEGATIVE_INFINITY);

    /* renamed from: f, reason: collision with root package name */
    public static final p f581f = new p(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* renamed from: g, reason: collision with root package name */
    public static final q f582g = new q(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* renamed from: h, reason: collision with root package name */
    public static final r f583h = new r(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* renamed from: i, reason: collision with root package name */
    public static final float[] f584i = new float[91];

    /* renamed from: j, reason: collision with root package name */
    public static final z1 f585j = new z1(new a8.g(4), new a8.g(21));

    /* renamed from: k, reason: collision with root package name */
    public static final z1 f586k = new z1(new a8.g(5), new a8.g(6));

    /* renamed from: l, reason: collision with root package name */
    public static final z1 f587l = new z1(new a8.g(7), new a8.g(8));

    /* renamed from: m, reason: collision with root package name */
    public static final z1 f588m = new z1(new a8.g(9), new a8.g(10));

    /* renamed from: n, reason: collision with root package name */
    public static final z1 f589n = new z1(new a8.g(11), new a8.g(12));

    /* renamed from: o, reason: collision with root package name */
    public static final z1 f590o = new z1(new a8.g(13), new a8.g(14));

    /* renamed from: p, reason: collision with root package name */
    public static final z1 f591p = new z1(new a8.g(15), new a8.g(16));

    /* renamed from: q, reason: collision with root package name */
    public static final z1 f592q = new z1(new a8.g(17), new a8.g(18));

    /* renamed from: r, reason: collision with root package name */
    public static final z1 f593r = new z1(new a8.g(19), new a8.g(20));

    public static d a(float f10) {
        return new d(Float.valueOf(f10), f585j, Float.valueOf(0.01f), 8);
    }

    public static n b(float f10, float f11, int i10) {
        if ((i10 & 2) != 0) {
            f11 = 0.0f;
        }
        return new n(f585j, Float.valueOf(f10), new o(f11), Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    public static final Object c(float f10, float f11, float f12, m mVar, r8.e eVar, j8.i iVar) {
        Float f13 = new Float(f10);
        Float f14 = new Float(f11);
        Float f15 = new Float(f12);
        z1 z1Var = f585j;
        r8.c cVar = z1Var.f716a;
        s sVar = (s) cVar.g(f15);
        if (sVar == null) {
            sVar = ((s) cVar.g(f13)).c();
        }
        s sVar2 = sVar;
        Object d10 = d(new n(z1Var, f13, sVar2, 56), new h1(mVar, z1Var, f13, f14, sVar2), Long.MIN_VALUE, new e1(0, eVar), iVar);
        i8.a aVar = i8.a.P;
        c8.a0 a0Var = c8.a0.f1343a;
        if (d10 != aVar) {
            d10 = a0Var;
        }
        if (d10 == aVar) {
            return d10;
        }
        return a0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0118 A[Catch: CancellationException -> 0x003d, TRY_LEAVE, TryCatch #3 {CancellationException -> 0x003d, blocks: (B:16:0x0038, B:18:0x0101, B:20:0x0118, B:25:0x013a, B:27:0x014a, B:29:0x0154, B:36:0x0161, B:37:0x0166, B:39:0x0167), top: B:15:0x0038 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0181 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object d(b1.n r24, b1.i r25, long r26, final r8.c r28, j8.c r29) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b1.e.d(b1.n, b1.i, long, r8.c, j8.c):java.lang.Object");
    }

    public static /* synthetic */ Object e(float f10, m mVar, r8.e eVar, j8.i iVar, int i10) {
        if ((i10 & 8) != 0) {
            mVar = o(0.0f, 0.0f, null, 7);
        }
        return c(0.0f, f10, 0.0f, mVar, eVar, iVar);
    }

    public static final Object f(n nVar, w wVar, boolean z3, r8.c cVar, j8.c cVar2) {
        long j7;
        v vVar = new v(wVar, nVar.P, nVar.Q.getValue(), nVar.R);
        if (z3) {
            j7 = nVar.S;
        } else {
            j7 = Long.MIN_VALUE;
        }
        Object d10 = d(nVar, vVar, j7, cVar, cVar2);
        if (d10 == i8.a.P) {
            return d10;
        }
        return c8.a0.f1343a;
    }

    public static final h0 g(j0 j0Var, float f10, float f11, g0 g0Var, k2.r rVar) {
        Float valueOf = Float.valueOf(f10);
        Float valueOf2 = Float.valueOf(f11);
        Object Q = rVar.Q();
        k2.f fVar = k2.m.f5607a;
        if (Q == fVar) {
            Q = new h0(j0Var, valueOf, valueOf2, g0Var);
            rVar.m0(Q);
        }
        h0 h0Var = (h0) Q;
        boolean i10 = rVar.i(g0Var);
        Object Q2 = rVar.Q();
        if (i10 || Q2 == fVar) {
            Q2 = new a8.r(valueOf, h0Var, valueOf2, g0Var, 2);
            rVar.m0(Q2);
        }
        k2.s.i((r8.a) Q2, rVar);
        boolean i11 = rVar.i(j0Var);
        Object Q3 = rVar.Q();
        if (i11 || Q3 == fVar) {
            Q3 = new k0(0, j0Var, h0Var);
            rVar.m0(Q3);
        }
        k2.s.d(h0Var, (r8.c) Q3, rVar);
        return h0Var;
    }

    public static final Object h(n nVar, Float f10, m mVar, boolean z3, r8.c cVar, j8.c cVar2) {
        long j7;
        h1 h1Var = new h1(mVar, nVar.P, nVar.Q.getValue(), f10, nVar.R);
        if (z3) {
            j7 = nVar.S;
        } else {
            j7 = Long.MIN_VALUE;
        }
        Object d10 = d(nVar, h1Var, j7, cVar, cVar2);
        if (d10 == i8.a.P) {
            return d10;
        }
        return c8.a0.f1343a;
    }

    public static /* synthetic */ Object i(n nVar, Float f10, y0 y0Var, boolean z3, r8.c cVar, j8.c cVar2, int i10) {
        if ((i10 & 2) != 0) {
            y0Var = o(0.0f, 0.0f, null, 7);
        }
        y0 y0Var2 = y0Var;
        if ((i10 & 8) != 0) {
            cVar = new a8.g(2);
        }
        return h(nVar, f10, y0Var2, z3, cVar, cVar2);
    }

    public static final s j(s sVar) {
        s c10 = sVar.c();
        int b10 = c10.b();
        for (int i10 = 0; i10 < b10; i10++) {
            c10.e(sVar.a(i10), i10);
        }
        return c10;
    }

    public static n k(n nVar, float f10, float f11, int i10) {
        if ((i10 & 1) != 0) {
            f10 = ((Number) nVar.Q.getValue()).floatValue();
        }
        if ((i10 & 2) != 0) {
            f11 = ((o) nVar.R).f648a;
        }
        return new n(nVar.P, Float.valueOf(f10), new o(f11), nVar.S, nVar.T, nVar.U);
    }

    public static final void l(l lVar, long j7, float f10, i iVar, n nVar, r8.c cVar) {
        long j9;
        if (f10 == 0.0f) {
            j9 = iVar.e();
        } else {
            j9 = ((float) (j7 - lVar.f630c)) / f10;
        }
        lVar.f633g = j7;
        lVar.e.setValue(iVar.d(j9));
        lVar.f632f = iVar.h(j9);
        if (iVar.i(j9)) {
            lVar.f634h = lVar.f633g;
            lVar.f635i.setValue(Boolean.FALSE);
        }
        q(lVar, nVar);
        cVar.g(lVar);
    }

    public static final float m(h8.h hVar) {
        float f10;
        y2.s sVar = (y2.s) hVar.C(y2.c.f9653e0);
        if (sVar != null) {
            f10 = sVar.A();
        } else {
            f10 = 1.0f;
        }
        if (f10 >= 0.0f) {
            return f10;
        }
        u0.b("negative scale factor");
        return f10;
    }

    public static g0 n(x xVar) {
        v0 v0Var = v0.P;
        return new g0(xVar, 0);
    }

    public static y0 o(float f10, float f11, Object obj, int i10) {
        if ((i10 & 1) != 0) {
            f10 = 1.0f;
        }
        if ((i10 & 2) != 0) {
            f11 = 1500.0f;
        }
        if ((i10 & 4) != 0) {
            obj = null;
        }
        return new y0(f10, f11, obj);
    }

    public static y1 p(int i10, int i11, y yVar) {
        int i12;
        if ((i11 & 1) != 0) {
            i10 = 300;
        }
        if ((i11 & 2) != 0) {
            i12 = 0;
        } else {
            i12 = 90;
        }
        if ((i11 & 4) != 0) {
            yVar = a0.f561a;
        }
        return new y1(i10, i12, yVar);
    }

    public static final void q(l lVar, n nVar) {
        nVar.Q.setValue(lVar.e.getValue());
        s sVar = nVar.R;
        s sVar2 = lVar.f632f;
        int b10 = sVar.b();
        for (int i10 = 0; i10 < b10; i10++) {
            sVar.e(sVar2.a(i10), i10);
        }
        nVar.T = lVar.f634h;
        nVar.S = lVar.f633g;
        nVar.U = ((Boolean) lVar.f635i.getValue()).booleanValue();
    }
}
