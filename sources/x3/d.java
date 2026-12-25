package x3;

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
    public static final d f9286a0;

    /* renamed from: b0, reason: collision with root package name */
    public static final d f9287b0;

    /* renamed from: c0, reason: collision with root package name */
    public static final d f9288c0;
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
        f9286a0 = new d(i10, 9);
        f9287b0 = new d(i10, 10);
        f9288c0 = new d(i10, 11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(int i10, int i11) {
        super(i10);
        this.Q = i11;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        f0 f0Var;
        switch (this.Q) {
            case 0:
                h hVar = (h) obj;
                if (hVar instanceof f0) {
                    f0Var = (f0) hVar;
                } else {
                    f0Var = null;
                }
                if (f0Var != null && f0Var.G0) {
                    throw new IllegalStateException("Apply is called on deactivated node " + hVar);
                }
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                q1 q1Var = (q1) obj;
                if (q1Var.A()) {
                    n0 n0Var = q1Var.Q;
                    if (!n0Var.Z) {
                        r8.c f10 = q1Var.P.f();
                        y0.h0 h0Var = n0Var.f9365c0;
                        if (f10 == null) {
                            if (h0Var != null) {
                                Object[] objArr = h0Var.f9572c;
                                long[] jArr = h0Var.f9570a;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    int i10 = 0;
                                    while (true) {
                                        long j7 = jArr[i10];
                                        if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i11 = 8 - ((~(i10 - length)) >>> 31);
                                            for (int i12 = 0; i12 < i11; i12++) {
                                                if ((255 & j7) < 128) {
                                                    n0Var.K0((y0.i0) objArr[(i10 << 3) + i12]);
                                                }
                                                j7 >>= 8;
                                            }
                                            if (i11 != 8) {
                                            }
                                        }
                                        if (i10 != length) {
                                            i10++;
                                        }
                                    }
                                }
                                h0Var.a();
                            }
                        } else {
                            n0Var.v0(q1Var, 9223372034707292159L, 0L);
                            n0Var.V = f10;
                        }
                    }
                }
                return c8.a0.f1343a;
            case Logger.VERBOSE /* 2 */:
                l1 l1Var = ((c1) obj).A0;
                if (l1Var != null) {
                    l1Var.invalidate();
                }
                return c8.a0.f1343a;
            case Logger.DEBUG /* 3 */:
                c1 c1Var = (c1) obj;
                f0 f0Var2 = c1Var.f9264d0;
                try {
                    if (c1Var.A()) {
                        c1Var.w1(true);
                    }
                    return c8.a0.f1343a;
                } catch (Throwable th) {
                    f0Var2.a0(th);
                    throw null;
                }
            case Logger.INFO /* 4 */:
                h1 h1Var = (h1) obj;
                if (h1Var.A()) {
                    h1Var.P.K();
                }
                return c8.a0.f1343a;
            case 5:
                f0 f0Var3 = (f0) obj;
                if (f0Var3.H()) {
                    f0Var3.W(false);
                }
                return c8.a0.f1343a;
            case 6:
                f0 f0Var4 = (f0) obj;
                if (f0Var4.H()) {
                    f0Var4.W(false);
                }
                return c8.a0.f1343a;
            case 7:
                f0 f0Var5 = (f0) obj;
                if (f0Var5.H()) {
                    f0Var5.U(false);
                }
                return c8.a0.f1343a;
            case 8:
                f0 f0Var6 = (f0) obj;
                if (f0Var6.H()) {
                    f0Var6.U(false);
                }
                return c8.a0.f1343a;
            case j1.d.f4947d /* 9 */:
                f0 f0Var7 = (f0) obj;
                if (f0Var7.H()) {
                    f0.V(f0Var7, false, 7);
                }
                return c8.a0.f1343a;
            case j1.d.f4948f /* 10 */:
                f0 f0Var8 = (f0) obj;
                if (f0Var8.H()) {
                    f0.X(f0Var8, false, 7);
                }
                return c8.a0.f1343a;
            default:
                f0 f0Var9 = (f0) obj;
                if (f0Var9.H()) {
                    f0Var9.F();
                }
                return c8.a0.f1343a;
        }
    }
}
