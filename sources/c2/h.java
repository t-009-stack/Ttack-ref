package c2;

import i4.p0;
import java.util.List;
import x3.w0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h extends w0 {

    /* renamed from: a, reason: collision with root package name */
    public final i4.g f1235a;

    /* renamed from: b, reason: collision with root package name */
    public final p0 f1236b;

    /* renamed from: c, reason: collision with root package name */
    public final m4.o f1237c;

    /* renamed from: d, reason: collision with root package name */
    public final r8.c f1238d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f1239f;

    /* renamed from: g, reason: collision with root package name */
    public final int f1240g;

    /* renamed from: h, reason: collision with root package name */
    public final int f1241h;

    /* renamed from: i, reason: collision with root package name */
    public final List f1242i;

    /* renamed from: j, reason: collision with root package name */
    public final r8.c f1243j;

    /* renamed from: k, reason: collision with root package name */
    public final k f1244k;

    /* renamed from: l, reason: collision with root package name */
    public final s1.d f1245l;

    public h(i4.g gVar, p0 p0Var, m4.o oVar, r8.c cVar, int i10, boolean z3, int i11, int i12, List list, r8.c cVar2, k kVar, s1.d dVar) {
        this.f1235a = gVar;
        this.f1236b = p0Var;
        this.f1237c = oVar;
        this.f1238d = cVar;
        this.e = i10;
        this.f1239f = z3;
        this.f1240g = i11;
        this.f1241h = i12;
        this.f1242i = list;
        this.f1243j = cVar2;
        this.f1244k = kVar;
        this.f1245l = dVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof h) {
                h hVar = (h) obj;
                if (s8.j.b(this.f1235a, hVar.f1235a) && s8.j.b(this.f1236b, hVar.f1236b) && s8.j.b(this.f1242i, hVar.f1242i) && s8.j.b(this.f1237c, hVar.f1237c) && s8.j.b(this.f1245l, hVar.f1245l) && this.f1238d == hVar.f1238d && this.e == hVar.e && this.f1239f == hVar.f1239f && this.f1240g == hVar.f1240g && this.f1241h == hVar.f1241h && this.f1243j == hVar.f1243j && s8.j.b(this.f1244k, hVar.f1244k)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    @Override // x3.w0
    public final y2.q g() {
        return new i(this.f1235a, this.f1236b, this.f1237c, this.f1238d, this.e, this.f1239f, this.f1240g, this.f1241h, this.f1242i, this.f1243j, this.f1244k, this.f1245l);
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        boolean z3;
        i iVar = (i) qVar;
        t tVar = iVar.f1247g0;
        p0 p0Var = tVar.f1274e0;
        p0 p0Var2 = this.f1236b;
        if (p0Var2 != p0Var) {
            if (!p0Var2.f4787a.b(p0Var.f4787a)) {
                z3 = true;
                boolean T0 = tVar.T0(this.f1235a);
                boolean S0 = iVar.f1247g0.S0(p0Var2, this.f1242i, this.f1241h, this.f1240g, this.f1239f, this.f1237c, this.e, this.f1245l);
                r8.c cVar = this.f1238d;
                r8.c cVar2 = this.f1243j;
                k kVar = this.f1244k;
                tVar.O0(z3, T0, S0, tVar.R0(cVar, cVar2, kVar, null));
                iVar.f1246f0 = kVar;
                x3.l.l(iVar);
            }
        } else {
            p0Var2.getClass();
        }
        z3 = false;
        boolean T02 = tVar.T0(this.f1235a);
        boolean S02 = iVar.f1247g0.S0(p0Var2, this.f1242i, this.f1241h, this.f1240g, this.f1239f, this.f1237c, this.e, this.f1245l);
        r8.c cVar3 = this.f1238d;
        r8.c cVar22 = this.f1243j;
        k kVar2 = this.f1244k;
        tVar.O0(z3, T02, S02, tVar.R0(cVar3, cVar22, kVar2, null));
        iVar.f1246f0 = kVar2;
        x3.l.l(iVar);
    }

    public final int hashCode() {
        int i10;
        int i11;
        int i12;
        int i13;
        int hashCode = (this.f1237c.hashCode() + a1.a.d(this.f1235a.hashCode() * 31, 31, this.f1236b)) * 31;
        int i14 = 0;
        r8.c cVar = this.f1238d;
        if (cVar != null) {
            i10 = cVar.hashCode();
        } else {
            i10 = 0;
        }
        int f10 = (((a1.a.f(a1.a.c(this.e, (hashCode + i10) * 31, 31), 31, this.f1239f) + this.f1240g) * 31) + this.f1241h) * 31;
        List list = this.f1242i;
        if (list != null) {
            i11 = list.hashCode();
        } else {
            i11 = 0;
        }
        int i15 = (f10 + i11) * 31;
        r8.c cVar2 = this.f1243j;
        if (cVar2 != null) {
            i12 = cVar2.hashCode();
        } else {
            i12 = 0;
        }
        int i16 = (i15 + i12) * 31;
        k kVar = this.f1244k;
        if (kVar != null) {
            i13 = kVar.hashCode();
        } else {
            i13 = 0;
        }
        int i17 = (i16 + i13) * 31;
        s1.d dVar = this.f1245l;
        if (dVar != null) {
            i14 = dVar.hashCode();
        }
        return (i17 + i14) * 31;
    }
}
