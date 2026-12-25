package v3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m1 {

    /* renamed from: a, reason: collision with root package name */
    public final p1 f9040a;

    /* renamed from: b, reason: collision with root package name */
    public j0 f9041b;

    /* renamed from: c, reason: collision with root package name */
    public final l1 f9042c = new l1(this, 2);

    /* renamed from: d, reason: collision with root package name */
    public final l1 f9043d = new l1(this, 0);
    public final l1 e = new l1(this, 1);

    public m1(p1 p1Var) {
        this.f9040a = p1Var;
    }

    public final j0 a() {
        j0 j0Var = this.f9041b;
        if (j0Var != null) {
            return j0Var;
        }
        throw new IllegalArgumentException("SubcomposeLayoutState is not attached to SubcomposeLayout");
    }
}
