package i4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final k0 f4746a;

    public j(k0 k0Var) {
        this.f4746a = k0Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof j) {
                k0 k0Var = this.f4746a;
                g gVar = k0Var.f4750a;
                k0 k0Var2 = ((j) obj).f4746a;
                if (s8.j.b(gVar, k0Var2.f4750a) && k0Var.f4751b.c(k0Var2.f4751b) && s8.j.b(k0Var.f4752c, k0Var2.f4752c) && k0Var.f4753d == k0Var2.f4753d && k0Var.e == k0Var2.e && k0Var.f4754f == k0Var2.f4754f && s8.j.b(k0Var.f4755g, k0Var2.f4755g) && k0Var.f4756h == k0Var2.f4756h && k0Var.f4757i == k0Var2.f4757i && u4.a.b(k0Var.f4758j, k0Var2.f4758j)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        k0 k0Var = this.f4746a;
        int hashCode = k0Var.f4750a.hashCode() * 31;
        p0 p0Var = k0Var.f4751b;
        g0 g0Var = p0Var.f4787a;
        long j7 = g0Var.f4726b;
        u4.p[] pVarArr = u4.o.f8680b;
        int hashCode2 = Long.hashCode(j7) * 31;
        m4.z zVar = g0Var.f4727c;
        int i19 = 0;
        if (zVar != null) {
            i10 = zVar.P;
        } else {
            i10 = 0;
        }
        int i20 = (hashCode2 + i10) * 31;
        m4.v vVar = g0Var.f4728d;
        if (vVar != null) {
            i11 = Integer.hashCode(vVar.f6596a);
        } else {
            i11 = 0;
        }
        int i21 = (i20 + i11) * 31;
        m4.w wVar = g0Var.e;
        if (wVar != null) {
            i12 = Integer.hashCode(wVar.f6597a);
        } else {
            i12 = 0;
        }
        int i22 = (i21 + i12) * 31;
        m4.p pVar = g0Var.f4729f;
        if (pVar != null) {
            i13 = pVar.hashCode();
        } else {
            i13 = 0;
        }
        int i23 = (i22 + i13) * 31;
        String str = g0Var.f4730g;
        if (str != null) {
            i14 = str.hashCode();
        } else {
            i14 = 0;
        }
        int g5 = a1.a.g(g0Var.f4731h, (i23 + i14) * 31, 31);
        t4.a aVar = g0Var.f4732i;
        if (aVar != null) {
            i15 = Float.hashCode(aVar.f8561a);
        } else {
            i15 = 0;
        }
        int i24 = (g5 + i15) * 31;
        t4.p pVar2 = g0Var.f4733j;
        if (pVar2 != null) {
            i16 = pVar2.hashCode();
        } else {
            i16 = 0;
        }
        int i25 = (i24 + i16) * 31;
        p4.b bVar = g0Var.f4734k;
        if (bVar != null) {
            i17 = bVar.P.hashCode();
        } else {
            i17 = 0;
        }
        int i26 = (i25 + i17) * 31;
        long j9 = g0Var.f4735l;
        int i27 = f3.s.f3587h;
        int g10 = a1.a.g(j9, i26, 31);
        x xVar = g0Var.f4738o;
        if (xVar != null) {
            i18 = xVar.hashCode();
        } else {
            i18 = 0;
        }
        int hashCode3 = (p0Var.f4788b.hashCode() + ((g10 + i18) * 31)) * 31;
        y yVar = p0Var.f4789c;
        if (yVar != null) {
            i19 = yVar.hashCode();
        }
        return Long.hashCode(k0Var.f4758j) + ((k0Var.f4757i.hashCode() + ((k0Var.f4756h.hashCode() + ((k0Var.f4755g.hashCode() + a1.a.c(k0Var.f4754f, a1.a.f((((k0Var.f4752c.hashCode() + ((hashCode3 + i19 + hashCode) * 31)) * 31) + k0Var.f4753d) * 31, 31, k0Var.e), 31)) * 31)) * 31)) * 31);
    }
}
