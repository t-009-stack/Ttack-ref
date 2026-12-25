package b1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v implements i {

    /* renamed from: a, reason: collision with root package name */
    public final f2 f694a;

    /* renamed from: b, reason: collision with root package name */
    public final z1 f695b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f696c;

    /* renamed from: d, reason: collision with root package name */
    public final s f697d;
    public final s e;

    /* renamed from: f, reason: collision with root package name */
    public final s f698f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f699g;

    /* renamed from: h, reason: collision with root package name */
    public final long f700h;

    public v(w wVar, z1 z1Var, Object obj, s sVar) {
        f2 f2Var = new f2(wVar.f701a);
        this.f694a = f2Var;
        this.f695b = z1Var;
        this.f696c = obj;
        s sVar2 = (s) z1Var.f716a.g(obj);
        this.f697d = sVar2;
        this.e = e.j(sVar);
        r8.c cVar = z1Var.f717b;
        if (f2Var.f603d == null) {
            f2Var.f603d = sVar2.c();
        }
        s sVar3 = f2Var.f603d;
        if (sVar3 != null) {
            int b10 = sVar3.b();
            for (int i10 = 0; i10 < b10; i10++) {
                s sVar4 = f2Var.f603d;
                if (sVar4 != null) {
                    sVar4.e(f2Var.f600a.p(sVar2.a(i10), sVar.a(i10)), i10);
                } else {
                    s8.j.k("targetVector");
                    throw null;
                }
            }
            s sVar5 = f2Var.f603d;
            if (sVar5 != null) {
                this.f699g = cVar.g(sVar5);
                if (f2Var.f602c == null) {
                    f2Var.f602c = sVar2.c();
                }
                s sVar6 = f2Var.f602c;
                if (sVar6 != null) {
                    int b11 = sVar6.b();
                    long j7 = 0;
                    for (int i11 = 0; i11 < b11; i11++) {
                        sVar2.getClass();
                        j7 = Math.max(j7, f2Var.f600a.j(sVar.a(i11)));
                    }
                    this.f700h = j7;
                    s j9 = e.j(this.f694a.a(j7, this.f697d, sVar));
                    this.f698f = j9;
                    int b12 = j9.b();
                    for (int i12 = 0; i12 < b12; i12++) {
                        s sVar7 = this.f698f;
                        float a10 = sVar7.a(i12);
                        float f10 = this.f694a.e;
                        sVar7.e(f2.e.k(a10, -f10, f10), i12);
                    }
                    return;
                }
                s8.j.k("velocityVector");
                throw null;
            }
            s8.j.k("targetVector");
            throw null;
        }
        s8.j.k("targetVector");
        throw null;
    }

    @Override // b1.i
    public final boolean c() {
        return false;
    }

    @Override // b1.i
    public final Object d(long j7) {
        if (!i(j7)) {
            r8.c cVar = this.f695b.f717b;
            f2 f2Var = this.f694a;
            s sVar = f2Var.f601b;
            s sVar2 = this.f697d;
            if (sVar == null) {
                f2Var.f601b = sVar2.c();
            }
            s sVar3 = f2Var.f601b;
            if (sVar3 != null) {
                int b10 = sVar3.b();
                for (int i10 = 0; i10 < b10; i10++) {
                    s sVar4 = f2Var.f601b;
                    if (sVar4 != null) {
                        sVar4.e(f2Var.f600a.C(sVar2.a(i10), this.e.a(i10), j7), i10);
                    } else {
                        s8.j.k("valueVector");
                        throw null;
                    }
                }
                s sVar5 = f2Var.f601b;
                if (sVar5 != null) {
                    return cVar.g(sVar5);
                }
                s8.j.k("valueVector");
                throw null;
            }
            s8.j.k("valueVector");
            throw null;
        }
        return this.f699g;
    }

    @Override // b1.i
    public final long e() {
        return this.f700h;
    }

    @Override // b1.i
    public final z1 f() {
        return this.f695b;
    }

    @Override // b1.i
    public final Object g() {
        return this.f699g;
    }

    @Override // b1.i
    public final s h(long j7) {
        if (!i(j7)) {
            return this.f694a.a(j7, this.f697d, this.e);
        }
        return this.f698f;
    }
}
