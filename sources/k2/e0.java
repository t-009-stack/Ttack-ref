package k2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e0 extends w2.a0 {

    /* renamed from: h, reason: collision with root package name */
    public static final Object f5549h = new Object();

    /* renamed from: c, reason: collision with root package name */
    public long f5550c;

    /* renamed from: d, reason: collision with root package name */
    public int f5551d;
    public y0.c0 e;

    /* renamed from: f, reason: collision with root package name */
    public Object f5552f;

    /* renamed from: g, reason: collision with root package name */
    public int f5553g;

    public e0(long j7) {
        super(j7);
        y0.c0 c0Var = y0.l0.f9589a;
        s8.j.d("null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.emptyObjectIntMap>", c0Var);
        this.e = c0Var;
        this.f5552f = f5549h;
    }

    @Override // w2.a0
    public final void a(w2.a0 a0Var) {
        s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState.ResultRecord>", a0Var);
        e0 e0Var = (e0) a0Var;
        this.e = e0Var.e;
        this.f5552f = e0Var.f5552f;
        this.f5553g = e0Var.f5553g;
    }

    @Override // w2.a0
    public final w2.a0 b(long j7) {
        return new e0(j7);
    }

    public final boolean c(f0 f0Var, w2.f fVar) {
        boolean z3;
        boolean z10;
        Object obj = w2.l.f9156c;
        synchronized (obj) {
            z3 = true;
            if (this.f5550c == fVar.g()) {
                if (this.f5551d == fVar.h()) {
                    z10 = false;
                }
            }
            z10 = true;
        }
        if (this.f5552f == f5549h || (z10 && this.f5553g != d(f0Var, fVar))) {
            z3 = false;
        }
        if (z3 && z10) {
            synchronized (obj) {
                this.f5550c = fVar.g();
                this.f5551d = fVar.h();
            }
            return z3;
        }
        return z3;
    }

    public final int d(f0 f0Var, w2.f fVar) {
        y0.c0 c0Var;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        w2.a0 i16;
        synchronized (w2.l.f9156c) {
            c0Var = this.e;
        }
        int i17 = 7;
        if (c0Var.e == 0) {
            return 7;
        }
        m2.e o10 = s.o();
        Object[] objArr = o10.P;
        int i18 = o10.R;
        boolean z3 = false;
        for (int i19 = 0; i19 < i18; i19++) {
            ((q) objArr[i19]).b();
        }
        try {
            Object[] objArr2 = c0Var.f9555b;
            int[] iArr = c0Var.f9556c;
            long[] jArr = c0Var.f9554a;
            int length = jArr.length - 2;
            if (length >= 0) {
                i10 = 7;
                int i20 = 0;
                while (true) {
                    long j7 = jArr[i20];
                    if ((((~j7) << i17) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i21 = 8;
                        int i22 = 8 - ((~(i20 - length)) >>> 31);
                        int i23 = z3 ? 1 : 0;
                        while (i23 < i22) {
                            if ((255 & j7) < 128) {
                                int i24 = (i20 << 3) + i23;
                                i13 = i17;
                                w2.y yVar = (w2.y) objArr2[i24];
                                i15 = i21;
                                if (iArr[i24] != 1) {
                                    i14 = length;
                                } else {
                                    if (yVar instanceof f0) {
                                        f0 f0Var2 = (f0) yVar;
                                        i16 = f0Var2.h((e0) w2.l.i(f0Var2.S, fVar), fVar, z3, f0Var2.Q);
                                    } else {
                                        i16 = w2.l.i(yVar.a(), fVar);
                                    }
                                    i14 = length;
                                    i10 = (((i10 * 31) + System.identityHashCode(i16)) * 31) + Long.hashCode(i16.f9123a);
                                }
                            } else {
                                i13 = i17;
                                i14 = length;
                                i15 = i21;
                            }
                            j7 >>= i15;
                            i23++;
                            i17 = i13;
                            i21 = i15;
                            length = i14;
                            z3 = false;
                        }
                        i11 = i17;
                        i12 = length;
                        if (i22 != i21) {
                            break;
                        }
                    } else {
                        i11 = i17;
                        i12 = length;
                    }
                    if (i20 != i12) {
                        i20++;
                        i17 = i11;
                        length = i12;
                        z3 = false;
                    } else {
                        i17 = i10;
                        break;
                    }
                }
            }
            i10 = i17;
            Object[] objArr3 = o10.P;
            int i25 = o10.R;
            for (int i26 = 0; i26 < i25; i26++) {
                ((q) objArr3[i26]).a();
            }
            return i10;
        } catch (Throwable th) {
            Object[] objArr4 = o10.P;
            int i27 = o10.R;
            for (int i28 = 0; i28 < i27; i28++) {
                ((q) objArr4[i28]).a();
            }
            throw th;
        }
    }
}
