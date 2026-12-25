package u5;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n implements m {
    public final int P;
    public int Q = -1;
    public int R = -1;

    public n(int i10) {
        this.P = i10;
    }

    @Override // u5.m
    public final boolean j(CharSequence charSequence, int i10, int i11, s sVar) {
        int i12 = this.P;
        if (i10 <= i12 && i12 < i11) {
            this.Q = i10;
            this.R = i11;
            return false;
        }
        if (i11 > i12) {
            return false;
        }
        return true;
    }

    @Override // u5.m
    public final Object d() {
        return this;
    }
}
