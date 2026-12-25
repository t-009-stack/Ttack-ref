package a1;

import android.os.Trace;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputMethodManager;
import b1.s1;
import com.github.luben.zstd.BuildConfig;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import org.maplibre.android.log.Logger;
import y3.t1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c0 extends s8.k implements r8.a {
    public final /* synthetic */ int Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c0(int i10, Object obj) {
        super(0);
        this.Q = i10;
        this.R = obj;
    }

    /* JADX WARN: Type inference failed for: r15v3, types: [s8.k, r8.a] */
    @Override // r8.a
    public final Object a() {
        boolean z3;
        k2.z zVar;
        boolean z10;
        switch (this.Q) {
            case 0:
                s1 s1Var = (s1) this.R;
                Object c10 = s1Var.c();
                s0 s0Var = s0.R;
                if (c10 == s0Var && s1Var.f668d.getValue() == s0Var) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                return Boolean.valueOf(z3);
            case BuildConfig.VERSION_CODE /* 1 */:
                ((d3.c0) this.R).Q0();
                return c8.a0.f1343a;
            case Logger.VERBOSE /* 2 */:
                g4.b bVar = (g4.b) this.R;
                bVar.f3883g = null;
                Trace.beginSection("OnPositionedDispatch");
                try {
                    bVar.a();
                    Trace.endSection();
                    return c8.a0.f1343a;
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            case Logger.DEBUG /* 3 */:
                k2.j1 j1Var = ((k3.i0) this.R).f5823h;
                c8.a0 a0Var = c8.a0.f1343a;
                j1Var.setValue(a0Var);
                return a0Var;
            case Logger.INFO /* 4 */:
                Object systemService = ((View) ((a8.u0) this.R).R).getContext().getSystemService("input_method");
                s8.j.d("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager", systemService);
                return (InputMethodManager) systemService;
            case 5:
                return new BaseInputConnection(((n4.y) this.R).f6876a, false);
            case 6:
                return ((q3.d) this.R).f7650d;
            case 7:
                return ((q3.i) this.R).O0();
            case 8:
                return (List) this.R;
            case j1.d.f4947d /* 9 */:
                try {
                    return (List) ((s8.k) this.R).a();
                } catch (SSLPeerUnverifiedException unused) {
                    return d8.v.P;
                }
            case j1.d.f4948f /* 10 */:
                v3.c0 c0Var = (v3.c0) this.R;
                if (!((Boolean) c0Var.f9006g.getValue()).booleanValue() && (zVar = c0Var.f9003c) != null) {
                    zVar.l();
                }
                return c8.a0.f1343a;
            case 11:
                v3.j0 a10 = ((v3.m1) this.R).a();
                x3.f0 f0Var = a10.P;
                if (a10.f9035c0 != ((m2.e) ((m2.b) f0Var.o()).Q).R) {
                    y0.h0 h0Var = a10.U;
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
                                        ((v3.c0) objArr[(i10 << 3) + i12]).f9004d = true;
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
                    if (f0Var.X != null) {
                        if (!f0Var.f9312w0.e) {
                            x3.f0.V(f0Var, false, 7);
                        }
                    } else if (!f0Var.q()) {
                        x3.f0.X(f0Var, false, 7);
                    }
                }
                return c8.a0.f1343a;
            case 12:
                x3.j0 j0Var = ((x3.f0) this.R).f9312w0;
                j0Var.f9347p.f9427o0 = true;
                x3.r0 r0Var = j0Var.f9348q;
                if (r0Var != null) {
                    r0Var.f9387i0 = true;
                }
                return c8.a0.f1343a;
            case 13:
                return (e3.c) this.R;
            case 14:
                d9.z.e(((y3.m0) this.R).R, null);
                return c8.a0.f1343a;
            case j1.d.f4950h /* 15 */:
                return c8.a0.f1343a;
            case 16:
                t2.c cVar = (t2.c) ((t1) this.R).f9838a.Q;
                if (!cVar.Q) {
                    if (cVar.R) {
                        u2.a.a("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
                    }
                    cVar.a();
                    cVar.R = true;
                }
                return c8.a0.f1343a;
            default:
                y4.w wVar = (y4.w) this.R;
                v3.u j9 = y4.w.j(wVar);
                if (j9 == null || !j9.F()) {
                    j9 = null;
                }
                if (j9 != null && wVar.m12getPopupContentSizebOM6tXw() != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public c0(r8.a aVar) {
        super(0);
        this.Q = 9;
        this.R = (s8.k) aVar;
    }
}
