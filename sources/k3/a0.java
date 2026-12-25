package k3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class a0 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f5733a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f5734b;

    public a0(int i10) {
        boolean z3;
        if ((i10 & 1) != 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        boolean z10 = (i10 & 2) == 0;
        this.f5733a = z3;
        this.f5734b = z10;
    }
}
