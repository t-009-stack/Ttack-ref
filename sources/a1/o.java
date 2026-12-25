package a1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o extends s8.k implements r8.e {
    public static final o R;
    public static final o S;
    public final /* synthetic */ int Q;

    static {
        int i10 = 2;
        R = new o(i10, 0);
        S = new o(i10, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(int i10, int i11) {
        super(i10);
        this.Q = i11;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        boolean z3;
        switch (this.Q) {
            case 0:
                long j7 = ((u4.l) obj).f8678a;
                long j9 = ((u4.l) obj2).f8678a;
                long j10 = 1;
                return b1.e.o(0.0f, 400.0f, new u4.l((j10 & 4294967295L) | (j10 << 32)), 1);
            default:
                s0 s0Var = (s0) obj2;
                if (((s0) obj) == s0Var && s0Var == s0.R) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                return Boolean.valueOf(z3);
        }
    }
}
