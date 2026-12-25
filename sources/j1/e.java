package j1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e implements i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4957a;

    @Override // j1.i
    public final void c(u4.c cVar, int i10, int[] iArr, int[] iArr2) {
        switch (this.f4957a) {
            case 0:
                j.c(i10, iArr, iArr2, false);
                return;
            default:
                j.b(iArr, iArr2, false);
                return;
        }
    }

    public final String toString() {
        switch (this.f4957a) {
            case 0:
                return "Arrangement#Bottom";
            default:
                return "Arrangement#Top";
        }
    }
}
