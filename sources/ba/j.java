package ba;

import com.github.luben.zstd.BuildConfig;
import java.io.IOException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j extends x9.a {
    public final /* synthetic */ int e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p f1102f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f1103g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f1104h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(String str, p pVar, int i10, int i11, int i12) {
        super(str, true);
        this.e = i12;
        this.f1102f = pVar;
        this.f1103g = i10;
        this.f1104h = i11;
    }

    @Override // x9.a
    public final long a() {
        switch (this.e) {
            case 0:
                p pVar = this.f1102f;
                try {
                    pVar.f1125l0.m(this.f1103g, this.f1104h, true);
                    return -1L;
                } catch (IOException e) {
                    pVar.c(2, 2, e);
                    return -1L;
                }
            case BuildConfig.VERSION_CODE /* 1 */:
                a0 a0Var = this.f1102f.Z;
                int i10 = this.f1104h;
                a0Var.getClass();
                e2.a.q(i10, "errorCode");
                synchronized (this.f1102f) {
                    this.f1102f.f1127n0.remove(Integer.valueOf(this.f1103g));
                }
                return -1L;
            default:
                p pVar2 = this.f1102f;
                try {
                    int i11 = this.f1103g;
                    int i12 = this.f1104h;
                    e2.a.q(i12, "statusCode");
                    pVar2.f1125l0.n(i11, i12);
                    return -1L;
                } catch (IOException e10) {
                    pVar2.c(2, 2, e10);
                    return -1L;
                }
        }
    }
}
