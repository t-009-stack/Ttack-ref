package b1;

import android.view.View;
import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.p8;
import java.util.List;
import org.maplibre.android.log.Logger;
import y3.t2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g extends j8.i implements r8.e {
    public final /* synthetic */ int T;
    public Object U;
    public int V;
    public Object W;
    public Object X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    /* renamed from: a0, reason: collision with root package name */
    public final /* synthetic */ Object f604a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public g(t0 t0Var, r8.c cVar, h8.c cVar2) {
        super(2, cVar2);
        this.T = 1;
        q0 q0Var = q0.P;
        this.Z = t0Var;
        this.f604a0 = (j8.i) cVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        d9.x xVar = (d9.x) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.T) {
            case 0:
                return ((g) m(cVar, xVar)).o(c8.a0.f1343a);
            case BuildConfig.VERSION_CODE /* 1 */:
                return ((g) m(cVar, xVar)).o(c8.a0.f1343a);
            case Logger.VERBOSE /* 2 */:
                return ((g) m(cVar, xVar)).o(c8.a0.f1343a);
            case Logger.DEBUG /* 3 */:
                return ((g) m(cVar, xVar)).o(c8.a0.f1343a);
            case Logger.INFO /* 4 */:
                return ((g) m(cVar, xVar)).o(c8.a0.f1343a);
            default:
                return ((g) m(cVar, xVar)).o(c8.a0.f1343a);
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [j8.i, r8.c] */
    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        int i10 = this.T;
        Object obj2 = this.f604a0;
        Object obj3 = this.Z;
        switch (i10) {
            case 0:
                g gVar = new g((f9.g) this.X, (d) this.Y, (k2.z0) obj3, (k2.z0) obj2, cVar);
                gVar.U = obj;
                return gVar;
            case BuildConfig.VERSION_CODE /* 1 */:
                q0 q0Var = q0.P;
                g gVar2 = new g((t0) obj3, (j8.i) obj2, cVar);
                gVar2.Y = obj;
                return gVar2;
            case Logger.VERBOSE /* 2 */:
                return new g((p8) this.Y, (String) obj3, (p8) obj2, cVar);
            case Logger.DEBUG /* 3 */:
                return new g((r8.c) this.W, (List) this.U, (y7.r) this.X, (k2.z0) obj3, (k2.z0) obj2, (k2.z0) this.Y, cVar);
            case Logger.INFO /* 4 */:
                g gVar3 = new g((r3.y) this.W, (r8.f) this.X, (r8.c) this.Y, (r8.c) obj3, (r8.c) obj2, cVar, 4);
                gVar3.U = obj;
                return gVar3;
            default:
                g gVar4 = new g((a9.l) this.W, (k2.x1) this.X, (androidx.lifecycle.t) this.Y, (t2) obj3, (View) obj2, cVar, 5);
                gVar4.U = obj;
                return gVar4;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x0196, code lost:
    
        if (r0 == r12) goto L73;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0420 A[Catch: all -> 0x01f9, TryCatch #13 {all -> 0x01f9, blocks: (B:98:0x01f2, B:101:0x03a1, B:120:0x03d8, B:107:0x0405, B:108:0x041a, B:110:0x0420, B:112:0x042e, B:114:0x0438, B:117:0x043c, B:130:0x0213, B:132:0x0294, B:133:0x02a9, B:135:0x02af, B:137:0x02bd, B:139:0x02c3, B:142:0x02c9, B:147:0x0302, B:149:0x0311, B:151:0x0317, B:153:0x031d, B:158:0x0337, B:160:0x0343, B:161:0x0369, B:167:0x0367, B:184:0x0232, B:186:0x0238, B:189:0x024c, B:191:0x0250, B:192:0x0268, B:195:0x0280, B:198:0x0273), top: B:92:0x01e3 }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x05d3  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x05c9  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x05ff  */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v8, types: [h8.c] */
    /* JADX WARN: Type inference failed for: r10v9, types: [java.util.concurrent.CancellationException] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v16, types: [r8.c] */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v44, types: [d9.b1] */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r2v47, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v49, types: [d9.b1] */
    /* JADX WARN: Type inference failed for: r2v51, types: [d9.b1] */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:263:0x05c7 -> B:254:0x05cb). Please report as a decompilation issue!!! */
    @Override // j8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 1552
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b1.g.o(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(p8 p8Var, String str, p8 p8Var2, h8.c cVar) {
        super(2, cVar);
        this.T = 2;
        this.Y = p8Var;
        this.Z = str;
        this.f604a0 = p8Var2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(f9.g gVar, d dVar, k2.z0 z0Var, k2.z0 z0Var2, h8.c cVar) {
        super(2, cVar);
        this.T = 0;
        this.X = gVar;
        this.Y = dVar;
        this.Z = z0Var;
        this.f604a0 = z0Var2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.W = obj;
        this.X = obj2;
        this.Y = obj3;
        this.Z = obj4;
        this.f604a0 = obj5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(r8.c cVar, List list, y7.r rVar, k2.z0 z0Var, k2.z0 z0Var2, k2.z0 z0Var3, h8.c cVar2) {
        super(2, cVar2);
        this.T = 3;
        this.W = cVar;
        this.U = list;
        this.X = rVar;
        this.Z = z0Var;
        this.f604a0 = z0Var2;
        this.Y = z0Var3;
    }
}
