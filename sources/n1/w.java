package n1;

import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final y0.h0 f6793a;

    /* renamed from: b, reason: collision with root package name */
    public d2.h f6794b;

    /* renamed from: c, reason: collision with root package name */
    public final y0.i0 f6795c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f6796d;
    public final ArrayList e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f6797f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f6798g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f6799h;

    /* renamed from: i, reason: collision with root package name */
    public final y2.r f6800i;

    public w() {
        long[] jArr = y0.o0.f9596a;
        this.f6793a = new y0.h0();
        y0.i0 i0Var = y0.p0.f9598a;
        this.f6795c = new y0.i0();
        this.f6796d = new ArrayList();
        this.e = new ArrayList();
        this.f6797f = new ArrayList();
        this.f6798g = new ArrayList();
        this.f6799h = new ArrayList();
        this.f6800i = new t(this);
    }

    public static int e(int[] iArr, g0 g0Var) {
        int k10 = g0Var.k();
        int i10 = g0Var.i() + k10;
        int i11 = 0;
        while (k10 < i10) {
            int f10 = g0Var.f() + iArr[k10];
            iArr[k10] = f10;
            i11 = Math.max(i11, f10);
            k10++;
        }
        return i11;
    }

    public final void a(int i10, Object obj) {
        a1.a.w(this.f6793a.g(obj));
    }

    public final long b() {
        ArrayList arrayList = this.f6799h;
        if (arrayList.size() <= 0) {
            return 0L;
        }
        a1.a.w(arrayList.get(0));
        throw null;
    }

    public final void c(int i10, int i11, ArrayList arrayList, d2.h hVar, h0 h0Var, boolean z3, int i12, boolean z10, int i13, int i14) {
        boolean z11;
        d2.h hVar2 = this.f6794b;
        this.f6794b = hVar;
        int size = arrayList.size();
        for (int i15 = 0; i15 < size; i15++) {
            g0 g0Var = (g0) arrayList.get(i15);
            int b10 = g0Var.b();
            for (int i16 = 0; i16 < b10; i16++) {
                g0Var.j(i16);
            }
        }
        y0.h0 h0Var2 = this.f6793a;
        if (h0Var2.i()) {
            d();
            return;
        }
        if (!z3 && z10) {
            z11 = false;
        } else {
            z11 = true;
        }
        Object[] objArr = h0Var2.f9571b;
        long[] jArr = h0Var2.f9570a;
        int length = jArr.length - 2;
        char c10 = 7;
        y0.i0 i0Var = this.f6795c;
        if (length >= 0) {
            int i17 = 0;
            while (true) {
                long j7 = jArr[i17];
                int i18 = i17;
                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i19 = 8 - ((~(i18 - length)) >>> 31);
                    long j9 = j7;
                    for (int i20 = 0; i20 < i19; i20++) {
                        if ((j9 & 255) < 128) {
                            i0Var.a(objArr[(i18 << 3) + i20]);
                        }
                        j9 >>= 8;
                    }
                    if (i19 != 8) {
                        break;
                    }
                }
                if (i18 == length) {
                    break;
                } else {
                    i17 = i18 + 1;
                }
            }
        }
        int size2 = arrayList.size();
        for (int i21 = 0; i21 < size2; i21++) {
            g0 g0Var2 = (g0) arrayList.get(i21);
            i0Var.l(g0Var2.getKey());
            int b11 = g0Var2.b();
            for (int i22 = 0; i22 < b11; i22++) {
                g0Var2.j(i22);
            }
            a1.a.w(this.f6793a.k(g0Var2.getKey()));
        }
        int[] iArr = new int[i12];
        ArrayList arrayList2 = this.e;
        ArrayList arrayList3 = this.f6796d;
        if (z11 && hVar2 != null) {
            if (!arrayList3.isEmpty()) {
                if (arrayList3.size() > 1) {
                    d8.s.V(arrayList3, new v(hVar2, 2));
                }
                if (arrayList3.size() <= 0) {
                    d8.l.c0(0, iArr);
                } else {
                    g0 g0Var3 = (g0) arrayList3.get(0);
                    e(iArr, g0Var3);
                    Object g5 = h0Var2.g(g0Var3.getKey());
                    s8.j.c(g5);
                    a1.a.w(g5);
                    g0Var3.h(0);
                    throw null;
                }
            }
            if (!arrayList2.isEmpty()) {
                if (arrayList2.size() > 1) {
                    d8.s.V(arrayList2, new v(hVar2, 0));
                }
                if (arrayList2.size() <= 0) {
                    d8.l.c0(0, iArr);
                } else {
                    g0 g0Var4 = (g0) arrayList2.get(0);
                    e(iArr, g0Var4);
                    Object g10 = h0Var2.g(g0Var4.getKey());
                    s8.j.c(g10);
                    a1.a.w(g10);
                    g0Var4.h(0);
                    throw null;
                }
            }
        }
        Object[] objArr2 = i0Var.f9577b;
        long[] jArr2 = i0Var.f9576a;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i23 = 0;
            while (true) {
                long j10 = jArr2[i23];
                char c11 = c10;
                if ((((~j10) << c11) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i24 = 8 - ((~(i23 - length2)) >>> 31);
                    long j11 = j10;
                    for (int i25 = 0; i25 < i24; i25++) {
                        if ((j11 & 255) < 128) {
                            a1.a.w(h0Var2.g(objArr2[(i23 << 3) + i25]));
                        }
                        j11 >>= 8;
                    }
                    if (i24 != 8) {
                        break;
                    }
                }
                if (i23 == length2) {
                    break;
                }
                i23++;
                c10 = c11;
            }
        }
        ArrayList arrayList4 = this.f6797f;
        if (!arrayList4.isEmpty()) {
            if (arrayList4.size() > 1) {
                d8.s.V(arrayList4, new v(hVar, 3));
            }
            if (arrayList4.size() > 0) {
                g0 g0Var5 = (g0) arrayList4.get(0);
                Object g11 = h0Var2.g(g0Var5.getKey());
                s8.j.c(g11);
                a1.a.w(g11);
                e(iArr, g0Var5);
                if (z3) {
                    ((g0) d8.o.h0(arrayList)).h(0);
                    throw null;
                }
                throw null;
            }
            d8.l.c0(0, iArr);
        }
        ArrayList arrayList5 = this.f6798g;
        if (!arrayList5.isEmpty()) {
            if (arrayList5.size() > 1) {
                d8.s.V(arrayList5, new v(hVar, 1));
            }
            if (arrayList5.size() > 0) {
                g0 g0Var6 = (g0) arrayList5.get(0);
                Object g12 = h0Var2.g(g0Var6.getKey());
                s8.j.c(g12);
                a1.a.w(g12);
                e(iArr, g0Var6);
                throw null;
            }
        }
        Collections.reverse(arrayList4);
        arrayList.addAll(0, arrayList4);
        arrayList.addAll(arrayList5);
        arrayList3.clear();
        arrayList2.clear();
        arrayList4.clear();
        arrayList5.clear();
        i0Var.b();
    }

    public final void d() {
        y0.h0 h0Var = this.f6793a;
        if (h0Var.j()) {
            Object[] objArr = h0Var.f9572c;
            long[] jArr = h0Var.f9570a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j7 = jArr[i10];
                    if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((255 & j7) >= 128) {
                                j7 >>= 8;
                            } else {
                                a1.a.w(objArr[(i10 << 3) + i12]);
                                throw null;
                            }
                        }
                        if (i11 != 8) {
                            break;
                        }
                    }
                    if (i10 == length) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
            h0Var.a();
        }
    }
}
