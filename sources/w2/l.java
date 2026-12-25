package w2;

import a8.u0;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import y0.i0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    public static final v2.d f9154a = new v2.d(3);

    /* renamed from: b, reason: collision with root package name */
    public static final u0 f9155b = new u0(24, (byte) 0);

    /* renamed from: c, reason: collision with root package name */
    public static final Object f9156c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public static j f9157d;
    public static long e;

    /* renamed from: f, reason: collision with root package name */
    public static final na.a f9158f;

    /* renamed from: g, reason: collision with root package name */
    public static final d2.h f9159g;

    /* renamed from: h, reason: collision with root package name */
    public static Object f9160h;

    /* renamed from: i, reason: collision with root package name */
    public static Object f9161i;

    /* renamed from: j, reason: collision with root package name */
    public static final a f9162j;

    /* renamed from: k, reason: collision with root package name */
    public static final s2.a f9163k;

    /* JADX WARN: Type inference failed for: r0v9, types: [java.util.concurrent.atomic.AtomicInteger, s2.a] */
    /* JADX WARN: Type inference failed for: r1v2, types: [w2.f, w2.a, w2.b] */
    /* JADX WARN: Type inference failed for: r2v2, types: [na.a, java.lang.Object] */
    static {
        j jVar = j.T;
        f9157d = jVar;
        long j7 = 1;
        e = j7 + j7;
        ?? obj = new Object();
        obj.f6917c = new long[16];
        obj.f6918d = new int[16];
        int[] iArr = new int[16];
        int i10 = 0;
        while (i10 < 16) {
            int i11 = i10 + 1;
            iArr[i10] = i11;
            i10 = i11;
        }
        obj.e = iArr;
        f9158f = obj;
        d2.h hVar = new d2.h(8);
        hVar.f2681c = new int[16];
        hVar.f2682d = new s2.m[16];
        f9159g = hVar;
        d8.v vVar = d8.v.P;
        f9160h = vVar;
        f9161i = vVar;
        long j9 = e;
        e = j7 + j9;
        ?? bVar = new b(j9, jVar, null, new v2.d(2));
        f9157d = f9157d.e(bVar.f9149b);
        f9162j = bVar;
        f9163k = new AtomicInteger(0);
    }

    public static final void a() {
        e(f9154a);
    }

    public static final HashMap b(long j7, b bVar, j jVar) {
        long[] jArr;
        j jVar2;
        long[] jArr2;
        j jVar3;
        int i10;
        int i11;
        a0 s10;
        i0 x10 = bVar.x();
        if (x10 != null) {
            long g5 = bVar.g();
            j d10 = bVar.d().e(g5).d(bVar.f9130j);
            Object[] objArr = x10.f9577b;
            long[] jArr3 = x10.f9576a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i12 = 0;
                HashMap hashMap = null;
                while (true) {
                    long j9 = jArr3[i12];
                    if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i13 = 8;
                        int i14 = 8 - ((~(i12 - length)) >>> 31);
                        int i15 = 0;
                        while (i15 < i14) {
                            if ((j9 & 255) < 128) {
                                y yVar = (y) objArr[(i12 << 3) + i15];
                                a0 a10 = yVar.a();
                                jArr2 = jArr3;
                                i10 = i13;
                                i11 = i15;
                                a0 s11 = s(a10, j7, jVar);
                                if (s11 != null && (s10 = s(a10, g5, d10)) != null && !s11.equals(s10)) {
                                    jVar3 = d10;
                                    a0 s12 = s(a10, g5, bVar.d());
                                    if (s12 != null) {
                                        a0 c10 = yVar.c(s10, s11, s12);
                                        if (c10 == null) {
                                            return null;
                                        }
                                        if (hashMap == null) {
                                            hashMap = new HashMap();
                                        }
                                        hashMap.put(s11, c10);
                                        hashMap = hashMap;
                                    } else {
                                        r();
                                        throw null;
                                    }
                                } else {
                                    jVar3 = d10;
                                }
                            } else {
                                jArr2 = jArr3;
                                jVar3 = d10;
                                i10 = i13;
                                i11 = i15;
                            }
                            j9 >>= i10;
                            i15 = i11 + 1;
                            i13 = i10;
                            jArr3 = jArr2;
                            d10 = jVar3;
                        }
                        jArr = jArr3;
                        jVar2 = d10;
                        if (i14 != i13) {
                            return hashMap;
                        }
                    } else {
                        jArr = jArr3;
                        jVar2 = d10;
                    }
                    if (i12 != length) {
                        i12++;
                        jArr3 = jArr;
                        d10 = jVar2;
                    } else {
                        return hashMap;
                    }
                }
            }
        }
        return null;
    }

    public static final void c(f fVar) {
        b bVar;
        Object obj;
        long j7;
        if (!f9157d.c(fVar.g())) {
            StringBuilder sb2 = new StringBuilder("Snapshot is not open: snapshotId=");
            sb2.append(fVar.g());
            sb2.append(", disposed=");
            sb2.append(fVar.f9150c);
            sb2.append(", applied=");
            if (fVar instanceof b) {
                bVar = (b) fVar;
            } else {
                bVar = null;
            }
            if (bVar != null) {
                obj = Boolean.valueOf(bVar.f9133m);
            } else {
                obj = "read-only";
            }
            sb2.append(obj);
            sb2.append(", lowestPin=");
            synchronized (f9156c) {
                na.a aVar = f9158f;
                if (aVar.f6915a > 0) {
                    j7 = ((long[]) aVar.f6917c)[0];
                } else {
                    j7 = -1;
                }
            }
            sb2.append(j7);
            throw new IllegalStateException(sb2.toString().toString());
        }
    }

    public static final j d(j jVar, long j7, long j9) {
        while (s8.j.h(j7, j9) < 0) {
            jVar = jVar.e(j7);
            j7++;
        }
        return jVar;
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List, java.util.Collection, java.lang.Object] */
    public static final Object e(r8.c cVar) {
        i0 i0Var;
        Object v10;
        a aVar = f9162j;
        synchronized (f9156c) {
            try {
                i0Var = aVar.f9128h;
                if (i0Var != null) {
                    f9163k.addAndGet(1);
                }
                v10 = v(aVar, cVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i0Var != null) {
            try {
                ?? r4 = f9160h;
                int size = r4.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((r8.e) r4.get(i10)).e(new m2.h(i0Var), aVar);
                }
            } finally {
                f9163k.addAndGet(-1);
            }
        }
        synchronized (f9156c) {
            f();
            if (i0Var != null) {
                Object[] objArr = i0Var.f9577b;
                long[] jArr = i0Var.f9576a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i11 = 0;
                    while (true) {
                        long j7 = jArr[i11];
                        if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i12 = 8 - ((~(i11 - length)) >>> 31);
                            for (int i13 = 0; i13 < i12; i13++) {
                                if ((255 & j7) < 128) {
                                    q((y) objArr[(i11 << 3) + i13]);
                                }
                                j7 >>= 8;
                            }
                            if (i12 != 8) {
                                break;
                            }
                        }
                        if (i11 == length) {
                            break;
                        }
                        i11++;
                    }
                }
            }
        }
        return v10;
    }

    public static final void f() {
        d2.h hVar = f9159g;
        int i10 = hVar.f2680b;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            Object obj = null;
            if (i11 >= i10) {
                break;
            }
            s2.m mVar = ((s2.m[]) hVar.f2682d)[i11];
            if (mVar != null) {
                obj = mVar.get();
            }
            if (obj != null && p((y) obj)) {
                if (i12 != i11) {
                    ((s2.m[]) hVar.f2682d)[i12] = mVar;
                    int[] iArr = (int[]) hVar.f2681c;
                    iArr[i12] = iArr[i11];
                }
                i12++;
            }
            i11++;
        }
        for (int i13 = i12; i13 < i10; i13++) {
            ((s2.m[]) hVar.f2682d)[i13] = null;
            ((int[]) hVar.f2681c)[i13] = 0;
        }
        if (i12 != i10) {
            hVar.f2680b = i12;
        }
    }

    public static final f g(f fVar, r8.c cVar, boolean z3) {
        b bVar;
        boolean z10 = fVar instanceof b;
        if (!z10 && fVar != null) {
            return new d0(fVar, cVar, false, z3);
        }
        if (z10) {
            bVar = (b) fVar;
        } else {
            bVar = null;
        }
        return new c0(bVar, cVar, null, false, z3);
    }

    public static final a0 h(a0 a0Var) {
        a0 s10;
        f j7 = j();
        a0 s11 = s(a0Var, j7.g(), j7.d());
        if (s11 == null) {
            synchronized (f9156c) {
                f j9 = j();
                s10 = s(a0Var, j9.g(), j9.d());
            }
            if (s10 != null) {
                return s10;
            }
            r();
            throw null;
        }
        return s11;
    }

    public static final a0 i(a0 a0Var, f fVar) {
        a0 s10;
        a0 s11 = s(a0Var, fVar.g(), fVar.d());
        if (s11 == null) {
            synchronized (f9156c) {
                s10 = s(a0Var, fVar.g(), fVar.d());
            }
            if (s10 != null) {
                return s10;
            }
            r();
            throw null;
        }
        return s11;
    }

    public static final f j() {
        f fVar = (f) f9155b.m();
        if (fVar == null) {
            return f9162j;
        }
        return fVar;
    }

    public static final r8.c k(r8.c cVar, r8.c cVar2, boolean z3) {
        if (!z3) {
            cVar2 = null;
        }
        if (cVar != null && cVar2 != null && cVar != cVar2) {
            return new k(cVar, cVar2, 0);
        }
        if (cVar == null) {
            return cVar2;
        }
        return cVar;
    }

    public static final r8.c l(r8.c cVar, r8.c cVar2) {
        if (cVar != null && cVar2 != null && cVar != cVar2) {
            return new k(cVar, cVar2, 1);
        }
        if (cVar == null) {
            return cVar2;
        }
        return cVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0043, code lost:
    
        r3 = r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final w2.a0 m(w2.a0 r10, w2.y r11) {
        /*
            w2.a0 r0 = r11.a()
            long r1 = w2.l.e
            na.a r3 = w2.l.f9158f
            int r4 = r3.f6915a
            if (r4 <= 0) goto L13
            java.lang.Object r1 = r3.f6917c
            long[] r1 = (long[]) r1
            r2 = 0
            r1 = r1[r2]
        L13:
            r3 = 1
            long r3 = (long) r3
            long r1 = r1 - r3
            r3 = 0
            r4 = r3
        L18:
            if (r0 == 0) goto L4a
            long r5 = r0.f9123a
            r7 = 0
            int r9 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r9 != 0) goto L23
            goto L43
        L23:
            int r7 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r7 == 0) goto L47
            int r7 = s8.j.h(r5, r1)
            if (r7 > 0) goto L47
            w2.j r7 = w2.j.T
            boolean r5 = r7.c(r5)
            if (r5 != 0) goto L47
            if (r4 != 0) goto L39
            r4 = r0
            goto L47
        L39:
            long r1 = r0.f9123a
            long r5 = r4.f9123a
            int r1 = s8.j.h(r1, r5)
            if (r1 >= 0) goto L45
        L43:
            r3 = r0
            goto L4a
        L45:
            r3 = r4
            goto L4a
        L47:
            w2.a0 r0 = r0.f9124b
            goto L18
        L4a:
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r3 == 0) goto L54
            r3.f9123a = r0
            return r3
        L54:
            w2.a0 r10 = r10.b(r0)
            w2.a0 r0 = r11.a()
            r10.f9124b = r0
            r11.d(r10)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: w2.l.m(w2.a0, w2.y):w2.a0");
    }

    public static final void n(f fVar, y yVar) {
        fVar.t(fVar.h() + 1);
        r8.c i10 = fVar.i();
        if (i10 != null) {
            i10.g(yVar);
        }
    }

    public static final a0 o(a0 a0Var, z zVar, f fVar, a0 a0Var2) {
        a0 m10;
        if (fVar.f()) {
            fVar.n(zVar);
        }
        long g5 = fVar.g();
        if (a0Var2.f9123a == g5) {
            return a0Var2;
        }
        synchronized (f9156c) {
            m10 = m(a0Var, zVar);
        }
        m10.f9123a = g5;
        if (a0Var2.f9123a != 1) {
            fVar.n(zVar);
        }
        return m10;
    }

    public static final boolean p(y yVar) {
        a0 a0Var;
        long j7 = e;
        na.a aVar = f9158f;
        if (aVar.f6915a > 0) {
            j7 = ((long[]) aVar.f6917c)[0];
        }
        a0 a0Var2 = null;
        a0 a0Var3 = null;
        int i10 = 0;
        for (a0 a10 = yVar.a(); a10 != null; a10 = a10.f9124b) {
            long j9 = a10.f9123a;
            if (j9 != 0) {
                if (s8.j.h(j9, j7) < 0) {
                    if (a0Var2 == null) {
                        i10++;
                        a0Var2 = a10;
                    } else {
                        if (s8.j.h(a10.f9123a, a0Var2.f9123a) < 0) {
                            a0Var = a0Var2;
                            a0Var2 = a10;
                        } else {
                            a0Var = a10;
                        }
                        if (a0Var3 == null) {
                            a0Var3 = yVar.a();
                            a0 a0Var4 = a0Var3;
                            while (true) {
                                if (a0Var3 != null) {
                                    if (s8.j.h(a0Var3.f9123a, j7) >= 0) {
                                        break;
                                    }
                                    if (s8.j.h(a0Var4.f9123a, a0Var3.f9123a) < 0) {
                                        a0Var4 = a0Var3;
                                    }
                                    a0Var3 = a0Var3.f9124b;
                                } else {
                                    a0Var3 = a0Var4;
                                    break;
                                }
                            }
                        }
                        a0Var2.f9123a = 0L;
                        a0Var2.a(a0Var3);
                        a0Var2 = a0Var;
                    }
                } else {
                    i10++;
                }
            }
        }
        if (i10 <= 1) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void q(y yVar) {
        Object obj;
        Object obj2;
        Object obj3;
        if (p(yVar)) {
            d2.h hVar = f9159g;
            int i10 = hVar.f2680b;
            int identityHashCode = System.identityHashCode(yVar);
            int i11 = -1;
            if (i10 > 0) {
                int i12 = hVar.f2680b - 1;
                int i13 = 0;
                while (true) {
                    if (i13 <= i12) {
                        int i14 = (i13 + i12) >>> 1;
                        int i15 = ((int[]) hVar.f2681c)[i14];
                        if (i15 < identityHashCode) {
                            i13 = i14 + 1;
                        } else if (i15 > identityHashCode) {
                            i12 = i14 - 1;
                        } else {
                            s2.m mVar = ((s2.m[]) hVar.f2682d)[i14];
                            if (mVar != null) {
                                obj = mVar.get();
                            } else {
                                obj = null;
                            }
                            if (yVar != obj) {
                                for (int i16 = i14 - 1; -1 < i16 && ((int[]) hVar.f2681c)[i16] == identityHashCode; i16--) {
                                    s2.m mVar2 = ((s2.m[]) hVar.f2682d)[i16];
                                    if (mVar2 != null) {
                                        obj3 = mVar2.get();
                                    } else {
                                        obj3 = null;
                                    }
                                    if (obj3 == yVar) {
                                        i11 = i16;
                                        break;
                                    }
                                }
                                i14++;
                                int i17 = hVar.f2680b;
                                while (true) {
                                    if (i14 < i17) {
                                        if (((int[]) hVar.f2681c)[i14] != identityHashCode) {
                                            i11 = -(i14 + 1);
                                            break;
                                        }
                                        s2.m mVar3 = ((s2.m[]) hVar.f2682d)[i14];
                                        if (mVar3 != null) {
                                            obj2 = mVar3.get();
                                        } else {
                                            obj2 = null;
                                        }
                                        if (obj2 == yVar) {
                                            break;
                                        } else {
                                            i14++;
                                        }
                                    } else {
                                        i11 = -(hVar.f2680b + 1);
                                        break;
                                    }
                                }
                            }
                            i11 = i14;
                        }
                    } else {
                        i11 = -(i13 + 1);
                        break;
                    }
                }
                if (i11 >= 0) {
                    return;
                }
            }
            int i18 = -(i11 + 1);
            s2.m[] mVarArr = (s2.m[]) hVar.f2682d;
            int length = mVarArr.length;
            if (i10 == length) {
                int i19 = length * 2;
                s2.m[] mVarArr2 = new s2.m[i19];
                int[] iArr = new int[i19];
                int i20 = i18 + 1;
                System.arraycopy(mVarArr, i18, mVarArr2, i20, i10 - i18);
                System.arraycopy((s2.m[]) hVar.f2682d, 0, mVarArr2, 0, i18);
                d8.l.S(i20, i18, i10, (int[]) hVar.f2681c, iArr);
                d8.l.W(0, i18, 6, (int[]) hVar.f2681c, iArr);
                hVar.f2682d = mVarArr2;
                hVar.f2681c = iArr;
            } else {
                int i21 = i18 + 1;
                System.arraycopy(mVarArr, i18, mVarArr, i21, i10 - i18);
                int[] iArr2 = (int[]) hVar.f2681c;
                d8.l.S(i21, i18, i10, iArr2, iArr2);
            }
            ((s2.m[]) hVar.f2682d)[i18] = new WeakReference(yVar);
            ((int[]) hVar.f2681c)[i18] = identityHashCode;
            hVar.f2680b++;
        }
    }

    public static final void r() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
    }

    public static final a0 s(a0 a0Var, long j7, j jVar) {
        a0 a0Var2 = null;
        while (a0Var != null) {
            long j9 = a0Var.f9123a;
            if (j9 != 0 && s8.j.h(j9, j7) <= 0 && !jVar.c(j9) && (a0Var2 == null || s8.j.h(a0Var2.f9123a, a0Var.f9123a) < 0)) {
                a0Var2 = a0Var;
            }
            a0Var = a0Var.f9124b;
        }
        if (a0Var2 == null) {
            return null;
        }
        return a0Var2;
    }

    public static final a0 t(a0 a0Var, y yVar) {
        a0 s10;
        f j7 = j();
        r8.c e10 = j7.e();
        if (e10 != null) {
            e10.g(yVar);
        }
        a0 s11 = s(a0Var, j7.g(), j7.d());
        if (s11 == null) {
            synchronized (f9156c) {
                f j9 = j();
                a0 a10 = yVar.a();
                s8.j.d("null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.readable", a10);
                s10 = s(a10, j9.g(), j9.d());
                if (s10 == null) {
                    r();
                    throw null;
                }
            }
            return s10;
        }
        return s11;
    }

    public static final void u(int i10) {
        na.a aVar = f9158f;
        int i11 = ((int[]) aVar.e)[i10];
        aVar.g(i11, aVar.f6915a - 1);
        aVar.f6915a--;
        long[] jArr = (long[]) aVar.f6917c;
        long j7 = jArr[i11];
        int i12 = i11;
        while (i12 > 0) {
            int i13 = ((i12 + 1) >> 1) - 1;
            if (s8.j.h(jArr[i13], j7) <= 0) {
                break;
            }
            aVar.g(i13, i12);
            i12 = i13;
        }
        long[] jArr2 = (long[]) aVar.f6917c;
        int i14 = aVar.f6915a >> 1;
        while (i11 < i14) {
            int i15 = (i11 + 1) << 1;
            int i16 = i15 - 1;
            if (i15 < aVar.f6915a && s8.j.h(jArr2[i15], jArr2[i16]) < 0) {
                if (s8.j.h(jArr2[i15], jArr2[i11]) >= 0) {
                    break;
                }
                aVar.g(i15, i11);
                i11 = i15;
            } else {
                if (s8.j.h(jArr2[i16], jArr2[i11]) >= 0) {
                    break;
                }
                aVar.g(i16, i11);
                i11 = i16;
            }
        }
        ((int[]) aVar.e)[i10] = aVar.f6916b;
        aVar.f6916b = i10;
    }

    public static final Object v(a aVar, r8.c cVar) {
        long j7 = aVar.f9149b;
        Object g5 = cVar.g(f9157d.b(j7));
        long j9 = e;
        e = 1 + j9;
        j b10 = f9157d.b(j7);
        f9157d = b10;
        aVar.f9149b = j9;
        aVar.f9148a = b10;
        aVar.f9127g = 0;
        aVar.f9128h = null;
        aVar.o();
        f9157d = f9157d.e(j9);
        return g5;
    }

    public static final a0 w(a0 a0Var, y yVar, f fVar) {
        a0 s10;
        if (fVar.f()) {
            fVar.n(yVar);
        }
        long g5 = fVar.g();
        a0 s11 = s(a0Var, g5, fVar.d());
        if (s11 != null) {
            if (s11.f9123a == fVar.g()) {
                return s11;
            }
            synchronized (f9156c) {
                s10 = s(yVar.a(), g5, fVar.d());
                if (s10 != null) {
                    if (s10.f9123a != g5) {
                        a0 m10 = m(s10, yVar);
                        m10.a(s10);
                        m10.f9123a = fVar.g();
                        s10 = m10;
                    }
                } else {
                    r();
                    throw null;
                }
            }
            if (s11.f9123a != 1) {
                fVar.n(yVar);
            }
            return s10;
        }
        r();
        throw null;
    }
}
