package k2;

import android.os.Trace;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class z implements v {
    public final w P;
    public final x3.b2 Q;
    public final AtomicReference R = new AtomicReference(null);
    public final Object S = new Object();
    public final y0.k0 T;
    public final g2 U;
    public final y0.h0 V;
    public final y0.i0 W;
    public final y0.i0 X;
    public final y0.h0 Y;
    public final l2.a Z;

    /* renamed from: a0, reason: collision with root package name */
    public final l2.a f5718a0;

    /* renamed from: b0, reason: collision with root package name */
    public final y0.h0 f5719b0;

    /* renamed from: c0, reason: collision with root package name */
    public y0.h0 f5720c0;

    /* renamed from: d0, reason: collision with root package name */
    public boolean f5721d0;

    /* renamed from: e0, reason: collision with root package name */
    public b1.z f5722e0;

    /* renamed from: f0, reason: collision with root package name */
    public l1 f5723f0;

    /* renamed from: g0, reason: collision with root package name */
    public z f5724g0;

    /* renamed from: h0, reason: collision with root package name */
    public int f5725h0;

    /* renamed from: i0, reason: collision with root package name */
    public final h3.c f5726i0;

    /* renamed from: j0, reason: collision with root package name */
    public final s2.j f5727j0;

    /* renamed from: k0, reason: collision with root package name */
    public final r f5728k0;

    /* renamed from: l0, reason: collision with root package name */
    public int f5729l0;

    public z(w wVar, x3.b2 b2Var) {
        this.P = wVar;
        this.Q = b2Var;
        y0.k0 k0Var = new y0.k0(new y0.i0());
        this.T = k0Var;
        g2 g2Var = new g2();
        if (wVar.d()) {
            g2Var.Z = new y0.w();
        }
        if (wVar.f()) {
            g2Var.b();
        }
        this.U = g2Var;
        this.V = f2.e.o();
        this.W = new y0.i0();
        this.X = new y0.i0();
        this.Y = f2.e.o();
        l2.a aVar = new l2.a();
        this.Z = aVar;
        l2.a aVar2 = new l2.a();
        this.f5718a0 = aVar2;
        this.f5719b0 = f2.e.o();
        this.f5720c0 = f2.e.o();
        h3.c cVar = new h3.c(4, wVar);
        this.f5726i0 = cVar;
        this.f5727j0 = new s2.j();
        r rVar = new r(b2Var, wVar, g2Var, k0Var, aVar, aVar2, cVar, this);
        wVar.p(rVar);
        this.f5728k0 = rVar;
    }

    public final void A(Object obj) {
        synchronized (this.S) {
            try {
                v(obj);
                Object g5 = this.Y.g(obj);
                if (g5 != null) {
                    if (g5 instanceof y0.i0) {
                        y0.i0 i0Var = (y0.i0) g5;
                        Object[] objArr = i0Var.f9577b;
                        long[] jArr = i0Var.f9576a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i10 = 0;
                            while (true) {
                                long j7 = jArr[i10];
                                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                                    for (int i12 = 0; i12 < i11; i12++) {
                                        if ((255 & j7) < 128) {
                                            v((f0) objArr[(i10 << 3) + i12]);
                                        }
                                        j7 >>= 8;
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
                    } else {
                        v((f0) g5);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void B(r8.e eVar) {
        boolean i10 = i();
        q();
        w wVar = this.P;
        if (i10) {
            r rVar = this.f5728k0;
            rVar.f5656z = 0;
            rVar.f5655y = true;
            wVar.a(this, eVar);
            rVar.v();
            return;
        }
        wVar.a(this, eVar);
    }

    public final void a() {
        this.R.set(null);
        this.Z.f6107h.V();
        this.f5718a0.f6107h.V();
        y0.k0 k0Var = this.T;
        if (!k0Var.P.g()) {
            s2.j jVar = this.f5727j0;
            try {
                jVar.h(k0Var, this.f5728k0.D());
                jVar.b();
            } finally {
                jVar.a();
            }
        }
    }

    public final void b(Object obj, boolean z3) {
        Object g5 = this.V.g(obj);
        if (g5 != null) {
            boolean z10 = g5 instanceof y0.i0;
            y0.i0 i0Var = this.W;
            y0.i0 i0Var2 = this.X;
            y0.h0 h0Var = this.f5719b0;
            if (z10) {
                y0.i0 i0Var3 = (y0.i0) g5;
                Object[] objArr = i0Var3.f9577b;
                long[] jArr = i0Var3.f9576a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i10 = 0;
                    while (true) {
                        long j7 = jArr[i10];
                        if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i11 = 8 - ((~(i10 - length)) >>> 31);
                            for (int i12 = 0; i12 < i11; i12++) {
                                if ((255 & j7) < 128) {
                                    t1 t1Var = (t1) objArr[(i10 << 3) + i12];
                                    if (!f2.e.M(h0Var, obj, t1Var) && t1Var.c(obj) != q0.P) {
                                        if (t1Var.f5681g != null && !z3) {
                                            i0Var2.a(t1Var);
                                        } else {
                                            i0Var.a(t1Var);
                                        }
                                    }
                                }
                                j7 >>= 8;
                            }
                            if (i11 != 8) {
                                return;
                            }
                        }
                        if (i10 != length) {
                            i10++;
                        } else {
                            return;
                        }
                    }
                }
            } else {
                t1 t1Var2 = (t1) g5;
                if (!f2.e.M(h0Var, obj, t1Var2) && t1Var2.c(obj) != q0.P) {
                    if (t1Var2.f5681g != null && !z3) {
                        i0Var2.a(t1Var2);
                    } else {
                        i0Var.a(t1Var2);
                    }
                }
            }
        }
    }

    public final void c(Set set, boolean z3) {
        long j7;
        long j9;
        long j10;
        char c10;
        long[] jArr;
        boolean z10;
        long[] jArr2;
        long j11;
        boolean c11;
        boolean z11;
        long[] jArr3;
        long j12;
        long[] jArr4;
        long[] jArr5;
        int i10;
        long j13;
        boolean z12;
        int i11;
        long j14;
        long[] jArr6;
        long[] jArr7;
        char c12;
        long j15;
        int i12;
        int i13;
        long[] jArr8;
        boolean z13 = set instanceof m2.h;
        y0.h0 h0Var = this.Y;
        Object obj = null;
        int i14 = 8;
        if (z13) {
            y0.i0 i0Var = ((m2.h) set).P;
            Object[] objArr = i0Var.f9577b;
            long[] jArr9 = i0Var.f9576a;
            int length = jArr9.length - 2;
            if (length >= 0) {
                int i15 = 0;
                j7 = 128;
                j9 = 255;
                while (true) {
                    long j16 = jArr9[i15];
                    char c13 = 7;
                    j10 = -9187201950435737472L;
                    if ((((~j16) << 7) & j16 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i16 = 8 - ((~(i15 - length)) >>> 31);
                        int i17 = 0;
                        while (i17 < i16) {
                            if ((j16 & 255) < 128) {
                                Object obj2 = objArr[(i15 << 3) + i17];
                                c12 = c13;
                                if (obj2 instanceof t1) {
                                    ((t1) obj2).c(obj);
                                } else {
                                    b(obj2, z3);
                                    Object g5 = h0Var.g(obj2);
                                    if (g5 != null) {
                                        if (g5 instanceof y0.i0) {
                                            y0.i0 i0Var2 = (y0.i0) g5;
                                            Object[] objArr2 = i0Var2.f9577b;
                                            long[] jArr10 = i0Var2.f9576a;
                                            int length2 = jArr10.length - 2;
                                            if (length2 >= 0) {
                                                int i18 = i14;
                                                i12 = length;
                                                int i19 = 0;
                                                while (true) {
                                                    long j17 = jArr10[i19];
                                                    j15 = j16;
                                                    long[] jArr11 = jArr10;
                                                    if ((((~j17) << c12) & j17 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i20 = 8 - ((~(i19 - length2)) >>> 31);
                                                        int i21 = 0;
                                                        while (i21 < i20) {
                                                            if ((j17 & 255) < 128) {
                                                                jArr8 = jArr9;
                                                                b((f0) objArr2[(i19 << 3) + i21], z3);
                                                            } else {
                                                                jArr8 = jArr9;
                                                            }
                                                            j17 >>= i18;
                                                            i21++;
                                                            jArr9 = jArr8;
                                                        }
                                                        jArr7 = jArr9;
                                                        if (i20 != i18) {
                                                            break;
                                                        }
                                                    } else {
                                                        jArr7 = jArr9;
                                                    }
                                                    if (i19 == length2) {
                                                        break;
                                                    }
                                                    i19++;
                                                    jArr10 = jArr11;
                                                    j16 = j15;
                                                    jArr9 = jArr7;
                                                    i18 = 8;
                                                }
                                            }
                                        } else {
                                            jArr7 = jArr9;
                                            j15 = j16;
                                            i12 = length;
                                            b((f0) g5, z3);
                                        }
                                        i13 = 8;
                                    }
                                }
                                jArr7 = jArr9;
                                j15 = j16;
                                i12 = length;
                                i13 = 8;
                            } else {
                                jArr7 = jArr9;
                                c12 = c13;
                                j15 = j16;
                                i12 = length;
                                i13 = i14;
                            }
                            j16 = j15 >> i13;
                            i17++;
                            length = i12;
                            i14 = i13;
                            c13 = c12;
                            jArr9 = jArr7;
                            obj = null;
                        }
                        jArr6 = jArr9;
                        c10 = c13;
                        int i22 = length;
                        if (i16 != i14) {
                            break;
                        } else {
                            length = i22;
                        }
                    } else {
                        jArr6 = jArr9;
                        c10 = 7;
                    }
                    if (i15 == length) {
                        break;
                    }
                    i15++;
                    jArr9 = jArr6;
                    obj = null;
                    i14 = 8;
                }
            } else {
                j7 = 128;
                j9 = 255;
                j10 = -9187201950435737472L;
                c10 = 7;
            }
        } else {
            j7 = 128;
            j9 = 255;
            j10 = -9187201950435737472L;
            c10 = 7;
            for (Object obj3 : set) {
                if (obj3 instanceof t1) {
                    ((t1) obj3).c(null);
                } else {
                    b(obj3, z3);
                    Object g10 = h0Var.g(obj3);
                    if (g10 != null) {
                        if (g10 instanceof y0.i0) {
                            y0.i0 i0Var3 = (y0.i0) g10;
                            Object[] objArr3 = i0Var3.f9577b;
                            long[] jArr12 = i0Var3.f9576a;
                            int length3 = jArr12.length - 2;
                            if (length3 >= 0) {
                                int i23 = 0;
                                while (true) {
                                    long j18 = jArr12[i23];
                                    if ((((~j18) << 7) & j18 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i24 = 8 - ((~(i23 - length3)) >>> 31);
                                        for (int i25 = 0; i25 < i24; i25++) {
                                            if ((j18 & 255) < 128) {
                                                b((f0) objArr3[(i23 << 3) + i25], z3);
                                            }
                                            j18 >>= 8;
                                        }
                                        if (i24 != 8) {
                                            break;
                                        }
                                    }
                                    if (i23 != length3) {
                                        i23++;
                                    }
                                }
                            }
                        } else {
                            b((f0) g10, z3);
                        }
                    }
                }
            }
        }
        y0.h0 h0Var2 = this.V;
        y0.i0 i0Var4 = this.W;
        if (z3) {
            y0.i0 i0Var5 = this.X;
            if (i0Var5.h()) {
                long[] jArr13 = h0Var2.f9570a;
                int length4 = jArr13.length - 2;
                if (length4 >= 0) {
                    int i26 = 0;
                    while (true) {
                        long j19 = jArr13[i26];
                        if ((((~j19) << c10) & j19 & j10) != j10) {
                            int i27 = 8 - ((~(i26 - length4)) >>> 31);
                            int i28 = 0;
                            while (i28 < i27) {
                                if ((j19 & j9) < j7) {
                                    int i29 = (i26 << 3) + i28;
                                    Object obj4 = h0Var2.f9571b[i29];
                                    Object obj5 = h0Var2.f9572c[i29];
                                    if (obj5 instanceof y0.i0) {
                                        y0.i0 i0Var6 = (y0.i0) obj5;
                                        Object[] objArr4 = i0Var6.f9577b;
                                        long[] jArr14 = i0Var6.f9576a;
                                        int length5 = jArr14.length - 2;
                                        if (length5 >= 0) {
                                            j13 = j19;
                                            int i30 = 0;
                                            while (true) {
                                                long j20 = jArr14[i30];
                                                jArr5 = jArr13;
                                                i10 = length4;
                                                if ((((~j20) << c10) & j20 & j10) != j10) {
                                                    int i31 = 8 - ((~(i30 - length5)) >>> 31);
                                                    for (int i32 = 0; i32 < i31; i32 = i11 + 1) {
                                                        if ((j20 & j9) < j7) {
                                                            i11 = i32;
                                                            int i33 = (i30 << 3) + i11;
                                                            j14 = j20;
                                                            t1 t1Var = (t1) objArr4[i33];
                                                            if (i0Var5.c(t1Var) || i0Var4.c(t1Var)) {
                                                                i0Var6.m(i33);
                                                            }
                                                        } else {
                                                            i11 = i32;
                                                            j14 = j20;
                                                        }
                                                        j20 = j14 >> 8;
                                                    }
                                                    if (i31 != 8) {
                                                        break;
                                                    }
                                                }
                                                if (i30 == length5) {
                                                    break;
                                                }
                                                i30++;
                                                length4 = i10;
                                                jArr13 = jArr5;
                                            }
                                        } else {
                                            jArr5 = jArr13;
                                            i10 = length4;
                                            j13 = j19;
                                        }
                                        z12 = i0Var6.g();
                                    } else {
                                        jArr5 = jArr13;
                                        i10 = length4;
                                        j13 = j19;
                                        s8.j.d("null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap", obj5);
                                        t1 t1Var2 = (t1) obj5;
                                        if (!i0Var5.c(t1Var2) && !i0Var4.c(t1Var2)) {
                                            z12 = false;
                                        } else {
                                            z12 = true;
                                        }
                                    }
                                    if (z12) {
                                        h0Var2.l(i29);
                                    }
                                } else {
                                    jArr5 = jArr13;
                                    i10 = length4;
                                    j13 = j19;
                                }
                                j19 = j13 >> 8;
                                i28++;
                                length4 = i10;
                                jArr13 = jArr5;
                            }
                            jArr4 = jArr13;
                            int i34 = length4;
                            if (i27 != 8) {
                                break;
                            } else {
                                length4 = i34;
                            }
                        } else {
                            jArr4 = jArr13;
                        }
                        if (i26 == length4) {
                            break;
                        }
                        i26++;
                        jArr13 = jArr4;
                    }
                }
                i0Var5.b();
                h();
                return;
            }
        }
        if (i0Var4.h()) {
            long[] jArr15 = h0Var2.f9570a;
            int length6 = jArr15.length - 2;
            if (length6 >= 0) {
                int i35 = 0;
                while (true) {
                    long j21 = jArr15[i35];
                    if ((((~j21) << c10) & j21 & j10) != j10) {
                        int i36 = 8 - ((~(i35 - length6)) >>> 31);
                        int i37 = 0;
                        while (i37 < i36) {
                            if ((j21 & j9) < j7) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (z10) {
                                int i38 = (i35 << 3) + i37;
                                Object obj6 = h0Var2.f9571b[i38];
                                Object obj7 = h0Var2.f9572c[i38];
                                if (obj7 instanceof y0.i0) {
                                    y0.i0 i0Var7 = (y0.i0) obj7;
                                    Object[] objArr5 = i0Var7.f9577b;
                                    long[] jArr16 = i0Var7.f9576a;
                                    int length7 = jArr16.length - 2;
                                    if (length7 >= 0) {
                                        j11 = j21;
                                        int i39 = 0;
                                        while (true) {
                                            long j22 = jArr16[i39];
                                            Object[] objArr6 = objArr5;
                                            long[] jArr17 = jArr16;
                                            if ((((~j22) << c10) & j22 & j10) != j10) {
                                                int i40 = 8 - ((~(i39 - length7)) >>> 31);
                                                int i41 = 0;
                                                while (i41 < i40) {
                                                    if ((j22 & j9) < j7) {
                                                        z11 = true;
                                                    } else {
                                                        z11 = false;
                                                    }
                                                    if (z11) {
                                                        jArr3 = jArr15;
                                                        int i42 = (i39 << 3) + i41;
                                                        j12 = j22;
                                                        if (i0Var4.c((t1) objArr6[i42])) {
                                                            i0Var7.m(i42);
                                                        }
                                                    } else {
                                                        jArr3 = jArr15;
                                                        j12 = j22;
                                                    }
                                                    i41++;
                                                    jArr15 = jArr3;
                                                    j22 = j12 >> 8;
                                                }
                                                jArr2 = jArr15;
                                                if (i40 != 8) {
                                                    break;
                                                }
                                            } else {
                                                jArr2 = jArr15;
                                            }
                                            if (i39 == length7) {
                                                break;
                                            }
                                            i39++;
                                            objArr5 = objArr6;
                                            jArr16 = jArr17;
                                            jArr15 = jArr2;
                                        }
                                    } else {
                                        jArr2 = jArr15;
                                        j11 = j21;
                                    }
                                    c11 = i0Var7.g();
                                } else {
                                    jArr2 = jArr15;
                                    j11 = j21;
                                    s8.j.d("null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap", obj7);
                                    c11 = i0Var4.c((t1) obj7);
                                }
                                if (c11) {
                                    h0Var2.l(i38);
                                }
                            } else {
                                jArr2 = jArr15;
                                j11 = j21;
                            }
                            i37++;
                            j21 = j11 >> 8;
                            jArr15 = jArr2;
                        }
                        jArr = jArr15;
                        if (i36 != 8) {
                            break;
                        }
                    } else {
                        jArr = jArr15;
                    }
                    if (i35 == length6) {
                        break;
                    }
                    i35++;
                    jArr15 = jArr;
                }
            }
            h();
            i0Var4.b();
        }
    }

    public final void d() {
        synchronized (this.S) {
            try {
                e(this.Z);
                o();
            } catch (Throwable th) {
                try {
                    if (!this.T.P.g()) {
                        s2.j jVar = this.f5727j0;
                        try {
                            jVar.h(this.T, this.f5728k0.D());
                            jVar.b();
                            jVar.a();
                        } catch (Throwable th2) {
                            jVar.a();
                            throw th2;
                        }
                    }
                    throw th;
                } catch (Throwable th3) {
                    a();
                    throw th3;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008a A[Catch: all -> 0x003e, TRY_LEAVE, TryCatch #9 {all -> 0x003e, blocks: (B:3:0x0013, B:5:0x0035, B:7:0x0039, B:11:0x0047, B:12:0x004b, B:16:0x0056, B:29:0x007d, B:31:0x008a, B:148:0x0043), top: B:2:0x0013 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(l2.a r34) {
        /*
            Method dump skipped, instructions count: 487
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.z.e(l2.a):void");
    }

    public final void f() {
        synchronized (this.S) {
            try {
                if (this.f5718a0.f6107h.Y()) {
                    e(this.f5718a0);
                }
            } catch (Throwable th) {
                try {
                    if (!this.T.P.g()) {
                        s2.j jVar = this.f5727j0;
                        try {
                            jVar.h(this.T, this.f5728k0.D());
                            jVar.b();
                            jVar.a();
                        } catch (Throwable th2) {
                            jVar.a();
                            throw th2;
                        }
                    }
                    throw th;
                } catch (Throwable th3) {
                    a();
                    throw th3;
                }
            }
        }
    }

    public final void g() {
        s2.j jVar;
        synchronized (this.S) {
            try {
                this.f5728k0.f5652v = null;
                if (!this.T.P.g()) {
                    jVar = this.f5727j0;
                    try {
                        jVar.h(this.T, this.f5728k0.D());
                        jVar.b();
                        jVar.a();
                    } finally {
                    }
                }
            } catch (Throwable th) {
                try {
                    if (!this.T.P.g()) {
                        jVar = this.f5727j0;
                        try {
                            jVar.h(this.T, this.f5728k0.D());
                            jVar.b();
                            jVar.a();
                        } finally {
                        }
                    }
                    throw th;
                } catch (Throwable th2) {
                    a();
                    throw th2;
                }
            }
        }
    }

    public final void h() {
        char c10;
        long j7;
        long j9;
        long j10;
        boolean z3;
        boolean z10;
        long[] jArr;
        long[] jArr2;
        int i10;
        long j11;
        char c11;
        long j12;
        long j13;
        int i11;
        boolean z11;
        int i12;
        long j14;
        y0.h0 h0Var = this.Y;
        long[] jArr3 = h0Var.f9570a;
        int length = jArr3.length - 2;
        char c12 = 7;
        long j15 = -9187201950435737472L;
        int i13 = 8;
        if (length >= 0) {
            int i14 = 0;
            long j16 = 128;
            while (true) {
                long j17 = jArr3[i14];
                j9 = 255;
                if ((((~j17) << c12) & j17 & j15) != j15) {
                    int i15 = 8 - ((~(i14 - length)) >>> 31);
                    int i16 = 0;
                    while (i16 < i15) {
                        if ((j17 & 255) < j16) {
                            c11 = c12;
                            int i17 = (i14 << 3) + i16;
                            j12 = j15;
                            Object obj = h0Var.f9571b[i17];
                            Object obj2 = h0Var.f9572c[i17];
                            boolean z12 = obj2 instanceof y0.i0;
                            y0.h0 h0Var2 = this.V;
                            if (z12) {
                                y0.i0 i0Var = (y0.i0) obj2;
                                Object[] objArr = i0Var.f9577b;
                                long[] jArr4 = i0Var.f9576a;
                                j13 = j16;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    j11 = j17;
                                    int i18 = i13;
                                    int i19 = 0;
                                    while (true) {
                                        long j18 = jArr4[i19];
                                        jArr2 = jArr3;
                                        i10 = length;
                                        if ((((~j18) << c11) & j18 & j12) != j12) {
                                            int i20 = 8 - ((~(i19 - length2)) >>> 31);
                                            int i21 = 0;
                                            while (i21 < i20) {
                                                if ((j18 & 255) < j13) {
                                                    i12 = i21;
                                                    int i22 = (i19 << 3) + i12;
                                                    j14 = j18;
                                                    if (!h0Var2.c((f0) objArr[i22])) {
                                                        i0Var.m(i22);
                                                    }
                                                } else {
                                                    i12 = i21;
                                                    j14 = j18;
                                                }
                                                j18 = j14 >> i18;
                                                i21 = i12 + 1;
                                            }
                                            if (i20 != i18) {
                                                break;
                                            }
                                        }
                                        if (i19 == length2) {
                                            break;
                                        }
                                        i19++;
                                        jArr3 = jArr2;
                                        length = i10;
                                        i18 = 8;
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    i10 = length;
                                    j11 = j17;
                                }
                                z11 = i0Var.g();
                            } else {
                                jArr2 = jArr3;
                                i10 = length;
                                j11 = j17;
                                j13 = j16;
                                s8.j.d("null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap", obj2);
                                if (!h0Var2.c((f0) obj2)) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                            }
                            if (z11) {
                                h0Var.l(i17);
                            }
                            i11 = 8;
                        } else {
                            jArr2 = jArr3;
                            i10 = length;
                            j11 = j17;
                            c11 = c12;
                            j12 = j15;
                            j13 = j16;
                            i11 = i13;
                        }
                        j17 = j11 >> i11;
                        i16++;
                        i13 = i11;
                        c12 = c11;
                        j15 = j12;
                        j16 = j13;
                        jArr3 = jArr2;
                        length = i10;
                    }
                    jArr = jArr3;
                    int i23 = length;
                    c10 = c12;
                    j7 = j15;
                    j10 = j16;
                    if (i15 != i13) {
                        break;
                    } else {
                        length = i23;
                    }
                } else {
                    jArr = jArr3;
                    c10 = c12;
                    j7 = j15;
                    j10 = j16;
                }
                if (i14 == length) {
                    break;
                }
                i14++;
                c12 = c10;
                j15 = j7;
                j16 = j10;
                jArr3 = jArr;
                i13 = 8;
            }
        } else {
            c10 = 7;
            j7 = -9187201950435737472L;
            j9 = 255;
            j10 = 128;
        }
        y0.i0 i0Var2 = this.X;
        if (i0Var2.h()) {
            Object[] objArr2 = i0Var2.f9577b;
            long[] jArr5 = i0Var2.f9576a;
            int length3 = jArr5.length - 2;
            if (length3 >= 0) {
                int i24 = 0;
                while (true) {
                    long j19 = jArr5[i24];
                    if ((((~j19) << c10) & j19 & j7) != j7) {
                        int i25 = 8 - ((~(i24 - length3)) >>> 31);
                        for (int i26 = 0; i26 < i25; i26++) {
                            if ((j19 & j9) < j10) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (z3) {
                                int i27 = (i24 << 3) + i26;
                                if (((t1) objArr2[i27]).f5681g != null) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (!z10) {
                                    i0Var2.m(i27);
                                }
                            }
                            j19 >>= 8;
                        }
                        if (i25 != 8) {
                            return;
                        }
                    }
                    if (i24 != length3) {
                        i24++;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public final boolean i() {
        boolean z3;
        synchronized (this.S) {
            z3 = true;
            if (this.f5729l0 != 1) {
                z3 = false;
            }
            if (z3) {
                this.f5729l0 = 0;
            }
        }
        return z3;
    }

    public final void j(r8.e eVar) {
        try {
            synchronized (this.S) {
                n();
                y0.h0 h0Var = this.f5720c0;
                this.f5720c0 = f2.e.o();
                try {
                    r rVar = this.f5728k0;
                    b1.z zVar = this.f5722e0;
                    if (!rVar.e.f6107h.X()) {
                        u.a("Expected applyChanges() to have been called");
                    }
                    rVar.P = zVar;
                    try {
                        rVar.o(h0Var, eVar);
                    } finally {
                        rVar.P = null;
                    }
                } catch (Throwable th) {
                    this.f5720c0 = h0Var;
                    throw th;
                }
            }
        } catch (Throwable th2) {
            try {
                if (!this.T.P.g()) {
                    s2.j jVar = this.f5727j0;
                    try {
                        jVar.h(this.T, this.f5728k0.D());
                        jVar.b();
                        jVar.a();
                    } catch (Throwable th3) {
                        jVar.a();
                        throw th3;
                    }
                }
                throw th2;
            } catch (Throwable th4) {
                a();
                throw th4;
            }
        }
    }

    public final l1 k(boolean z3, r8.e eVar) {
        if (this.f5723f0 != null) {
            p1.b("A pausable composition is in progress");
        }
        l1 l1Var = new l1(this, this.P, this.f5728k0, this.T, eVar, z3, this.Q, this.S);
        this.f5723f0 = l1Var;
        return l1Var;
    }

    public final void l() {
        boolean z3;
        s2.j jVar;
        synchronized (this.S) {
            try {
                if (this.f5723f0 != null) {
                    p1.b("Deactivate is not supported while pausable composition is in progress");
                }
                if (this.U.Q > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                try {
                    try {
                        if (!z3) {
                            if (!this.T.P.g()) {
                            }
                            this.V.a();
                            this.Y.a();
                            this.f5720c0.a();
                            this.Z.f6107h.V();
                            this.f5718a0.f6107h.V();
                            r rVar = this.f5728k0;
                            rVar.E.clear();
                            rVar.f5649s.clear();
                            rVar.e.f6107h.V();
                            rVar.f5652v = null;
                            this.f5729l0 = 1;
                        }
                        jVar.h(this.T, this.f5728k0.D());
                        if (z3) {
                            j2 d10 = this.U.d();
                            try {
                                d10.n(d10.f5586t, new a8.t(29, this.f5727j0, d10));
                                d10.e(true);
                                this.Q.h();
                                jVar.c();
                            } catch (Throwable th) {
                                d10.e(false);
                                throw th;
                            }
                        }
                        jVar.b();
                        jVar.a();
                        this.V.a();
                        this.Y.a();
                        this.f5720c0.a();
                        this.Z.f6107h.V();
                        this.f5718a0.f6107h.V();
                        r rVar2 = this.f5728k0;
                        rVar2.E.clear();
                        rVar2.f5649s.clear();
                        rVar2.e.f6107h.V();
                        rVar2.f5652v = null;
                        this.f5729l0 = 1;
                    } catch (Throwable th2) {
                        jVar.a();
                        throw th2;
                    }
                    jVar = this.f5727j0;
                } finally {
                    Trace.endSection();
                }
                Trace.beginSection("Compose:deactivate");
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final void m() {
        boolean z3;
        synchronized (this.S) {
            try {
                if (this.f5728k0.F) {
                    p1.b("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
                }
                if (this.f5729l0 != 3) {
                    this.f5729l0 = 3;
                    l2.a aVar = this.f5728k0.L;
                    if (aVar != null) {
                        e(aVar);
                    }
                    if (this.U.Q > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3 || !this.T.P.g()) {
                        s2.j jVar = this.f5727j0;
                        try {
                            jVar.h(this.T, this.f5728k0.D());
                            if (z3) {
                                j2 d10 = this.U.d();
                                try {
                                    d10.n(d10.f5586t, new t(0, this.f5727j0));
                                    d10.H();
                                    d10.e(true);
                                    this.Q.c();
                                    this.Q.h();
                                    jVar.c();
                                } catch (Throwable th) {
                                    d10.e(false);
                                    throw th;
                                }
                            }
                            jVar.b();
                            jVar.a();
                        } catch (Throwable th2) {
                            jVar.a();
                            throw th2;
                        }
                    }
                    r rVar = this.f5728k0;
                    rVar.getClass();
                    Trace.beginSection("Compose:Composer.dispose");
                    try {
                        rVar.f5633b.u(rVar);
                        rVar.E.clear();
                        rVar.f5649s.clear();
                        rVar.e.f6107h.V();
                        rVar.f5652v = null;
                        rVar.f5632a.c();
                        Trace.endSection();
                    } catch (Throwable th3) {
                        Trace.endSection();
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        this.P.v(this);
    }

    public final void n() {
        Object obj = s.f5661b;
        AtomicReference atomicReference = this.R;
        Object andSet = atomicReference.getAndSet(obj);
        if (andSet != null) {
            if (!andSet.equals(obj)) {
                if (andSet instanceof Set) {
                    c((Set) andSet, true);
                    return;
                }
                if (andSet instanceof Object[]) {
                    for (Set set : (Set[]) andSet) {
                        c(set, true);
                    }
                    return;
                }
                u.b("corrupt pendingModifications drain: " + atomicReference);
                throw new RuntimeException();
            }
            u.b("pending composition has not been applied");
            throw new RuntimeException();
        }
    }

    public final void o() {
        AtomicReference atomicReference = this.R;
        Object andSet = atomicReference.getAndSet(null);
        if (!s8.j.b(andSet, s.f5661b)) {
            if (andSet instanceof Set) {
                c((Set) andSet, false);
                return;
            }
            if (andSet instanceof Object[]) {
                for (Set set : (Set[]) andSet) {
                    c(set, false);
                }
                return;
            }
            if (andSet == null) {
                if (this.f5723f0 == null) {
                    u.a("calling recordModificationsOf and applyChanges concurrently is not supported");
                }
            } else {
                u.b("corrupt pendingModifications drain: " + atomicReference);
                throw new RuntimeException();
            }
        }
    }

    public final void p() {
        d8.x xVar = d8.x.P;
        AtomicReference atomicReference = this.R;
        Object andSet = atomicReference.getAndSet(xVar);
        if (!s8.j.b(andSet, s.f5661b) && andSet != null) {
            if (andSet instanceof Set) {
                c((Set) andSet, false);
                return;
            }
            if (andSet instanceof Object[]) {
                for (Set set : (Set[]) andSet) {
                    c(set, false);
                }
                return;
            }
            u.b("corrupt pendingModifications drain: " + atomicReference);
            throw new RuntimeException();
        }
    }

    public final void q() {
        String str;
        int i10 = this.f5729l0;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        str = BuildConfig.FLAVOR;
                    } else {
                        str = "The composition is disposed";
                    }
                } else {
                    str = "A previous pausable composition for this composition was cancelled. This composition must be disposed.";
                }
            } else {
                str = "The composition should be activated before setting content.";
            }
            p1.b(str);
        }
        if (this.f5723f0 == null) {
            return;
        }
        p1.b("A pausable composition is in progress");
    }

    public final void r(ArrayList arrayList) {
        y0.k0 k0Var = this.T;
        r rVar = this.f5728k0;
        if (arrayList.size() <= 0) {
            try {
                rVar.getClass();
                try {
                    rVar.G(arrayList);
                    rVar.j();
                    return;
                } catch (Throwable th) {
                    rVar.a();
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    if (!k0Var.P.g()) {
                        s2.j jVar = this.f5727j0;
                        try {
                            jVar.h(k0Var, rVar.D());
                            jVar.b();
                            jVar.a();
                        } catch (Throwable th3) {
                            jVar.a();
                            throw th3;
                        }
                    }
                    throw th2;
                } catch (Throwable th4) {
                    a();
                    throw th4;
                }
            }
        }
        ((y0) ((c8.j) arrayList.get(0)).P).getClass();
        throw null;
    }

    public final q0 s(t1 t1Var, Object obj) {
        z zVar;
        int i10 = t1Var.f5677b;
        if ((i10 & 2) != 0) {
            t1Var.f5677b = i10 | 4;
        }
        a aVar = t1Var.f5678c;
        if (aVar != null && aVar.a()) {
            if (!this.U.e(aVar)) {
                synchronized (this.S) {
                    zVar = this.f5724g0;
                }
                if (zVar != null) {
                    r rVar = zVar.f5728k0;
                    if (rVar.F && rVar.h0(t1Var, obj)) {
                        return q0.S;
                    }
                }
                return q0.P;
            }
            if (t1Var.f5679d != null) {
                q0 u10 = u(t1Var, aVar, obj);
                if (u10 != q0.P) {
                    this.f5726i0.i();
                }
                return u10;
            }
            return q0.P;
        }
        return q0.P;
    }

    public final void t() {
        t1 t1Var;
        z zVar;
        synchronized (this.S) {
            try {
                for (Object obj : this.U.R) {
                    if (obj instanceof t1) {
                        t1Var = (t1) obj;
                    } else {
                        t1Var = null;
                    }
                    if (t1Var != null && (zVar = t1Var.f5676a) != null) {
                        zVar.s(t1Var, null);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final q0 u(t1 t1Var, a aVar, Object obj) {
        boolean z3;
        int i10;
        synchronized (this.S) {
            try {
                z zVar = this.f5724g0;
                z zVar2 = null;
                if (zVar != null) {
                    g2 g2Var = this.U;
                    int i11 = this.f5725h0;
                    if (g2Var.V) {
                        u.a("Writer is active");
                    }
                    if (i11 < 0 || i11 >= g2Var.Q) {
                        u.a("Invalid group index");
                    }
                    if (g2Var.e(aVar)) {
                        int i12 = g2Var.P[(i11 * 5) + 3] + i11;
                        int i13 = aVar.f5535a;
                        if (i11 <= i13 && i13 < i12) {
                            zVar2 = zVar;
                        }
                    }
                    zVar = null;
                    zVar2 = zVar;
                }
                if (zVar2 == null) {
                    r rVar = this.f5728k0;
                    if (rVar.F && rVar.h0(t1Var, obj)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        return q0.S;
                    }
                    if (obj == null) {
                        this.f5720c0.m(t1Var, f.U);
                    } else if (!(obj instanceof f0)) {
                        this.f5720c0.m(t1Var, f.U);
                    } else {
                        Object g5 = this.f5720c0.g(t1Var);
                        if (g5 != null) {
                            if (g5 instanceof y0.i0) {
                                y0.i0 i0Var = (y0.i0) g5;
                                Object[] objArr = i0Var.f9577b;
                                long[] jArr = i0Var.f9576a;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    int i14 = 0;
                                    loop0: while (true) {
                                        long j7 = jArr[i14];
                                        if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i15 = 8;
                                            int i16 = 8 - ((~(i14 - length)) >>> 31);
                                            int i17 = 0;
                                            while (i17 < i16) {
                                                if ((j7 & 255) < 128) {
                                                    i10 = i15;
                                                    if (objArr[(i14 << 3) + i17] == f.U) {
                                                        break loop0;
                                                    }
                                                } else {
                                                    i10 = i15;
                                                }
                                                j7 >>= i10;
                                                i17++;
                                                i15 = i10;
                                            }
                                            if (i16 != i15) {
                                                break;
                                            }
                                        }
                                        if (i14 == length) {
                                            break;
                                        }
                                        i14++;
                                    }
                                }
                            } else if (g5 == f.U) {
                            }
                        }
                        f2.e.g(this.f5720c0, t1Var, obj);
                    }
                }
                if (zVar2 != null) {
                    return zVar2.u(t1Var, aVar, obj);
                }
                this.P.l(this);
                if (this.f5728k0.F) {
                    return q0.R;
                }
                return q0.Q;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void v(Object obj) {
        Object g5 = this.V.g(obj);
        if (g5 != null) {
            boolean z3 = g5 instanceof y0.i0;
            y0.h0 h0Var = this.f5719b0;
            if (z3) {
                y0.i0 i0Var = (y0.i0) g5;
                Object[] objArr = i0Var.f9577b;
                long[] jArr = i0Var.f9576a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i10 = 0;
                    while (true) {
                        long j7 = jArr[i10];
                        if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i11 = 8 - ((~(i10 - length)) >>> 31);
                            for (int i12 = 0; i12 < i11; i12++) {
                                if ((255 & j7) < 128) {
                                    t1 t1Var = (t1) objArr[(i10 << 3) + i12];
                                    if (t1Var.c(obj) == q0.S) {
                                        f2.e.g(h0Var, obj, t1Var);
                                    }
                                }
                                j7 >>= 8;
                            }
                            if (i11 != 8) {
                                return;
                            }
                        }
                        if (i10 != length) {
                            i10++;
                        } else {
                            return;
                        }
                    }
                }
            } else {
                t1 t1Var2 = (t1) g5;
                if (t1Var2.c(obj) == q0.S) {
                    f2.e.g(h0Var, obj, t1Var2);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0052, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean w(java.util.Set r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            boolean r2 = r1 instanceof m2.h
            y0.h0 r3 = r0.Y
            y0.h0 r0 = r0.V
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L5e
            m2.h r1 = (m2.h) r1
            y0.i0 r1 = r1.P
            java.lang.Object[] r2 = r1.f9577b
            long[] r1 = r1.f9576a
            int r6 = r1.length
            int r6 = r6 + (-2)
            if (r6 < 0) goto L7b
            r7 = r4
        L1c:
            r8 = r1[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L59
            int r10 = r7 - r6
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r4
        L36:
            if (r12 >= r10) goto L57
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L53
            int r13 = r7 << 3
            int r13 = r13 + r12
            r13 = r2[r13]
            boolean r14 = r0.c(r13)
            if (r14 != 0) goto L52
            boolean r13 = r3.c(r13)
            if (r13 == 0) goto L53
        L52:
            return r5
        L53:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L36
        L57:
            if (r10 != r11) goto L7b
        L59:
            if (r7 == r6) goto L7b
            int r7 = r7 + 1
            goto L1c
        L5e:
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L64:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L7b
            java.lang.Object r2 = r1.next()
            boolean r6 = r0.c(r2)
            if (r6 != 0) goto L7a
            boolean r2 = r3.c(r2)
            if (r2 == 0) goto L64
        L7a:
            return r5
        L7b:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.z.w(java.util.Set):boolean");
    }

    public final boolean x() {
        synchronized (this.S) {
            l1 l1Var = this.f5723f0;
            boolean z3 = false;
            if (l1Var != null && (l1Var.f5601h.get() != m1.T || l1Var.f5602i != s2.i.b())) {
                AtomicReference atomicReference = l1Var.f5601h;
                m1 m1Var = m1.U;
                m1 m1Var2 = m1.S;
                while (!atomicReference.compareAndSet(m1Var, m1Var2) && atomicReference.get() == m1Var) {
                }
                l1Var.f5605l.P.a(9);
                return false;
            }
            n();
            try {
                y0.h0 h0Var = this.f5720c0;
                this.f5720c0 = f2.e.o();
                try {
                    r rVar = this.f5728k0;
                    b1.z zVar = this.f5722e0;
                    l2.l0 l0Var = rVar.e.f6107h;
                    if (!l0Var.X()) {
                        u.a("Expected applyChanges() to have been called");
                    }
                    if (h0Var.e > 0 || !rVar.f5649s.isEmpty()) {
                        rVar.P = zVar;
                        try {
                            rVar.o(h0Var, null);
                            rVar.P = null;
                            z3 = l0Var.Y();
                        } catch (Throwable th) {
                            rVar.P = null;
                            throw th;
                        }
                    }
                    if (!z3) {
                        o();
                    }
                    return z3;
                } catch (Throwable th2) {
                    this.f5720c0 = h0Var;
                    throw th2;
                }
            } catch (Throwable th3) {
                try {
                    if (!this.T.P.g()) {
                        s2.j jVar = this.f5727j0;
                        try {
                            jVar.h(this.T, this.f5728k0.D());
                            jVar.b();
                            jVar.a();
                        } catch (Throwable th4) {
                            jVar.a();
                            throw th4;
                        }
                    }
                    throw th3;
                } catch (Throwable th5) {
                    a();
                    throw th5;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.util.Set[]] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Object[]] */
    public final void y(m2.h hVar) {
        m2.h hVar2;
        while (true) {
            Object obj = this.R.get();
            if (obj != null && !obj.equals(s.f5661b)) {
                if (obj instanceof Set) {
                    hVar2 = new Set[]{obj, hVar};
                } else if (obj instanceof Object[]) {
                    Set[] setArr = (Set[]) obj;
                    int length = setArr.length;
                    ?? copyOf = Arrays.copyOf(setArr, length + 1);
                    copyOf[length] = hVar;
                    hVar2 = copyOf;
                } else {
                    throw new IllegalStateException(("corrupt pendingModifications: " + this.R).toString());
                }
            } else {
                hVar2 = hVar;
            }
            AtomicReference atomicReference = this.R;
            while (!atomicReference.compareAndSet(obj, hVar2)) {
                if (atomicReference.get() != obj) {
                    break;
                }
            }
            if (obj == null) {
                synchronized (this.S) {
                    o();
                }
                return;
            }
            return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void z(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 217
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.z.z(java.lang.Object):void");
    }
}
