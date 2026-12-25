package y7;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o0 {

    /* renamed from: a, reason: collision with root package name */
    public int f10112a;

    /* renamed from: c, reason: collision with root package name */
    public int f10114c;

    /* renamed from: d, reason: collision with root package name */
    public int f10115d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f10116f;

    /* renamed from: h, reason: collision with root package name */
    public int f10118h;

    /* renamed from: i, reason: collision with root package name */
    public int f10119i;

    /* renamed from: j, reason: collision with root package name */
    public int f10120j;

    /* renamed from: k, reason: collision with root package name */
    public int f10121k;

    /* renamed from: b, reason: collision with root package name */
    public byte[] f10113b = new byte[0];

    /* renamed from: g, reason: collision with root package name */
    public final q0 f10117g = new q0();

    public static final boolean a(o0 o0Var) {
        int i10;
        q0 q0Var = o0Var.f10117g;
        if (!q0Var.c()) {
            return false;
        }
        long f10 = q0Var.f();
        int i11 = Integer.MAX_VALUE;
        if ((f10 >>> 31) == 0) {
            i10 = (int) f10;
        } else {
            i10 = Integer.MAX_VALUE;
        }
        o0Var.f10120j = i10;
        long f11 = q0Var.f();
        if ((f11 >>> 31) == 0) {
            i11 = (int) f11;
        }
        o0Var.f10121k = i11;
        return !q0Var.f10150d;
    }

    public final void b(v2.h hVar) {
        boolean z3;
        int i10;
        s8.j.f("out", hVar);
        k2.o0 o0Var = (k2.o0) hVar.S;
        k2.o0 o0Var2 = (k2.o0) hVar.Q;
        o0Var2.f5617b = 0;
        k2.o0 o0Var3 = (k2.o0) hVar.R;
        o0Var3.f5617b = 0;
        o0Var.f5617b = 0;
        byte[] bArr = this.f10113b;
        int i11 = this.e;
        int i12 = this.f10116f;
        q0 q0Var = this.f10117g;
        q0Var.d(bArr, i11, i12);
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        loop0: while (q0Var.c()) {
            long f10 = q0Var.f();
            long j7 = 7 & f10;
            int i16 = (int) j7;
            if (i16 != 1 && i16 != 2) {
                if (i16 == 7 && o0Var2.f5617b > i13) {
                    int i17 = o0Var2.f5616a[i13];
                    int i18 = o0Var3.f5616a[i13];
                    o0Var2.a(i17);
                    o0Var3.a(i18);
                }
            } else {
                if (j7 == 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                long j9 = f10 >>> 3;
                while (true) {
                    long j10 = (-1) + j9;
                    if (j9 <= 0) {
                        break;
                    }
                    int f11 = (int) q0Var.f();
                    i14 += (-(f11 & 1)) ^ (f11 >>> 1);
                    int f12 = (int) q0Var.f();
                    i15 += (-(f12 & 1)) ^ (f12 >>> 1);
                    if (q0Var.f10150d || i14 <= -65536 || i14 >= 65536 || i15 <= -65536 || i15 >= 65536) {
                        break loop0;
                    }
                    if (z3 && (i10 = o0Var2.f5617b) > i13) {
                        o0Var.a(i10);
                        i13 = o0Var2.f5617b;
                    }
                    o0Var2.a(i14);
                    o0Var3.a(i15);
                    j9 = j10;
                }
                o0Var2.f5617b = 0;
                o0Var3.f5617b = 0;
                o0Var.f5617b = 0;
                return;
            }
            if (q0Var.f10150d) {
                o0Var2.f5617b = 0;
                o0Var3.f5617b = 0;
                o0Var.f5617b = 0;
                return;
            }
        }
        int i19 = o0Var2.f5617b;
        if (i19 > i13) {
            o0Var.a(i19);
        }
    }

    public final boolean c() {
        int i10;
        byte[] bArr = this.f10113b;
        int i11 = this.e;
        int i12 = this.f10116f;
        q0 q0Var = this.f10117g;
        q0Var.d(bArr, i11, i12);
        if (q0Var.c() && (q0Var.f() & 7) == 1) {
            int f10 = (int) q0Var.f();
            this.f10118h = (-(f10 & 1)) ^ (f10 >>> 1);
            int f11 = (int) q0Var.f();
            int i13 = (-(f11 & 1)) ^ (f11 >>> 1);
            this.f10119i = i13;
            if (!q0Var.f10150d && (i10 = this.f10118h) > -65536 && i10 < 65536 && i13 > -65536 && i13 < 65536) {
                return true;
            }
        }
        return false;
    }
}
