package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v7 extends j8.i implements r8.e {
    public final /* synthetic */ int T;
    public long U;
    public int V;
    public final /* synthetic */ Object W;
    public /* synthetic */ Object X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v7(o7 o7Var, String str, h8.c cVar) {
        super(2, cVar);
        this.T = 1;
        this.W = o7Var;
        this.X = str;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        d9.x xVar = (d9.x) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.T) {
            case 0:
                return ((v7) m(cVar, xVar)).o(c8.a0.f1343a);
            case BuildConfig.VERSION_CODE /* 1 */:
                return ((v7) m(cVar, xVar)).o(c8.a0.f1343a);
            default:
                return ((v7) m(cVar, xVar)).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                v7 v7Var = new v7((o7) this.W, this.U, cVar, 0);
                v7Var.X = obj;
                return v7Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                return new v7((o7) this.W, (String) this.X, cVar);
            default:
                v7 v7Var2 = new v7((f1.r0) this.W, this.U, cVar, 2);
                v7Var2.X = obj;
                return v7Var2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0298 A[Catch: all -> 0x029c, LOOP:3: B:112:0x0292->B:115:0x0298, LOOP_END, TRY_LEAVE, TryCatch #3 {all -> 0x029c, blocks: (B:113:0x0292, B:115:0x0298), top: B:112:0x0292 }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x029f A[SYNTHETIC] */
    @Override // j8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 780
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.v7.o(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v7(Object obj, long j7, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.W = obj;
        this.U = j7;
    }
}
