package ba;

import com.github.luben.zstd.BuildConfig;
import java.io.IOException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i extends x9.a {
    public final /* synthetic */ int e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f1100f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f1101g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(String str, Object obj, Object obj2, int i10) {
        super(str, true);
        this.e = i10;
        this.f1100f = obj;
        this.f1101g = obj2;
    }

    @Override // x9.a
    public final long a() {
        long a10;
        int i10;
        x[] xVarArr;
        switch (this.e) {
            case 0:
                p pVar = (p) this.f1100f;
                pVar.P.a(pVar, (b0) ((a9.l) this.f1101g).Q);
                return -1L;
            case BuildConfig.VERSION_CODE /* 1 */:
                try {
                    ((p) this.f1100f).P.b((x) this.f1101g);
                } catch (IOException e) {
                    ca.m mVar = ca.m.f1387a;
                    ca.m mVar2 = ca.m.f1387a;
                    String str = "Http2Connection.Listener failure for " + ((p) this.f1100f).R;
                    mVar2.getClass();
                    ca.m.i(str, 4, e);
                    try {
                        ((x) this.f1101g).c(2, e);
                    } catch (IOException unused) {
                    }
                }
                return -1L;
            default:
                k kVar = (k) this.f1100f;
                b0 b0Var = (b0) this.f1101g;
                a9.l lVar = new a9.l();
                p pVar2 = (p) kVar.R;
                synchronized (pVar2.f1125l0) {
                    synchronized (pVar2) {
                        try {
                            b0 b0Var2 = pVar2.f1119f0;
                            b0 b0Var3 = new b0();
                            b0Var3.b(b0Var2);
                            b0Var3.b(b0Var);
                            lVar.Q = b0Var3;
                            a10 = b0Var3.a() - b0Var2.a();
                            i10 = 0;
                            if (a10 != 0 && !pVar2.Q.isEmpty()) {
                                xVarArr = (x[]) pVar2.Q.values().toArray(new x[0]);
                                b0 b0Var4 = (b0) lVar.Q;
                                s8.j.f("<set-?>", b0Var4);
                                pVar2.f1119f0 = b0Var4;
                                pVar2.Y.c(new i(pVar2.R + " onSettings", pVar2, lVar, i10), 0L);
                            }
                            xVarArr = null;
                            b0 b0Var42 = (b0) lVar.Q;
                            s8.j.f("<set-?>", b0Var42);
                            pVar2.f1119f0 = b0Var42;
                            pVar2.Y.c(new i(pVar2.R + " onSettings", pVar2, lVar, i10), 0L);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    try {
                        pVar2.f1125l0.c((b0) lVar.Q);
                    } catch (IOException e10) {
                        pVar2.c(2, 2, e10);
                    }
                }
                if (xVarArr != null) {
                    int length = xVarArr.length;
                    while (i10 < length) {
                        x xVar = xVarArr[i10];
                        synchronized (xVar) {
                            xVar.f1140f += a10;
                            if (a10 > 0) {
                                xVar.notifyAll();
                            }
                        }
                        i10++;
                    }
                }
                return -1L;
        }
    }
}
