package d2;

import com.github.luben.zstd.BuildConfig;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m1 {

    /* renamed from: a, reason: collision with root package name */
    public final i4.g f2706a;

    /* renamed from: b, reason: collision with root package name */
    public final long f2707b;

    /* renamed from: c, reason: collision with root package name */
    public final i4.l0 f2708c;

    /* renamed from: d, reason: collision with root package name */
    public final n4.p f2709d;
    public final z1 e;

    /* renamed from: f, reason: collision with root package name */
    public long f2710f;

    /* renamed from: g, reason: collision with root package name */
    public final i4.g f2711g;

    /* renamed from: h, reason: collision with root package name */
    public final n4.v f2712h;

    /* renamed from: i, reason: collision with root package name */
    public final s1.h1 f2713i;

    public m1(n4.v vVar, n4.p pVar, s1.h1 h1Var, z1 z1Var) {
        i4.l0 l0Var;
        i4.g gVar = vVar.f6871a;
        long j7 = vVar.f6872b;
        if (h1Var != null) {
            l0Var = h1Var.f8323a;
        } else {
            l0Var = null;
        }
        this.f2706a = gVar;
        this.f2707b = j7;
        this.f2708c = l0Var;
        this.f2709d = pVar;
        this.e = z1Var;
        this.f2710f = j7;
        this.f2711g = gVar;
        this.f2712h = vVar;
        this.f2713i = h1Var;
    }

    public final List a(r8.c cVar) {
        if (i4.o0.c(this.f2710f)) {
            n4.g gVar = (n4.g) cVar.g(this);
            if (gVar != null) {
                return z.c.J(gVar);
            }
            return null;
        }
        return z.c.K(new n4.a(BuildConfig.FLAVOR, 0), new n4.u(i4.o0.f(this.f2710f), i4.o0.f(this.f2710f)));
    }

    public final Integer b() {
        i4.l0 l0Var = this.f2708c;
        if (l0Var != null) {
            i4.p pVar = l0Var.f4762b;
            int e = i4.o0.e(this.f2710f);
            n4.p pVar2 = this.f2709d;
            return Integer.valueOf(pVar2.v(pVar.c(pVar.d(pVar2.y(e)), true)));
        }
        return null;
    }

    public final Integer c() {
        i4.l0 l0Var = this.f2708c;
        if (l0Var != null) {
            int f10 = i4.o0.f(this.f2710f);
            n4.p pVar = this.f2709d;
            return Integer.valueOf(pVar.v(l0Var.h(l0Var.f4762b.d(pVar.y(f10)))));
        }
        return null;
    }

    public final Integer d() {
        int length;
        i4.l0 l0Var = this.f2708c;
        if (l0Var != null) {
            int r4 = r();
            while (true) {
                i4.g gVar = this.f2706a;
                if (r4 >= gVar.Q.length()) {
                    length = gVar.Q.length();
                    break;
                }
                int length2 = this.f2711g.Q.length() - 1;
                if (r4 <= length2) {
                    length2 = r4;
                }
                long k10 = l0Var.k(length2);
                int i10 = i4.o0.f4777c;
                int i11 = (int) (k10 & 4294967295L);
                if (i11 <= r4) {
                    r4++;
                } else {
                    length = this.f2709d.v(i11);
                    break;
                }
            }
            return Integer.valueOf(length);
        }
        return null;
    }

    public final Integer e() {
        int i10;
        i4.l0 l0Var = this.f2708c;
        if (l0Var != null) {
            int r4 = r();
            while (true) {
                if (r4 <= 0) {
                    i10 = 0;
                    break;
                }
                int length = this.f2711g.Q.length() - 1;
                if (r4 <= length) {
                    length = r4;
                }
                long k10 = l0Var.k(length);
                int i11 = i4.o0.f4777c;
                int i12 = (int) (k10 >> 32);
                if (i12 >= r4) {
                    r4--;
                } else {
                    i10 = this.f2709d.v(i12);
                    break;
                }
            }
            return Integer.valueOf(i10);
        }
        return null;
    }

    public final boolean f() {
        t4.j jVar;
        i4.l0 l0Var = this.f2708c;
        if (l0Var != null) {
            jVar = l0Var.i(r());
        } else {
            jVar = null;
        }
        if (jVar != t4.j.Q) {
            return true;
        }
        return false;
    }

    public final int g(i4.l0 l0Var, int i10) {
        int r4 = r();
        z1 z1Var = this.e;
        if (z1Var.f2808a == null) {
            z1Var.f2808a = Float.valueOf(l0Var.c(r4).f3042a);
        }
        i4.p pVar = l0Var.f4762b;
        int d10 = pVar.d(r4) + i10;
        if (d10 < 0) {
            return 0;
        }
        if (d10 >= pVar.f4783f) {
            return this.f2711g.Q.length();
        }
        float b10 = pVar.b(d10) - 1;
        Float f10 = z1Var.f2808a;
        s8.j.c(f10);
        float floatValue = f10.floatValue();
        if ((f() && floatValue >= l0Var.g(d10)) || (!f() && floatValue <= l0Var.f(d10))) {
            return pVar.c(d10, true);
        }
        return this.f2709d.v(pVar.g((Float.floatToRawIntBits(b10) & 4294967295L) | (Float.floatToRawIntBits(f10.floatValue()) << 32)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0011, code lost:
    
        if (r9 == null) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int h(s1.h1 r9, int r10) {
        /*
            r8 = this;
            v3.u r0 = r9.f8324b
            i4.l0 r1 = r9.f8323a
            if (r0 == 0) goto L13
            v3.u r9 = r9.f8325c
            if (r9 == 0) goto L10
            r2 = 1
            e3.c r9 = r9.K(r0, r2)
            goto L11
        L10:
            r9 = 0
        L11:
            if (r9 != 0) goto L15
        L13:
            e3.c r9 = e3.c.e
        L15:
            n4.v r0 = r8.f2712h
            long r2 = r0.f6872b
            int r0 = i4.o0.f4777c
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            int r0 = (int) r2
            n4.p r8 = r8.f2709d
            int r0 = r8.y(r0)
            e3.c r0 = r1.c(r0)
            float r2 = r0.f3042a
            float r0 = r0.f3043b
            long r6 = r9.d()
            long r6 = r6 & r4
            int r9 = (int) r6
            float r9 = java.lang.Float.intBitsToFloat(r9)
            float r10 = (float) r10
            float r9 = r9 * r10
            float r9 = r9 + r0
            int r10 = java.lang.Float.floatToRawIntBits(r2)
            long r2 = (long) r10
            int r9 = java.lang.Float.floatToRawIntBits(r9)
            long r9 = (long) r9
            r0 = 32
            long r2 = r2 << r0
            long r9 = r9 & r4
            long r9 = r9 | r2
            i4.p r0 = r1.f4762b
            int r9 = r0.g(r9)
            int r8 = r8.v(r9)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: d2.m1.h(s1.h1, int):int");
    }

    public final void i() {
        z1 z1Var = this.e;
        z1Var.f2808a = null;
        i4.g gVar = this.f2711g;
        if (gVar.Q.length() > 0) {
            if (f()) {
                k();
                return;
            }
            z1Var.f2808a = null;
            if (gVar.Q.length() > 0) {
                String str = gVar.Q;
                long j7 = this.f2710f;
                int i10 = i4.o0.f4777c;
                int r4 = s1.m0.r((int) (j7 & 4294967295L), str);
                if (r4 != -1) {
                    q(r4, r4);
                }
            }
        }
    }

    public final void j() {
        this.e.f2808a = null;
        i4.g gVar = this.f2711g;
        String str = gVar.Q;
        String str2 = gVar.Q;
        if (str.length() > 0) {
            int s10 = s1.m0.s(str2, i4.o0.e(this.f2710f));
            if (s10 == i4.o0.e(this.f2710f) && s10 != str2.length()) {
                s10 = s1.m0.s(str2, s10 + 1);
            }
            q(s10, s10);
        }
    }

    public final void k() {
        this.e.f2808a = null;
        i4.g gVar = this.f2711g;
        if (gVar.Q.length() > 0) {
            String str = gVar.Q;
            long j7 = this.f2710f;
            int i10 = i4.o0.f4777c;
            int u10 = s1.m0.u((int) (j7 & 4294967295L), str);
            if (u10 != -1) {
                q(u10, u10);
            }
        }
    }

    public final void l() {
        this.e.f2808a = null;
        i4.g gVar = this.f2711g;
        String str = gVar.Q;
        String str2 = gVar.Q;
        if (str.length() > 0) {
            int t3 = s1.m0.t(str2, i4.o0.f(this.f2710f));
            if (t3 == i4.o0.f(this.f2710f) && t3 != 0) {
                t3 = s1.m0.t(str2, t3 - 1);
            }
            q(t3, t3);
        }
    }

    public final void m() {
        z1 z1Var = this.e;
        z1Var.f2808a = null;
        i4.g gVar = this.f2711g;
        if (gVar.Q.length() > 0) {
            if (f()) {
                z1Var.f2808a = null;
                if (gVar.Q.length() > 0) {
                    String str = gVar.Q;
                    long j7 = this.f2710f;
                    int i10 = i4.o0.f4777c;
                    int r4 = s1.m0.r((int) (j7 & 4294967295L), str);
                    if (r4 != -1) {
                        q(r4, r4);
                        return;
                    }
                    return;
                }
                return;
            }
            k();
        }
    }

    public final void n() {
        Integer b10;
        this.e.f2808a = null;
        if (this.f2711g.Q.length() > 0 && (b10 = b()) != null) {
            int intValue = b10.intValue();
            q(intValue, intValue);
        }
    }

    public final void o() {
        Integer c10;
        this.e.f2808a = null;
        if (this.f2711g.Q.length() > 0 && (c10 = c()) != null) {
            int intValue = c10.intValue();
            q(intValue, intValue);
        }
    }

    public final void p() {
        if (this.f2711g.Q.length() > 0) {
            int i10 = i4.o0.f4777c;
            this.f2710f = i4.f0.b((int) (this.f2707b >> 32), (int) (this.f2710f & 4294967295L));
        }
    }

    public final void q(int i10, int i11) {
        this.f2710f = i4.f0.b(i10, i11);
    }

    public final int r() {
        long j7 = this.f2710f;
        int i10 = i4.o0.f4777c;
        return this.f2709d.y((int) (j7 & 4294967295L));
    }
}
