package l2;

import com.github.luben.zstd.BuildConfig;
import k2.b2;
import k2.j2;
import k2.t1;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r extends j0 {

    /* renamed from: d, reason: collision with root package name */
    public static final r f6152d;
    public static final r e;

    /* renamed from: f, reason: collision with root package name */
    public static final r f6153f;

    /* renamed from: g, reason: collision with root package name */
    public static final r f6154g;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f6155c;

    static {
        int i10 = 1;
        f6152d = new r(i10, 2, 0);
        int i11 = 1;
        e = new r(i11, i11, 1);
        f6153f = new r(i10, 2, 2);
        int i12 = 1;
        f6154g = new r(i12, i12, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(int i10, int i11, int i12) {
        super(i10, i11);
        this.f6155c = i12;
    }

    @Override // l2.j0
    public final void a(dc.a aVar, k2.c cVar, j2 j2Var, s2.j jVar, k0 k0Var) {
        switch (this.f6155c) {
            case 0:
                Object a10 = ((r8.a) aVar.e(0)).a();
                k2.a aVar2 = (k2.a) aVar.e(1);
                int d10 = aVar.d(0);
                aVar2.getClass();
                j2Var.U(j2Var.c(aVar2), a10);
                cVar.g(d10, a10);
                cVar.e(a10);
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                k2.a aVar3 = (k2.a) aVar.e(0);
                int d11 = aVar.d(0);
                cVar.m();
                aVar3.getClass();
                cVar.b(d11, j2Var.D(j2Var.c(aVar3)));
                return;
            case Logger.VERBOSE /* 2 */:
                Object e10 = aVar.e(0);
                k2.a aVar4 = (k2.a) aVar.e(1);
                int d12 = aVar.d(0);
                if (e10 instanceof b2) {
                    b2 b2Var = (b2) e10;
                    ((m2.e) jVar.f8478d).b(b2Var);
                    ((y0.i0) jVar.f8480g).a(b2Var);
                }
                Object K = j2Var.K(j2Var.c(aVar4), e10, d12);
                if (K instanceof b2) {
                    jVar.e((b2) K);
                    return;
                } else {
                    if (K instanceof t1) {
                        ((t1) K).d();
                        return;
                    }
                    return;
                }
            default:
                Object e11 = aVar.e(0);
                int d13 = aVar.d(0);
                if (e11 instanceof b2) {
                    b2 b2Var2 = (b2) e11;
                    ((m2.e) jVar.f8478d).b(b2Var2);
                    ((y0.i0) jVar.f8480g).a(b2Var2);
                }
                Object K2 = j2Var.K(j2Var.f5586t, e11, d13);
                if (K2 instanceof b2) {
                    jVar.e((b2) K2);
                    return;
                } else {
                    if (K2 instanceof t1) {
                        ((t1) K2).d();
                        return;
                    }
                    return;
                }
        }
    }

    @Override // l2.j0
    public k2.a b(dc.a aVar) {
        switch (this.f6155c) {
            case 0:
                return (k2.a) aVar.e(1);
            case BuildConfig.VERSION_CODE /* 1 */:
                return (k2.a) aVar.e(0);
            default:
                return super.b(aVar);
        }
    }
}
