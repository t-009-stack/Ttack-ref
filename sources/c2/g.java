package c2;

import d8.h0;
import i4.f0;
import i4.p0;
import s1.m0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public String f1217a;

    /* renamed from: b, reason: collision with root package name */
    public p0 f1218b;

    /* renamed from: c, reason: collision with root package name */
    public m4.o f1219c;

    /* renamed from: d, reason: collision with root package name */
    public int f1220d;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public int f1221f;

    /* renamed from: g, reason: collision with root package name */
    public int f1222g;

    /* renamed from: i, reason: collision with root package name */
    public u4.c f1224i;

    /* renamed from: j, reason: collision with root package name */
    public i4.a f1225j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f1226k;

    /* renamed from: l, reason: collision with root package name */
    public long f1227l;

    /* renamed from: m, reason: collision with root package name */
    public b f1228m;

    /* renamed from: n, reason: collision with root package name */
    public i4.t f1229n;

    /* renamed from: o, reason: collision with root package name */
    public u4.m f1230o;

    /* renamed from: s, reason: collision with root package name */
    public long f1234s;

    /* renamed from: h, reason: collision with root package name */
    public long f1223h = a.f1187a;

    /* renamed from: p, reason: collision with root package name */
    public long f1231p = u4.b.h(0, 0, 0, 0);

    /* renamed from: q, reason: collision with root package name */
    public int f1232q = -1;

    /* renamed from: r, reason: collision with root package name */
    public int f1233r = -1;

    public g(String str, p0 p0Var, m4.o oVar, int i10, boolean z3, int i11, int i12) {
        this.f1217a = str;
        this.f1218b = p0Var;
        this.f1219c = oVar;
        this.f1220d = i10;
        this.e = z3;
        this.f1221f = i11;
        this.f1222g = i12;
        long j7 = 0;
        this.f1227l = (j7 & 4294967295L) | (j7 << 32);
    }

    public static long f(g gVar, long j7, u4.m mVar) {
        p0 p0Var = gVar.f1218b;
        b bVar = gVar.f1228m;
        u4.c cVar = gVar.f1224i;
        s8.j.c(cVar);
        b c10 = ca.k.c(bVar, mVar, p0Var, cVar, gVar.f1219c);
        gVar.f1228m = c10;
        return c10.a(j7, gVar.f1222g);
    }

    public final int a(int i10, u4.m mVar) {
        int i11;
        int i12 = this.f1232q;
        int i13 = this.f1233r;
        if (i10 == i12 && i12 != -1) {
            return i13;
        }
        long a10 = u4.b.a(0, i10, 0, Integer.MAX_VALUE);
        if (this.f1222g > 1) {
            a10 = f(this, a10, mVar);
        }
        i4.t e = e(mVar);
        long c10 = h0.c(a10, this.e, this.f1220d, e.c());
        boolean z3 = this.e;
        int i14 = this.f1220d;
        int i15 = this.f1221f;
        if ((!z3 && (i14 == 2 || i14 == 4 || i14 == 5)) || i15 < 1) {
            i11 = 1;
        } else {
            i11 = i15;
        }
        int o10 = m0.o(new i4.a((q4.c) e, i11, i14, c10).b());
        int i16 = u4.a.i(a10);
        if (o10 < i16) {
            o10 = i16;
        }
        this.f1232q = i10;
        this.f1233r = o10;
        return o10;
    }

    public final boolean b(long j7, u4.m mVar) {
        long j9;
        int i10;
        i4.t tVar;
        this.f1234s = (this.f1234s << 2) | 3;
        boolean z3 = true;
        if (this.f1222g > 1) {
            j9 = f(this, j7, mVar);
        } else {
            j9 = j7;
        }
        i4.a aVar = this.f1225j;
        boolean z10 = false;
        if (aVar != null && (tVar = this.f1229n) != null && !tVar.b() && mVar == this.f1230o && (u4.a.b(j9, this.f1231p) || (u4.a.h(j9) == u4.a.h(this.f1231p) && u4.a.j(j9) == u4.a.j(this.f1231p) && u4.a.g(j9) >= aVar.b() && !aVar.f4686d.f5472d))) {
            if (!u4.a.b(j9, this.f1231p)) {
                i4.a aVar2 = this.f1225j;
                s8.j.c(aVar2);
                this.f1227l = u4.b.d(j9, (m0.o(Math.min(aVar2.f4683a.f7665i.c(), aVar2.d())) << 32) | (m0.o(aVar2.b()) & 4294967295L));
                if (this.f1220d == 3 || (((int) (r12 >> 32)) >= aVar2.d() && ((int) (4294967295L & r12)) >= aVar2.b())) {
                    z3 = false;
                }
                this.f1226k = z3;
                this.f1231p = j9;
            }
            return false;
        }
        i4.t e = e(mVar);
        long c10 = h0.c(j9, this.e, this.f1220d, e.c());
        boolean z11 = this.e;
        int i11 = this.f1220d;
        int i12 = this.f1221f;
        if ((!z11 && (i11 == 2 || i11 == 4 || i11 == 5)) || i12 < 1) {
            i10 = 1;
        } else {
            i10 = i12;
        }
        i4.a aVar3 = new i4.a((q4.c) e, i10, i11, c10);
        this.f1231p = j9;
        this.f1227l = u4.b.d(j9, (m0.o(aVar3.b()) & 4294967295L) | (m0.o(aVar3.d()) << 32));
        if (this.f1220d != 3 && (((int) (r1 >> 32)) < aVar3.d() || ((int) (r1 & 4294967295L)) < aVar3.b())) {
            z10 = true;
        }
        this.f1226k = z10;
        this.f1225j = aVar3;
        return true;
    }

    public final void c() {
        this.f1225j = null;
        this.f1229n = null;
        this.f1230o = null;
        this.f1232q = -1;
        this.f1233r = -1;
        this.f1231p = u4.b.h(0, 0, 0, 0);
        long j7 = 0;
        this.f1227l = (j7 & 4294967295L) | (j7 << 32);
        this.f1226k = false;
    }

    public final void d(u4.c cVar) {
        long j7;
        u4.c cVar2 = this.f1224i;
        if (cVar != null) {
            int i10 = a.f1188b;
            j7 = a.a(cVar.b(), cVar.j());
        } else {
            j7 = a.f1187a;
        }
        if (cVar2 == null) {
            this.f1224i = cVar;
            this.f1223h = j7;
        } else {
            if (cVar != null && this.f1223h == j7) {
                return;
            }
            this.f1224i = cVar;
            this.f1223h = j7;
            this.f1234s = (this.f1234s << 2) | 1;
            c();
        }
    }

    public final i4.t e(u4.m mVar) {
        i4.t tVar = this.f1229n;
        if (tVar == null || mVar != this.f1230o || tVar.b()) {
            this.f1230o = mVar;
            String str = this.f1217a;
            p0 h6 = f0.h(this.f1218b, mVar);
            u4.c cVar = this.f1224i;
            s8.j.c(cVar);
            m4.o oVar = this.f1219c;
            d8.v vVar = d8.v.P;
            tVar = new q4.c(str, h6, vVar, vVar, oVar, cVar);
        }
        this.f1229n = tVar;
        return tVar;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("ParagraphLayoutCache(paragraph=");
        if (this.f1225j != null) {
            str = "<paragraph>";
        } else {
            str = "null";
        }
        sb2.append(str);
        sb2.append(", lastDensity=");
        sb2.append((Object) a.b(this.f1223h));
        sb2.append(", history=");
        sb2.append(this.f1234s);
        sb2.append(", constraints=$)");
        return sb2.toString();
    }
}
