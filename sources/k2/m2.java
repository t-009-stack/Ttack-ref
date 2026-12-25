package k2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m2 extends w2.a0 {

    /* renamed from: c, reason: collision with root package name */
    public int f5608c;

    public m2(long j7, int i10) {
        super(j7);
        this.f5608c = i10;
    }

    @Override // w2.a0
    public final void a(w2.a0 a0Var) {
        s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord", a0Var);
        this.f5608c = ((m2) a0Var).f5608c;
    }

    @Override // w2.a0
    public final w2.a0 b(long j7) {
        return new m2(j7, this.f5608c);
    }
}
