package v3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class b1 implements u4.c {
    public boolean P;

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(b1 b1Var, c1 c1Var) {
        b1Var.getClass();
        if (c1Var instanceof x3.x0) {
            ((x3.x0) c1Var).m(b1Var.P);
        }
    }

    public static void i(b1 b1Var, c1 c1Var, long j7) {
        b1Var.getClass();
        a(b1Var, c1Var);
        c1Var.o0(u4.j.c(j7, c1Var.T), 0.0f, null);
    }

    public static void l(b1 b1Var, c1 c1Var, int i10, int i11) {
        long j7 = (i10 << 32) | (i11 & 4294967295L);
        if (b1Var.e() != u4.m.P && b1Var.f() != 0) {
            int f10 = (b1Var.f() - c1Var.P) - ((int) (j7 >> 32));
            a(b1Var, c1Var);
            c1Var.o0(u4.j.c((f10 << 32) | (((int) (j7 & 4294967295L)) & 4294967295L), c1Var.T), 0.0f, null);
        } else {
            a(b1Var, c1Var);
            c1Var.o0(u4.j.c(j7, c1Var.T), 0.0f, null);
        }
    }

    public static void m(b1 b1Var, c1 c1Var, int i10, int i11) {
        int i12 = e1.f9017b;
        d1 d1Var = d1.R;
        long j7 = (i10 << 32) | (i11 & 4294967295L);
        if (b1Var.e() != u4.m.P && b1Var.f() != 0) {
            int f10 = (b1Var.f() - c1Var.P) - ((int) (j7 >> 32));
            a(b1Var, c1Var);
            c1Var.o0(u4.j.c((f10 << 32) | (((int) (j7 & 4294967295L)) & 4294967295L), c1Var.T), 0.0f, d1Var);
        } else {
            a(b1Var, c1Var);
            c1Var.o0(u4.j.c(j7, c1Var.T), 0.0f, d1Var);
        }
    }

    public static void n(b1 b1Var, c1 c1Var, long j7) {
        int i10 = e1.f9017b;
        d1 d1Var = d1.R;
        if (b1Var.e() != u4.m.P && b1Var.f() != 0) {
            int f10 = (b1Var.f() - c1Var.P) - ((int) (j7 >> 32));
            a(b1Var, c1Var);
            c1Var.o0(u4.j.c((((int) (j7 & 4294967295L)) & 4294967295L) | (f10 << 32), c1Var.T), 0.0f, d1Var);
            return;
        }
        a(b1Var, c1Var);
        c1Var.o0(u4.j.c(j7, c1Var.T), 0.0f, d1Var);
    }

    public static void q(b1 b1Var, c1 c1Var, r8.c cVar) {
        b1Var.getClass();
        long j7 = 0;
        a(b1Var, c1Var);
        c1Var.o0(u4.j.c((j7 & 4294967295L) | (j7 << 32), c1Var.T), 0.0f, cVar);
    }

    public static void t(b1 b1Var, c1 c1Var, long j7) {
        int i10 = e1.f9017b;
        d1 d1Var = d1.R;
        b1Var.getClass();
        a(b1Var, c1Var);
        c1Var.o0(u4.j.c(j7, c1Var.T), 0.0f, d1Var);
    }

    public float d(m mVar) {
        return Float.NaN;
    }

    public abstract u4.m e();

    public abstract int f();

    public final void g(c1 c1Var, int i10, int i11, float f10) {
        a(this, c1Var);
        c1Var.o0(u4.j.c((i11 & 4294967295L) | (i10 << 32), c1Var.T), f10, null);
    }
}
