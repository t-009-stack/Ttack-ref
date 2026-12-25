package k2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o2 extends w2.a0 {

    /* renamed from: c, reason: collision with root package name */
    public Object f5618c;

    public o2(long j7, Object obj) {
        super(j7);
        this.f5618c = obj;
    }

    @Override // w2.a0
    public final void a(w2.a0 a0Var) {
        s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord>", a0Var);
        this.f5618c = ((o2) a0Var).f5618c;
    }

    @Override // w2.a0
    public final w2.a0 b(long j7) {
        return new o2(w2.l.j().g(), this.f5618c);
    }
}
