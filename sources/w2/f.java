package w2;

import a8.u0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public j f9148a;

    /* renamed from: b, reason: collision with root package name */
    public long f9149b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f9150c;

    /* renamed from: d, reason: collision with root package name */
    public int f9151d;

    public f(long j7, j jVar) {
        int i10;
        int numberOfTrailingZeros;
        this.f9148a = jVar;
        this.f9149b = j7;
        v2.d dVar = l.f9154a;
        if (j7 != 0) {
            j d10 = d();
            long j9 = d10.R;
            long[] jArr = d10.S;
            if (jArr != null) {
                j7 = jArr[0];
            } else {
                long j10 = d10.Q;
                if (j10 != 0) {
                    numberOfTrailingZeros = Long.numberOfTrailingZeros(j10);
                } else {
                    long j11 = d10.P;
                    if (j11 != 0) {
                        j9 += 64;
                        numberOfTrailingZeros = Long.numberOfTrailingZeros(j11);
                    }
                }
                j7 = numberOfTrailingZeros + j9;
            }
            synchronized (l.f9156c) {
                i10 = l.f9158f.c(j7);
            }
        } else {
            i10 = -1;
        }
        this.f9151d = i10;
    }

    public static void q(f fVar) {
        l.f9155b.K(fVar);
    }

    public final void a() {
        synchronized (l.f9156c) {
            b();
            p();
        }
    }

    public void b() {
        l.f9157d = l.f9157d.b(g());
    }

    public abstract void c();

    public j d() {
        return this.f9148a;
    }

    public abstract r8.c e();

    public abstract boolean f();

    public long g() {
        return this.f9149b;
    }

    public int h() {
        return 0;
    }

    public abstract r8.c i();

    public final f j() {
        u0 u0Var = l.f9155b;
        f fVar = (f) u0Var.m();
        u0Var.K(this);
        return fVar;
    }

    public abstract void k();

    public abstract void l();

    public abstract void m();

    public abstract void n(y yVar);

    public final void o() {
        int i10 = this.f9151d;
        if (i10 >= 0) {
            l.u(i10);
            this.f9151d = -1;
        }
    }

    public void p() {
        o();
    }

    public void r(j jVar) {
        this.f9148a = jVar;
    }

    public void s(long j7) {
        this.f9149b = j7;
    }

    public void t(int i10) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot");
    }

    public abstract f u(r8.c cVar);
}
