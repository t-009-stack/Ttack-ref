package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g0 extends j8.i implements r8.e {
    public final /* synthetic */ int T;
    public int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g0(int i10, h8.c cVar, int i11) {
        super(i10, cVar);
        this.T = i11;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        switch (this.T) {
            case 0:
                return ((g0) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case BuildConfig.VERSION_CODE /* 1 */:
                return ((g0) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case Logger.VERBOSE /* 2 */:
                ((g0) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
                return i8.a.P;
            case Logger.DEBUG /* 3 */:
                return ((g0) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case Logger.INFO /* 4 */:
                return ((g0) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case 5:
                return ((g0) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case 6:
                return ((g0) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case 7:
                return ((g0) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case 8:
                return ((g0) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case j1.d.f4947d /* 9 */:
                return ((g0) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            default:
                return ((g0) m((h8.c) obj2, Integer.valueOf(((Number) obj).intValue()))).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        int i10 = 2;
        switch (this.T) {
            case 0:
                return new g0(i10, cVar, 0);
            case BuildConfig.VERSION_CODE /* 1 */:
                return new g0(i10, cVar, 1);
            case Logger.VERBOSE /* 2 */:
                h0 h0Var = h0.f1687a;
                return new g0(cVar);
            case Logger.DEBUG /* 3 */:
                return new g0(i10, cVar, 3);
            case Logger.INFO /* 4 */:
                return new g0(i10, cVar, 4);
            case 5:
                return new g0(i10, cVar, 5);
            case 6:
                return new g0(i10, cVar, 6);
            case 7:
                return new g0(i10, cVar, 7);
            case 8:
                return new g0(i10, cVar, 8);
            case j1.d.f4947d /* 9 */:
                return new g0(i10, cVar, 9);
            default:
                g0 g0Var = new g0(i10, cVar, 10);
                g0Var.U = ((Number) obj).intValue();
                return g0Var;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:108:0x020d, code lost:
    
        if (r0 == i8.a.P) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x00c9, code lost:
    
        if (r0.g(r21) == r2) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x020f, code lost:
    
        if (r0 == r2) goto L104;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v36, types: [c8.l] */
    /* JADX WARN: Type inference failed for: r0v41, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v0, types: [d8.v] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
    @Override // j8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 976
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.g0.o(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(h8.c cVar) {
        super(2, cVar);
        this.T = 2;
        h0 h0Var = h0.f1687a;
    }
}
