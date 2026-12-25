package c2;

import i4.p0;
import java.util.List;
import x3.w0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p extends w0 {

    /* renamed from: a, reason: collision with root package name */
    public final i4.g f1258a;

    /* renamed from: b, reason: collision with root package name */
    public final p0 f1259b;

    /* renamed from: c, reason: collision with root package name */
    public final m4.o f1260c;

    /* renamed from: d, reason: collision with root package name */
    public final r8.c f1261d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f1262f;

    /* renamed from: g, reason: collision with root package name */
    public final int f1263g;

    /* renamed from: h, reason: collision with root package name */
    public final int f1264h;

    /* renamed from: i, reason: collision with root package name */
    public final List f1265i;

    /* renamed from: j, reason: collision with root package name */
    public final r8.c f1266j;

    /* renamed from: k, reason: collision with root package name */
    public final s1.d f1267k;

    /* renamed from: l, reason: collision with root package name */
    public final r8.c f1268l;

    public p(i4.g gVar, p0 p0Var, m4.o oVar, r8.c cVar, int i10, boolean z3, int i11, int i12, List list, r8.c cVar2, s1.d dVar, r8.c cVar3) {
        this.f1258a = gVar;
        this.f1259b = p0Var;
        this.f1260c = oVar;
        this.f1261d = cVar;
        this.e = i10;
        this.f1262f = z3;
        this.f1263g = i11;
        this.f1264h = i12;
        this.f1265i = list;
        this.f1266j = cVar2;
        this.f1267k = dVar;
        this.f1268l = cVar3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof p) {
                p pVar = (p) obj;
                if (s8.j.b(this.f1258a, pVar.f1258a) && s8.j.b(this.f1259b, pVar.f1259b) && s8.j.b(this.f1265i, pVar.f1265i) && s8.j.b(this.f1260c, pVar.f1260c) && this.f1261d == pVar.f1261d && this.f1268l == pVar.f1268l && this.e == pVar.e && this.f1262f == pVar.f1262f && this.f1263g == pVar.f1263g && this.f1264h == pVar.f1264h && this.f1266j == pVar.f1266j) {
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
        return new t(this.f1258a, this.f1259b, this.f1260c, this.f1261d, this.e, this.f1262f, this.f1263g, this.f1264h, this.f1265i, this.f1266j, null, this.f1267k, this.f1268l);
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        boolean z3;
        t tVar = (t) qVar;
        p0 p0Var = tVar.f1274e0;
        p0 p0Var2 = this.f1259b;
        if (p0Var2 != p0Var) {
            if (!p0Var2.f4787a.b(p0Var.f4787a)) {
                z3 = true;
                tVar.O0(z3, tVar.T0(this.f1258a), tVar.S0(this.f1259b, this.f1265i, this.f1264h, this.f1263g, this.f1262f, this.f1260c, this.e, this.f1267k), tVar.R0(this.f1261d, this.f1266j, null, this.f1268l));
            }
        } else {
            p0Var2.getClass();
        }
        z3 = false;
        tVar.O0(z3, tVar.T0(this.f1258a), tVar.S0(this.f1259b, this.f1265i, this.f1264h, this.f1263g, this.f1262f, this.f1260c, this.e, this.f1267k), tVar.R0(this.f1261d, this.f1266j, null, this.f1268l));
    }

    public final int hashCode() {
        int i10;
        int i11;
        int i12;
        int hashCode = (this.f1260c.hashCode() + a1.a.d(this.f1258a.hashCode() * 31, 31, this.f1259b)) * 31;
        int i13 = 0;
        r8.c cVar = this.f1261d;
        if (cVar != null) {
            i10 = cVar.hashCode();
        } else {
            i10 = 0;
        }
        int f10 = (((a1.a.f(a1.a.c(this.e, (hashCode + i10) * 31, 31), 31, this.f1262f) + this.f1263g) * 31) + this.f1264h) * 31;
        List list = this.f1265i;
        if (list != null) {
            i11 = list.hashCode();
        } else {
            i11 = 0;
        }
        int i14 = (f10 + i11) * 31;
        r8.c cVar2 = this.f1266j;
        if (cVar2 != null) {
            i12 = cVar2.hashCode();
        } else {
            i12 = 0;
        }
        int i15 = (i14 + i12) * 29791;
        r8.c cVar3 = this.f1268l;
        if (cVar3 != null) {
            i13 = cVar3.hashCode();
        }
        return i15 + i13;
    }
}
