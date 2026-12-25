package n1;

import android.os.Trace;
import java.util.List;
import v3.k1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b1 implements n0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f6715a;

    /* renamed from: b, reason: collision with root package name */
    public final a8.u0 f6716b;

    /* renamed from: c, reason: collision with root package name */
    public final r8.c f6717c;

    /* renamed from: d, reason: collision with root package name */
    public u4.a f6718d;
    public k1 e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f6719f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f6720g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f6721h;

    /* renamed from: i, reason: collision with root package name */
    public Object f6722i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f6723j;

    /* renamed from: k, reason: collision with root package name */
    public a1 f6724k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f6725l;

    /* renamed from: m, reason: collision with root package name */
    public long f6726m;

    /* renamed from: n, reason: collision with root package name */
    public long f6727n;

    /* renamed from: o, reason: collision with root package name */
    public long f6728o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ k2.t0 f6729p;

    public b1(k2.t0 t0Var, int i10, a8.u0 u0Var, r8.c cVar) {
        this.f6729p = t0Var;
        this.f6715a = i10;
        this.f6716b = u0Var;
        this.f6717c = cVar;
        int i11 = b9.k.f1068b;
        this.f6728o = System.nanoTime() - b9.k.f1067a;
    }

    @Override // n1.n0
    public final void a() {
        this.f6725l = true;
    }

    public final void b() {
        k1 k1Var = this.e;
        if (k1Var != null) {
            k1Var.a();
        }
        this.e = null;
        this.f6724k = null;
    }

    public final boolean c(a aVar) {
        boolean d10;
        if (!this.f6729p.f5672a) {
            return false;
        }
        if (this.f6725l) {
            Trace.beginSection("compose:lazy:prefetch:execute:urgent");
            try {
                d10 = d(aVar);
            } finally {
                Trace.endSection();
            }
        } else {
            d10 = d(aVar);
        }
        Trace.setCounter("compose:lazy:prefetch:execute:item", -1L);
        return d10;
    }

    @Override // n1.n0
    public final void cancel() {
        if (!this.f6720g) {
            this.f6720g = true;
            b();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x014a, code lost:
    
        if (e() == false) goto L133;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.Object, n1.c] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean d(n1.a r20) {
        /*
            Method dump skipped, instructions count: 749
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n1.b1.d(n1.a):boolean");
    }

    public final boolean e() {
        if (!this.f6721h) {
            return false;
        }
        return true;
    }

    public final void f(long j7) {
        if (this.f6720g) {
            i1.b.a("Callers should check whether the request is still valid before calling performMeasure()");
        }
        if (this.f6719f) {
            i1.b.a("Request was already measured!");
        }
        this.f6719f = true;
        k1 k1Var = this.e;
        if (k1Var != null) {
            int b10 = k1Var.b();
            for (int i10 = 0; i10 < b10; i10++) {
                k1Var.e(j7, i10);
            }
            return;
        }
        i1.b.b("performComposition() must be called before performMeasure()");
        throw new RuntimeException();
    }

    public final a1 g() {
        k1 k1Var = this.e;
        if (k1Var != null) {
            a9.l lVar = new a9.l();
            k1Var.d(new a8.n(lVar, 2));
            List list = (List) lVar.Q;
            if (list != null) {
                return new a1(this, list);
            }
            return null;
        }
        i1.b.b("Should precompose before resolving nested prefetch states");
        throw new RuntimeException();
    }

    public final boolean h(long j7, long j9) {
        if (this.f6725l) {
            j9 = 0;
        }
        if (j7 > j9) {
            return true;
        }
        return false;
    }

    public final void i() {
        long j7;
        long j9;
        long j10;
        long j11;
        int i10 = b9.k.f1068b;
        long nanoTime = System.nanoTime() - b9.k.f1067a;
        long j12 = this.f6728o;
        b9.c cVar = b9.c.Q;
        s8.j.f("unit", cVar);
        long j13 = 0;
        if (((j12 - 1) | 1) == Long.MAX_VALUE) {
            if (nanoTime == j12) {
                a4.a aVar = b9.a.Q;
            } else {
                if (j12 < 0) {
                    j11 = b9.a.S;
                } else {
                    j11 = b9.a.R;
                }
                j13 = b9.a.g(j11);
            }
        } else if (((nanoTime - 1) | 1) == Long.MAX_VALUE) {
            if (nanoTime < 0) {
                j9 = b9.a.S;
            } else {
                j9 = b9.a.R;
            }
            j13 = j9;
        } else {
            long j14 = nanoTime - j12;
            if (((~(j14 ^ j12)) & (j14 ^ nanoTime)) < 0) {
                b9.c cVar2 = b9.c.R;
                if (cVar.compareTo(cVar2) < 0) {
                    long b10 = b9.g.b(1L, cVar2, cVar);
                    long j15 = (nanoTime / b10) - (j12 / b10);
                    long j16 = (nanoTime % b10) - (j12 % b10);
                    a4.a aVar2 = b9.a.Q;
                    j13 = b9.a.e(b9.g.j(j15, cVar2), b9.g.j(j16, cVar));
                } else {
                    if (j14 < 0) {
                        j7 = b9.a.S;
                    } else {
                        j7 = b9.a.R;
                    }
                    j13 = b9.a.g(j7);
                }
            } else {
                j13 = b9.g.j(j14, cVar);
            }
        }
        long j17 = j13 >> 1;
        a4.a aVar3 = b9.a.Q;
        if ((1 & ((int) j13)) == 0) {
            j10 = j17;
        } else if (j17 > 9223372036854L) {
            j10 = Long.MAX_VALUE;
        } else if (j17 < -9223372036854L) {
            j10 = Long.MIN_VALUE;
        } else {
            j10 = j17 * 1000000;
        }
        this.f6727n = j10;
        long j18 = this.f6726m - j10;
        this.f6726m = j18;
        this.f6728o = nanoTime;
        Trace.setCounter("compose:lazy:prefetch:available_time_nanos", j18);
    }

    public final String toString() {
        return "HandleAndRequestImpl { index = " + this.f6715a + ", constraints = " + this.f6718d + ", isComposed = " + e() + ", isMeasured = " + this.f6719f + ", isCanceled = " + this.f6720g + " }";
    }
}
