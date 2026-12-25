package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class ee extends j8.i implements r8.e {
    public final /* synthetic */ int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ee(ab abVar, List list, ArrayList arrayList, String str, h8.c cVar) {
        super(2, cVar);
        this.T = 1;
        this.W = abVar;
        this.X = list;
        this.Y = arrayList;
        this.V = str;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        d9.x xVar = (d9.x) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.T) {
            case 0:
                return ((ee) m(cVar, xVar)).o(c8.a0.f1343a);
            case BuildConfig.VERSION_CODE /* 1 */:
                return ((ee) m(cVar, xVar)).o(c8.a0.f1343a);
            case Logger.VERBOSE /* 2 */:
                ee eeVar = (ee) m(cVar, xVar);
                c8.a0 a0Var = c8.a0.f1343a;
                eeVar.o(a0Var);
                return a0Var;
            default:
                return ((ee) m(cVar, xVar)).o(c8.a0.f1343a);
        }
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List, java.lang.Object] */
    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                ee eeVar = new ee((y7.i) this.W, (String) this.V, (y7.o1) this.X, (y7.g) this.Y, cVar, 0);
                eeVar.U = obj;
                return eeVar;
            case BuildConfig.VERSION_CODE /* 1 */:
                ee eeVar2 = new ee((ab) this.W, this.X, (ArrayList) this.Y, (String) this.V, cVar);
                eeVar2.U = obj;
                return eeVar2;
            case Logger.VERBOSE /* 2 */:
                return new ee((Long) this.U, (i2.w) this.W, (i2.d0) this.V, (Locale) this.X, (k2.z0) this.Y, cVar);
            default:
                ee eeVar3 = new ee((p1.g) this.W, (x3.c1) this.V, (c3.b) this.X, (a8.e1) this.Y, cVar, 3);
                eeVar3.U = obj;
                return eeVar3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:140:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03a5 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v2, types: [d8.v] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.util.Collection, java.lang.Object, java.lang.Iterable] */
    @Override // j8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(java.lang.Object r33) {
        /*
            Method dump skipped, instructions count: 1024
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.ee.o(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ee(Long l10, i2.w wVar, i2.d0 d0Var, Locale locale, k2.z0 z0Var, h8.c cVar) {
        super(2, cVar);
        this.T = 2;
        this.U = l10;
        this.W = wVar;
        this.V = d0Var;
        this.X = locale;
        this.Y = z0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ee(Object obj, Object obj2, Object obj3, Object obj4, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.W = obj;
        this.V = obj2;
        this.X = obj3;
        this.Y = obj4;
    }
}
