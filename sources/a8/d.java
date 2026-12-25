package a8;

import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.jp;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d extends j8.h implements r8.e {
    public final /* synthetic */ int R;
    public int S;
    public Object T;
    public Object U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public d(h8.h hVar, r8.e eVar, h8.c cVar) {
        super(2, cVar);
        this.R = 3;
        this.U = hVar;
        this.V = (j8.h) eVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        switch (this.R) {
            case 0:
                return ((d) m((h8.c) obj2, (z8.i) obj)).o(c8.a0.f1343a);
            case BuildConfig.VERSION_CODE /* 1 */:
                return ((d) m((h8.c) obj2, (r3.k0) obj)).o(c8.a0.f1343a);
            case Logger.VERBOSE /* 2 */:
                return ((d) m((h8.c) obj2, (r3.k0) obj)).o(c8.a0.f1343a);
            case Logger.DEBUG /* 3 */:
                return ((d) m((h8.c) obj2, (r3.k0) obj)).o(c8.a0.f1343a);
            case Logger.INFO /* 4 */:
                return ((d) m((h8.c) obj2, (z8.i) obj)).o(c8.a0.f1343a);
            case 5:
                return ((d) m((h8.c) obj2, (r3.k0) obj)).o(c8.a0.f1343a);
            default:
                return ((d) m((h8.c) obj2, (r3.k0) obj)).o(c8.a0.f1343a);
        }
    }

    /* JADX WARN: Type inference failed for: r3v8, types: [j8.h, r8.e] */
    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.R) {
            case 0:
                d dVar = new d((String) this.V, cVar, 0);
                dVar.T = obj;
                return dVar;
            case BuildConfig.VERSION_CODE /* 1 */:
                d dVar2 = new d((k2.f1) this.U, (k2.f1) this.V, cVar, 1);
                dVar2.T = obj;
                return dVar2;
            case Logger.VERBOSE /* 2 */:
                d dVar3 = new d((d2.d1) this.U, (d2.b0) this.V, cVar, 2);
                dVar3.T = obj;
                return dVar3;
            case Logger.DEBUG /* 3 */:
                d dVar4 = new d((h8.h) this.U, (r8.e) this.V, cVar);
                dVar4.T = obj;
                return dVar4;
            case Logger.INFO /* 4 */:
                d dVar5 = new d((jp) this.V, cVar, 4);
                dVar5.U = obj;
                return dVar5;
            case 5:
                d dVar6 = new d((r3.m) this.U, (a9.l) this.V, cVar, 5);
                dVar6.T = obj;
                return dVar6;
            default:
                d dVar7 = new d((s1.w0) this.V, cVar, 6);
                dVar7.T = obj;
                return dVar7;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:113:0x01f0, code lost:
    
        if (r0 != r3) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0203, code lost:
    
        if (r0 == r3) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x024d, code lost:
    
        if (r2 == r0) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:?, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x023d, code lost:
    
        if (r4 == r0) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0064, code lost:
    
        if (r7 != r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x02a7, code lost:
    
        if (r4 == r3) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x039c, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:?, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x029a, code lost:
    
        if (f1.a3.c(r2, r19, 2) == r3) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0049, code lost:
    
        if (r6 == r0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00cb, code lost:
    
        if (r6 != r0) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0123, code lost:
    
        if (r3 == r0) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:?, code lost:
    
        return r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01d7 A[Catch: CancellationException -> 0x01be, TRY_ENTER, TryCatch #0 {CancellationException -> 0x01be, blocks: (B:107:0x01d7, B:112:0x01e5, B:119:0x01ba, B:121:0x01c5), top: B:97:0x019e }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0208 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v22, types: [j8.h, r8.e] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.util.List, java.util.Collection, java.lang.Object, java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r10v11, types: [java.util.List, java.util.Collection, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v29, types: [java.util.List, java.util.Collection, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v25, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v51 */
    /* JADX WARN: Type inference failed for: r6v52 */
    /* JADX WARN: Type inference failed for: r6v53 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.util.List, java.util.Collection, java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:109:0x0203 -> B:88:0x01d1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0064 -> B:8:0x0068). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:162:0x02a7 -> B:136:0x02ac). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x0123 -> B:32:0x0127). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x0190 -> B:70:0x0191). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:95:0x01f0 -> B:88:0x01d1). Please report as a decompilation issue!!! */
    @Override // j8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 1000
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a8.d.o(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(Object obj, h8.c cVar, int i10) {
        super(2, cVar);
        this.R = i10;
        this.V = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(Object obj, Object obj2, h8.c cVar, int i10) {
        super(2, cVar);
        this.R = i10;
        this.U = obj;
        this.V = obj2;
    }
}
