package i4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g0 implements b {

    /* renamed from: a, reason: collision with root package name */
    public final t4.o f4725a;

    /* renamed from: b, reason: collision with root package name */
    public final long f4726b;

    /* renamed from: c, reason: collision with root package name */
    public final m4.z f4727c;

    /* renamed from: d, reason: collision with root package name */
    public final m4.v f4728d;
    public final m4.w e;

    /* renamed from: f, reason: collision with root package name */
    public final m4.p f4729f;

    /* renamed from: g, reason: collision with root package name */
    public final String f4730g;

    /* renamed from: h, reason: collision with root package name */
    public final long f4731h;

    /* renamed from: i, reason: collision with root package name */
    public final t4.a f4732i;

    /* renamed from: j, reason: collision with root package name */
    public final t4.p f4733j;

    /* renamed from: k, reason: collision with root package name */
    public final p4.b f4734k;

    /* renamed from: l, reason: collision with root package name */
    public final long f4735l;

    /* renamed from: m, reason: collision with root package name */
    public final t4.l f4736m;

    /* renamed from: n, reason: collision with root package name */
    public final f3.n0 f4737n;

    /* renamed from: o, reason: collision with root package name */
    public final x f4738o;

    /* renamed from: p, reason: collision with root package name */
    public final h3.f f4739p;

    public g0(long j7, long j9, m4.z zVar, m4.v vVar, m4.w wVar, m4.p pVar, String str, long j10, t4.a aVar, t4.p pVar2, p4.b bVar, long j11, t4.l lVar, f3.n0 n0Var, x xVar) {
        this(j7 != 16 ? new t4.c(j7) : t4.n.f8584a, j9, zVar, vVar, wVar, pVar, str, j10, aVar, pVar2, bVar, j11, lVar, n0Var, xVar, null);
    }

    public final boolean a(g0 g0Var) {
        if (this == g0Var) {
            return true;
        }
        if (u4.o.a(this.f4726b, g0Var.f4726b) && s8.j.b(this.f4727c, g0Var.f4727c) && s8.j.b(this.f4728d, g0Var.f4728d) && s8.j.b(this.e, g0Var.e) && s8.j.b(this.f4729f, g0Var.f4729f) && s8.j.b(this.f4730g, g0Var.f4730g) && u4.o.a(this.f4731h, g0Var.f4731h) && s8.j.b(this.f4732i, g0Var.f4732i) && s8.j.b(this.f4733j, g0Var.f4733j) && s8.j.b(this.f4734k, g0Var.f4734k) && f3.s.c(this.f4735l, g0Var.f4735l) && s8.j.b(this.f4738o, g0Var.f4738o)) {
            return true;
        }
        return false;
    }

    public final boolean b(g0 g0Var) {
        if (!s8.j.b(this.f4725a, g0Var.f4725a) || !s8.j.b(this.f4736m, g0Var.f4736m) || !s8.j.b(this.f4737n, g0Var.f4737n) || !s8.j.b(this.f4739p, g0Var.f4739p)) {
            return false;
        }
        return true;
    }

    public final g0 c(g0 g0Var) {
        if (g0Var == null) {
            return this;
        }
        t4.o oVar = g0Var.f4725a;
        return h0.a(this, oVar.a(), oVar.b(), oVar.c(), g0Var.f4726b, g0Var.f4727c, g0Var.f4728d, g0Var.e, g0Var.f4729f, g0Var.f4730g, g0Var.f4731h, g0Var.f4732i, g0Var.f4733j, g0Var.f4734k, g0Var.f4735l, g0Var.f4736m, g0Var.f4737n, g0Var.f4738o, g0Var.f4739p);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        if (a(g0Var) && b(g0Var)) {
            return true;
        }
        return false;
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
        int i19;
        int i20;
        int i21;
        t4.o oVar = this.f4725a;
        long a10 = oVar.a();
        int i22 = f3.s.f3587h;
        int hashCode = Long.hashCode(a10) * 31;
        f3.p b10 = oVar.b();
        int i23 = 0;
        if (b10 != null) {
            i10 = b10.hashCode();
        } else {
            i10 = 0;
        }
        int hashCode2 = (Float.hashCode(oVar.c()) + ((hashCode + i10) * 31)) * 31;
        u4.p[] pVarArr = u4.o.f8680b;
        int g5 = a1.a.g(this.f4726b, hashCode2, 31);
        m4.z zVar = this.f4727c;
        if (zVar != null) {
            i11 = zVar.P;
        } else {
            i11 = 0;
        }
        int i24 = (g5 + i11) * 31;
        m4.v vVar = this.f4728d;
        if (vVar != null) {
            i12 = Integer.hashCode(vVar.f6596a);
        } else {
            i12 = 0;
        }
        int i25 = (i24 + i12) * 31;
        m4.w wVar = this.e;
        if (wVar != null) {
            i13 = Integer.hashCode(wVar.f6597a);
        } else {
            i13 = 0;
        }
        int i26 = (i25 + i13) * 31;
        m4.p pVar = this.f4729f;
        if (pVar != null) {
            i14 = pVar.hashCode();
        } else {
            i14 = 0;
        }
        int i27 = (i26 + i14) * 31;
        String str = this.f4730g;
        if (str != null) {
            i15 = str.hashCode();
        } else {
            i15 = 0;
        }
        int g10 = a1.a.g(this.f4731h, (i27 + i15) * 31, 31);
        t4.a aVar = this.f4732i;
        if (aVar != null) {
            i16 = Float.hashCode(aVar.f8561a);
        } else {
            i16 = 0;
        }
        int i28 = (g10 + i16) * 31;
        t4.p pVar2 = this.f4733j;
        if (pVar2 != null) {
            i17 = pVar2.hashCode();
        } else {
            i17 = 0;
        }
        int i29 = (i28 + i17) * 31;
        p4.b bVar = this.f4734k;
        if (bVar != null) {
            i18 = bVar.P.hashCode();
        } else {
            i18 = 0;
        }
        int g11 = a1.a.g(this.f4735l, (i29 + i18) * 31, 31);
        t4.l lVar = this.f4736m;
        if (lVar != null) {
            i19 = lVar.f8582a;
        } else {
            i19 = 0;
        }
        int i30 = (g11 + i19) * 31;
        f3.n0 n0Var = this.f4737n;
        if (n0Var != null) {
            i20 = n0Var.hashCode();
        } else {
            i20 = 0;
        }
        int i31 = (i30 + i20) * 31;
        x xVar = this.f4738o;
        if (xVar != null) {
            i21 = xVar.hashCode();
        } else {
            i21 = 0;
        }
        int i32 = (i31 + i21) * 31;
        h3.f fVar = this.f4739p;
        if (fVar != null) {
            i23 = fVar.hashCode();
        }
        return i32 + i23;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SpanStyle(color=");
        t4.o oVar = this.f4725a;
        sb2.append((Object) f3.s.i(oVar.a()));
        sb2.append(", brush=");
        sb2.append(oVar.b());
        sb2.append(", alpha=");
        sb2.append(oVar.c());
        sb2.append(", fontSize=");
        sb2.append((Object) u4.o.e(this.f4726b));
        sb2.append(", fontWeight=");
        sb2.append(this.f4727c);
        sb2.append(", fontStyle=");
        sb2.append(this.f4728d);
        sb2.append(", fontSynthesis=");
        sb2.append(this.e);
        sb2.append(", fontFamily=");
        sb2.append(this.f4729f);
        sb2.append(", fontFeatureSettings=");
        sb2.append(this.f4730g);
        sb2.append(", letterSpacing=");
        sb2.append((Object) u4.o.e(this.f4731h));
        sb2.append(", baselineShift=");
        sb2.append(this.f4732i);
        sb2.append(", textGeometricTransform=");
        sb2.append(this.f4733j);
        sb2.append(", localeList=");
        sb2.append(this.f4734k);
        sb2.append(", background=");
        a1.a.r(this.f4735l, sb2, ", textDecoration=");
        sb2.append(this.f4736m);
        sb2.append(", shadow=");
        sb2.append(this.f4737n);
        sb2.append(", platformStyle=");
        sb2.append(this.f4738o);
        sb2.append(", drawStyle=");
        sb2.append(this.f4739p);
        sb2.append(')');
        return sb2.toString();
    }

    public g0(t4.o oVar, long j7, m4.z zVar, m4.v vVar, m4.w wVar, m4.p pVar, String str, long j9, t4.a aVar, t4.p pVar2, p4.b bVar, long j10, t4.l lVar, f3.n0 n0Var, x xVar, h3.f fVar) {
        this.f4725a = oVar;
        this.f4726b = j7;
        this.f4727c = zVar;
        this.f4728d = vVar;
        this.e = wVar;
        this.f4729f = pVar;
        this.f4730g = str;
        this.f4731h = j9;
        this.f4732i = aVar;
        this.f4733j = pVar2;
        this.f4734k = bVar;
        this.f4735l = j10;
        this.f4736m = lVar;
        this.f4737n = n0Var;
        this.f4738o = xVar;
        this.f4739p = fVar;
    }

    public g0(long j7, long j9, m4.z zVar, m4.v vVar, m4.w wVar, m4.p pVar, String str, long j10, t4.a aVar, t4.p pVar2, p4.b bVar, long j11, t4.l lVar, f3.n0 n0Var, int i10) {
        this((i10 & 1) != 0 ? f3.s.f3586g : j7, (i10 & 2) != 0 ? u4.o.f8681c : j9, (i10 & 4) != 0 ? null : zVar, (i10 & 8) != 0 ? null : vVar, (i10 & 16) != 0 ? null : wVar, (i10 & 32) != 0 ? null : pVar, (i10 & 64) != 0 ? null : str, (i10 & 128) != 0 ? u4.o.f8681c : j10, (i10 & 256) != 0 ? null : aVar, (i10 & 512) != 0 ? null : pVar2, (i10 & 1024) != 0 ? null : bVar, (i10 & 2048) != 0 ? f3.s.f3586g : j11, (i10 & 4096) != 0 ? null : lVar, (i10 & 8192) != 0 ? null : n0Var, (x) null);
    }
}
