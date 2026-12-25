package f2;

import a1.q1;
import a9.n;
import android.view.View;
import android.view.ViewParent;
import b1.e2;
import b1.k2;
import b1.y0;
import b2.s;
import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.i1;
import d9.t;
import f1.n1;
import f1.t0;
import f3.q0;
import g1.l;
import g1.m;
import h2.z4;
import h8.i;
import j1.j1;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import k2.t1;
import k3.g0;
import o1.u;
import s.y;
import s8.j;
import s8.w;
import u9.k;
import y2.r;
import y3.e1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class f implements ja.a {
    public static k3.e P;
    public static k3.e Q;
    public static k3.e R;
    public static k3.e S;
    public static k3.e T;
    public static k3.e U;

    public f(boolean z3) {
    }

    public static int A(int i10) {
        if (i10 != 1) {
            if (i10 == 2) {
                return 1;
            }
            if (i10 == 4) {
                return 2;
            }
            if (i10 != 8) {
                if (i10 == 16) {
                    return 4;
                }
                if (i10 != 32) {
                    if (i10 != 64) {
                        if (i10 != 128) {
                            if (i10 == 256) {
                                return 8;
                            }
                            if (i10 == 512) {
                                return 9;
                            }
                            throw new IllegalArgumentException(y.c(i10, "type needs to be >= FIRST and <= LAST, type="));
                        }
                        return 7;
                    }
                    return 6;
                }
                return 5;
            }
            return 3;
        }
        return 0;
    }

    public static h8.c B(h8.c cVar) {
        j8.c cVar2;
        h8.c cVar3;
        j.f("<this>", cVar);
        if (cVar instanceof j8.c) {
            cVar2 = (j8.c) cVar;
        } else {
            cVar2 = null;
        }
        if (cVar2 != null && (cVar = cVar2.R) == null) {
            h8.e eVar = (h8.e) cVar2.h().C(h8.d.P);
            if (eVar != null) {
                cVar3 = new i9.g((t) eVar, cVar2);
            } else {
                cVar3 = cVar2;
            }
            cVar2.R = cVar3;
            return cVar3;
        }
        return cVar;
    }

    public static h8.h D(h8.f fVar, h8.g gVar) {
        j.f("key", gVar);
        if (j.b(fVar.getKey(), gVar)) {
            return i.P;
        }
        return fVar;
    }

    public static k E(String... strArr) {
        if (strArr.length % 2 == 0) {
            String[] strArr2 = (String[]) strArr.clone();
            int length = strArr2.length;
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                String str = strArr2[i11];
                if (str != null) {
                    strArr2[i11] = n.y0(str).toString();
                } else {
                    throw new IllegalArgumentException("Headers cannot be null");
                }
            }
            int Q2 = h.Q(0, strArr2.length - 1, 2);
            if (Q2 >= 0) {
                while (true) {
                    String str2 = strArr2[i10];
                    String str3 = strArr2[i10 + 1];
                    g(str2);
                    h(str3, str2);
                    if (i10 == Q2) {
                        break;
                    }
                    i10 += 2;
                }
            }
            return new k(strArr2);
        }
        throw new IllegalArgumentException("Expected alternating header names and values");
    }

    public static h8.h H(h8.f fVar, h8.h hVar) {
        j.f("context", hVar);
        if (hVar == i.P) {
            return fVar;
        }
        return (h8.h) hVar.n(fVar, new z4(5));
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:210:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void I(android.view.ViewStructure r39, x3.f0 r40, android.view.autofill.AutofillId r41, java.lang.String r42, g4.b r43) {
        /*
            Method dump skipped, instructions count: 1057
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f2.f.I(android.view.ViewStructure, x3.f0, android.view.autofill.AutofillId, java.lang.String, g4.b):void");
    }

    public static int J(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        return 270;
                    }
                    throw new IllegalArgumentException(y.c(i10, "Unsupported surface rotation: "));
                }
                return 180;
            }
            return 90;
        }
        return 0;
    }

    public static Object K(r8.e eVar, Object obj, h8.c cVar) {
        Object cVar2;
        j.f("<this>", eVar);
        h8.h h6 = cVar.h();
        if (h6 == i.P) {
            cVar2 = new j8.g(cVar);
        } else {
            cVar2 = new j8.c(cVar, h6);
        }
        w.b(2, eVar);
        return eVar.e(obj, cVar2);
    }

    public static u4.d a() {
        return new u4.d(1.0f, 1.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object, o1.u] */
    public static final void b(final o1.b bVar, final r rVar, j1 j1Var, o1.g gVar, float f10, y2.i iVar, g1.f fVar, boolean z3, q3.a aVar, m mVar, d1.i iVar2, final s2.d dVar, k2.r rVar2, final int i10) {
        final j1 j1Var2;
        final o1.g gVar2;
        final float f11;
        final y2.i iVar3;
        final g1.f fVar2;
        final boolean z10;
        final q3.a aVar2;
        final m mVar2;
        final d1.i iVar4;
        y2.i iVar5;
        g1.f fVar3;
        d1.i a10;
        o1.g gVar3;
        j1 j1Var3;
        q3.a aVar3;
        int i11;
        float f12;
        boolean z11;
        rVar2.d0(1860873769);
        int i12 = i10 | (rVar2.g(bVar) ? 4 : 2) | (rVar2.g(rVar) ? 32 : 16) | 911961472;
        if (rVar2.T(i12 & 1, (306783379 & i12) != 306783378)) {
            rVar2.Y();
            if ((i10 & 1) != 0 && !rVar2.C()) {
                rVar2.W();
                i11 = i12 & (-29360129);
                j1Var3 = j1Var;
                gVar3 = gVar;
                f12 = f10;
                iVar5 = iVar;
                fVar3 = fVar;
                z11 = z3;
                aVar3 = aVar;
                mVar2 = mVar;
                a10 = iVar2;
            } else {
                float f13 = 0;
                j1 j1Var4 = new j1(f13, f13, f13, f13);
                float f14 = 0;
                iVar5 = y2.c.Z;
                int i13 = (i12 & 14) | 196608;
                ?? obj = new Object();
                b1.w a11 = q1.a(rVar2);
                Object obj2 = k2.f627a;
                y0 o10 = b1.e.o(0.0f, 400.0f, Float.valueOf(1), 1);
                u4.c cVar = (u4.c) rVar2.k(e1.f9699h);
                u4.m mVar3 = (u4.m) rVar2.k(e1.f9705n);
                boolean g5 = ((((i13 & 14) ^ 6) > 4 && rVar2.g(bVar)) || (i13 & 6) == 4) | rVar2.g(a11) | rVar2.g(o10) | rVar2.g(obj) | rVar2.g(cVar) | rVar2.e(mVar3.ordinal());
                Object Q2 = rVar2.Q();
                Object obj3 = k2.m.f5607a;
                if (g5 || Q2 == obj3) {
                    s sVar = new s(bVar, new com.oxprobabillity.hardtack.e(25, bVar, mVar3), (u) obj);
                    float f15 = g1.j.f3783a;
                    Object fVar4 = new g1.f(sVar, a11, o10);
                    rVar2.m0(fVar4);
                    Q2 = fVar4;
                }
                g1.f fVar5 = (g1.f) Q2;
                int i14 = i12 & (-29360129);
                n1 n1Var = n1.P;
                int i15 = (i12 & 14) | 432;
                boolean z12 = (((i15 & 14) ^ 6) > 4 && rVar2.g(bVar)) || (i15 & 6) == 4;
                Object Q3 = rVar2.Q();
                if (z12 || Q3 == obj3) {
                    Q3 = new o1.a(bVar);
                    rVar2.m0(Q3);
                }
                l lVar = l.f3785c;
                fVar3 = fVar5;
                a10 = d1.n1.a(rVar2);
                gVar3 = o1.g.f6989a;
                mVar2 = lVar;
                j1Var3 = j1Var4;
                aVar3 = (o1.a) Q3;
                i11 = i14;
                f12 = f14;
                z11 = true;
            }
            rVar2.r();
            n1 n1Var2 = n1.P;
            e.b(rVar, bVar, j1Var3, fVar3, z11, a10, f12, gVar3, aVar3, iVar5, mVar2, dVar, rVar2, ((i11 << 3) & 112) | ((i11 >> 3) & 14) | 24576 | 907545984, 1797510);
            iVar4 = a10;
            f11 = f12;
            iVar3 = iVar5;
            aVar2 = aVar3;
            z10 = z11;
            gVar2 = gVar3;
            fVar2 = fVar3;
            j1Var2 = j1Var3;
        } else {
            rVar2.W();
            j1Var2 = j1Var;
            gVar2 = gVar;
            f11 = f10;
            iVar3 = iVar;
            fVar2 = fVar;
            z10 = z3;
            aVar2 = aVar;
            mVar2 = mVar;
            iVar4 = iVar2;
        }
        t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new r8.e(rVar, j1Var2, gVar2, f11, iVar3, fVar2, z10, aVar2, mVar2, iVar4, dVar, i10) { // from class: o1.l
                public final /* synthetic */ y2.r Q;
                public final /* synthetic */ j1 R;
                public final /* synthetic */ g S;
                public final /* synthetic */ float T;
                public final /* synthetic */ y2.i U;
                public final /* synthetic */ g1.f V;
                public final /* synthetic */ boolean W;
                public final /* synthetic */ q3.a X;
                public final /* synthetic */ g1.m Y;
                public final /* synthetic */ d1.i Z;

                /* renamed from: a0, reason: collision with root package name */
                public final /* synthetic */ s2.d f6999a0;

                @Override // r8.e
                public final Object e(Object obj4, Object obj5) {
                    ((Integer) obj5).getClass();
                    int G = k2.s.G(1);
                    f2.f.b(b.this, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.f6999a0, (k2.r) obj4, G);
                    return c8.a0.f1343a;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void c(y2.r r18, l1.w r19, j1.j1 r20, boolean r21, j1.i r22, y2.d r23, f1.t0 r24, boolean r25, d1.i r26, final r8.c r27, k2.r r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 481
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f2.f.c(y2.r, l1.w, j1.j1, boolean, j1.i, y2.d, f1.t0, boolean, d1.i, r8.c, k2.r, int, int):void");
    }

    public static final void d(final r rVar, final l1.w wVar, j1 j1Var, j1.g gVar, y2.i iVar, final t0 t0Var, boolean z3, d1.i iVar2, final r8.c cVar, k2.r rVar2, final int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z10;
        final j1 j1Var2;
        final j1.g gVar2;
        final y2.i iVar3;
        final boolean z11;
        final d1.i iVar4;
        int i15;
        j1.g gVar3;
        j1 j1Var3;
        boolean z12;
        y2.i iVar5;
        d1.i a10;
        rVar2.d0(-1884325601);
        if (rVar2.g(rVar)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i16 = i10 | i11;
        if (rVar2.g(wVar)) {
            i12 = 32;
        } else {
            i12 = 16;
        }
        int i17 = i16 | i12 | 208256;
        if (rVar2.g(t0Var)) {
            i13 = 1048576;
        } else {
            i13 = 524288;
        }
        int i18 = i17 | i13 | 46137344;
        if (rVar2.i(cVar)) {
            i14 = 536870912;
        } else {
            i14 = 268435456;
        }
        int i19 = i18 | i14;
        if ((306783379 & i19) != 306783378) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (rVar2.T(i19 & 1, z10)) {
            rVar2.Y();
            if ((i10 & 1) != 0 && !rVar2.C()) {
                rVar2.W();
                i15 = i19 & (-234938369);
                j1Var3 = j1Var;
                gVar3 = gVar;
                iVar5 = iVar;
                z12 = z3;
                a10 = iVar2;
            } else {
                float f10 = 0;
                j1 j1Var4 = new j1(f10, f10, f10, f10);
                i15 = i19 & (-234938369);
                gVar3 = j1.j.f5011a;
                j1Var3 = j1Var4;
                z12 = true;
                iVar5 = y2.c.Y;
                a10 = d1.n1.a(rVar2);
            }
            rVar2.r();
            g.c(rVar, wVar, j1Var3, false, false, t0Var, z12, a10, null, null, iVar5, gVar3, cVar, rVar2, (i15 & 14) | 24576 | (i15 & 112) | 3456 | (458752 & (i15 >> 3)) | 1572864, 48 | ((i15 >> 18) & 7168), 1792);
            j1Var2 = j1Var3;
            z11 = z12;
            iVar4 = a10;
            iVar3 = iVar5;
            gVar2 = gVar3;
        } else {
            rVar2.W();
            j1Var2 = j1Var;
            gVar2 = gVar;
            iVar3 = iVar;
            z11 = z3;
            iVar4 = iVar2;
        }
        t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new r8.e(wVar, j1Var2, gVar2, iVar3, t0Var, z11, iVar4, cVar, i10) { // from class: l1.c
                public final /* synthetic */ w Q;
                public final /* synthetic */ j1 R;
                public final /* synthetic */ j1.g S;
                public final /* synthetic */ y2.i T;
                public final /* synthetic */ t0 U;
                public final /* synthetic */ boolean V;
                public final /* synthetic */ d1.i W;
                public final /* synthetic */ r8.c X;

                @Override // r8.e
                public final Object e(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int G = k2.s.G(1);
                    f2.f.d(y2.r.this, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, (k2.r) obj, G);
                    return c8.a0.f1343a;
                }
            };
        }
    }

    public static final void e(x9.a aVar, x9.b bVar, String str) {
        x9.c.f9530i.fine(bVar.f9525b + ' ' + String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1)) + ": " + aVar.f9520a);
    }

    public static int f(int i10, int i11, int i12) {
        int i13 = i11 & ((i10 >>> i12) ^ i10);
        return i10 ^ (i13 ^ (i13 << i12));
    }

    public static void g(String str) {
        if (str.length() > 0) {
            int length = str.length();
            for (int i10 = 0; i10 < length; i10++) {
                char charAt = str.charAt(i10);
                if ('!' > charAt || charAt >= 127) {
                    throw new IllegalArgumentException(v9.b.h("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i10), str).toString());
                }
            }
            return;
        }
        throw new IllegalArgumentException("name is empty");
    }

    public static void h(String str, String str2) {
        String concat;
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char charAt = str.charAt(i10);
            if (charAt != '\t' && (' ' > charAt || charAt >= 127)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(v9.b.h("Unexpected char %#04x at %d in %s value", Integer.valueOf(charAt), Integer.valueOf(i10), str2));
                if (v9.b.p(str2)) {
                    concat = BuildConfig.FLAVOR;
                } else {
                    concat = ": ".concat(str);
                }
                sb2.append(concat);
                throw new IllegalArgumentException(sb2.toString().toString());
            }
        }
    }

    public static final boolean j(e3.c cVar, float f10, float f11) {
        float f12 = cVar.f3042a;
        if (f10 <= cVar.f3044c && f12 <= f10) {
            float f13 = cVar.f3043b;
            if (f11 <= cVar.f3045d && f13 <= f11) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static h8.c k(h8.c cVar, h8.c cVar2, r8.e eVar) {
        j.f("<this>", eVar);
        if (eVar instanceof j8.a) {
            return ((j8.a) eVar).m(cVar2, cVar);
        }
        h8.h h6 = cVar2.h();
        if (h6 == i.P) {
            return new i8.b(cVar2, cVar, eVar);
        }
        return new i8.c(cVar2, h6, eVar, cVar);
    }

    public static final String l(long j7) {
        String str;
        if (j7 <= -999500000) {
            str = ((j7 - 500000000) / 1000000000) + " s ";
        } else if (j7 <= -999500) {
            str = ((j7 - 500000) / 1000000) + " ms";
        } else if (j7 <= 0) {
            str = ((j7 - 500) / 1000) + " µs";
        } else if (j7 < 999500) {
            str = ((j7 + 500) / 1000) + " µs";
        } else if (j7 < 999500000) {
            str = ((j7 + 500000) / 1000000) + " ms";
        } else {
            str = ((j7 + 500000000) / 1000000000) + " s ";
        }
        return String.format("%6s", Arrays.copyOf(new Object[]{str}, 1));
    }

    public static h8.f m(h8.f fVar, h8.g gVar) {
        j.f("key", gVar);
        if (j.b(fVar.getKey(), gVar)) {
            return fVar;
        }
        return null;
    }

    public static final y8.b p(o9.e eVar) {
        j.f("<this>", eVar);
        if (eVar instanceof q9.y0) {
            return p(((q9.y0) eVar).f7814a);
        }
        return null;
    }

    public static final ViewParent q(View view) {
        j.f("<this>", view);
        ViewParent parent = view.getParent();
        if (parent != null) {
            return parent;
        }
        Object tag = view.getTag(2131296487);
        if (tag instanceof ViewParent) {
            return (ViewParent) tag;
        }
        return null;
    }

    public static final s5.a r(View view) {
        s5.a aVar = (s5.a) view.getTag(2131296408);
        if (aVar == null) {
            s5.a aVar2 = new s5.a();
            view.setTag(2131296408, aVar2);
            return aVar2;
        }
        return aVar;
    }

    public static int t(int i10, int i11, boolean z3) {
        int i12;
        if (z3) {
            i12 = ((i11 - i10) + 360) % 360;
        } else {
            i12 = (i11 + i10) % 360;
        }
        if (c.J(2, "CameraOrientationUtil")) {
            c.q("CameraOrientationUtil", "getRelativeImageRotation: destRotationDegrees=" + i10 + ", sourceRotationDegrees=" + i11 + ", isOppositeFacing=" + z3 + ", result=" + i12);
        }
        return i12;
    }

    public static final k3.e u() {
        k3.e eVar = P;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Slideshow", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 i1Var = new i1(3);
        i1Var.q(10.0f, 9.04f);
        i1Var.w(5.92f);
        i1Var.i(0.0f, 0.42f, 0.48f, 0.65f, 0.81f, 0.39f);
        i1Var.p(3.7f, -2.96f);
        i1Var.i(0.25f, -0.2f, 0.25f, -0.58f, 0.0f, -0.78f);
        i1Var.p(-3.7f, -2.96f);
        i1Var.i(-0.33f, -0.26f, -0.81f, -0.03f, -0.81f, 0.39f);
        a1.a.u(i1Var, 19.0f, 3.0f, 5.0f, 3.0f);
        i1Var.i(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        i1Var.w(14.0f);
        i1Var.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        i1Var.m(14.0f);
        i1Var.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        i1Var.o(21.0f, 5.0f);
        i1Var.i(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        a1.a.u(i1Var, 18.0f, 19.0f, 6.0f, 19.0f);
        i1Var.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        i1Var.o(5.0f, 6.0f);
        i1Var.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        i1Var.m(12.0f);
        i1Var.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        i1Var.w(12.0f);
        i1Var.i(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        i1Var.e();
        k3.d.a(dVar, i1Var.P, q0Var);
        k3.e b10 = dVar.b();
        P = b10;
        return b10;
    }

    public static final k3.e v() {
        k3.e eVar = Q;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Stairs", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 i1Var = new i1(3);
        i1Var.q(19.0f, 3.0f);
        i1Var.l(5.0f);
        i1Var.h(3.9f, 3.0f, 3.0f, 3.9f, 3.0f, 5.0f);
        i1Var.w(14.0f);
        i1Var.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        i1Var.m(14.0f);
        i1Var.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        i1Var.v(5.0f);
        i1Var.h(21.0f, 3.9f, 20.1f, 3.0f, 19.0f, 3.0f);
        a1.a.z(i1Var, 17.0f, 8.0f, -1.42f, 3.33f);
        i1Var.l(13.0f);
        i1Var.w(3.33f);
        i1Var.m(-2.58f);
        i1Var.o(10.45f, 18.0f);
        i1Var.l(7.0f);
        i1Var.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        i1Var.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        i1Var.m(1.42f);
        i1Var.w(-3.33f);
        i1Var.l(11.0f);
        i1Var.v(9.33f);
        i1Var.m(2.58f);
        i1Var.v(6.0f);
        i1Var.l(17.0f);
        i1Var.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        i1Var.h(18.0f, 7.55f, 17.55f, 8.0f, 17.0f, 8.0f);
        i1Var.e();
        k3.d.a(dVar, i1Var.P, q0Var);
        k3.e b10 = dVar.b();
        Q = b10;
        return b10;
    }

    public static final k3.e w() {
        k3.e eVar = R;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Swipe", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        long j7 = f3.s.f3582b;
        q0 q0Var = new q0(j7);
        i1 e = e2.a.e(21.15f, 2.85f, -1.02f, 1.02f);
        e.h(18.69f, 2.17f, 15.6f, 1.0f, 12.0f, 1.0f);
        e.r(5.31f, 2.17f, 3.87f, 3.87f);
        e.o(2.85f, 2.85f);
        e.h(2.54f, 2.54f, 2.0f, 2.76f, 2.0f, 3.21f);
        e.v(6.5f);
        e.h(2.0f, 6.78f, 2.22f, 7.0f, 2.5f, 7.0f);
        e.m(3.29f);
        e.i(0.45f, 0.0f, 0.67f, -0.54f, 0.35f, -0.85f);
        e.o(4.93f, 4.93f);
        e.i(1.0f, -1.29f, 3.7f, -2.43f, 7.07f, -2.43f);
        e.s(6.07f, 1.14f, 7.07f, 2.43f);
        e.p(-1.22f, 1.22f);
        e.h(17.54f, 6.46f, 17.76f, 7.0f, 18.21f, 7.0f);
        e.m(3.29f);
        e.h(21.78f, 7.0f, 22.0f, 6.78f, 22.0f, 6.5f);
        e.v(3.21f);
        e.h(22.0f, 2.76f, 21.46f, 2.54f, 21.15f, 2.85f);
        e.e();
        q0 f10 = e2.a.f(dVar, e.P, q0Var, j7);
        i1 h6 = a1.a.h(14.5f, 12.71f);
        h6.i(-0.28f, -0.14f, -0.58f, -0.21f, -0.89f, -0.21f);
        h6.l(13.0f);
        h6.w(-6.0f);
        h6.h(13.0f, 5.67f, 12.33f, 5.0f, 11.5f, 5.0f);
        h6.r(10.0f, 5.67f, 10.0f, 6.5f);
        h6.w(10.74f);
        h6.p(-3.44f, -0.72f);
        h6.i(-0.37f, -0.08f, -0.76f, 0.04f, -1.03f, 0.31f);
        h6.p(0.0f, 0.0f);
        h6.i(-0.43f, 0.44f, -0.43f, 1.14f, 0.01f, 1.58f);
        h6.p(4.01f, 4.01f);
        h6.h(9.92f, 22.79f, 10.43f, 23.0f, 10.96f, 23.0f);
        h6.m(6.41f);
        h6.i(1.0f, 0.0f, 1.84f, -0.73f, 1.98f, -1.72f);
        h6.p(0.63f, -4.46f);
        h6.i(0.12f, -0.85f, -0.32f, -1.69f, -1.09f, -2.07f);
        h6.o(14.5f, 12.71f);
        h6.e();
        k3.d.a(dVar, h6.P, f10);
        k3.e b10 = dVar.b();
        R = b10;
        return b10;
    }

    public static final k3.e x() {
        k3.e eVar = S;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Toys", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 h6 = a1.a.h(22.0f, 14.0f);
        h6.i(0.0f, -1.95f, -1.4f, -3.57f, -3.25f, -3.92f);
        h6.o(17.4f, 6.05f);
        h6.h(17.0f, 4.82f, 15.85f, 4.0f, 14.56f, 4.0f);
        h6.l(9.44f);
        h6.h(8.15f, 4.0f, 7.0f, 4.82f, 6.6f, 6.05f);
        h6.o(5.81f, 8.4f);
        h6.o(4.41f, 7.0f);
        h6.p(0.29f, -0.29f);
        h6.i(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        h6.i(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        h6.p(-2.0f, 2.0f);
        h6.i(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        h6.i(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        h6.o(3.0f, 8.41f);
        h6.p(1.79f, 1.79f);
        h6.h(3.18f, 10.72f, 2.0f, 12.22f, 2.0f, 14.0f);
        h6.i(0.0f, 1.5f, 0.83f, 2.79f, 2.05f, 3.48f);
        h6.h(4.28f, 18.9f, 5.51f, 20.0f, 7.0f, 20.0f);
        h6.i(1.3f, 0.0f, 2.4f, -0.84f, 2.82f, -2.0f);
        h6.m(4.37f);
        h6.i(0.41f, 1.16f, 1.51f, 2.0f, 2.82f, 2.0f);
        h6.i(1.49f, 0.0f, 2.72f, -1.1f, 2.95f, -2.52f);
        h6.h(21.17f, 16.79f, 22.0f, 15.5f, 22.0f, 14.0f);
        h6.e();
        h6.q(7.0f, 18.0f);
        h6.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        h6.s(0.45f, -1.0f, 1.0f, -1.0f);
        h6.s(1.0f, 0.45f, 1.0f, 1.0f);
        h6.r(7.55f, 18.0f, 7.0f, 18.0f);
        h6.e();
        h6.q(11.0f, 10.0f);
        h6.l(7.41f);
        h6.o(7.39f, 9.98f);
        h6.p(1.1f, -3.3f);
        h6.h(8.63f, 6.27f, 9.01f, 6.0f, 9.44f, 6.0f);
        h6.l(11.0f);
        h6.v(10.0f);
        h6.e();
        h6.q(13.0f, 6.0f);
        h6.m(1.56f);
        h6.i(0.43f, 0.0f, 0.81f, 0.27f, 0.95f, 0.68f);
        h6.o(16.61f, 10.0f);
        h6.l(13.0f);
        h6.v(6.0f);
        h6.e();
        h6.q(17.0f, 18.0f);
        h6.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        h6.s(0.45f, -1.0f, 1.0f, -1.0f);
        h6.s(1.0f, 0.45f, 1.0f, 1.0f);
        h6.r(17.55f, 18.0f, 17.0f, 18.0f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        S = b10;
        return b10;
    }

    public static final k3.e y() {
        k3.e eVar = T;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.TurnSlightRight", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 i11 = a1.a.i(12.34f, 5.0f, 12.34f, 5.0f);
        i11.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        i11.l(17.0f);
        i11.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        i11.w(3.66f);
        i11.i(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        i11.m(0.0f);
        i11.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        i11.v(7.41f);
        i11.p(-5.0f, 5.0f);
        i11.v(19.0f);
        i11.i(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        i11.m(0.0f);
        i11.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        i11.w(-6.58f);
        i11.i(0.0f, -0.53f, 0.21f, -1.04f, 0.59f, -1.41f);
        i11.p(5.0f, -5.0f);
        i11.m(-1.24f);
        i11.h(12.79f, 6.0f, 12.34f, 5.55f, 12.34f, 5.0f);
        i11.e();
        k3.d.a(dVar, i11.P, q0Var);
        k3.e b10 = dVar.b();
        T = b10;
        return b10;
    }

    public static final k3.e z() {
        k3.e eVar = U;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.WaterDrop", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(f3.s.f3582b);
        i1 h6 = a1.a.h(12.66f, 2.58f);
        h6.i(-0.38f, -0.33f, -0.95f, -0.33f, -1.33f, 0.0f);
        h6.h(6.45f, 6.88f, 4.0f, 10.62f, 4.0f, 13.8f);
        h6.i(0.0f, 4.98f, 3.8f, 8.2f, 8.0f, 8.2f);
        h6.s(8.0f, -3.22f, 8.0f, -8.2f);
        h6.h(20.0f, 10.62f, 17.55f, 6.88f, 12.66f, 2.58f);
        h6.e();
        h6.q(7.83f, 14.0f);
        h6.i(0.37f, 0.0f, 0.67f, 0.26f, 0.74f, 0.62f);
        h6.i(0.41f, 2.22f, 2.28f, 2.98f, 3.64f, 2.87f);
        h6.i(0.43f, -0.02f, 0.79f, 0.32f, 0.79f, 0.75f);
        h6.i(0.0f, 0.4f, -0.32f, 0.73f, -0.72f, 0.75f);
        h6.i(-2.13f, 0.13f, -4.62f, -1.09f, -5.19f, -4.12f);
        h6.h(7.01f, 14.42f, 7.37f, 14.0f, 7.83f, 14.0f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        U = b10;
        return b10;
    }

    public abstract boolean C(Class cls);

    public abstract void F(Throwable th);

    public abstract void G(e2 e2Var);

    public abstract List i(String str, List list);

    public abstract Method n(Class cls, Field field);

    public abstract Constructor o(Class cls);

    public abstract String[] s(Class cls);
}
