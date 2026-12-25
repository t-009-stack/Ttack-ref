package o0;

import android.os.Trace;
import d8.v;
import f0.c0;
import i4.f0;
import i4.g;
import i4.p0;
import java.util.List;
import java.util.Map;
import m4.o;
import n0.k;
import u4.m;
import w2.l;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class f implements Runnable {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;

    public /* synthetic */ f(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i10) {
        this.P = i10;
        this.Q = obj;
        this.R = obj2;
        this.S = obj3;
        this.T = obj4;
        this.U = obj5;
        this.V = obj6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w2.b bVar;
        w2.b C;
        switch (this.P) {
            case 0:
                ((cc.a) this.Q).n((c0) this.R, (c0) this.S, (k) this.T, (k) this.U, (Map.Entry) this.V);
                return;
            default:
                p0 p0Var = (p0) this.Q;
                m mVar = (m) this.R;
                List list = (List) this.S;
                g gVar = (g) this.T;
                u4.c cVar = (u4.c) this.U;
                o oVar = (o) this.V;
                Trace.beginSection("BackgroundTextMeasurement");
                try {
                    w2.f j7 = l.j();
                    if (j7 instanceof w2.b) {
                        bVar = (w2.b) j7;
                    } else {
                        bVar = null;
                    }
                    if (bVar != null && (C = bVar.C(null, null)) != null) {
                        try {
                            w2.f j9 = C.j();
                            try {
                                p0 h6 = f0.h(p0Var, mVar);
                                if (list == null) {
                                    list = v.P;
                                }
                                new cc.a(gVar, h6, list, cVar, oVar).c();
                                w2.f.q(j9);
                                C.w().d();
                                Trace.endSection();
                                return;
                            } catch (Throwable th) {
                                w2.f.q(j9);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } finally {
                                C.c();
                            }
                        }
                    }
                    throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
                } catch (Throwable th3) {
                    Trace.endSection();
                    throw th3;
                }
        }
    }
}
