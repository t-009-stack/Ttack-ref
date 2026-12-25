package h2;

import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.ee;
import com.oxprobabillity.hardtack.kn;
import com.oxprobabillity.hardtack.nj;
import com.oxprobabillity.hardtack.xa;
import java.time.chrono.Chronology;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.FormatStyle;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class y0 {

    /* renamed from: a, reason: collision with root package name */
    public static final j1.j1 f4455a;

    /* renamed from: b, reason: collision with root package name */
    public static final float f4456b = 16;

    static {
        float f10 = 24;
        f4455a = j1.d.f(f10, 10, f10, 0.0f, 8);
    }

    public static final void a(final Long l10, final r8.c cVar, final i2.w wVar, final x8.d dVar, final h1 h1Var, final j5 j5Var, final a1 a1Var, final d3.v vVar, k2.r rVar, final int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        boolean z3;
        Object d0Var;
        boolean z10;
        i2.d0 d0Var2;
        rVar.d0(-432341251);
        if (rVar.g(l10)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i19 = i10 | i11;
        if (rVar.i(cVar)) {
            i12 = 32;
        } else {
            i12 = 16;
        }
        int i20 = i19 | i12;
        if (rVar.i(wVar)) {
            i13 = 256;
        } else {
            i13 = 128;
        }
        int i21 = i20 | i13;
        if (rVar.i(dVar)) {
            i14 = 2048;
        } else {
            i14 = 1024;
        }
        int i22 = i21 | i14;
        if (rVar.g(h1Var)) {
            i15 = 16384;
        } else {
            i15 = 8192;
        }
        int i23 = i22 | i15;
        if (rVar.g(j5Var)) {
            i16 = 131072;
        } else {
            i16 = 65536;
        }
        int i24 = i23 | i16;
        if (rVar.g(a1Var)) {
            i17 = 1048576;
        } else {
            i17 = 524288;
        }
        int i25 = i24 | i17;
        if (rVar.g(vVar)) {
            i18 = 8388608;
        } else {
            i18 = 4194304;
        }
        int i26 = i25 | i18;
        if ((4793491 & i26) != 4793490) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i26 & 1, z3)) {
            boolean g5 = rVar.g(wVar.f4627a);
            Object Q = rVar.Q();
            k2.f fVar = k2.m.f5607a;
            if (!g5 && Q != fVar) {
                d0Var = Q;
            } else {
                Locale locale = wVar.f4627a;
                String localizedDateTimePattern = DateTimeFormatterBuilder.getLocalizedDateTimePattern(FormatStyle.SHORT, null, Chronology.ofLocale(locale), locale);
                Pattern compile = Pattern.compile("[^dMy/\\-.]");
                s8.j.e("compile(...)", compile);
                s8.j.f("input", localizedDateTimePattern);
                String replaceAll = compile.matcher(localizedDateTimePattern).replaceAll(BuildConfig.FLAVOR);
                s8.j.e("replaceAll(...)", replaceAll);
                Pattern compile2 = Pattern.compile("d{1,2}");
                s8.j.e("compile(...)", compile2);
                String replaceAll2 = compile2.matcher(replaceAll).replaceAll("dd");
                s8.j.e("replaceAll(...)", replaceAll2);
                Pattern compile3 = Pattern.compile("M{1,2}");
                s8.j.e("compile(...)", compile3);
                String replaceAll3 = compile3.matcher(replaceAll2).replaceAll("MM");
                s8.j.e("replaceAll(...)", replaceAll3);
                Pattern compile4 = Pattern.compile("y{1,4}");
                s8.j.e("compile(...)", compile4);
                String replaceAll4 = compile4.matcher(replaceAll3).replaceAll("yyyy");
                s8.j.e("replaceAll(...)", replaceAll4);
                String n02 = a9.n.n0(a9.u.P(replaceAll4, "My", "M/y"), ".");
                Pattern compile5 = Pattern.compile("[/\\-.]");
                s8.j.e("compile(...)", compile5);
                Matcher matcher = compile5.matcher(n02);
                s8.j.e("matcher(...)", matcher);
                a9.j b10 = za.b.b(matcher, 0, n02);
                s8.j.c(b10);
                a9.g b11 = b10.f274c.b(0);
                s8.j.c(b11);
                d0Var = new i2.d0(n02, b11.f270a.charAt(0));
                rVar.m0(d0Var);
            }
            i2.d0 d0Var3 = (i2.d0) d0Var;
            String l11 = i2.h.l(2131623987, rVar);
            String l12 = i2.h.l(2131623989, rVar);
            String l13 = i2.h.l(2131623988, rVar);
            boolean g10 = rVar.g(d0Var3);
            if ((57344 & i26) != 16384) {
                z10 = false;
            } else {
                z10 = true;
            }
            boolean z11 = g10 | z10;
            Object Q2 = rVar.Q();
            if (!z11 && Q2 != fVar) {
                d0Var2 = d0Var3;
            } else {
                d0Var2 = d0Var3;
                z0 z0Var = new z0(dVar, j5Var, d0Var2, h1Var, l11, l12, l13);
                rVar.m0(z0Var);
                Q2 = z0Var;
            }
            z0 z0Var2 = (z0) Q2;
            String upperCase = d0Var2.f4570a.toUpperCase(Locale.ROOT);
            s8.j.e("toUpperCase(...)", upperCase);
            String l14 = i2.h.l(2131623990, rVar);
            y2.r y5 = j1.d.y(j1.u1.f5062a, f4455a);
            z0Var2.getClass();
            Locale locale2 = wVar.f4627a;
            int i27 = i26 << 3;
            b(y5, l10, cVar, wVar, s2.i.c(-752164549, new b0(1, l14, upperCase), rVar), s2.i.c(-1179434278, new w0(upperCase, 0), rVar), z0Var2, d0Var2, locale2, a1Var, vVar, rVar, (i27 & 112) | 1794054 | (i27 & 896) | (i27 & 7168), (i26 >> 18) & 126);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new r8.e(l10, cVar, wVar, dVar, h1Var, j5Var, a1Var, vVar, i10) { // from class: h2.t0
                public final /* synthetic */ Long P;
                public final /* synthetic */ r8.c Q;
                public final /* synthetic */ i2.w R;
                public final /* synthetic */ x8.d S;
                public final /* synthetic */ h1 T;
                public final /* synthetic */ j5 U;
                public final /* synthetic */ a1 V;
                public final /* synthetic */ d3.v W;

                @Override // r8.e
                public final Object e(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int G = k2.s.G(1);
                    y0.a(this.P, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, (k2.r) obj, G);
                    return c8.a0.f1343a;
                }
            };
        }
    }

    public static final void b(final y2.r rVar, Long l10, final r8.c cVar, final i2.w wVar, final s2.d dVar, final s2.d dVar2, final z0 z0Var, final i2.d0 d0Var, final Locale locale, final a1 a1Var, final d3.v vVar, k2.r rVar2, final int i10, final int i11) {
        int i12;
        int i13;
        k2.r rVar3;
        Object knVar;
        int i14;
        int i15;
        Object obj;
        boolean z3;
        i2.d0 d0Var2;
        k2.z0 z0Var2;
        Object eeVar;
        final Long l11 = l10;
        i2.w wVar2 = wVar;
        final Locale locale2 = locale;
        rVar2.d0(1456309913);
        if ((i10 & 6) == 0) {
            i12 = (rVar2.g(rVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= rVar2.g(l11) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i12 |= rVar2.i(cVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= rVar2.i(wVar2) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= rVar2.i(dVar) ? 16384 : 8192;
        }
        if ((i10 & 196608) == 0) {
            i12 |= rVar2.i(dVar2) ? 131072 : 65536;
        }
        if ((i10 & 1572864) == 0) {
            i12 |= rVar2.e(0) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i12 |= rVar2.g(z0Var) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i12 |= rVar2.g(d0Var) ? 67108864 : 33554432;
        }
        if ((i10 & 805306368) == 0) {
            i12 |= rVar2.i(locale2) ? 536870912 : 268435456;
        }
        if ((i11 & 6) == 0) {
            i13 = i11 | (rVar2.g(a1Var) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= rVar2.g(vVar) ? 32 : 16;
        }
        int i16 = i13;
        if (rVar2.T(i12 & 1, ((i12 & 306783379) == 306783378 && (i16 & 19) == 18) ? false : true)) {
            Object[] objArr = new Object[0];
            Object Q = rVar2.Q();
            k2.f fVar = k2.m.f5607a;
            if (Q == fVar) {
                Q = new f.c(7);
                rVar2.m0(Q);
            }
            int i17 = i12;
            k2.z0 z0Var3 = (k2.z0) v2.m.d(Arrays.copyOf(objArr, 0), new l0.a(25, new i4.a0(24), new j1.g2(29)), (r8.a) Q, rVar2, 3456);
            Object[] objArr2 = {(n4.v) z0Var3.getValue()};
            int i18 = i17 & 29360128;
            int i19 = i17 & 234881024;
            int i20 = i17 & 3670016;
            boolean g5 = rVar2.g(z0Var3) | (i18 == 8388608) | rVar2.i(wVar2) | (i19 == 67108864) | rVar2.i(locale2) | (i20 == 1048576);
            Object Q2 = rVar2.Q();
            if (g5 || Q2 == fVar) {
                i14 = i20;
                i15 = i17;
                knVar = new kn(z0Var, wVar2, d0Var, locale2, z0Var3);
                wVar2 = wVar2;
                z0Var3 = z0Var3;
                rVar2.m0(knVar);
            } else {
                i14 = i20;
                knVar = Q2;
                i15 = i17;
            }
            final k2.z0 z0Var4 = (k2.z0) v2.m.c(objArr2, (r8.a) knVar, rVar2, 0);
            boolean h02 = a9.n.h0((CharSequence) z0Var4.getValue());
            float f10 = f4456b;
            if (!h02) {
                j1.j1 a10 = y6.a();
                f10 -= a10.f5020d + a10.f5018b;
            }
            float f11 = f10;
            n4.v vVar2 = (n4.v) z0Var3.getValue();
            boolean g10 = ((i15 & 896) == 256) | (i19 == 67108864) | rVar2.g(z0Var3) | rVar2.g(z0Var4) | rVar2.i(wVar2) | rVar2.i(locale2) | (i18 == 8388608) | (i14 == 1048576);
            Object Q3 = rVar2.Q();
            if (g10 || Q3 == fVar) {
                final k2.z0 z0Var5 = z0Var3;
                z3 = false;
                final i2.w wVar3 = wVar2;
                obj = new r8.c() { // from class: h2.u0
                    @Override // r8.c
                    public final Object g(Object obj2) {
                        n4.v vVar3 = (n4.v) obj2;
                        String str = vVar3.f6871a.Q;
                        int length = str.length();
                        String str2 = i2.d0.this.f4572c;
                        if (length <= str2.length()) {
                            int i21 = 0;
                            while (true) {
                                if (i21 < str.length()) {
                                    if (!Character.isDigit(str.charAt(i21))) {
                                        break;
                                    }
                                    i21++;
                                } else {
                                    z0Var5.setValue(vVar3);
                                    String obj3 = a9.n.y0(str).toString();
                                    int length2 = obj3.length();
                                    k2.z0 z0Var6 = z0Var4;
                                    r8.c cVar2 = cVar;
                                    Long l12 = null;
                                    if (length2 == 0 || obj3.length() < str2.length()) {
                                        z0Var6.setValue(BuildConfig.FLAVOR);
                                        cVar2.g(null);
                                    } else {
                                        i2.w wVar4 = wVar3;
                                        Locale locale3 = locale2;
                                        i2.v c10 = wVar4.c(obj3, str2, locale3);
                                        z0Var6.setValue(z0Var.a(c10, locale3));
                                        if (((CharSequence) z0Var6.getValue()).length() == 0 && c10 != null) {
                                            l12 = Long.valueOf(c10.S);
                                        }
                                        cVar2.g(l12);
                                    }
                                }
                            }
                        }
                        return c8.a0.f1343a;
                    }
                };
                d0Var2 = d0Var;
                wVar2 = wVar3;
                locale2 = locale2;
                z0Var2 = z0Var4;
                z0Var3 = z0Var5;
                rVar2.m0(obj);
            } else {
                z0Var2 = z0Var4;
                obj = Q3;
                z3 = false;
                d0Var2 = d0Var;
            }
            r8.c cVar2 = (r8.c) obj;
            boolean z10 = z3;
            y2.r D = j1.d.D(rVar, 0.0f, 0.0f, 0.0f, f11, 7);
            boolean g11 = rVar2.g(z0Var2);
            Object Q4 = rVar2.Q();
            if (g11 || Q4 == fVar) {
                Q4 = new nj(z0Var2, 9);
                rVar2.m0(Q4);
            }
            y2.r b10 = f4.p.b(D, z10, (r8.c) Q4);
            y2.r rVar4 = y2.o.f9663a;
            if (vVar != null) {
                rVar4 = d3.d.j(rVar4, vVar);
            }
            x4.a(vVar2, cVar2, b10.e(rVar4), false, null, dVar, dVar2, s2.i.c(-357881838, new x0(0, z0Var2), rVar2), !a9.n.h0((CharSequence) z0Var2.getValue()), new s2(d0Var2), new s1.p0(0, Boolean.FALSE, 3, 7, 113), null, true, 0, 0, null, a1Var.f4068y, rVar2, (i15 << 6) & 33030144);
            rVar3 = rVar2;
            boolean z11 = (i16 & 112) == 32 ? true : z10;
            Object Q5 = rVar3.Q();
            if (z11 || Q5 == fVar) {
                Q5 = new xa(vVar, null, 16);
                rVar3.m0(Q5);
            }
            k2.s.h(c8.a0.f1343a, rVar3, (r8.e) Q5);
            boolean i21 = rVar3.i(wVar2) | ((i15 & 112) == 32 ? true : z10) | (i19 == 67108864 ? true : z10) | rVar3.i(locale2) | rVar3.g(z0Var3);
            Object Q6 = rVar3.Q();
            if (i21 || Q6 == fVar) {
                eeVar = new ee(l10, wVar2, d0Var, locale2, z0Var3, (h8.c) null);
                l11 = l10;
                rVar3.m0(eeVar);
            } else {
                eeVar = Q6;
                l11 = l10;
            }
            k2.s.h(l11, rVar3, (r8.e) eeVar);
        } else {
            rVar3 = rVar2;
            rVar3.W();
        }
        k2.t1 u10 = rVar3.u();
        if (u10 != null) {
            u10.f5679d = new r8.e() { // from class: h2.v0
                @Override // r8.e
                public final Object e(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int G = k2.s.G(i10 | 1);
                    int G2 = k2.s.G(i11);
                    y0.b(y2.r.this, l11, cVar, wVar, dVar, dVar2, z0Var, d0Var, locale, a1Var, vVar, (k2.r) obj2, G, G2);
                    return c8.a0.f1343a;
                }
            };
        }
    }
}
