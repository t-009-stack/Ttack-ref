package ba;

import java.io.IOException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l extends x9.a {
    public final /* synthetic */ p e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f1105f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ha.f f1106g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f1107h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(String str, p pVar, int i10, ha.f fVar, int i11, boolean z3) {
        super(str, true);
        this.e = pVar;
        this.f1105f = i10;
        this.f1106g = fVar;
        this.f1107h = i11;
    }

    @Override // x9.a
    public final long a() {
        try {
            a0 a0Var = this.e.Z;
            ha.f fVar = this.f1106g;
            int i10 = this.f1107h;
            a0Var.getClass();
            fVar.skip(i10);
            this.e.f1125l0.n(this.f1105f, 9);
            synchronized (this.e) {
                this.e.f1127n0.remove(Integer.valueOf(this.f1105f));
            }
            return -1L;
        } catch (IOException unused) {
            return -1L;
        }
    }
}
