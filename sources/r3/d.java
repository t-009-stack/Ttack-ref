package r3;

import d2.s1;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final v3.u f7879a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f7880b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f7881c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f7882d;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public final y0.d0 f7883f = new y0.d0();

    /* renamed from: g, reason: collision with root package name */
    public final k f7884g = new k();

    /* renamed from: h, reason: collision with root package name */
    public final y0.a0 f7885h = new y0.a0(10);

    public d(v3.u uVar) {
        this.f7879a = uVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8 */
    public final void a(long j7, List list, boolean z3) {
        y0.a0 a0Var;
        long[] jArr;
        long[] jArr2;
        int i10;
        j jVar;
        j jVar2;
        int size = list.size();
        k kVar = this.f7884g;
        k kVar2 = kVar;
        boolean z10 = true;
        int i11 = 0;
        while (true) {
            a0Var = this.f7885h;
            if (i11 >= size) {
                break;
            }
            y2.q qVar = (y2.q) list.get(i11);
            if (qVar.f9666c0) {
                qVar.f9665b0 = new c3.b(3, this, qVar);
                if (z10) {
                    m2.e eVar = kVar2.f7909a;
                    ?? r14 = eVar.P;
                    int i12 = eVar.R;
                    int i13 = 0;
                    while (true) {
                        if (i13 < i12) {
                            jVar2 = r14[i13];
                            if (s8.j.b(((j) jVar2).f7902c, qVar)) {
                                break;
                            } else {
                                i13++;
                            }
                        } else {
                            jVar2 = 0;
                            break;
                        }
                    }
                    jVar = jVar2;
                    if (jVar != null) {
                        jVar.f7907i = true;
                        jVar.f7903d.a(j7);
                        if (z3) {
                            Object e = a0Var.e(j7);
                            if (e == null) {
                                e = new y0.d0();
                                a0Var.h(j7, e);
                            }
                            ((y0.d0) e).a(jVar);
                        }
                        kVar2 = jVar;
                    } else {
                        z10 = false;
                    }
                }
                jVar = new j(qVar);
                jVar.f7903d.a(j7);
                if (z3) {
                    Object e10 = a0Var.e(j7);
                    if (e10 == null) {
                        e10 = new y0.d0();
                        a0Var.h(j7, e10);
                    }
                    ((y0.d0) e10).a(jVar);
                }
                kVar2.f7909a.b(jVar);
                kVar2 = jVar;
            }
            i11++;
        }
        if (z3) {
            long[] jArr3 = a0Var.f9546b;
            Object[] objArr = a0Var.f9547c;
            long[] jArr4 = a0Var.f9545a;
            int length = jArr4.length - 2;
            if (length >= 0) {
                int i14 = 0;
                while (true) {
                    long j9 = jArr4[i14];
                    if ((((~j9) << 7) & j9 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i15 = 8;
                        int i16 = 8 - ((~(i14 - length)) >>> 31);
                        int i17 = 0;
                        while (i17 < i16) {
                            if ((255 & j9) < 128) {
                                int i18 = (i14 << 3) + i17;
                                long j10 = jArr3[i18];
                                y0.d0 d0Var = (y0.d0) objArr[i18];
                                m2.e eVar2 = kVar.f7909a;
                                i10 = i15;
                                Object[] objArr2 = eVar2.P;
                                int i19 = eVar2.R;
                                jArr2 = jArr3;
                                for (int i20 = 0; i20 < i19; i20++) {
                                    ((j) objArr2[i20]).f(j10, d0Var);
                                }
                            } else {
                                jArr2 = jArr3;
                                i10 = i15;
                            }
                            j9 >>= i10;
                            i17++;
                            i15 = i10;
                            jArr3 = jArr2;
                        }
                        jArr = jArr3;
                        if (i16 != i15) {
                            break;
                        }
                    } else {
                        jArr = jArr3;
                    }
                    if (i14 == length) {
                        break;
                    }
                    i14++;
                    jArr3 = jArr;
                }
            }
        }
        a0Var.a();
    }

    public final boolean b(s1 s1Var, boolean z3) {
        y0.q qVar = (y0.q) s1Var.R;
        v3.u uVar = this.f7879a;
        k kVar = this.f7884g;
        boolean a10 = kVar.a(qVar, uVar, s1Var, z3);
        m2.e eVar = kVar.f7909a;
        if (!a10) {
            return false;
        }
        boolean z10 = true;
        this.f7880b = true;
        Object[] objArr = eVar.P;
        int i10 = eVar.R;
        boolean z11 = false;
        for (int i11 = 0; i11 < i10; i11++) {
            if (!((j) objArr[i11]).e(s1Var, z3) && !z11) {
                z11 = false;
            } else {
                z11 = true;
            }
        }
        Object[] objArr2 = eVar.P;
        int i12 = eVar.R;
        boolean z12 = false;
        for (int i13 = 0; i13 < i12; i13++) {
            if (!((j) objArr2[i13]).d(s1Var) && !z12) {
                z12 = false;
            } else {
                z12 = true;
            }
        }
        kVar.b(s1Var);
        if (!z12 && !z11) {
            z10 = false;
        }
        this.f7880b = false;
        if (this.e) {
            this.e = false;
            y0.d0 d0Var = this.f7883f;
            int i14 = d0Var.f9560b;
            for (int i15 = 0; i15 < i14; i15++) {
                d((y2.q) d0Var.f(i15));
            }
            d0Var.d();
        }
        if (this.f7881c) {
            this.f7881c = false;
            c();
        }
        if (this.f7882d) {
            this.f7882d = false;
            kVar.f7909a.g();
        }
        return z10;
    }

    public final void c() {
        if (this.f7880b) {
            this.f7881c = true;
            return;
        }
        k kVar = this.f7884g;
        m2.e eVar = kVar.f7909a;
        Object[] objArr = eVar.P;
        int i10 = eVar.R;
        for (int i11 = 0; i11 < i10; i11++) {
            ((j) objArr[i11]).c();
        }
        if (this.f7882d) {
            this.f7882d = true;
        } else {
            kVar.f7909a.g();
        }
    }

    public final void d(y2.q qVar) {
        if (this.f7880b) {
            this.e = true;
            this.f7883f.a(qVar);
            return;
        }
        k kVar = this.f7884g;
        y0.d0 d0Var = kVar.f7910b;
        d0Var.d();
        d0Var.a(kVar);
        while (d0Var.i()) {
            k kVar2 = (k) d0Var.k(d0Var.f9560b - 1);
            int i10 = 0;
            while (true) {
                m2.e eVar = kVar2.f7909a;
                if (i10 < eVar.R) {
                    j jVar = (j) eVar.P[i10];
                    if (s8.j.b(jVar.f7902c, qVar)) {
                        kVar2.f7909a.j(jVar);
                        jVar.c();
                    } else {
                        d0Var.a(jVar);
                        i10++;
                    }
                }
            }
        }
    }
}
