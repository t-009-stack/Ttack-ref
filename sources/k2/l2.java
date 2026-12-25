package k2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l2 extends w2.a0 {

    /* renamed from: c, reason: collision with root package name */
    public float f5606c;

    public l2(float f10, long j7) {
        super(j7);
        this.f5606c = f10;
    }

    @Override // w2.a0
    public final void a(w2.a0 a0Var) {
        s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord", a0Var);
        this.f5606c = ((l2) a0Var).f5606c;
    }

    @Override // w2.a0
    public final w2.a0 b(long j7) {
        return new l2(this.f5606c, j7);
    }
}
