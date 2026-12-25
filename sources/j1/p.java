package j1;

import com.oxprobabillity.hardtack.cm;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p implements v3.n0 {

    /* renamed from: b, reason: collision with root package name */
    public static final p f5039b = new p(0);

    /* renamed from: c, reason: collision with root package name */
    public static final p f5040c = new p(1);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5041a;

    public /* synthetic */ p(int i10) {
        this.f5041a = i10;
    }

    @Override // v3.n0
    public final v3.o0 c(v3.p0 p0Var, List list, long j7) {
        int i10;
        switch (this.f5041a) {
            case 0:
                return p0Var.x0(u4.a.j(j7), u4.a.i(j7), d8.w.P, new cm(16));
            default:
                int i11 = 0;
                if (u4.a.f(j7)) {
                    i10 = u4.a.h(j7);
                } else {
                    i10 = 0;
                }
                if (u4.a.e(j7)) {
                    i11 = u4.a.g(j7);
                }
                return p0Var.x0(i10, i11, d8.w.P, new cm(16));
        }
    }
}
