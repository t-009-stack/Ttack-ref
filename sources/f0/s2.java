package f0;

import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class s2 {

    /* renamed from: a, reason: collision with root package name */
    public final g2 f3279a;

    /* renamed from: b, reason: collision with root package name */
    public final u2 f3280b;

    /* renamed from: c, reason: collision with root package name */
    public final l f3281c;

    /* renamed from: d, reason: collision with root package name */
    public final List f3282d;
    public boolean e = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f3283f = false;

    public s2(g2 g2Var, u2 u2Var, l lVar, List list) {
        this.f3279a = g2Var;
        this.f3280b = u2Var;
        this.f3281c = lVar;
        this.f3282d = list;
    }

    public final String toString() {
        return "UseCaseAttachInfo{mSessionConfig=" + this.f3279a + ", mUseCaseConfig=" + this.f3280b + ", mStreamSpec=" + this.f3281c + ", mCaptureTypes=" + this.f3282d + ", mAttached=" + this.e + ", mActive=" + this.f3283f + '}';
    }
}
