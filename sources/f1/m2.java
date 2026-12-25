package f1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m2 implements v1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q2 f3396a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o2 f3397b;

    public m2(q2 q2Var, o2 o2Var) {
        this.f3396a = q2Var;
        this.f3397b = o2Var;
    }

    @Override // f1.v1
    public final float a(float f10) {
        float abs = Math.abs(f10);
        q2 q2Var = this.f3396a;
        if (abs == 0.0f || ((Boolean) q2Var.f3440h.a()).booleanValue()) {
            return q2Var.d(q2Var.g(this.f3397b.a(q2Var.e(q2Var.h(f10)), 2)));
        }
        throw new i1.c("The fling animation was cancelled", 0);
    }
}
