package w2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v extends a0 {

    /* renamed from: c, reason: collision with root package name */
    public o2.c f9190c;

    /* renamed from: d, reason: collision with root package name */
    public int f9191d;
    public int e;

    public v(long j7, o2.c cVar) {
        super(j7);
        this.f9190c = cVar;
    }

    @Override // w2.a0
    public final void a(a0 a0Var) {
        synchronized (q.f9165a) {
            s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.StateListStateRecord>", a0Var);
            this.f9190c = ((v) a0Var).f9190c;
            this.f9191d = ((v) a0Var).f9191d;
            this.e = ((v) a0Var).e;
        }
    }

    @Override // w2.a0
    public final a0 b(long j7) {
        return new v(j7, this.f9190c);
    }
}
