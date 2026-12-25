package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class tf extends j8.i implements r8.e {
    public final /* synthetic */ int T = 0;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ String W;
    public d9.b1 X;
    public Object Y;
    public Object Z;

    /* renamed from: a0, reason: collision with root package name */
    public Object f2216a0;

    /* renamed from: b0, reason: collision with root package name */
    public Object f2217b0;

    /* renamed from: c0, reason: collision with root package name */
    public Object f2218c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tf(d9.b1 b1Var, String str, h8.c cVar) {
        super(2, cVar);
        this.Y = b1Var;
        this.W = str;
    }

    public static final void r(d9.b1 b1Var, s8.t tVar, s8.t tVar2, String str, int i10) {
        if (b1Var.c()) {
            long j7 = tVar.P + i10;
            tVar.P = j7;
            if (j7 - tVar2.P > 4000000) {
                tVar2.P = j7;
                d9.z.r(h7.f1718b, null, null, new a8(str, j7, null, 1), 3);
                return;
            }
            return;
        }
        throw b1Var.v();
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        d9.x xVar = (d9.x) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.T) {
            case 0:
                return ((tf) m(cVar, xVar)).o(c8.a0.f1343a);
            case BuildConfig.VERSION_CODE /* 1 */:
                return ((tf) m(cVar, xVar)).o(c8.a0.f1343a);
            default:
                return ((tf) m(cVar, xVar)).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                tf tfVar = new tf((d9.b1) this.Y, this.W, cVar);
                tfVar.V = obj;
                return tfVar;
            case BuildConfig.VERSION_CODE /* 1 */:
                tf tfVar2 = new tf((ArrayList) this.Z, (tk) this.f2216a0, (y7.i) this.f2217b0, this.W, (y7.u) this.f2218c0, cVar);
                tfVar2.V = obj;
                return tfVar2;
            default:
                tf tfVar3 = new tf(this.W, (String) this.Y, (k2.z0) this.Z, (k2.z0) this.f2216a0, (k2.z0) this.f2217b0, (k2.z0) this.f2218c0, cVar);
                tfVar3.V = obj;
                return tfVar3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x01bb, code lost:
    
        if (r1 == r7) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:?, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0181, code lost:
    
        if (r2 == r7) goto L66;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0283 A[Catch: Exception -> 0x01eb, bj -> 0x01ee, CancellationException -> 0x0383, TryCatch #5 {bj -> 0x01ee, CancellationException -> 0x0383, Exception -> 0x01eb, blocks: (B:86:0x01e6, B:87:0x02cc, B:89:0x02e8, B:95:0x0209, B:98:0x0353, B:99:0x0248, B:102:0x027f, B:104:0x0283, B:106:0x028b, B:110:0x02af, B:112:0x02be, B:114:0x02c6, B:115:0x02ed, B:117:0x02f9, B:122:0x035a, B:123:0x0363, B:124:0x025a, B:127:0x0265, B:128:0x026a, B:131:0x0279), top: B:80:0x01dd }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02ed A[Catch: Exception -> 0x01eb, bj -> 0x01ee, CancellationException -> 0x0383, TryCatch #5 {bj -> 0x01ee, CancellationException -> 0x0383, Exception -> 0x01eb, blocks: (B:86:0x01e6, B:87:0x02cc, B:89:0x02e8, B:95:0x0209, B:98:0x0353, B:99:0x0248, B:102:0x027f, B:104:0x0283, B:106:0x028b, B:110:0x02af, B:112:0x02be, B:114:0x02c6, B:115:0x02ed, B:117:0x02f9, B:122:0x035a, B:123:0x0363, B:124:0x025a, B:127:0x0265, B:128:0x026a, B:131:0x0279), top: B:80:0x01dd }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x025a A[Catch: Exception -> 0x01eb, bj -> 0x01ee, CancellationException -> 0x0383, TryCatch #5 {bj -> 0x01ee, CancellationException -> 0x0383, Exception -> 0x01eb, blocks: (B:86:0x01e6, B:87:0x02cc, B:89:0x02e8, B:95:0x0209, B:98:0x0353, B:99:0x0248, B:102:0x027f, B:104:0x0283, B:106:0x028b, B:110:0x02af, B:112:0x02be, B:114:0x02c6, B:115:0x02ed, B:117:0x02f9, B:122:0x035a, B:123:0x0363, B:124:0x025a, B:127:0x0265, B:128:0x026a, B:131:0x0279), top: B:80:0x01dd }] */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02e8 A[Catch: Exception -> 0x01eb, bj -> 0x01ee, CancellationException -> 0x0383, TryCatch #5 {bj -> 0x01ee, CancellationException -> 0x0383, Exception -> 0x01eb, blocks: (B:86:0x01e6, B:87:0x02cc, B:89:0x02e8, B:95:0x0209, B:98:0x0353, B:99:0x0248, B:102:0x027f, B:104:0x0283, B:106:0x028b, B:110:0x02af, B:112:0x02be, B:114:0x02c6, B:115:0x02ed, B:117:0x02f9, B:122:0x035a, B:123:0x0363, B:124:0x025a, B:127:0x0265, B:128:0x026a, B:131:0x0279), top: B:80:0x01dd }] */
    /* JADX WARN: Type inference failed for: r22v0 */
    /* JADX WARN: Type inference failed for: r22v1, types: [s8.t] */
    /* JADX WARN: Type inference failed for: r22v5 */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1, types: [s8.t] */
    /* JADX WARN: Type inference failed for: r23v5 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:108:0x034b -> B:86:0x0212). Please report as a decompilation issue!!! */
    @Override // j8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(java.lang.Object r27) {
        /*
            Method dump skipped, instructions count: 910
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.tf.o(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tf(String str, String str2, k2.z0 z0Var, k2.z0 z0Var2, k2.z0 z0Var3, k2.z0 z0Var4, h8.c cVar) {
        super(2, cVar);
        this.W = str;
        this.Y = str2;
        this.Z = z0Var;
        this.f2216a0 = z0Var2;
        this.f2217b0 = z0Var3;
        this.f2218c0 = z0Var4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tf(ArrayList arrayList, tk tkVar, y7.i iVar, String str, y7.u uVar, h8.c cVar) {
        super(2, cVar);
        this.Z = arrayList;
        this.f2216a0 = tkVar;
        this.f2217b0 = iVar;
        this.W = str;
        this.f2218c0 = uVar;
    }
}
