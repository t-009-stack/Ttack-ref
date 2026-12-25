package ba;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    public int f1078a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f1079b = new int[10];

    public final int a() {
        if ((this.f1078a & 128) != 0) {
            return this.f1079b[7];
        }
        return 65535;
    }

    public final void b(b0 b0Var) {
        s8.j.f("other", b0Var);
        for (int i10 = 0; i10 < 10; i10++) {
            boolean z3 = true;
            if (((1 << i10) & b0Var.f1078a) == 0) {
                z3 = false;
            }
            if (z3) {
                c(i10, b0Var.f1079b[i10]);
            }
        }
    }

    public final void c(int i10, int i11) {
        if (i10 >= 0) {
            int[] iArr = this.f1079b;
            if (i10 < iArr.length) {
                this.f1078a = (1 << i10) | this.f1078a;
                iArr[i10] = i11;
            }
        }
    }
}
