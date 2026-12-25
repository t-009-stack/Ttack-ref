package f1;

import com.oxprobabillity.hardtack.cm;
import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class b3 {

    /* renamed from: a, reason: collision with root package name */
    public static final cm f3333a = new cm(29);

    public static final void a(s.r0 r0Var, o3.b bVar, n1 n1Var, o3.a aVar, c1 c1Var, long j7) {
        float intBitsToFloat;
        ArrayList arrayList = c1Var.f3338b;
        long j9 = bVar.f7041c;
        boolean z3 = bVar.f7042d;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j9 >> 32));
        float intBitsToFloat3 = Float.intBitsToFloat((int) (bVar.f7041c & 4294967295L));
        boolean z10 = bVar.f7045h;
        if (!z10 && z3) {
            c1Var.f3337a = 0;
            arrayList.clear();
        }
        if (!b(bVar) && (z10 || !z3)) {
            if (arrayList.size() == 3) {
                int i10 = c1Var.f3337a;
                c1Var.f3337a = i10 + 1;
                arrayList.set(i10, bVar);
            } else {
                arrayList.add(bVar);
            }
            if (c1Var.f3337a == 3) {
                c1Var.f3337a = 0;
            }
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                arrayList2.add(Float.valueOf(Float.intBitsToFloat((int) (((o3.b) arrayList.get(i11)).f7041c >> 32))));
            }
            intBitsToFloat2 = (float) d8.o.a0(arrayList2);
            ArrayList arrayList3 = new ArrayList(arrayList.size());
            int size2 = arrayList.size();
            for (int i12 = 0; i12 < size2; i12++) {
                arrayList3.add(Float.valueOf(Float.intBitsToFloat((int) (((o3.b) arrayList.get(i12)).f7041c & 4294967295L))));
            }
            intBitsToFloat3 = (float) d8.o.a0(arrayList3);
        }
        long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat2) << 32) | (Float.floatToRawIntBits(intBitsToFloat3) & 4294967295L);
        if (n1Var != null) {
            int i13 = aVar.f7038a;
            if (i13 == 1) {
                intBitsToFloat = Float.intBitsToFloat((int) (floatToRawIntBits >> 32));
            } else if (i13 == 2) {
                intBitsToFloat = Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L));
            }
            floatToRawIntBits = n1Var == n1.Q ? (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L) : (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L);
        }
        ((r0.h) r0Var.Q).d(bVar.f7040b, e3.b.f(floatToRawIntBits, j7));
    }

    public static final boolean b(o3.b bVar) {
        if (bVar.f7045h && !bVar.f7042d) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.List, java.util.Collection, java.lang.Object] */
    public static final boolean c(r3.k0 k0Var) {
        ?? r52 = k0Var.U.f7920h0.f7911a;
        int size = r52.size();
        boolean z3 = false;
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                break;
            }
            if (((r3.u) r52.get(i10)).f7936d) {
                z3 = true;
                break;
            }
            i10++;
        }
        return !z3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Object, s8.r] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object d(f1.k2 r5, float r6, b1.y0 r7, j8.c r8) {
        /*
            boolean r0 = r8 instanceof f1.r1
            if (r0 == 0) goto L13
            r0 = r8
            f1.r1 r0 = (f1.r1) r0
            int r1 = r0.U
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.U = r1
            goto L18
        L13:
            f1.r1 r0 = new f1.r1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.T
            i8.a r1 = i8.a.P
            int r2 = r0.U
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            s8.r r5 = r0.S
            za.b.H(r8)
            goto L4d
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            za.b.H(r8)
            s8.r r8 = new s8.r
            r8.<init>()
            f1.s1 r2 = new f1.s1
            r4 = 0
            r2.<init>(r6, r7, r8, r4)
            r0.S = r8
            r0.U = r3
            d1.g1 r6 = d1.g1.P
            java.lang.Object r5 = r5.d(r6, r2, r0)
            if (r5 != r1) goto L4c
            return r1
        L4c:
            r5 = r8
        L4d:
            float r5 = r5.P
            java.lang.Float r6 = new java.lang.Float
            r6.<init>(r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: f1.b3.d(f1.k2, float, b1.y0, j8.c):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x003d, code lost:
    
        if (c(r7) == false) goto L16;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.util.List, java.util.Collection, java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0049 -> B:10:0x004c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object e(r3.k0 r7, r3.m r8, j8.a r9) {
        /*
            boolean r0 = r9 instanceof f1.u0
            if (r0 == 0) goto L13
            r0 = r9
            f1.u0 r0 = (f1.u0) r0
            int r1 = r0.V
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.V = r1
            goto L18
        L13:
            f1.u0 r0 = new f1.u0
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.U
            i8.a r1 = i8.a.P
            int r2 = r0.V
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            r3.m r7 = r0.T
            r3.k0 r8 = r0.S
            za.b.H(r9)
            r6 = r8
            r8 = r7
            r7 = r6
            goto L4c
        L2e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L36:
            za.b.H(r9)
            boolean r9 = c(r7)
            if (r9 != 0) goto L65
        L3f:
            r0.S = r7
            r0.T = r8
            r0.V = r3
            java.lang.Object r9 = r7.a(r8, r0)
            if (r9 != r1) goto L4c
            return r1
        L4c:
            r3.l r9 = (r3.l) r9
            java.lang.Object r9 = r9.f7911a
            int r2 = r9.size()
            r4 = 0
        L55:
            if (r4 >= r2) goto L65
            java.lang.Object r5 = r9.get(r4)
            r3.u r5 = (r3.u) r5
            boolean r5 = r5.f7936d
            if (r5 == 0) goto L62
            goto L3f
        L62:
            int r4 = r4 + 1
            goto L55
        L65:
            c8.a0 r7 = c8.a0.f1343a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: f1.b3.e(r3.k0, r3.m, j8.a):java.lang.Object");
    }

    public static final Object f(r3.y yVar, r8.e eVar, h8.c cVar) {
        Object O0 = ((r3.l0) yVar).O0(new a8.d(cVar.h(), eVar, (h8.c) null), cVar);
        if (O0 == i8.a.P) {
            return O0;
        }
        return c8.a0.f1343a;
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.List, java.util.Collection, java.lang.Object] */
    public static final long g(r3.l lVar, boolean z3) {
        long j7;
        ?? r72 = lVar.f7911a;
        int size = r72.size();
        long j9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            r3.u uVar = (r3.u) r72.get(i11);
            if (uVar.f7936d && uVar.f7939h) {
                if (z3) {
                    j7 = uVar.f7935c;
                } else {
                    j7 = uVar.f7938g;
                }
                j9 = e3.b.f(j9, j7);
                i10++;
            }
        }
        if (i10 == 0) {
            return 9205357640488583168L;
        }
        return e3.b.b(i10, j9);
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.List, java.util.Collection, java.lang.Object] */
    public static final float h(r3.l lVar, boolean z3) {
        long j7;
        long g5 = g(lVar, z3);
        float f10 = 0.0f;
        if (e3.b.c(g5, 9205357640488583168L)) {
            return 0.0f;
        }
        ?? r82 = lVar.f7911a;
        int size = r82.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            r3.u uVar = (r3.u) r82.get(i11);
            if (uVar.f7936d && uVar.f7939h) {
                if (z3) {
                    j7 = uVar.f7935c;
                } else {
                    j7 = uVar.f7938g;
                }
                i10++;
                f10 = e3.b.d(e3.b.e(j7, g5)) + f10;
            }
        }
        return f10 / i10;
    }

    public static final long i(o3.b bVar, n1 n1Var, o3.a aVar) {
        float intBitsToFloat;
        long floatToRawIntBits;
        long j7;
        if (n1Var == null) {
            return bVar.f7041c;
        }
        int i10 = aVar.f7038a;
        if (i10 == 1) {
            intBitsToFloat = Float.intBitsToFloat((int) (bVar.f7041c >> 32));
        } else if (i10 == 2) {
            intBitsToFloat = Float.intBitsToFloat((int) (bVar.f7041c & 4294967295L));
        } else {
            return bVar.f7041c;
        }
        if (n1Var == n1.Q) {
            long floatToRawIntBits2 = Float.floatToRawIntBits(intBitsToFloat);
            floatToRawIntBits = Float.floatToRawIntBits(0.0f);
            j7 = floatToRawIntBits2 << 32;
        } else {
            long floatToRawIntBits3 = Float.floatToRawIntBits(0.0f);
            floatToRawIntBits = Float.floatToRawIntBits(intBitsToFloat);
            j7 = floatToRawIntBits3 << 32;
        }
        return j7 | (4294967295L & floatToRawIntBits);
    }

    public static final long j(o3.b bVar, n1 n1Var, o3.a aVar) {
        float intBitsToFloat;
        long j7 = bVar.f7044g;
        if (n1Var == null) {
            return j7;
        }
        int i10 = aVar.f7038a;
        if (i10 == 1) {
            intBitsToFloat = Float.intBitsToFloat((int) (j7 >> 32));
        } else if (i10 == 2) {
            intBitsToFloat = Float.intBitsToFloat((int) (j7 & 4294967295L));
        } else {
            return j7;
        }
        if (n1Var == n1.Q) {
            return (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L);
        }
        return (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object, s8.r] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object k(f1.k2 r5, float r6, j8.c r7) {
        /*
            boolean r0 = r7 instanceof f1.t1
            if (r0 == 0) goto L13
            r0 = r7
            f1.t1 r0 = (f1.t1) r0
            int r1 = r0.U
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.U = r1
            goto L18
        L13:
            f1.t1 r0 = new f1.t1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.T
            i8.a r1 = i8.a.P
            int r2 = r0.U
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            s8.r r5 = r0.S
            za.b.H(r7)
            goto L4d
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            za.b.H(r7)
            s8.r r7 = new s8.r
            r7.<init>()
            f1.u1 r2 = new f1.u1
            r4 = 0
            r2.<init>(r7, r6, r4)
            r0.S = r7
            r0.U = r3
            d1.g1 r6 = d1.g1.P
            java.lang.Object r5 = r5.d(r6, r2, r0)
            if (r5 != r1) goto L4c
            return r1
        L4c:
            r5 = r7
        L4d:
            float r5 = r5.P
            java.lang.Float r6 = new java.lang.Float
            r6.<init>(r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: f1.b3.k(f1.k2, float, j8.c):java.lang.Object");
    }
}
