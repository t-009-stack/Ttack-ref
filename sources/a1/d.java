package a1;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d extends s8.k implements r8.c {
    public static final d R;
    public static final d S;
    public static final d T;
    public static final d U;
    public static final d V;
    public static final d W;
    public static final d X;
    public static final d Y;
    public static final d Z;

    /* renamed from: a0, reason: collision with root package name */
    public static final d f26a0;
    public final /* synthetic */ int Q;

    static {
        int i10 = 1;
        R = new d(i10, 0);
        S = new d(i10, 1);
        T = new d(i10, 2);
        U = new d(i10, 3);
        V = new d(i10, 4);
        W = new d(i10, 5);
        X = new d(i10, 6);
        Y = new d(i10, 7);
        Z = new d(i10, 8);
        f26a0 = new d(i10, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(int i10, int i11) {
        super(i10);
        this.Q = i11;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        switch (this.Q) {
            case 0:
                return obj;
            case BuildConfig.VERSION_CODE /* 1 */:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            case Logger.VERBOSE /* 2 */:
                long a10 = f3.s.a(((f3.s) obj).f3588a, g3.d.f3836x);
                return new b1.r(f3.s.d(a10), f3.s.h(a10), f3.s.g(a10), f3.s.e(a10));
            case Logger.DEBUG /* 3 */:
                return obj;
            case Logger.INFO /* 4 */:
                long j7 = ((f3.r0) obj).f3581a;
                return new b1.p(f3.r0.b(j7), f3.r0.c(j7));
            case 5:
                b1.p pVar = (b1.p) obj;
                return new f3.r0(f3.y.h(pVar.f652a, pVar.f653b));
            case 6:
                return b1.e.o(0.0f, 0.0f, null, 7);
            case 7:
                ((Number) obj).intValue();
                return 0;
            case 8:
                ((Number) obj).intValue();
                return 0;
            default:
                return z0.f104c;
        }
    }
}
