package g1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l implements m {

    /* renamed from: b, reason: collision with root package name */
    public static final l f3784b = new l(0);

    /* renamed from: c, reason: collision with root package name */
    public static final l f3785c = new l(1);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3786a;

    public /* synthetic */ l(int i10) {
        this.f3786a = i10;
    }

    @Override // g1.m
    public final int a(int i10, int i11, int i12, int i13) {
        switch (this.f3786a) {
            case 0:
                return (((i10 - i12) - i13) / 2) - (i11 / 2);
            default:
                return 0;
        }
    }

    public final String toString() {
        switch (this.f3786a) {
            case 0:
                return "Center";
            default:
                return "Start";
        }
    }
}
