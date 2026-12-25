package v3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class c1 {
    public int P;
    public int Q;
    public long R;
    public long S = e1.f9016a;
    public long T = 0;

    public c1() {
        long j7 = 0;
        this.R = (j7 & 4294967295L) | (j7 << 32);
    }

    public abstract int d0(a aVar);

    public int e0() {
        return (int) (this.R & 4294967295L);
    }

    public int h0() {
        return (int) (this.R >> 32);
    }

    public Object i() {
        return null;
    }

    public final void j0() {
        this.P = f2.e.l((int) (this.R >> 32), u4.a.j(this.S), u4.a.h(this.S));
        this.Q = f2.e.l((int) (this.R & 4294967295L), u4.a.i(this.S), u4.a.g(this.S));
        int i10 = this.P;
        long j7 = this.R;
        this.T = (((i10 - ((int) (j7 >> 32))) / 2) << 32) | (4294967295L & ((r0 - ((int) (j7 & 4294967295L))) / 2));
    }

    public abstract void o0(long j7, float f10, r8.c cVar);

    public final void q0(long j7) {
        if (!u4.l.a(this.R, j7)) {
            this.R = j7;
            j0();
        }
    }

    public final void r0(long j7) {
        if (!u4.a.b(this.S, j7)) {
            this.S = j7;
            j0();
        }
    }
}
