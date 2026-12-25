package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import java.util.Set;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class z3 implements r8.e {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ int S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    public /* synthetic */ z3(r9 r9Var, j9 j9Var, int i10, Set set, r8.c cVar, int i11) {
        this.P = 2;
        this.T = r9Var;
        this.R = j9Var;
        this.S = i10;
        this.Q = set;
        this.U = cVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Integer) obj2).getClass();
                w5.m((List) this.T, (r8.a) this.R, (y2.r) this.Q, (s2.d) this.U, (k2.r) obj, k2.s.G(3073), this.S);
                break;
            case BuildConfig.VERSION_CODE /* 1 */:
                ((Integer) obj2).getClass();
                w5.I((String) this.T, (y2.r) this.Q, (r8.a) this.R, (r8.a) this.U, (k2.r) obj, k2.s.G(this.S | 1));
                break;
            case Logger.VERBOSE /* 2 */:
                ((Integer) obj2).getClass();
                int G = k2.s.G(24577);
                e9.f((r9) this.T, (j9) this.R, this.S, (Set) this.Q, (r8.c) this.U, (k2.r) obj, G);
                break;
            case Logger.DEBUG /* 3 */:
                ((Integer) obj2).intValue();
                lk.d((String) this.T, (t3) this.R, (String) this.Q, (String) this.U, (k2.r) obj, k2.s.G(this.S | 1));
                break;
            case Logger.INFO /* 4 */:
                ((Integer) obj2).intValue();
                nn.p((String) this.T, (String) this.Q, (String) this.U, (r8.a) this.R, (k2.r) obj, k2.s.G(this.S | 1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                d2.f1.b((y2.r) this.Q, (d2.x) this.T, (r8.c) this.R, (s2.d) this.U, (k2.r) obj, k2.s.G(this.S | 1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                h2.i.d((r8.a) this.R, (y2.r) this.Q, (y4.t) this.T, (s2.d) this.U, (k2.r) obj, k2.s.G(this.S | 1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                i2.h.a((y4.y) this.T, (s2.d) this.U, (h2.j8) this.R, (s2.d) this.Q, (k2.r) obj, k2.s.G(this.S | 1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                ((s2.d) this.U).m((z1.b) this.T, this.R, this.Q, (k2.r) obj, k2.s.G(this.S) | 1);
                break;
            default:
                ((Integer) obj2).getClass();
                f2.d.d((Boolean) this.T, this.R, (androidx.lifecycle.t) this.Q, (r8.c) this.U, (k2.r) obj, k2.s.G(this.S | 1));
                break;
        }
        return c8.a0.f1343a;
    }

    public /* synthetic */ z3(Object obj, Object obj2, Object obj3, Object obj4, int i10, int i11) {
        this.P = i11;
        this.T = obj;
        this.R = obj2;
        this.Q = obj3;
        this.U = obj4;
        this.S = i10;
    }

    public /* synthetic */ z3(String str, String str2, String str3, r8.a aVar, int i10) {
        this.P = 4;
        this.T = str;
        this.Q = str2;
        this.U = str3;
        this.R = aVar;
        this.S = i10;
    }

    public /* synthetic */ z3(String str, y2.r rVar, r8.a aVar, r8.a aVar2, int i10) {
        this.P = 1;
        this.T = str;
        this.Q = rVar;
        this.R = aVar;
        this.U = aVar2;
        this.S = i10;
    }

    public /* synthetic */ z3(List list, r8.a aVar, y2.r rVar, s2.d dVar, int i10, int i11) {
        this.P = 0;
        this.T = list;
        this.R = aVar;
        this.Q = rVar;
        this.U = dVar;
        this.S = i11;
    }

    public /* synthetic */ z3(r8.a aVar, y2.r rVar, y4.t tVar, s2.d dVar, int i10) {
        this.P = 6;
        this.R = aVar;
        this.Q = rVar;
        this.T = tVar;
        this.U = dVar;
        this.S = i10;
    }

    public /* synthetic */ z3(s2.d dVar, z1.b bVar, Object obj, Object obj2, int i10) {
        this.P = 8;
        this.U = dVar;
        this.T = bVar;
        this.R = obj;
        this.Q = obj2;
        this.S = i10;
    }

    public /* synthetic */ z3(y2.r rVar, d2.x xVar, r8.c cVar, s2.d dVar, int i10) {
        this.P = 5;
        this.Q = rVar;
        this.T = xVar;
        this.R = cVar;
        this.U = dVar;
        this.S = i10;
    }

    public /* synthetic */ z3(y4.y yVar, s2.d dVar, h2.j8 j8Var, s2.d dVar2, int i10) {
        this.P = 7;
        this.T = yVar;
        this.U = dVar;
        this.R = j8Var;
        this.Q = dVar2;
        this.S = i10;
    }
}
