package w2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r extends a0 {

    /* renamed from: c, reason: collision with root package name */
    public n2.d f9167c;

    /* renamed from: d, reason: collision with root package name */
    public int f9168d;

    public r(long j7, n2.d dVar) {
        super(j7);
        this.f9167c = dVar;
    }

    @Override // w2.a0
    public final void a(a0 a0Var) {
        s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord, V of androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord>", a0Var);
        r rVar = (r) a0Var;
        synchronized (q.f9166b) {
            this.f9167c = rVar.f9167c;
            this.f9168d = rVar.f9168d;
        }
    }

    @Override // w2.a0
    public final a0 b(long j7) {
        return new r(j7, this.f9167c);
    }
}
