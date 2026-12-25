package q9;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c extends i0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f7708b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(o9.e eVar, int i10) {
        super(eVar);
        this.f7708b = i10;
    }

    @Override // o9.e
    public final String b() {
        switch (this.f7708b) {
            case 0:
                return "kotlin.collections.ArrayList";
            default:
                return "kotlin.collections.LinkedHashSet";
        }
    }
}
