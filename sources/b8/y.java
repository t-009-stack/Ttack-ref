package b8;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class y {

    /* renamed from: i, reason: collision with root package name */
    public static final byte[] f1042i = {0, -32};

    /* renamed from: a, reason: collision with root package name */
    public final n f1043a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f1044b;

    /* renamed from: c, reason: collision with root package name */
    public final long f1045c;

    /* renamed from: d, reason: collision with root package name */
    public long f1046d;
    public long e;

    /* renamed from: f, reason: collision with root package name */
    public a8.t0 f1047f;

    /* renamed from: g, reason: collision with root package name */
    public long f1048g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f1049h;

    public y(n nVar, byte[] bArr) {
        this.f1043a = nVar;
        this.f1044b = bArr;
        a8.t0 t0Var = new a8.t0(1, false, nVar.g());
        this.f1047f = t0Var;
        this.f1045c = t0Var.h();
        this.f1047f.h();
        b(this.f1047f.h() + 1);
    }

    public final void a(long j7) {
        byte b10;
        byte b11;
        if (j7 > this.f1046d) {
            if (j7 == Long.MAX_VALUE) {
                this.f1046d = Long.MAX_VALUE;
                this.e = 0L;
                return;
            }
            if (j7 > this.f1048g) {
                c();
                if (this.f1046d != Long.MAX_VALUE && j7 > this.f1048g) {
                    if (this.f1049h) {
                        this.f1046d = Long.MAX_VALUE;
                        this.e = 0L;
                        return;
                    }
                    byte[] bArr = p.f970h;
                    byte[] q8 = d1.q(j7);
                    byte[] bArr2 = this.f1044b;
                    byte[] l02 = d8.l.l0(bArr2, q8);
                    n nVar = this.f1043a;
                    long j9 = -1;
                    if (nVar.e(l02)) {
                        byte[] bArr3 = nVar.f960f;
                        if (bArr3.length > bArr2.length && d1.r(bArr3, bArr2)) {
                            j9 = d1.n(bArr2.length, bArr3);
                        }
                    }
                    if (j9 < 0) {
                        this.f1046d = Long.MAX_VALUE;
                        this.e = 0L;
                        return;
                    } else {
                        this.f1047f = new a8.t0(1, false, nVar.g());
                        b(j9);
                        if (j7 > this.f1048g) {
                            c();
                        }
                    }
                }
                if (this.f1046d >= j7) {
                    return;
                }
            }
            a8.t0 t0Var = this.f1047f;
            byte[] bArr4 = t0Var.f251a;
            int i10 = t0Var.f252b;
            long j10 = this.f1046d;
            long j11 = this.e;
            while (j10 < j7) {
                int i11 = i10 + 1;
                if (i11 < bArr4.length && (b10 = bArr4[i10]) >= 0 && (b11 = bArr4[i11]) >= 0) {
                    j10 += b10 + 1;
                    j11 = b11;
                    i10 += 2;
                } else if (i10 < bArr4.length) {
                    a8.t0 t0Var2 = this.f1047f;
                    t0Var2.f252b = i10;
                    j10 += t0Var2.h() + 1;
                    long h6 = this.f1047f.h();
                    i10 = this.f1047f.f252b;
                    if (j10 >= 0) {
                        j11 = h6;
                    } else {
                        throw new a1("posting list", (Exception) null);
                    }
                } else {
                    throw new a1("posting list", (Exception) null);
                }
            }
            this.f1046d = j10;
            this.e = j11;
            this.f1047f.f252b = i10;
        }
    }

    public final void b(long j7) {
        boolean z3;
        if (this.f1047f.b() == 49) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f1049h = z3;
        this.f1048g = this.f1047f.h() + j7;
        this.f1046d = j7;
        this.e = this.f1047f.h();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        if (b8.d1.r(r0, r6) == false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0022, code lost:
    
        r2 = b8.p.f970h;
        r2 = b8.d1.n(r6.length, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002d, code lost:
    
        if (r2 < 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0033, code lost:
    
        if (r2 > r9.f1048g) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0036, code lost:
    
        r9.f1047f = new a8.t0(1, false, r4.g());
        b(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0045, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0046, code lost:
    
        r9.f1046d = Long.MAX_VALUE;
        r9.e = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:2:0x0007, code lost:
    
        if (r0 == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x000d, code lost:
    
        if (r4.f() != false) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0012, code lost:
    
        if (r4.f963i > 1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0014, code lost:
    
        r0 = r4.f960f;
        r5 = r0.length;
        r6 = r9.f1044b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001a, code lost:
    
        if (r5 <= r6.length) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c() {
        /*
            r9 = this;
            boolean r0 = r9.f1049h
            r1 = 1
            r2 = -1
            b8.n r4 = r9.f1043a
            if (r0 != 0) goto L29
        L9:
            boolean r0 = r4.f()
            if (r0 != 0) goto L10
            goto L29
        L10:
            int r0 = r4.f963i
            if (r0 > r1) goto L9
            byte[] r0 = r4.f960f
            int r5 = r0.length
            byte[] r6 = r9.f1044b
            int r7 = r6.length
            if (r5 <= r7) goto L29
            boolean r5 = b8.d1.r(r0, r6)
            if (r5 == 0) goto L29
            byte[] r2 = b8.p.f970h
            int r2 = r6.length
            long r2 = b8.d1.n(r2, r0)
        L29:
            r5 = 0
            int r0 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r0 < 0) goto L46
            long r7 = r9.f1048g
            int r0 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r0 > 0) goto L36
            goto L46
        L36:
            a8.t0 r0 = new a8.t0
            byte[] r4 = r4.g()
            r5 = 0
            r0.<init>(r1, r5, r4)
            r9.f1047f = r0
            r9.b(r2)
            return
        L46:
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r9.f1046d = r0
            r9.e = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b8.y.c():void");
    }
}
