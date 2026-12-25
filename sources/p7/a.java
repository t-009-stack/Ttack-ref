package p7;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a extends e {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f7587c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(e7.a aVar, int i10) {
        super(aVar);
        this.f7587c = i10;
    }

    @Override // p7.f
    public final String e() {
        if (((e7.a) this.f7591a).Q == 60) {
            StringBuilder sb2 = new StringBuilder();
            g(sb2, 5);
            k(sb2, 45, 15);
            return sb2.toString();
        }
        throw a7.j.a();
    }

    @Override // p7.e
    public final void i(StringBuilder sb2, int i10) {
        switch (this.f7587c) {
            case 0:
                sb2.append("(3103)");
                return;
            default:
                if (i10 < 10000) {
                    sb2.append("(3202)");
                    return;
                } else {
                    sb2.append("(3203)");
                    return;
                }
        }
    }

    @Override // p7.e
    public final int j(int i10) {
        switch (this.f7587c) {
            case 0:
                return i10;
            default:
                if (i10 >= 10000) {
                    return i10 - 10000;
                }
                return i10;
        }
    }
}
