package y7;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class q2 {

    /* renamed from: h, reason: collision with root package name */
    public static final byte[][] f10152h = j.n("street_labels");

    /* renamed from: i, reason: collision with root package name */
    public static final byte[][] f10153i = j.n("name", "ref", "kind");

    /* renamed from: j, reason: collision with root package name */
    public static final char[] f10154j = {'\n', '\r', 11, '\f', 133, 8232, 8233};

    /* renamed from: a, reason: collision with root package name */
    public final k2.o0 f10155a;

    /* renamed from: b, reason: collision with root package name */
    public final k2.o0 f10156b;

    /* renamed from: c, reason: collision with root package name */
    public final k2.o0 f10157c;

    /* renamed from: d, reason: collision with root package name */
    public final k2.o0 f10158d;
    public final k2.o0 e;

    /* renamed from: f, reason: collision with root package name */
    public final b1.e2 f10159f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f10160g;

    public q2(k kVar) {
        q0 q0Var;
        v2.h hVar;
        k2.o0 o0Var;
        k2.o0 o0Var2;
        k2.o0 o0Var3;
        o0 o0Var4;
        p0 p0Var;
        byte[] bArr;
        int[] iArr;
        double d10;
        int i10;
        boolean z3;
        o0 o0Var5;
        s8.j.f("tile", kVar);
        this.f10155a = new k2.o0(256, 2);
        this.f10156b = new k2.o0(256, 2);
        this.f10157c = new k2.o0(256, 2);
        this.f10158d = new k2.o0(256, 2);
        this.e = new k2.o0(256, 2);
        this.f10159f = new b1.e2();
        this.f10160g = new ArrayList();
        v2.h hVar2 = new v2.h(3);
        k2.o0 o0Var6 = (k2.o0) hVar2.S;
        k2.o0 o0Var7 = (k2.o0) hVar2.R;
        k2.o0 o0Var8 = (k2.o0) hVar2.Q;
        o0 o0Var9 = new o0();
        q0 q0Var2 = new q0();
        byte[] bArr2 = kVar.f10048a;
        q0Var2.d(bArr2, kVar.f10049b, kVar.f10050c);
        q0 q0Var3 = new q0();
        while (q0Var2.c()) {
            long f10 = q0Var2.f();
            if (f10 != 26) {
                q0Var2.e((int) (f10 & 7));
            } else {
                q0Var2.a();
                int i11 = q0Var2.e;
                int i12 = q0Var2.f10151f;
                q0Var3.d(bArr2, i11, i12);
                while (true) {
                    if (q0Var3.c()) {
                        long f11 = q0Var3.f();
                        if (f11 == 10) {
                            q0Var3.a();
                            byte[][] bArr3 = f10152h;
                            int length = bArr3.length;
                            int i13 = 0;
                            while (true) {
                                if (i13 < length) {
                                    q0Var = q0Var2;
                                    if (j.j(bArr2, q0Var3.e, q0Var3.f10151f, bArr3[i13])) {
                                        break;
                                    }
                                    i13++;
                                    q0Var2 = q0Var;
                                } else {
                                    q0Var = q0Var2;
                                    i13 = -1;
                                    break;
                                }
                            }
                            if (i13 >= 0) {
                                p0 p0Var2 = new p0(bArr2, i11, i12);
                                int[] f12 = p0Var2.f(f10153i);
                                double d11 = 4096 / p0Var2.f10133b;
                                int b10 = p0Var2.f10134c.b();
                                int i14 = 0;
                                while (i14 < b10) {
                                    p0Var2.e(i14, o0Var9);
                                    if (o0Var9.f10112a == 2) {
                                        bArr = bArr2;
                                        d10 = d11;
                                        o0Var9.f10117g.d(o0Var9.f10113b, o0Var9.f10114c, o0Var9.f10115d);
                                        String str = BuildConfig.FLAVOR;
                                        String str2 = BuildConfig.FLAVOR;
                                        String str3 = null;
                                        String str4 = null;
                                        while (o0.a(o0Var9)) {
                                            int i15 = o0Var9.f10120j;
                                            String str5 = str;
                                            int i16 = o0Var9.f10121k;
                                            int i17 = b10;
                                            if (i15 < f12.length) {
                                                int i18 = f12[i15];
                                                if (i18 != 0) {
                                                    if (i18 != 1) {
                                                        if (i18 == 2) {
                                                            String g5 = p0Var2.g(i16);
                                                            if (g5 == null) {
                                                                str2 = str5;
                                                            } else {
                                                                str2 = g5;
                                                            }
                                                        }
                                                    } else {
                                                        String g10 = p0Var2.g(i16);
                                                        if (g10 != null) {
                                                            str4 = j.a(g10);
                                                        } else {
                                                            str4 = null;
                                                        }
                                                    }
                                                } else {
                                                    str3 = p0Var2.g(i16);
                                                }
                                            }
                                            str = str5;
                                            b10 = i17;
                                        }
                                        i10 = b10;
                                        if ((str3 == null && str4 == null) || l0.f10075q.contains(str2)) {
                                            hVar = hVar2;
                                            o0Var = o0Var6;
                                            o0Var2 = o0Var7;
                                            o0Var3 = o0Var8;
                                            o0Var4 = o0Var9;
                                            p0Var = p0Var2;
                                            iArr = f12;
                                        } else {
                                            int size = this.f10160g.size();
                                            p0Var = p0Var2;
                                            iArr = f12;
                                            this.f10160g.add(new p2(str3, str4, d8.l.j0(p1.f10141a, a9.n.n0(str2, "_link"))));
                                            o0Var9.b(hVar2);
                                            if (d10 == 1.0d) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            if (!z3) {
                                                int i19 = o0Var8.f5617b;
                                                for (int i20 = 0; i20 < i19; i20++) {
                                                    o0Var8.f5616a[i20] = (int) (r10[i20] * d10);
                                                    o0Var7.f5616a[i20] = (int) (r10[i20] * d10);
                                                }
                                            }
                                            int i21 = o0Var6.f5617b;
                                            int i22 = 0;
                                            int i23 = 0;
                                            while (i22 < i21) {
                                                int i24 = o0Var6.f5616a[i22];
                                                int i25 = i24 - 1;
                                                while (i23 < i25) {
                                                    int[] iArr2 = o0Var8.f5616a;
                                                    int i26 = iArr2[i23];
                                                    v2.h hVar3 = hVar2;
                                                    int[] iArr3 = o0Var7.f5616a;
                                                    int i27 = iArr3[i23];
                                                    i23++;
                                                    int i28 = iArr2[i23];
                                                    k2.o0 o0Var10 = o0Var6;
                                                    int i29 = iArr3[i23];
                                                    k2.o0 o0Var11 = o0Var7;
                                                    int min = Math.min(i26, i28) - 8;
                                                    int max = Math.max(i26, i28) + 8;
                                                    k2.o0 o0Var12 = o0Var8;
                                                    int min2 = Math.min(i27, i29) - 8;
                                                    int max2 = Math.max(i27, i29) + 8;
                                                    if (max >= 0 && max2 >= 0) {
                                                        o0Var5 = o0Var9;
                                                        if (min <= 4096 && min2 <= 4096) {
                                                            k2.o0 o0Var13 = this.f10155a;
                                                            int i30 = o0Var13.f5617b;
                                                            o0Var13.a(i26);
                                                            this.f10156b.a(i27);
                                                            this.f10157c.a(i28);
                                                            this.f10158d.a(i29);
                                                            this.e.a(size);
                                                            int a10 = a(min2);
                                                            int a11 = a(max2);
                                                            if (a10 <= a11) {
                                                                while (true) {
                                                                    int a12 = a(min);
                                                                    int a13 = a(max);
                                                                    if (a12 <= a13) {
                                                                        while (true) {
                                                                            this.f10159f.a((a10 << 5) | a12, i30);
                                                                            if (a12 == a13) {
                                                                                break;
                                                                            } else {
                                                                                a12++;
                                                                            }
                                                                        }
                                                                    }
                                                                    a10 = a10 != a11 ? a10 + 1 : a10;
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        o0Var5 = o0Var9;
                                                    }
                                                    hVar2 = hVar3;
                                                    o0Var6 = o0Var10;
                                                    o0Var7 = o0Var11;
                                                    o0Var8 = o0Var12;
                                                    o0Var9 = o0Var5;
                                                }
                                                i22++;
                                                i23 = i24;
                                            }
                                            hVar = hVar2;
                                            o0Var = o0Var6;
                                            o0Var2 = o0Var7;
                                            o0Var3 = o0Var8;
                                            o0Var4 = o0Var9;
                                        }
                                    } else {
                                        hVar = hVar2;
                                        o0Var = o0Var6;
                                        o0Var2 = o0Var7;
                                        o0Var3 = o0Var8;
                                        o0Var4 = o0Var9;
                                        p0Var = p0Var2;
                                        bArr = bArr2;
                                        iArr = f12;
                                        d10 = d11;
                                        i10 = b10;
                                    }
                                    i14++;
                                    p0Var2 = p0Var;
                                    bArr2 = bArr;
                                    d11 = d10;
                                    hVar2 = hVar;
                                    f12 = iArr;
                                    b10 = i10;
                                    o0Var6 = o0Var;
                                    o0Var7 = o0Var2;
                                    o0Var8 = o0Var3;
                                    o0Var9 = o0Var4;
                                }
                            }
                            q0Var2 = q0Var;
                            bArr2 = bArr2;
                            hVar2 = hVar2;
                            o0Var6 = o0Var6;
                            o0Var7 = o0Var7;
                            o0Var8 = o0Var8;
                            o0Var9 = o0Var9;
                        } else {
                            q0Var3.e((int) (f11 & 7));
                            hVar2 = hVar2;
                            o0Var6 = o0Var6;
                        }
                    }
                }
            }
        }
    }

    public static int a(int i10) {
        return f2.e.l(i10, 0, 4095) >> 7;
    }
}
