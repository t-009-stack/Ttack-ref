package m1;

import f1.n1;
import java.util.List;
import java.util.Map;
import v3.o0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n implements o0 {

    /* renamed from: a, reason: collision with root package name */
    public final p f6497a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6498b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f6499c;

    /* renamed from: d, reason: collision with root package name */
    public final float f6500d;
    public final o0 e;

    /* renamed from: f, reason: collision with root package name */
    public final float f6501f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f6502g;

    /* renamed from: h, reason: collision with root package name */
    public final d9.x f6503h;

    /* renamed from: i, reason: collision with root package name */
    public final u4.c f6504i;

    /* renamed from: j, reason: collision with root package name */
    public final int f6505j;

    /* renamed from: k, reason: collision with root package name */
    public final r8.c f6506k;

    /* renamed from: l, reason: collision with root package name */
    public final r8.c f6507l;

    /* renamed from: m, reason: collision with root package name */
    public final Object f6508m;

    /* renamed from: n, reason: collision with root package name */
    public final int f6509n;

    /* renamed from: o, reason: collision with root package name */
    public final int f6510o;

    /* renamed from: p, reason: collision with root package name */
    public final int f6511p;

    /* renamed from: q, reason: collision with root package name */
    public final n1 f6512q;

    /* renamed from: r, reason: collision with root package name */
    public final int f6513r;

    /* renamed from: s, reason: collision with root package name */
    public final int f6514s;

    public n(p pVar, int i10, boolean z3, float f10, o0 o0Var, float f11, boolean z10, d9.x xVar, u4.c cVar, int i11, r8.c cVar2, r8.c cVar3, List list, int i12, int i13, int i14, n1 n1Var, int i15, int i16) {
        this.f6497a = pVar;
        this.f6498b = i10;
        this.f6499c = z3;
        this.f6500d = f10;
        this.e = o0Var;
        this.f6501f = f11;
        this.f6502g = z10;
        this.f6503h = xVar;
        this.f6504i = cVar;
        this.f6505j = i11;
        this.f6506k = cVar2;
        this.f6507l = cVar3;
        this.f6508m = list;
        this.f6509n = i12;
        this.f6510o = i13;
        this.f6511p = i14;
        this.f6512q = n1Var;
        this.f6513r = i15;
        this.f6514s = i16;
    }

    @Override // v3.o0
    public final int a() {
        return this.e.a();
    }

    @Override // v3.o0
    public final int b() {
        return this.e.b();
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List, java.util.Collection, java.lang.Object] */
    public final n c(int i10, boolean z3) {
        p pVar;
        boolean z10;
        int i11;
        if (!this.f6502g) {
            ?? r22 = this.f6508m;
            if (!r22.isEmpty() && (pVar = this.f6497a) != null) {
                int i12 = pVar.f6537g;
                int i13 = this.f6498b - i10;
                if (i13 >= 0 && i13 < i12) {
                    o oVar = (o) d8.o.h0(r22);
                    o oVar2 = (o) d8.o.o0(r22);
                    if (!oVar.f6531r && !oVar2.f6531r) {
                        int i14 = this.f6510o;
                        int i15 = this.f6509n;
                        n1 n1Var = this.f6512q;
                        if (i10 < 0) {
                            if (Math.min((f2.b.z(oVar, n1Var) + oVar.f6525l) - i15, (f2.b.z(oVar2, n1Var) + oVar2.f6525l) - i14) <= (-i10)) {
                                return null;
                            }
                        } else if (Math.min(i15 - f2.b.z(oVar, n1Var), i14 - f2.b.z(oVar2, n1Var)) <= i10) {
                            return null;
                        }
                        int size = r22.size();
                        int i16 = 0;
                        while (i16 < size) {
                            o oVar3 = (o) r22.get(i16);
                            oVar3.getClass();
                            if (oVar3.f6531r) {
                                i11 = i13;
                            } else {
                                long j7 = oVar3.f6528o;
                                i11 = i13;
                                oVar3.f6528o = (((int) (j7 >> 32)) << 32) | ((((int) (j7 & 4294967295L)) + i10) & 4294967295L);
                                if (z3) {
                                    int size2 = oVar3.e.size();
                                    for (int i17 = 0; i17 < size2; i17++) {
                                        oVar3.f6521h.a(i17, oVar3.f6516b);
                                    }
                                }
                            }
                            i16++;
                            i13 = i11;
                        }
                        int i18 = i13;
                        if (!this.f6499c && i10 <= 0) {
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                        return new n(this.f6497a, i18, z10, i10, this.e, this.f6501f, this.f6502g, this.f6503h, this.f6504i, this.f6505j, this.f6506k, this.f6507l, r22, this.f6509n, this.f6510o, this.f6511p, n1Var, this.f6513r, this.f6514s);
                    }
                    return null;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    @Override // v3.o0
    public final Map d() {
        return this.e.d();
    }

    @Override // v3.o0
    public final void e() {
        this.e.e();
    }

    @Override // v3.o0
    public final r8.c f() {
        return this.e.f();
    }

    public final long g() {
        o0 o0Var = this.e;
        return (o0Var.b() << 32) | (o0Var.a() & 4294967295L);
    }
}
