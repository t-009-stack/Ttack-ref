package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.io.File;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e0 extends j8.i implements r8.e {
    public final /* synthetic */ int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e0(Object obj, Object obj2, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.V = obj;
        this.W = obj2;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        d9.x xVar = (d9.x) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.T) {
            case 0:
                e0 e0Var = (e0) m(cVar, xVar);
                c8.a0 a0Var = c8.a0.f1343a;
                e0Var.o(a0Var);
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                e0 e0Var2 = (e0) m(cVar, xVar);
                c8.a0 a0Var2 = c8.a0.f1343a;
                e0Var2.o(a0Var2);
                return a0Var2;
            case Logger.VERBOSE /* 2 */:
                return ((e0) m(cVar, xVar)).o(c8.a0.f1343a);
            case Logger.DEBUG /* 3 */:
                return ((e0) m(cVar, xVar)).o(c8.a0.f1343a);
            case Logger.INFO /* 4 */:
                e0 e0Var3 = (e0) m(cVar, xVar);
                c8.a0 a0Var3 = c8.a0.f1343a;
                e0Var3.o(a0Var3);
                return a0Var3;
            default:
                return ((e0) m(cVar, xVar)).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                return new e0((v0) this.U, (Integer) this.V, (String) this.W, cVar, 0);
            case BuildConfig.VERSION_CODE /* 1 */:
                return new e0((File) this.U, (File) this.V, (r8.c) this.W, cVar, 1);
            case Logger.VERBOSE /* 2 */:
                e0 e0Var = new e0((String) this.W, (gj) this.V, cVar);
                e0Var.U = obj;
                return e0Var;
            case Logger.DEBUG /* 3 */:
                e0 e0Var2 = new e0((ab) this.V, (String) this.W, cVar, 3);
                e0Var2.U = obj;
                return e0Var2;
            case Logger.INFO /* 4 */:
                return new e0((x3.s1) this.U, (h2.l) this.V, (h2.a8) this.W, cVar, 4);
            default:
                e0 e0Var3 = new e0((r3.y) this.V, (s1.w0) this.W, cVar, 5);
                e0Var3.U = obj;
                return e0Var3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:58:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v16, types: [c8.l] */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v22, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v24, types: [java.io.File] */
    @Override // j8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 584
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.e0.o(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e0(Object obj, Object obj2, Object obj3, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.U = obj;
        this.V = obj2;
        this.W = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(String str, gj gjVar, h8.c cVar) {
        super(2, cVar);
        this.T = 2;
        this.W = str;
        this.V = gjVar;
    }
}
