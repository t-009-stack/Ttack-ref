package b1;

import android.graphics.Typeface;
import com.github.luben.zstd.BuildConfig;
import f0.q0;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class e2 implements d2, z2.g {
    public Object P;
    public Object Q;
    public Object R;
    public Object S;

    public /* synthetic */ e2(Object obj, Object obj2, Object obj3, Object obj4) {
        this.P = obj;
        this.Q = obj2;
        this.R = obj3;
        this.S = obj4;
    }

    public static void b(e2 e2Var, b6.d dVar) {
        e2Var.getClass();
        s8.j.f("handler", dVar);
        if (((LinkedHashSet) e2Var.R).add(dVar)) {
            b6.g gVar = (b6.g) e2Var.Q;
            gVar.getClass();
            if (dVar.f831c == null) {
                gVar.e.addFirst(dVar);
                dVar.f831c = e2Var;
                gVar.b();
            } else {
                throw new IllegalArgumentException(("Handler '" + dVar + "' is already registered with a dispatcher").toString());
            }
        }
    }

    public void a(int i10, int i11) {
        int[] iArr = (int[]) this.Q;
        k2.o0 o0Var = (k2.o0) this.S;
        int i12 = o0Var.f5617b;
        o0Var.a(i11);
        k2.o0 o0Var2 = (k2.o0) this.R;
        o0Var2.a(-1);
        int[] iArr2 = (int[]) this.P;
        if (iArr2[i10] < 0) {
            iArr2[i10] = i12;
        } else {
            o0Var2.f5616a[iArr[i10]] = i12;
        }
        iArr[i10] = i12;
    }

    @Override // b1.a2
    public long d(s sVar, s sVar2, s sVar3) {
        int b10 = sVar.b();
        long j7 = 0;
        for (int i10 = 0; i10 < b10; i10++) {
            j7 = Math.max(j7, ((a1.p1) this.P).H(i10).d(sVar.a(i10), sVar2.a(i10), sVar3.a(i10)));
        }
        return j7;
    }

    public void e(b6.f fVar) {
        if (((LinkedHashSet) this.S).add(fVar)) {
            ((b6.g) this.Q).a(this, fVar, -1);
        }
    }

    public void f(b6.k kVar, int i10) {
        if (i10 != 1 && i10 != 0) {
            throw new IllegalArgumentException(s.y.c(i10, "Unsupported priority value: ").toString());
        }
        if (((LinkedHashSet) this.S).add(kVar)) {
            ((b6.g) this.Q).a(this, kVar, i10);
        }
    }

    public void g() {
        f0.h1 h1Var;
        f2.a.e();
        a8.u0 u0Var = (a8.u0) this.Q;
        u0Var.getClass();
        f2.a.e();
        e0.a aVar = (e0.a) u0Var.S;
        Objects.requireNonNull(aVar);
        final f0.q0 q0Var = (f0.q0) u0Var.R;
        Objects.requireNonNull(q0Var);
        final f0.q0 q0Var2 = (f0.q0) u0Var.Q;
        f0.h1 h1Var2 = aVar.f3001a;
        Objects.requireNonNull(h1Var2);
        h1Var2.a();
        f0.h1 h1Var3 = aVar.f3001a;
        Objects.requireNonNull(h1Var3);
        final int i10 = 0;
        i0.i.d(h1Var3.e).a(new Runnable() { // from class: e0.e
            @Override // java.lang.Runnable
            public final void run() {
                switch (i10) {
                    case 0:
                        q0Var.l();
                        return;
                    case BuildConfig.VERSION_CODE /* 1 */:
                        q0 q0Var3 = q0Var;
                        if (q0Var3 != null) {
                            q0Var3.l();
                            return;
                        }
                        return;
                    default:
                        q0 q0Var4 = q0Var;
                        if (q0Var4 != null) {
                            q0Var4.l();
                            return;
                        }
                        return;
                }
            }
        }, f2.g.N());
        f0.h1 h1Var4 = aVar.f3003c;
        if (h1Var4 != null) {
            h1Var4.a();
            final int i11 = 1;
            final f0.q0 q0Var3 = null;
            i0.i.d(aVar.f3003c.e).a(new Runnable() { // from class: e0.e
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i11) {
                        case 0:
                            q0Var3.l();
                            return;
                        case BuildConfig.VERSION_CODE /* 1 */:
                            q0 q0Var32 = q0Var3;
                            if (q0Var32 != null) {
                                q0Var32.l();
                                return;
                            }
                            return;
                        default:
                            q0 q0Var4 = q0Var3;
                            if (q0Var4 != null) {
                                q0Var4.l();
                                return;
                            }
                            return;
                    }
                }
            }, f2.g.N());
        }
        if (aVar.f3005f.size() > 1 && (h1Var = aVar.f3002b) != null) {
            h1Var.a();
            final int i12 = 2;
            i0.i.d(aVar.f3002b.e).a(new Runnable() { // from class: e0.e
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i12) {
                        case 0:
                            q0Var2.l();
                            return;
                        case BuildConfig.VERSION_CODE /* 1 */:
                            q0 q0Var32 = q0Var2;
                            if (q0Var32 != null) {
                                q0Var32.l();
                                return;
                            }
                            return;
                        default:
                            q0 q0Var4 = q0Var2;
                            if (q0Var4 != null) {
                                q0Var4.l();
                                return;
                            }
                            return;
                    }
                }
            }, f2.g.N());
        }
        ((e0.i) this.R).getClass();
    }

    public void h(b6.f fVar, b6.b bVar) {
        b6.g gVar = (b6.g) this.Q;
        gVar.getClass();
        if (gVar.f841g == 0) {
            b6.d c10 = gVar.c(-1);
            gVar.f840f = c10;
            gVar.f841g = -1;
            gVar.f842h = fVar;
            if (bVar != null) {
                if (c10 != null) {
                    c10.d(bVar);
                }
                g9.d0 d0Var = gVar.f836a;
                b6.i iVar = new b6.i(bVar);
                d0Var.getClass();
                d0Var.h(null, iVar);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.List, java.util.Collection, java.lang.Object] */
    public void i(r3.l lVar, boolean z3) {
        r3.a0 a0Var = (r3.a0) this.S;
        ?? r12 = lVar.f7911a;
        int size = r12.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((r3.u) r12.get(i10)).b()) {
                s(lVar);
                return;
            }
        }
        v3.u uVar = (v3.u) this.P;
        if (uVar != null) {
            r3.t.i(lVar, uVar.N(0L), new a1.f(3, this, a0Var), false);
            if (((r3.z) this.Q) == r3.z.Q) {
                if (z3) {
                    int size2 = r12.size();
                    for (int i11 = 0; i11 < size2; i11++) {
                        ((r3.u) r12.get(i11)).a();
                    }
                }
                d2.s1 s1Var = lVar.f7912b;
                if (s1Var != null) {
                    s1Var.Q = !a0Var.f7873c;
                    return;
                }
                return;
            }
            return;
        }
        throw new IllegalStateException("layoutCoordinates not set");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:27:0x004b. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0089 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public b8.j j(long r21) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b1.e2.j(long):b8.j");
    }

    public b8.j k(int i10, byte[] bArr) {
        b8.f fVar;
        long j7 = ((b8.s) this.Q).f995c;
        long j9 = 0;
        while (j9 < j7) {
            long j10 = (j9 + j7) / 2;
            synchronized (((HashMap) this.S)) {
                fVar = (b8.f) ((HashMap) this.S).get(Long.valueOf(j10));
            }
            if (fVar == null) {
                b8.j j11 = j(j10);
                fVar = new b8.f(j11.f919b, j11.f920c);
                synchronized (((HashMap) this.S)) {
                    try {
                        if (((HashMap) this.S).size() >= 8192) {
                            ((HashMap) this.S).clear();
                        }
                        ((HashMap) this.S).put(Long.valueOf(j10), fVar);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            int i11 = fVar.f900a;
            if (i11 != i10) {
                if (i11 < i10) {
                    j9 = 1 + j10;
                } else {
                    j7 = j10;
                }
            } else if (b8.d1.e(fVar.f901b, bArr) < 0) {
                j9 = 1 + j10;
            } else {
                j7 = j10;
            }
        }
        if (j9 < ((b8.s) this.Q).f995c) {
            b8.j j12 = j(j9);
            if (j12.f919b == i10 && Arrays.equals(j12.f920c, bArr)) {
                return j12;
            }
            return null;
        }
        return null;
    }

    public androidx.lifecycle.s0 m(s8.e eVar, String str) {
        androidx.lifecycle.s0 s0Var;
        boolean isInstance;
        androidx.lifecycle.s0 a10;
        s8.j.f("key", str);
        synchronized (((a4.a) this.S)) {
            try {
                s0Var = (androidx.lifecycle.s0) ((androidx.lifecycle.v0) this.P).f501a.get(str);
                Class cls = eVar.f8507a;
                s8.j.f("jClass", cls);
                Map map = s8.e.f8506b;
                s8.j.d("null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>", map);
                Integer num = (Integer) map.get(cls);
                if (num != null) {
                    isInstance = s8.w.d(num.intValue(), s0Var);
                } else {
                    if (cls.isPrimitive()) {
                        cls = f2.b.k(s8.u.a(cls));
                    }
                    isInstance = cls.isInstance(s0Var);
                }
                if (isInstance) {
                    androidx.lifecycle.u0 u0Var = (androidx.lifecycle.u0) this.Q;
                    if (u0Var instanceof androidx.lifecycle.q0) {
                        androidx.lifecycle.q0 q0Var = (androidx.lifecycle.q0) u0Var;
                        s8.j.c(s0Var);
                        androidx.lifecycle.v vVar = q0Var.S;
                        if (vVar != null) {
                            b2.s sVar = q0Var.T;
                            s8.j.c(sVar);
                            androidx.lifecycle.m0.a(s0Var, sVar, vVar);
                        }
                    }
                    s8.j.d("null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.ViewModelProviderImpl.getViewModel", s0Var);
                } else {
                    z5.c cVar = new z5.c((z5.b) this.R);
                    cVar.f10615a.put(androidx.lifecycle.m0.f481d, str);
                    androidx.lifecycle.u0 u0Var2 = (androidx.lifecycle.u0) this.Q;
                    try {
                        try {
                            a10 = u0Var2.f(eVar, cVar);
                        } catch (AbstractMethodError unused) {
                            a10 = u0Var2.a(f2.b.j(eVar));
                        }
                    } catch (AbstractMethodError unused2) {
                        a10 = u0Var2.e(f2.b.j(eVar), cVar);
                    }
                    s0Var = a10;
                    androidx.lifecycle.v0 v0Var = (androidx.lifecycle.v0) this.P;
                    s8.j.f("viewModel", s0Var);
                    androidx.lifecycle.s0 s0Var2 = (androidx.lifecycle.s0) v0Var.f501a.put(str, s0Var);
                    if (s0Var2 != null) {
                        s0Var2.a();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return s0Var;
    }

    @Override // b1.a2
    public s n(s sVar, s sVar2, s sVar3) {
        if (((s) this.S) == null) {
            this.S = sVar3.c();
        }
        s sVar4 = (s) this.S;
        if (sVar4 != null) {
            int b10 = sVar4.b();
            for (int i10 = 0; i10 < b10; i10++) {
                s sVar5 = (s) this.S;
                if (sVar5 != null) {
                    sVar5.e(((a1.p1) this.P).H(i10).e(sVar.a(i10), sVar2.a(i10), sVar3.a(i10)), i10);
                } else {
                    s8.j.k("endVelocityVector");
                    throw null;
                }
            }
            s sVar6 = (s) this.S;
            if (sVar6 != null) {
                return sVar6;
            }
            s8.j.k("endVelocityVector");
            throw null;
        }
        s8.j.k("endVelocityVector");
        throw null;
    }

    public String o(b8.j jVar) {
        b8.g gVar;
        s8.j.f("entry", jVar);
        b8.d1 d1Var = jVar.e;
        if (d1Var instanceof b8.g) {
            gVar = (b8.g) d1Var;
        } else {
            gVar = null;
        }
        if (gVar == null) {
            return null;
        }
        return (String) d8.o.k0((ArrayList) this.R, gVar.f905b);
    }

    public b8.j p(b8.j jVar) {
        for (int i10 = 0; i10 < 32; i10++) {
            b8.d1 d1Var = jVar.e;
            if (d1Var instanceof b8.g) {
                return jVar;
            }
            if (!(d1Var instanceof b8.h)) {
                if (d1Var instanceof b8.i) {
                    long j7 = ((b8.i) d1Var).f917b;
                    if (j7 < ((b8.s) this.Q).f995c && j7 != jVar.f918a) {
                        jVar = j(j7);
                    } else {
                        return null;
                    }
                } else {
                    throw new RuntimeException();
                }
            } else {
                return null;
            }
        }
        return null;
    }

    @Override // b1.a2
    public s q(long j7, s sVar, s sVar2, s sVar3) {
        if (((s) this.Q) == null) {
            this.Q = sVar.c();
        }
        s sVar4 = (s) this.Q;
        if (sVar4 != null) {
            int b10 = sVar4.b();
            for (int i10 = 0; i10 < b10; i10++) {
                s sVar5 = (s) this.Q;
                if (sVar5 != null) {
                    sVar5.e(((a1.p1) this.P).H(i10).b(j7, sVar.a(i10), sVar2.a(i10), sVar3.a(i10)), i10);
                } else {
                    s8.j.k("valueVector");
                    throw null;
                }
            }
            s sVar6 = (s) this.Q;
            if (sVar6 != null) {
                return sVar6;
            }
            s8.j.k("valueVector");
            throw null;
        }
        s8.j.k("valueVector");
        throw null;
    }

    @Override // b1.a2
    public s r(long j7, s sVar, s sVar2, s sVar3) {
        if (((s) this.R) == null) {
            this.R = sVar3.c();
        }
        s sVar4 = (s) this.R;
        if (sVar4 != null) {
            int b10 = sVar4.b();
            for (int i10 = 0; i10 < b10; i10++) {
                s sVar5 = (s) this.R;
                if (sVar5 != null) {
                    sVar5.e(((a1.p1) this.P).H(i10).c(j7, sVar.a(i10), sVar2.a(i10), sVar3.a(i10)), i10);
                } else {
                    s8.j.k("velocityVector");
                    throw null;
                }
            }
            s sVar6 = (s) this.R;
            if (sVar6 != null) {
                return sVar6;
            }
            s8.j.k("velocityVector");
            throw null;
        }
        s8.j.k("velocityVector");
        throw null;
    }

    public void s(r3.l lVar) {
        if (((r3.z) this.Q) == r3.z.Q) {
            v3.u uVar = (v3.u) this.P;
            if (uVar != null) {
                r3.t.i(lVar, uVar.N(0L), new a1.h(14, (r3.a0) this.S), true);
            } else {
                throw new IllegalStateException("layoutCoordinates not set");
            }
        }
        this.Q = r3.z.R;
    }

    public e2(androidx.lifecycle.v0 v0Var, androidx.lifecycle.u0 u0Var, z5.b bVar) {
        s8.j.f("defaultExtras", bVar);
        this.P = v0Var;
        this.Q = u0Var;
        this.R = bVar;
        this.S = new a4.a(1);
    }

    public e2() {
        int[] iArr = new int[1024];
        for (int i10 = 0; i10 < 1024; i10++) {
            iArr[i10] = -1;
        }
        this.P = iArr;
        int[] iArr2 = new int[1024];
        for (int i11 = 0; i11 < 1024; i11++) {
            iArr2[i11] = -1;
        }
        this.Q = iArr2;
        this.R = new k2.o0(1024, 2);
        this.S = new k2.o0(1024, 2);
    }

    public e2(f0.j0 j0Var, x.a aVar, s.j0 j0Var2, b2.s sVar) {
        s8.j.f("cameraRepository", j0Var);
        s8.j.f("cameraCoordinator", aVar);
        s8.j.f("useCaseConfigFactory", j0Var2);
        s8.j.f("streamSpecsCalculator", sVar);
        this.P = j0Var;
        this.Q = aVar;
        this.R = j0Var2;
        this.S = sVar;
    }

    public e2(Typeface typeface, v5.b bVar) {
        int i10;
        int i11;
        int i12;
        int i13;
        this.S = typeface;
        this.P = bVar;
        this.R = new u5.r(1024);
        int a10 = bVar.a(6);
        if (a10 != 0) {
            int i14 = a10 + bVar.P;
            i10 = ((ByteBuffer) bVar.S).getInt(((ByteBuffer) bVar.S).getInt(i14) + i14);
        } else {
            i10 = 0;
        }
        this.Q = new char[i10 * 2];
        int a11 = bVar.a(6);
        if (a11 != 0) {
            int i15 = a11 + bVar.P;
            i11 = ((ByteBuffer) bVar.S).getInt(((ByteBuffer) bVar.S).getInt(i15) + i15);
        } else {
            i11 = 0;
        }
        for (int i16 = 0; i16 < i11; i16++) {
            u5.s sVar = new u5.s(this, i16);
            v5.a b10 = sVar.b();
            int a12 = b10.a(4);
            Character.toChars(a12 != 0 ? ((ByteBuffer) b10.S).getInt(a12 + b10.P) : 0, (char[]) this.Q, i16 * 2);
            v5.a b11 = sVar.b();
            int a13 = b11.a(16);
            if (a13 != 0) {
                int i17 = a13 + b11.P;
                i12 = ((ByteBuffer) b11.S).getInt(((ByteBuffer) b11.S).getInt(i17) + i17);
            } else {
                i12 = 0;
            }
            f2.c.d("invalid metadata codepoint length", i12 > 0);
            u5.r rVar = (u5.r) this.R;
            v5.a b12 = sVar.b();
            int a14 = b12.a(16);
            if (a14 != 0) {
                int i18 = a14 + b12.P;
                i13 = ((ByteBuffer) b12.S).getInt(((ByteBuffer) b12.S).getInt(i18) + i18);
            } else {
                i13 = 0;
            }
            rVar.a(sVar, 0, i13 - 1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0048, code lost:
    
        if (r0.length != r7) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004c, code lost:
    
        if (r7 >= 1048576) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0059, code lost:
    
        throw new b8.a1("MIME type list", (java.lang.Exception) null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public e2(b8.m r7) {
        /*
            r6 = this;
            r6.<init>()
            r6.P = r7
            b8.s r0 = new b8.s
            r0.<init>(r7)
            r6.Q = r0
            r7 = 4096(0x1000, float:5.74E-42)
        Le:
            java.lang.Object r0 = r6.P
            b8.m r0 = (b8.m) r0
            java.lang.Object r1 = r6.Q
            b8.s r1 = (b8.s) r1
            long r1 = r1.f999h
            byte[] r0 = r0.e(r1, r7)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2 = 0
        L22:
            int r3 = r0.length
            r4 = r2
        L24:
            if (r4 >= r3) goto L2e
            r5 = r0[r4]
            if (r5 != 0) goto L2b
            goto L2f
        L2b:
            int r4 = r4 + 1
            goto L24
        L2e:
            r4 = -1
        L2f:
            if (r4 < 0) goto L47
            if (r4 != r2) goto L3d
            r6.R = r1
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            r6.S = r7
            return
        L3d:
            java.lang.String r2 = b8.d1.g(r0, r2, r4)
            r1.add(r2)
            int r2 = r4 + 1
            goto L22
        L47:
            int r0 = r0.length
            if (r0 != r7) goto L51
            r0 = 1048576(0x100000, float:1.469368E-39)
            if (r7 >= r0) goto L51
            int r7 = r7 * 4
            goto Le
        L51:
            b8.a1 r6 = new b8.a1
            java.lang.String r7 = "MIME type list"
            r0 = 0
            r6.<init>(r7, r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: b1.e2.<init>(b8.m):void");
    }

    public e2(a1.p1 p1Var) {
        this.P = p1Var;
    }

    public e2(c0 c0Var) {
        this(new a1.p1(5, c0Var));
    }
}
