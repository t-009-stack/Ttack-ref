package b8;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class w0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f1030a;

    /* renamed from: b, reason: collision with root package name */
    public final int f1031b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1032c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f1033d;

    public w0(j1.k0 k0Var, long j7, int i10, int i11) {
        this.f1033d = k0Var;
        this.f1030a = j7;
        this.f1031b = i10;
        this.f1032c = i11;
    }

    public j1.d a(j1.g0 g0Var, boolean z3, int i10, int i11, int i12, int i13) {
        if (g0Var.f4992b) {
            ((j1.k0) this.f1033d).getClass();
            j1.i0 i0Var = j1.i0.P;
            return null;
        }
        return null;
    }

    public j1.g0 b(boolean z3, int i10, long j7, y0.i iVar, int i11, int i12, int i13, boolean z10, boolean z11) {
        j1.k0 k0Var = (j1.k0) this.f1033d;
        int i14 = i12 + i13;
        if (iVar == null) {
            return new j1.g0(true, true);
        }
        long j9 = iVar.f9575a;
        k0Var.getClass();
        j1.i0 i0Var = j1.i0.P;
        j1.i0 i0Var2 = j1.i0.P;
        if (i11 >= Integer.MAX_VALUE || ((int) (j7 & 4294967295L)) - ((int) (j9 & 4294967295L)) < 0) {
            return new j1.g0(true, true);
        }
        if (i10 != 0 && (i10 >= Integer.MAX_VALUE || ((int) (j7 >> 32)) - ((int) (j9 >> 32)) < 0)) {
            if (z10) {
                return new j1.g0(true, true);
            }
            return new j1.g0(true, b(z3, 0, y0.i.a(u4.a.h(this.f1030a), (((int) (j7 & 4294967295L)) - this.f1032c) - i13), new y0.i(y0.i.a(((int) (j9 >> 32)) - this.f1031b, (int) (4294967295L & j9))), i11 + 1, i14, 0, true, false).f4992b);
        }
        Math.max(i13, (int) (j9 & 4294967295L));
        return new j1.g0(false, false);
    }

    public w0(long j7, byte[] bArr, int i10, int i11) {
        this.f1033d = bArr;
        this.f1031b = i10;
        this.f1032c = i11;
        this.f1030a = j7;
    }
}
