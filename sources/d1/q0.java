package d1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class q0 implements f3.o0 {

    /* renamed from: b, reason: collision with root package name */
    public static final q0 f2578b = new q0(0);

    /* renamed from: c, reason: collision with root package name */
    public static final q0 f2579c = new q0(1);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2580a;

    public /* synthetic */ q0(int i10) {
        this.f2580a = i10;
    }

    @Override // f3.o0
    public final f3.y a(long j7, u4.m mVar, u4.c cVar) {
        switch (this.f2580a) {
            case 0:
                float P = cVar.P(a0.f2461a);
                return new f3.f0(new e3.c(0.0f, -P, Float.intBitsToFloat((int) (j7 >> 32)), Float.intBitsToFloat((int) (j7 & 4294967295L)) + P));
            default:
                float P2 = cVar.P(a0.f2461a);
                return new f3.f0(new e3.c(-P2, 0.0f, Float.intBitsToFloat((int) (j7 >> 32)) + P2, Float.intBitsToFloat((int) (j7 & 4294967295L))));
        }
    }
}
