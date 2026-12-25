package y3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class y2 implements s1, s8.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k2.w f9855a;

    public y2(k2.w wVar) {
        this.f9855a = wVar;
    }

    @Override // s8.f
    public final c8.e b() {
        return new s8.h(1, this.f9855a, k2.w.class, "scheduleFrameEndCallback", "scheduleFrameEndCallback(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/CancellationHandle;", 0, 0);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof s1) && (obj instanceof s8.f)) {
            return b().equals(((s8.f) obj).b());
        }
        return false;
    }

    public final int hashCode() {
        return b().hashCode();
    }
}
