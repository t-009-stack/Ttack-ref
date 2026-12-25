package ba;

import java.io.IOException;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m extends x9.a {
    public final /* synthetic */ int e = 1;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p f1108f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f1109g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(String str, p pVar, int i10, List list) {
        super(str, true);
        this.f1108f = pVar;
        this.f1109g = i10;
    }

    @Override // x9.a
    public final long a() {
        switch (this.e) {
            case 0:
                this.f1108f.Z.getClass();
                try {
                    this.f1108f.f1125l0.n(this.f1109g, 9);
                    synchronized (this.f1108f) {
                        this.f1108f.f1127n0.remove(Integer.valueOf(this.f1109g));
                    }
                    return -1L;
                } catch (IOException unused) {
                    return -1L;
                }
            default:
                this.f1108f.Z.getClass();
                try {
                    this.f1108f.f1125l0.n(this.f1109g, 9);
                    synchronized (this.f1108f) {
                        this.f1108f.f1127n0.remove(Integer.valueOf(this.f1109g));
                    }
                    return -1L;
                } catch (IOException unused2) {
                    return -1L;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(String str, p pVar, int i10, List list, boolean z3) {
        super(str, true);
        this.f1108f = pVar;
        this.f1109g = i10;
    }
}
