package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r5 implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    public /* synthetic */ r5(Object obj, Object obj2, Object obj3, int i10) {
        this.P = i10;
        this.Q = obj;
        this.S = obj2;
        this.R = obj3;
    }

    @Override // r8.a
    public final Object a() {
        switch (this.P) {
            case 0:
                ka.a(2);
                ((r8.c) this.Q).g((String) this.S);
                ((r8.a) this.R).a();
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                ((r8.c) this.Q).g(((b8.b1) this.S).f870a);
                ((r8.a) this.R).a();
                return c8.a0.f1343a;
            case Logger.VERBOSE /* 2 */:
                ((ag) this.Q).f1449a.g(new tg((String) this.S, (String) this.R));
                return c8.a0.f1343a;
            case Logger.DEBUG /* 3 */:
                ((ag) this.Q).f1449a.g(new rg((String) this.S, ((np) this.R).f1970a, null));
                return c8.a0.f1343a;
            case Logger.INFO /* 4 */:
                r8.c cVar = ((ag) this.Q).f1449a;
                String str = (String) this.S;
                p3 p3Var = (p3) this.R;
                cVar.g(new rg(str, p3Var.f2031a.f1970a, p3Var.f2032b));
                return c8.a0.f1343a;
            default:
                ka.a(2);
                ((r8.a) this.R).a();
                hl hlVar = (hl) this.Q;
                pl plVar = (pl) this.S;
                s8.j.f("t", plVar);
                hlVar.l(false);
                hlVar.m(plVar);
                il e = hlVar.e();
                if (e != null) {
                    hlVar.b(plVar.b(e), null);
                }
                return c8.a0.f1343a;
        }
    }

    public r5(r8.a aVar, hl hlVar, pl plVar) {
        this.P = 5;
        this.R = aVar;
        this.Q = hlVar;
        this.S = plVar;
    }
}
