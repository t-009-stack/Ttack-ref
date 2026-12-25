package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.Iterator;
import java.util.List;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class c implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;

    public /* synthetic */ c(int i10, int i11) {
        this.P = i11;
        this.Q = i10;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        int i10;
        int i11 = this.P;
        r8.c cVar = null;
        c8.a0 a0Var = c8.a0.f1343a;
        int i12 = this.Q;
        switch (i11) {
            case 0:
                a9.j jVar = (a9.j) obj;
                s8.j.f("m", jVar);
                List q02 = a9.n.q0((CharSequence) ((a9.h) jVar.a()).get(1), new char[]{','}, 6);
                if (!q02.isEmpty()) {
                    Iterator it = q02.iterator();
                    while (it.hasNext()) {
                        Integer T = a9.u.T(a9.n.y0((String) it.next()).toString());
                        if (T != null) {
                            i10 = T.intValue();
                        } else {
                            i10 = 0;
                        }
                        if (1 > i10 || i10 > i12) {
                            return BuildConfig.FLAVOR;
                        }
                    }
                }
                return jVar.c();
            case BuildConfig.VERSION_CODE /* 1 */:
                f4.a0 a0Var2 = (f4.a0) obj;
                s8.j.f("$this$clearAndSetSemantics", a0Var2);
                f4.x.c(a0Var2, e9.F1("{0} unread", new Object[]{Integer.valueOf(i12)}, null, null, 28));
                return a0Var;
            case Logger.VERBOSE /* 2 */:
                return Integer.valueOf(((Integer) obj).intValue() * i12);
            case Logger.DEBUG /* 3 */:
                return Integer.valueOf((-((Integer) obj).intValue()) * i12);
            case Logger.INFO /* 4 */:
                f4.a0 a0Var3 = (f4.a0) obj;
                s8.j.f("$this$semantics", a0Var3);
                f4.x.c(a0Var3, nn.B(i12));
                return a0Var;
            case 5:
                ((Integer) obj).intValue();
                return Integer.valueOf(i12);
            case 6:
                f4.x.k((f4.a0) obj, i12 + 1.0f);
                return a0Var;
            case 7:
                f4.x.k((f4.a0) obj, 12 + i12);
                return a0Var;
            default:
                n1.m0 m0Var = (n1.m0) obj;
                w2.f e = w2.q.e();
                if (e != null) {
                    cVar = e.e();
                }
                w2.q.k(e, w2.q.h(e), cVar);
                int i13 = m0Var.f6762a;
                if (i13 == -1) {
                    i13 = 2;
                }
                for (int i14 = 0; i14 < i13; i14++) {
                    m0Var.a(i12 + i14);
                }
                return a0Var;
        }
    }

    public /* synthetic */ c(l1.w wVar, int i10) {
        this.P = 8;
        this.Q = i10;
    }
}
