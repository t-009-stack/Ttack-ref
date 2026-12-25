package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class qc extends j8.i implements r8.e {
    public final /* synthetic */ int T = 1;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public int X;
    public Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qc(int i10, h8.c cVar, String str) {
        super(2, cVar);
        this.W = str;
        this.X = i10;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        switch (this.T) {
            case 0:
                return ((qc) m((h8.c) obj2, (f9.q) obj)).o(c8.a0.f1343a);
            case BuildConfig.VERSION_CODE /* 1 */:
                return ((qc) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case Logger.VERBOSE /* 2 */:
                return ((qc) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            default:
                return ((qc) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                qc qcVar = new qc((rc) this.Y, (String) this.W, this.X, cVar);
                qcVar.V = obj;
                return qcVar;
            case BuildConfig.VERSION_CODE /* 1 */:
                qc qcVar2 = new qc(this.X, cVar, (String) this.W);
                qcVar2.V = obj;
                return qcVar2;
            case Logger.VERBOSE /* 2 */:
                return new qc((List) this.V, (k2.z0) this.Y, (k2.g1) this.W, cVar);
            default:
                return new qc((l1.w) this.V, this.X, (x8.d) this.Y, (i2.z) this.W, cVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x024d A[LOOP:7: B:118:0x024b->B:119:0x024d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x030b  */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v22, types: [java.util.ArrayList] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x009a -> B:18:0x009e). Please report as a decompilation issue!!! */
    @Override // j8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 958
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.qc.o(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qc(rc rcVar, String str, int i10, h8.c cVar) {
        super(2, cVar);
        this.Y = rcVar;
        this.W = str;
        this.X = i10;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qc(List list, k2.z0 z0Var, k2.g1 g1Var, h8.c cVar) {
        super(2, cVar);
        this.V = list;
        this.Y = z0Var;
        this.W = g1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qc(l1.w wVar, int i10, x8.d dVar, i2.z zVar, h8.c cVar) {
        super(2, cVar);
        this.V = wVar;
        this.X = i10;
        this.Y = dVar;
        this.W = zVar;
    }
}
