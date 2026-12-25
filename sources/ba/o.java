package ba;

import java.io.IOException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o extends x9.a {
    public final /* synthetic */ p e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f1111f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f1112g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(String str, p pVar, int i10, long j7) {
        super(str, true);
        this.e = pVar;
        this.f1111f = i10;
        this.f1112g = j7;
    }

    @Override // x9.a
    public final long a() {
        p pVar = this.e;
        try {
            pVar.f1125l0.o(this.f1112g, this.f1111f);
            return -1L;
        } catch (IOException e) {
            pVar.c(2, 2, e);
            return -1L;
        }
    }
}
