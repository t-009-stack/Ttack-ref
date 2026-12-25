package b8;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final y[] f1050a;

    /* renamed from: b, reason: collision with root package name */
    public final long f1051b;

    /* renamed from: c, reason: collision with root package name */
    public long f1052c;

    /* renamed from: d, reason: collision with root package name */
    public long f1053d;

    public z(p pVar, y[] yVarArr) {
        this.f1050a = yVarArr;
        long j7 = pVar.f974d;
        long j9 = 0;
        for (y yVar : yVarArr) {
            j9 += yVar.f1045c;
        }
        this.f1051b = Math.min(j7, j9);
        c();
    }

    public final void a(long j7) {
        if (j7 <= this.f1052c) {
            return;
        }
        for (y yVar : this.f1050a) {
            if (yVar.f1046d < j7) {
                yVar.a(j7);
            }
        }
        c();
    }

    public final void b() {
        long j7 = this.f1052c;
        if (j7 == Long.MAX_VALUE) {
            return;
        }
        for (y yVar : this.f1050a) {
            long j9 = yVar.f1046d;
            if (j9 == j7 && j9 != Long.MAX_VALUE) {
                a8.t0 t0Var = yVar.f1047f;
                if (t0Var.f252b >= t0Var.f251a.length) {
                    yVar.c();
                } else {
                    yVar.f1046d = t0Var.h() + 1 + j9;
                    yVar.e = yVar.f1047f.h();
                    if (yVar.f1046d < 0) {
                        throw new a1("posting list", (Exception) null);
                    }
                }
            }
        }
        c();
    }

    public final void c() {
        long j7 = 0;
        long j9 = Long.MAX_VALUE;
        long j10 = 0;
        for (y yVar : this.f1050a) {
            long j11 = yVar.f1046d;
            if (j11 < j9) {
                j10 = yVar.e;
                j9 = j11;
            } else if (j11 == j9) {
                j10 += yVar.e;
            }
        }
        this.f1052c = j9;
        if (j9 != Long.MAX_VALUE) {
            j7 = j10;
        }
        this.f1053d = j7;
    }
}
