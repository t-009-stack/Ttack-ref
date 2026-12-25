package c2;

import d8.h0;
import i4.f0;
import i4.k0;
import i4.l0;
import i4.p0;
import java.util.List;
import s1.m0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public i4.g f1198a;

    /* renamed from: b, reason: collision with root package name */
    public m4.o f1199b;

    /* renamed from: c, reason: collision with root package name */
    public int f1200c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f1201d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f1202f;

    /* renamed from: g, reason: collision with root package name */
    public List f1203g;

    /* renamed from: h, reason: collision with root package name */
    public s1.d f1204h;

    /* renamed from: i, reason: collision with root package name */
    public b f1205i;

    /* renamed from: k, reason: collision with root package name */
    public u4.c f1207k;

    /* renamed from: l, reason: collision with root package name */
    public p0 f1208l;

    /* renamed from: m, reason: collision with root package name */
    public cc.a f1209m;

    /* renamed from: n, reason: collision with root package name */
    public u4.m f1210n;

    /* renamed from: o, reason: collision with root package name */
    public l0 f1211o;

    /* renamed from: r, reason: collision with root package name */
    public d f1214r;

    /* renamed from: s, reason: collision with root package name */
    public long f1215s;

    /* renamed from: j, reason: collision with root package name */
    public long f1206j = a.f1187a;

    /* renamed from: p, reason: collision with root package name */
    public int f1212p = -1;

    /* renamed from: q, reason: collision with root package name */
    public int f1213q = -1;

    public e(i4.g gVar, p0 p0Var, m4.o oVar, int i10, boolean z3, int i11, int i12, List list, s1.d dVar) {
        this.f1198a = gVar;
        this.f1199b = oVar;
        this.f1200c = i10;
        this.f1201d = z3;
        this.e = i11;
        this.f1202f = i12;
        this.f1203g = list;
        this.f1204h = dVar;
        this.f1208l = p0Var;
    }

    public final int a(int i10, u4.m mVar) {
        int i11 = this.f1212p;
        int i12 = this.f1213q;
        if (i10 == i11 && i11 != -1) {
            return i12;
        }
        long a10 = u4.b.a(0, i10, 0, Integer.MAX_VALUE);
        if (this.f1202f > 1) {
            a10 = h(a10, mVar);
        }
        int o10 = m0.o(b(a10, mVar).e);
        int i13 = u4.a.i(a10);
        if (o10 < i13) {
            o10 = i13;
        }
        this.f1212p = i10;
        this.f1213q = o10;
        return o10;
    }

    public final i4.p b(long j7, u4.m mVar) {
        int i10;
        cc.a e = e(mVar);
        long c10 = h0.c(j7, this.f1201d, this.f1200c, e.c());
        boolean z3 = this.f1201d;
        int i11 = this.f1200c;
        int i12 = this.e;
        if ((!z3 && (i11 == 2 || i11 == 4 || i11 == 5)) || i12 < 1) {
            i10 = 1;
        } else {
            i10 = i12;
        }
        return new i4.p(e, c10, i10, i11);
    }

    public final boolean c(long j7, u4.m mVar) {
        long j9;
        boolean z3;
        this.f1215s = (this.f1215s << 2) | 3;
        boolean z10 = true;
        if (this.f1202f > 1) {
            j9 = h(j7, mVar);
        } else {
            j9 = j7;
        }
        l0 l0Var = this.f1211o;
        if (l0Var != null) {
            i4.p pVar = l0Var.f4762b;
            k0 k0Var = l0Var.f4761a;
            if (!pVar.f4779a.b()) {
                u4.m mVar2 = k0Var.f4756h;
                long j10 = k0Var.f4758j;
                if (mVar == mVar2 && (u4.a.b(j9, j10) || (u4.a.h(j9) == u4.a.h(j10) && u4.a.j(j9) == u4.a.j(j10) && u4.a.g(j9) >= pVar.e && !pVar.f4781c))) {
                    l0 l0Var2 = this.f1211o;
                    s8.j.c(l0Var2);
                    if (u4.a.b(j9, l0Var2.f4761a.f4758j)) {
                        return false;
                    }
                    l0 l0Var3 = this.f1211o;
                    s8.j.c(l0Var3);
                    this.f1211o = g(mVar, j9, l0Var3.f4762b);
                    return true;
                }
            }
        }
        s1.d dVar = this.f1204h;
        if (dVar != null) {
            this.f1210n = mVar;
            long j11 = this.f1208l.f4787a.f4726b;
            if (this.f1214r == null) {
                this.f1214r = new d(this);
            }
            d dVar2 = this.f1214r;
            s8.j.c(dVar2);
            float b02 = dVar2.b0(dVar.f8297c);
            float b03 = dVar2.b0(dVar.f8295a);
            float b04 = dVar2.b0(dVar.f8296b);
            float f10 = 2;
            float f11 = (b03 + b04) / f10;
            float f12 = b04;
            float f13 = b03;
            while (f12 - f13 >= b02) {
                boolean z11 = z10;
                float f14 = f10;
                if (s1.d.a(dVar2.a(j7, dVar2.l0(f11)))) {
                    f12 = f11;
                } else {
                    f13 = f11;
                }
                f11 = (f13 + f12) / f14;
                z10 = z11;
                f10 = f14;
            }
            z3 = z10;
            float floor = (((float) Math.floor((f13 - b03) / b02)) * b02) + b03;
            float f15 = b02 + floor;
            if (f15 <= b04 && !s1.d.a(dVar2.a(j7, dVar2.l0(f15)))) {
                floor = f15;
            }
            long l02 = dVar2.l0(floor);
            if (u4.o.d(l02)) {
                l02 = f.a(j11, l02);
            }
            if (this.f1214r == null) {
                this.f1214r = new d(this);
            }
            d dVar3 = this.f1214r;
            s8.j.c(dVar3);
            l0 l0Var4 = dVar3.P;
            if (l0Var4 != null) {
                k0 k0Var2 = l0Var4.f4761a;
                if (u4.o.a(l02, k0Var2.f4751b.f4787a.f4726b) && k0Var2.f4754f == this.f1200c) {
                    this.f1211o = l0Var4;
                    return z3;
                }
            }
            f(p0.a(this.f1208l, 0L, l02, null, null, 0L, null, 0, 0, 0L, null, 16777213));
        } else {
            z3 = true;
        }
        this.f1211o = g(mVar, j9, b(j9, mVar));
        return z3;
    }

    public final void d(u4.c cVar) {
        long j7;
        u4.c cVar2 = this.f1207k;
        if (cVar != null) {
            int i10 = a.f1188b;
            j7 = a.a(cVar.b(), cVar.j());
        } else {
            j7 = a.f1187a;
        }
        if (cVar2 == null) {
            this.f1207k = cVar;
            this.f1206j = j7;
            return;
        }
        if (cVar != null && this.f1206j == j7) {
            return;
        }
        this.f1207k = cVar;
        this.f1206j = j7;
        this.f1215s = (this.f1215s << 2) | 1;
        this.f1209m = null;
        this.f1211o = null;
        this.f1213q = -1;
        this.f1212p = -1;
        this.f1214r = null;
    }

    public final cc.a e(u4.m mVar) {
        cc.a aVar = this.f1209m;
        if (aVar == null || mVar != this.f1210n || aVar.b()) {
            this.f1210n = mVar;
            i4.g gVar = this.f1198a;
            p0 h6 = f0.h(this.f1208l, mVar);
            u4.c cVar = this.f1207k;
            s8.j.c(cVar);
            m4.o oVar = this.f1199b;
            List list = this.f1203g;
            if (list == null) {
                list = d8.v.P;
            }
            aVar = new cc.a(gVar, h6, list, cVar, oVar);
        }
        this.f1209m = aVar;
        return aVar;
    }

    public final void f(p0 p0Var) {
        boolean c10 = p0Var.c(this.f1208l);
        this.f1208l = p0Var;
        if (!c10) {
            this.f1215s <<= 2;
            this.f1209m = null;
            this.f1211o = null;
            this.f1213q = -1;
            this.f1212p = -1;
        }
    }

    public final l0 g(u4.m mVar, long j7, i4.p pVar) {
        float min = Math.min(pVar.f4779a.c(), pVar.f4782d);
        i4.g gVar = this.f1198a;
        p0 p0Var = this.f1208l;
        List list = this.f1203g;
        if (list == null) {
            list = d8.v.P;
        }
        int i10 = this.e;
        boolean z3 = this.f1201d;
        int i11 = this.f1200c;
        u4.c cVar = this.f1207k;
        s8.j.c(cVar);
        return new l0(new k0(gVar, p0Var, list, i10, z3, i11, cVar, mVar, this.f1199b, j7), pVar, u4.b.d(j7, (m0.o(min) << 32) | (m0.o(pVar.e) & 4294967295L)));
    }

    public final long h(long j7, u4.m mVar) {
        b bVar = this.f1205i;
        p0 p0Var = this.f1208l;
        u4.c cVar = this.f1207k;
        s8.j.c(cVar);
        b c10 = ca.k.c(bVar, mVar, p0Var, cVar, this.f1199b);
        this.f1205i = c10;
        return c10.a(j7, this.f1202f);
    }

    public final String toString() {
        String str;
        k0 k0Var;
        StringBuilder sb2 = new StringBuilder("MultiParagraphLayoutCache(textLayoutResult=");
        Object obj = "null";
        if (this.f1211o == null) {
            str = "null";
        } else {
            str = "<TextLayoutResult>";
        }
        sb2.append(str);
        sb2.append(", lastDensity=");
        sb2.append((Object) a.b(this.f1206j));
        sb2.append(", history=");
        sb2.append(this.f1215s);
        sb2.append(", constraints=");
        l0 l0Var = this.f1211o;
        if (l0Var != null && (k0Var = l0Var.f4761a) != null) {
            obj = new u4.a(k0Var.f4758j);
        }
        sb2.append(obj);
        sb2.append(')');
        return sb2.toString();
    }
}
