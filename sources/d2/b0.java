package d2;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.ListIterator;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class b0 implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ d1 Q;

    public /* synthetic */ b0(d1 d1Var, int i10) {
        this.P = i10;
        this.Q = d1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v27, types: [java.lang.Object, s8.t] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.util.List] */
    @Override // r8.a
    public final Object a() {
        v3.u uVar;
        e3.c cVar;
        int i10;
        ArrayList arrayList;
        v3.u c10;
        int[] iArr;
        int i11;
        int[] iArr2;
        ?? r32;
        e3.c b10;
        c8.j jVar;
        d1 d1Var;
        long j7;
        int i12;
        d9.x xVar;
        x xVar2;
        ArrayList arrayList2;
        int i13;
        int i14;
        int i15 = this.P;
        long j9 = 9205357640488583168L;
        c8.a0 a0Var = c8.a0.f1343a;
        int i16 = 0;
        boolean z3 = false;
        int i17 = 1;
        d1 d1Var2 = this.Q;
        switch (i15) {
            case 0:
                e3.b bVar = (e3.b) d1Var2.f2666q.getValue();
                if (bVar != null) {
                    j9 = bVar.f3041a;
                }
                return new e3.b(j9);
            case BuildConfig.VERSION_CODE /* 1 */:
                e3.b bVar2 = (e3.b) d1Var2.f2665p.getValue();
                if (bVar2 != null) {
                    j9 = bVar2.f3041a;
                }
                return new e3.b(j9);
            case Logger.VERBOSE /* 2 */:
                d1Var2.i();
                return a0Var;
            case Logger.DEBUG /* 3 */:
                h1 h1Var = d1Var2.f2651a;
                d1Var2.f2662m.getValue();
                if (d1Var2.f() != null && (uVar = d1Var2.f2661l) != null && uVar.F()) {
                    ArrayList c11 = h1Var.c(d1Var2.j());
                    ArrayList arrayList3 = new ArrayList(c11.size());
                    int size = c11.size();
                    for (int i18 = 0; i18 < size; i18++) {
                        o oVar = (o) c11.get(i18);
                        x xVar3 = (x) h1Var.a().e(oVar.f2719a);
                        if (xVar3 != null) {
                            jVar = new c8.j(oVar, xVar3);
                        } else {
                            jVar = null;
                        }
                        if (jVar != null) {
                            arrayList3.add(jVar);
                        }
                    }
                    int size2 = arrayList3.size();
                    ArrayList arrayList4 = arrayList3;
                    arrayList4 = arrayList3;
                    if (size2 != 0 && size2 != 1) {
                        arrayList4 = z.c.K(d8.o.h0(arrayList3), d8.o.o0(arrayList3));
                    }
                    if (!arrayList4.isEmpty()) {
                        boolean isEmpty = arrayList4.isEmpty();
                        e3.c cVar2 = f1.f2675a;
                        if (isEmpty) {
                            cVar = cVar2;
                        } else {
                            int size3 = arrayList4.size();
                            int i19 = 0;
                            float f10 = Float.POSITIVE_INFINITY;
                            float f11 = Float.POSITIVE_INFINITY;
                            float f12 = Float.NEGATIVE_INFINITY;
                            float f13 = Float.NEGATIVE_INFINITY;
                            ArrayList arrayList5 = arrayList4;
                            while (i19 < size3) {
                                c8.j jVar2 = (c8.j) arrayList5.get(i19);
                                o oVar2 = (o) jVar2.P;
                                x xVar4 = (x) jVar2.Q;
                                int i20 = xVar4.f2793a.f2789b;
                                int i21 = xVar4.f2794b.f2789b;
                                if (i20 == i21 || (c10 = oVar2.c()) == null) {
                                    i10 = size3;
                                    arrayList = arrayList5;
                                } else {
                                    int min = Math.min(i20, i21);
                                    int max = Math.max(i20, i21) - i17;
                                    if (min == max) {
                                        iArr = new int[i17];
                                        iArr[i16] = min;
                                    } else {
                                        int[] iArr3 = new int[2];
                                        iArr3[i16] = min;
                                        iArr3[i17] = max;
                                        iArr = iArr3;
                                    }
                                    int length = iArr.length;
                                    int i22 = i16;
                                    float f14 = Float.POSITIVE_INFINITY;
                                    float f15 = Float.POSITIVE_INFINITY;
                                    float f16 = Float.NEGATIVE_INFINITY;
                                    float f17 = Float.NEGATIVE_INFINITY;
                                    while (i22 < length) {
                                        int i23 = iArr[i22];
                                        i4.l0 l0Var = (i4.l0) oVar2.f2721c.a();
                                        e3.c cVar3 = e3.c.e;
                                        if (l0Var == null) {
                                            i11 = size3;
                                            iArr2 = iArr;
                                        } else {
                                            i11 = size3;
                                            int length2 = l0Var.f4761a.f4750a.Q.length();
                                            iArr2 = iArr;
                                            if (length2 >= 1) {
                                                r32 = false;
                                                b10 = l0Var.b(f2.e.l(i23, 0, length2 - 1));
                                                f14 = Math.min(f14, b10.f3042a);
                                                f15 = Math.min(f15, b10.f3043b);
                                                f16 = Math.max(f16, b10.f3044c);
                                                f17 = Math.max(f17, b10.f3045d);
                                                i22++;
                                                i16 = r32;
                                                size3 = i11;
                                                iArr = iArr2;
                                            }
                                        }
                                        b10 = cVar3;
                                        r32 = false;
                                        f14 = Math.min(f14, b10.f3042a);
                                        f15 = Math.min(f15, b10.f3043b);
                                        f16 = Math.max(f16, b10.f3044c);
                                        f17 = Math.max(f17, b10.f3045d);
                                        i22++;
                                        i16 = r32;
                                        size3 = i11;
                                        iArr = iArr2;
                                    }
                                    i10 = size3;
                                    arrayList = arrayList5;
                                    long floatToRawIntBits = Float.floatToRawIntBits(f16);
                                    long t3 = uVar.t(c10, (Float.floatToRawIntBits(f15) & 4294967295L) | (Float.floatToRawIntBits(f14) << 32));
                                    long t10 = uVar.t(c10, (Float.floatToRawIntBits(f17) & 4294967295L) | (floatToRawIntBits << 32));
                                    f10 = Math.min(f10, Float.intBitsToFloat((int) (t3 >> 32)));
                                    f11 = Math.min(f11, Float.intBitsToFloat((int) (t3 & 4294967295L)));
                                    f12 = Math.max(f12, Float.intBitsToFloat((int) (t10 >> 32)));
                                    f13 = Math.max(f13, Float.intBitsToFloat((int) (t10 & 4294967295L)));
                                }
                                i19++;
                                arrayList5 = arrayList;
                                size3 = i10;
                                i16 = 0;
                                i17 = 1;
                            }
                            cVar = new e3.c(f10, f11, f12, f13);
                        }
                        if (!cVar.equals(cVar2)) {
                            e3.c f18 = f1.A(uVar).f(cVar);
                            if (f18.f3044c - f18.f3042a >= 0.0f && f18.f3045d - f18.f3043b >= 0.0f) {
                                e3.c j10 = f18.j(uVar.N(0L));
                                return e3.c.b(j10, 0.0f, 0.0f, (s0.f2740b * 4) + j10.f3045d, 7);
                            }
                        }
                    }
                }
                return null;
            case Logger.INFO /* 4 */:
                d1 d1Var3 = this.Q;
                d1Var3.f2673x = true;
                d1Var3.o();
                d1Var3.f2667r.setValue(null);
                d1Var3.f2668s.setValue(null);
                if (d1Var3.f2670u && d1Var3.h()) {
                    a9.l lVar = new a9.l();
                    a9.l lVar2 = new a9.l();
                    ?? obj = new Object();
                    h1 h1Var2 = d1Var3.f2651a;
                    ArrayList c12 = h1Var2.c(d1Var3.j());
                    ListIterator listIterator = c12.listIterator(c12.size());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            j7 = 0;
                            x xVar5 = (x) h1Var2.a().e(((o) listIterator.previous()).f2719a);
                            if (xVar5 != null && xVar5.f2793a.f2789b != xVar5.f2794b.f2789b) {
                                i12 = listIterator.nextIndex();
                            }
                        } else {
                            j7 = 0;
                            i12 = -1;
                        }
                    }
                    if (i12 != -1) {
                        int size4 = c12.size();
                        int i24 = 0;
                        while (true) {
                            if (i24 < size4) {
                                o oVar3 = (o) c12.get(i24);
                                x xVar6 = (x) h1Var2.a().e(oVar3.f2719a);
                                if (xVar6 != null) {
                                    i4.g d10 = oVar3.d();
                                    long b11 = i4.f0.b(xVar6.f2793a.f2789b, xVar6.f2794b.f2789b);
                                    if (i24 < i12) {
                                        i17 = 0;
                                    }
                                    long j11 = oVar3.f2719a;
                                    if (i17 != 0) {
                                        lVar.Q = d10;
                                        lVar2.Q = new i4.o0(b11);
                                        obj.P = j11;
                                    }
                                } else {
                                    i24++;
                                }
                            }
                        }
                    }
                    Object obj2 = lVar.Q;
                    if (obj2 != null && lVar2.Q != null && obj.P != j7 && ((CharSequence) obj2).length() > 0 && (xVar = d1Var3.f2671v) != null) {
                        b1.f fVar = new b1.f(d1Var3, lVar, lVar2, obj, null, 13);
                        d1Var = d1Var3;
                        d9.z.r(xVar, null, null, fVar, 3);
                        d1Var.f2670u = false;
                        return a0Var;
                    }
                }
                d1Var = d1Var3;
                d1Var.f2670u = false;
                return a0Var;
            case 5:
                d1Var2.b();
                if (d1Var2.g()) {
                    d1Var2.i();
                }
                return a0Var;
            case 6:
                if (!d1Var2.f2673x || !d1Var2.g()) {
                    z3 = true;
                }
                return Boolean.valueOf(z3);
            default:
                h1 h1Var3 = d1Var2.f2651a;
                ArrayList c13 = h1Var3.c(d1Var2.j());
                if (!c13.isEmpty()) {
                    y0.a0 a0Var2 = y0.o.f9595a;
                    y0.a0 a0Var3 = new y0.a0();
                    int size5 = c13.size();
                    int i25 = 0;
                    x xVar7 = null;
                    x xVar8 = null;
                    while (i25 < size5) {
                        o oVar4 = (o) c13.get(i25);
                        long j12 = oVar4.f2719a;
                        i4.l0 l0Var2 = (i4.l0) oVar4.f2721c.a();
                        if (l0Var2 == null) {
                            arrayList2 = c13;
                            i13 = size5;
                            i14 = i25;
                            xVar2 = null;
                        } else {
                            int length3 = l0Var2.f4761a.f4750a.Q.length();
                            arrayList2 = c13;
                            i13 = size5;
                            i14 = i25;
                            xVar2 = new x(new w(l0Var2.a(0), 0, j12), new w(l0Var2.a(Math.max(length3 - 1, 0)), length3, j12), false);
                        }
                        if (xVar2 != null) {
                            if (xVar7 == null) {
                                xVar7 = xVar2;
                            }
                            long j13 = oVar4.f2719a;
                            int c14 = a0Var3.c(j13);
                            Object[] objArr = a0Var3.f9547c;
                            Object obj3 = objArr[c14];
                            a0Var3.f9546b[c14] = j13;
                            objArr[c14] = xVar2;
                            xVar8 = xVar2;
                        }
                        i25 = i14 + 1;
                        c13 = arrayList2;
                        size5 = i13;
                    }
                    if (a0Var3.e != 0) {
                        if (xVar7 != xVar8) {
                            s8.j.c(xVar7);
                            w wVar = xVar7.f2793a;
                            s8.j.c(xVar8);
                            xVar7 = new x(wVar, xVar8.f2794b, false);
                        }
                        h1Var3.f2695k.setValue(a0Var3);
                        d1Var2.f2654d.g(xVar7);
                        d1Var2.f2669t = null;
                    }
                }
                return a0Var;
        }
    }
}
