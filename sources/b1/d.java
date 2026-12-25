package b1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final z1 f567a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f568b;

    /* renamed from: c, reason: collision with root package name */
    public final n f569c;

    /* renamed from: d, reason: collision with root package name */
    public final k2.j1 f570d;
    public final k2.j1 e;

    /* renamed from: f, reason: collision with root package name */
    public final t0 f571f;

    /* renamed from: g, reason: collision with root package name */
    public final y0 f572g;

    /* renamed from: h, reason: collision with root package name */
    public final s f573h;

    /* renamed from: i, reason: collision with root package name */
    public final s f574i;

    /* renamed from: j, reason: collision with root package name */
    public final s f575j;

    /* renamed from: k, reason: collision with root package name */
    public final s f576k;

    public d(Object obj, z1 z1Var, Object obj2) {
        s sVar;
        s sVar2;
        this.f567a = z1Var;
        this.f568b = obj2;
        n nVar = new n(z1Var, obj, null, 60);
        this.f569c = nVar;
        this.f570d = k2.s.x(Boolean.FALSE);
        this.e = k2.s.x(obj);
        this.f571f = new t0();
        this.f572g = new y0(3, obj2);
        s sVar3 = nVar.R;
        boolean z3 = sVar3 instanceof o;
        if (z3) {
            sVar = e.e;
        } else if (sVar3 instanceof p) {
            sVar = e.f581f;
        } else {
            sVar = sVar3 instanceof q ? e.f582g : e.f583h;
        }
        this.f573h = sVar;
        if (z3) {
            sVar2 = e.f577a;
        } else if (sVar3 instanceof p) {
            sVar2 = e.f578b;
        } else {
            sVar2 = sVar3 instanceof q ? e.f579c : e.f580d;
        }
        this.f574i = sVar2;
        this.f575j = sVar;
        this.f576k = sVar2;
    }

    public static final Object a(d dVar, Object obj) {
        z1 z1Var = dVar.f567a;
        s sVar = dVar.f576k;
        s sVar2 = dVar.f575j;
        if (!s8.j.b(sVar2, dVar.f573h) || !s8.j.b(sVar, dVar.f574i)) {
            s sVar3 = (s) z1Var.f716a.g(obj);
            int b10 = sVar3.b();
            boolean z3 = false;
            for (int i10 = 0; i10 < b10; i10++) {
                if (sVar3.a(i10) < sVar2.a(i10) || sVar3.a(i10) > sVar.a(i10)) {
                    sVar3.e(f2.e.k(sVar3.a(i10), sVar2.a(i10), sVar.a(i10)), i10);
                    z3 = true;
                }
            }
            if (z3) {
                return z1Var.f717b.g(sVar3);
            }
        }
        return obj;
    }

    public static final void b(d dVar) {
        n nVar = dVar.f569c;
        nVar.R.d();
        nVar.S = Long.MIN_VALUE;
        dVar.f570d.setValue(Boolean.FALSE);
    }

    public static Object c(d dVar, Object obj, m mVar, r8.c cVar, h8.c cVar2, int i10) {
        if ((i10 & 2) != 0) {
            mVar = dVar.f572g;
        }
        m mVar2 = mVar;
        Object g5 = dVar.f567a.f717b.g(dVar.f569c.R);
        if ((i10 & 8) != 0) {
            cVar = null;
        }
        r8.c cVar3 = cVar;
        Object d10 = dVar.d();
        z1 z1Var = dVar.f567a;
        return t0.a(dVar.f571f, new b(dVar, g5, new h1(mVar2, z1Var, d10, obj, (s) z1Var.f716a.g(g5)), dVar.f569c.S, cVar3, null), cVar2);
    }

    public final Object d() {
        return this.f569c.Q.getValue();
    }

    public final Object e(h8.c cVar, Object obj) {
        Object a10 = t0.a(this.f571f, new c(this, obj, null), cVar);
        if (a10 == i8.a.P) {
            return a10;
        }
        return c8.a0.f1343a;
    }

    public /* synthetic */ d(Object obj, z1 z1Var, Object obj2, int i10) {
        this(obj, z1Var, (i10 & 4) != 0 ? null : obj2);
    }
}
