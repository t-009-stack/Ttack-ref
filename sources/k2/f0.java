package k2;

import com.oxprobabillity.hardtack.vb;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f0 extends w2.z implements u2 {
    public final r8.a Q;
    public final p2 R;
    public e0 S = new e0(w2.l.j().g());

    public f0(p2 p2Var, r8.a aVar) {
        this.Q = aVar;
        this.R = p2Var;
    }

    @Override // w2.y
    public final w2.a0 a() {
        return this.S;
    }

    @Override // w2.y
    public final void d(w2.a0 a0Var) {
        s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState>", a0Var);
        this.S = (e0) a0Var;
    }

    @Override // k2.u2
    public final Object getValue() {
        r8.c e = w2.l.j().e();
        if (e != null) {
            e.g(this);
        }
        w2.f j7 = w2.l.j();
        return h((e0) w2.l.i(this.S, j7), j7, true, this.Q).f5552f;
    }

    public final e0 h(e0 e0Var, w2.f fVar, boolean z3, r8.a aVar) {
        m2.e o10;
        e0 e0Var2;
        p2 p2Var;
        int i10;
        if (e0Var.c(this, fVar)) {
            if (z3) {
                o10 = s.o();
                Object[] objArr = o10.P;
                int i11 = o10.R;
                for (int i12 = 0; i12 < i11; i12++) {
                    ((q) objArr[i12]).b();
                }
                try {
                    y0.c0 c0Var = e0Var.e;
                    a8.u0 u0Var = q2.f5630a;
                    s2.e eVar = (s2.e) u0Var.m();
                    if (eVar == null) {
                        eVar = new s2.e();
                        u0Var.K(eVar);
                    }
                    int i13 = eVar.f8472a;
                    Object[] objArr2 = c0Var.f9555b;
                    int[] iArr = c0Var.f9556c;
                    long[] jArr = c0Var.f9554a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i14 = 0;
                        while (true) {
                            long j7 = jArr[i14];
                            if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i15 = 8;
                                int i16 = 8 - ((~(i14 - length)) >>> 31);
                                int i17 = 0;
                                while (i17 < i16) {
                                    if ((j7 & 255) < 128) {
                                        int i18 = (i14 << 3) + i17;
                                        w2.y yVar = (w2.y) objArr2[i18];
                                        i10 = i15;
                                        eVar.f8472a = i13 + iArr[i18];
                                        r8.c e = fVar.e();
                                        if (e != null) {
                                            e.g(yVar);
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
                    eVar.f8472a = i13;
                    Object[] objArr3 = o10.P;
                    int i19 = o10.R;
                    for (int i20 = 0; i20 < i19; i20++) {
                        ((q) objArr3[i20]).a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return e0Var;
        }
        y0.c0 c0Var2 = new y0.c0();
        a8.u0 u0Var2 = q2.f5630a;
        s2.e eVar2 = (s2.e) u0Var2.m();
        if (eVar2 == null) {
            eVar2 = new s2.e();
            u0Var2.K(eVar2);
        }
        int i21 = eVar2.f8472a;
        o10 = s.o();
        Object[] objArr4 = o10.P;
        int i22 = o10.R;
        for (int i23 = 0; i23 < i22; i23++) {
            ((q) objArr4[i23]).b();
        }
        try {
            eVar2.f8472a = i21 + 1;
            Object j9 = w2.q.j(new vb(this, eVar2, c0Var2, i21, 1), aVar);
            eVar2.f8472a = i21;
            Object[] objArr5 = o10.P;
            int i24 = o10.R;
            for (int i25 = 0; i25 < i24; i25++) {
                ((q) objArr5[i25]).a();
            }
            Object obj = w2.l.f9156c;
            synchronized (obj) {
                try {
                    w2.f j10 = w2.l.j();
                    Object obj2 = e0Var.f5552f;
                    if (obj2 != e0.f5549h && (p2Var = this.R) != null && p2Var.a(j9, obj2)) {
                        e0Var.e = c0Var2;
                        e0Var.f5553g = e0Var.d(this, j10);
                        e0Var2 = e0Var;
                    } else {
                        e0 e0Var3 = this.S;
                        synchronized (obj) {
                            w2.a0 m10 = w2.l.m(e0Var3, this);
                            m10.a(e0Var3);
                            m10.f9123a = j10.g();
                            e0Var2 = (e0) m10;
                            e0Var2.e = c0Var2;
                            e0Var2.f5553g = e0Var2.d(this, j10);
                            e0Var2.f5552f = j9;
                        }
                        return e0Var2;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            s2.e eVar3 = (s2.e) q2.f5630a.m();
            if (eVar3 != null && eVar3.f8472a == 0) {
                w2.l.j().m();
                synchronized (obj) {
                    w2.f j11 = w2.l.j();
                    e0Var2.f5550c = j11.g();
                    e0Var2.f5551d = j11.h();
                    return e0Var2;
                }
            }
            return e0Var2;
        } finally {
            Object[] objArr6 = o10.P;
            int i26 = o10.R;
            for (int i27 = 0; i27 < i26; i27++) {
                ((q) objArr6[i27]).a();
            }
        }
    }

    public final e0 i() {
        w2.f j7 = w2.l.j();
        return h((e0) w2.l.i(this.S, j7), j7, false, this.Q);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("DerivedState(value=");
        e0 e0Var = (e0) w2.l.h(this.S);
        if (e0Var.c(this, w2.l.j())) {
            str = String.valueOf(e0Var.f5552f);
        } else {
            str = "<Not calculated>";
        }
        sb2.append(str);
        sb2.append(")@");
        sb2.append(hashCode());
        return sb2.toString();
    }
}
