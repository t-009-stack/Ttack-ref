package i4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p0 {

    /* renamed from: d, reason: collision with root package name */
    public static final p0 f4786d = new p0(0, 0, null, null, 0, null, 0, 0, null, 16777215);

    /* renamed from: a, reason: collision with root package name */
    public final g0 f4787a;

    /* renamed from: b, reason: collision with root package name */
    public final u f4788b;

    /* renamed from: c, reason: collision with root package name */
    public final y f4789c;

    public p0(g0 g0Var, u uVar, y yVar) {
        this.f4787a = g0Var;
        this.f4788b = uVar;
        this.f4789c = yVar;
    }

    public static p0 a(p0 p0Var, long j7, long j9, m4.z zVar, m4.p pVar, long j10, f3.n0 n0Var, int i10, int i11, long j11, t4.i iVar, int i12) {
        long j12;
        long j13;
        m4.z zVar2;
        m4.p pVar2;
        String str;
        long j14;
        t4.l lVar;
        f3.n0 n0Var2;
        int i13;
        int i14;
        h3.f fVar;
        long j15;
        y yVar;
        t4.i iVar2;
        t4.o oVar;
        x xVar;
        y yVar2 = i2.h.f4589a;
        if ((i12 & 1) != 0) {
            j12 = p0Var.f4787a.f4725a.a();
        } else {
            j12 = j7;
        }
        if ((i12 & 2) != 0) {
            j13 = p0Var.f4787a.f4726b;
        } else {
            j13 = j9;
        }
        if ((i12 & 4) != 0) {
            zVar2 = p0Var.f4787a.f4727c;
        } else {
            zVar2 = zVar;
        }
        g0 g0Var = p0Var.f4787a;
        m4.v vVar = g0Var.f4728d;
        m4.w wVar = g0Var.e;
        if ((i12 & 32) != 0) {
            pVar2 = g0Var.f4729f;
        } else {
            pVar2 = pVar;
        }
        if ((i12 & 64) != 0) {
            str = g0Var.f4730g;
        } else {
            str = "tnum";
        }
        String str2 = str;
        if ((i12 & 128) != 0) {
            j14 = g0Var.f4731h;
        } else {
            j14 = j10;
        }
        t4.a aVar = g0Var.f4732i;
        t4.p pVar3 = g0Var.f4733j;
        p4.b bVar = g0Var.f4734k;
        long j16 = g0Var.f4735l;
        if ((i12 & 4096) != 0) {
            lVar = g0Var.f4736m;
        } else {
            lVar = t4.l.f8580c;
        }
        t4.l lVar2 = lVar;
        if ((i12 & 8192) != 0) {
            n0Var2 = g0Var.f4737n;
        } else {
            n0Var2 = n0Var;
        }
        h3.f fVar2 = g0Var.f4739p;
        if ((i12 & 32768) != 0) {
            i13 = p0Var.f4788b.f4801a;
        } else {
            i13 = i10;
        }
        int i15 = i13;
        if ((i12 & 65536) != 0) {
            i14 = p0Var.f4788b.f4802b;
        } else {
            i14 = i11;
        }
        int i16 = i14;
        if ((i12 & 131072) != 0) {
            fVar = fVar2;
            j15 = p0Var.f4788b.f4803c;
        } else {
            fVar = fVar2;
            j15 = j11;
        }
        u uVar = p0Var.f4788b;
        t4.q qVar = uVar.f4804d;
        if ((i12 & 524288) != 0) {
            yVar = p0Var.f4789c;
        } else {
            yVar = yVar2;
        }
        if ((i12 & 1048576) != 0) {
            iVar2 = uVar.f4805f;
        } else {
            iVar2 = iVar;
        }
        int i17 = uVar.f4806g;
        int i18 = uVar.f4807h;
        t4.s sVar = uVar.f4808i;
        if (f3.s.c(j12, g0Var.f4725a.a())) {
            oVar = g0Var.f4725a;
        } else if (j12 != 16) {
            oVar = new t4.c(j12);
        } else {
            oVar = t4.n.f8584a;
        }
        w wVar2 = null;
        if (yVar != null) {
            xVar = yVar.f4815a;
        } else {
            xVar = null;
        }
        g0 g0Var2 = new g0(oVar, j13, zVar2, vVar, wVar, pVar2, str2, j14, aVar, pVar3, bVar, j16, lVar2, n0Var2, xVar, fVar);
        if (yVar != null) {
            wVar2 = yVar.f4816b;
        }
        return new p0(g0Var2, new u(i15, i16, j15, qVar, wVar2, iVar2, i17, i18, sVar), yVar);
    }

    public static p0 e(p0 p0Var, long j7, long j9, long j10, int i10, long j11, int i11) {
        long j12;
        long j13;
        int i12;
        long j14;
        if ((i11 & 2) != 0) {
            j12 = u4.o.f8681c;
        } else {
            j12 = j9;
        }
        if ((i11 & 128) != 0) {
            j13 = u4.o.f8681c;
        } else {
            j13 = j10;
        }
        long j15 = f3.s.f3586g;
        if ((32768 & i11) != 0) {
            i12 = 0;
        } else {
            i12 = i10;
        }
        if ((i11 & 131072) != 0) {
            j14 = u4.o.f8681c;
        } else {
            j14 = j11;
        }
        g0 a10 = h0.a(p0Var.f4787a, j7, null, Float.NaN, j12, null, null, null, null, null, j13, null, null, null, j15, null, null, null, null);
        u a11 = v.a(p0Var.f4788b, i12, 0, j14, null, null, null, 0, 0, null);
        if (p0Var.f4787a == a10 && p0Var.f4788b == a11) {
            return p0Var;
        }
        return new p0(a10, a11);
    }

    public final long b() {
        return this.f4787a.f4725a.a();
    }

    public final boolean c(p0 p0Var) {
        if (this != p0Var) {
            if (!s8.j.b(this.f4788b, p0Var.f4788b) || !this.f4787a.a(p0Var.f4787a)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final p0 d(p0 p0Var) {
        if (p0Var != null && !p0Var.equals(f4786d)) {
            return new p0(this.f4787a.c(p0Var.f4787a), this.f4788b.a(p0Var.f4788b));
        }
        return this;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p0)) {
            return false;
        }
        p0 p0Var = (p0) obj;
        if (s8.j.b(this.f4787a, p0Var.f4787a) && s8.j.b(this.f4788b, p0Var.f4788b) && s8.j.b(this.f4789c, p0Var.f4789c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int hashCode = (this.f4788b.hashCode() + (this.f4787a.hashCode() * 31)) * 31;
        y yVar = this.f4789c;
        if (yVar != null) {
            i10 = yVar.hashCode();
        } else {
            i10 = 0;
        }
        return hashCode + i10;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TextStyle(color=");
        sb2.append((Object) f3.s.i(b()));
        sb2.append(", brush=");
        g0 g0Var = this.f4787a;
        sb2.append(g0Var.f4725a.b());
        sb2.append(", alpha=");
        sb2.append(g0Var.f4725a.c());
        sb2.append(", fontSize=");
        sb2.append((Object) u4.o.e(g0Var.f4726b));
        sb2.append(", fontWeight=");
        sb2.append(g0Var.f4727c);
        sb2.append(", fontStyle=");
        sb2.append(g0Var.f4728d);
        sb2.append(", fontSynthesis=");
        sb2.append(g0Var.e);
        sb2.append(", fontFamily=");
        sb2.append(g0Var.f4729f);
        sb2.append(", fontFeatureSettings=");
        sb2.append(g0Var.f4730g);
        sb2.append(", letterSpacing=");
        sb2.append((Object) u4.o.e(g0Var.f4731h));
        sb2.append(", baselineShift=");
        sb2.append(g0Var.f4732i);
        sb2.append(", textGeometricTransform=");
        sb2.append(g0Var.f4733j);
        sb2.append(", localeList=");
        sb2.append(g0Var.f4734k);
        sb2.append(", background=");
        a1.a.r(g0Var.f4735l, sb2, ", textDecoration=");
        sb2.append(g0Var.f4736m);
        sb2.append(", shadow=");
        sb2.append(g0Var.f4737n);
        sb2.append(", drawStyle=");
        sb2.append(g0Var.f4739p);
        sb2.append(", textAlign=");
        u uVar = this.f4788b;
        sb2.append((Object) t4.k.a(uVar.f4801a));
        sb2.append(", textDirection=");
        sb2.append((Object) t4.m.a(uVar.f4802b));
        sb2.append(", lineHeight=");
        sb2.append((Object) u4.o.e(uVar.f4803c));
        sb2.append(", textIndent=");
        sb2.append(uVar.f4804d);
        sb2.append(", platformStyle=");
        sb2.append(this.f4789c);
        sb2.append(", lineHeightStyle=");
        sb2.append(uVar.f4805f);
        sb2.append(", lineBreak=");
        sb2.append((Object) t4.e.a(uVar.f4806g));
        sb2.append(", hyphens=");
        sb2.append((Object) t4.d.a(uVar.f4807h));
        sb2.append(", textMotion=");
        sb2.append(uVar.f4808i);
        sb2.append(')');
        return sb2.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public p0(i4.g0 r4, i4.u r5) {
        /*
            r3 = this;
            i4.x r0 = r4.f4738o
            i4.w r1 = r5.e
            if (r0 != 0) goto La
            if (r1 != 0) goto La
            r0 = 0
            goto L10
        La:
            i4.y r2 = new i4.y
            r2.<init>(r0, r1)
            r0 = r2
        L10:
            r3.<init>(r4, r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: i4.p0.<init>(i4.g0, i4.u):void");
    }

    public p0(long j7, long j9, m4.z zVar, m4.p pVar, long j10, p4.b bVar, int i10, long j11, t4.i iVar, int i11) {
        this(new g0((i11 & 1) != 0 ? f3.s.f3586g : j7, (i11 & 2) != 0 ? u4.o.f8681c : j9, (i11 & 4) != 0 ? null : zVar, (m4.v) null, (m4.w) null, (i11 & 32) != 0 ? null : pVar, (i11 & 64) != 0 ? null : "tnum", (i11 & 128) != 0 ? u4.o.f8681c : j10, (t4.a) null, (t4.p) null, (i11 & 1024) != 0 ? null : bVar, f3.s.f3586g, (t4.l) null, (f3.n0) null, (x) null), new u((32768 & i11) != 0 ? 0 : i10, (65536 & i11) == 0 ? 3 : 0, (131072 & i11) != 0 ? u4.o.f8681c : j11, null, null, (i11 & 1048576) != 0 ? null : iVar, 0, 0, null), null);
    }
}
