package b2;

import a1.e0;
import android.net.Uri;
import android.view.textclassifier.TextClassifier;
import b1.y0;
import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.gj;
import com.oxprobabillity.hardtack.i7;
import com.oxprobabillity.hardtack.t1;
import com.oxprobabillity.hardtack.v0;
import com.oxprobabillity.hardtack.z1;
import d1.g1;
import d1.k1;
import d9.b1;
import f1.j2;
import f1.q2;
import h2.l6;
import h2.m6;
import java.util.List;
import k2.h1;
import k2.j1;
import k2.q1;
import k2.z0;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c extends j8.i implements r8.e {
    public final /* synthetic */ int T;
    public int U;
    public Object V;
    public Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(int i10, h8.c cVar, int i11) {
        super(i10, cVar);
        this.T = i11;
    }

    private final Object r(Object obj) {
        m6 m6Var = (m6) this.V;
        j1 j1Var = m6Var.f4300b0;
        i8.a aVar = i8.a.P;
        int i10 = this.U;
        if (i10 != 0) {
            if (i10 == 1) {
                za.b.H(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            za.b.H(obj);
            j1Var.setValue(Boolean.TRUE);
            k1 k1Var = m6Var.f4305g0;
            l6 l6Var = m6Var.f4304f0;
            g1 g1Var = g1.Q;
            e0 e0Var = (e0) this.W;
            this.U = 1;
            k1Var.getClass();
            if (d9.z.f(new d1.j1(g1Var, k1Var, e0Var, l6Var, null), this) == aVar) {
                return aVar;
            }
        }
        j1Var.setValue(Boolean.FALSE);
        return c8.a0.f1343a;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        switch (this.T) {
            case 0:
                return ((c) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case BuildConfig.VERSION_CODE /* 1 */:
                ((c) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
                return i8.a.P;
            case Logger.VERBOSE /* 2 */:
                ((c) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
                return i8.a.P;
            case Logger.DEBUG /* 3 */:
                return ((c) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case Logger.INFO /* 4 */:
                c cVar = (c) m((h8.c) obj2, (d9.x) obj);
                c8.a0 a0Var = c8.a0.f1343a;
                cVar.o(a0Var);
                return a0Var;
            case 5:
                return ((c) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case 6:
                return ((c) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case 7:
                return ((c) m((h8.c) obj2, (q1) obj)).o(c8.a0.f1343a);
            case 8:
                return ((c) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case j1.d.f4947d /* 9 */:
                return ((c) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case j1.d.f4948f /* 10 */:
                return ((c) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case 11:
                return ((c) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case 12:
                return ((c) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case 13:
                return ((c) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case 14:
                return ((c) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case j1.d.f4950h /* 15 */:
                return ((c) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case 16:
                return ((c) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case 17:
                return ((c) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case 18:
                return ((c) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case 19:
                return ((c) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case 20:
                return ((c) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case 21:
                return ((c) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case 22:
                return ((c) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case 23:
                return ((c) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case 24:
                return ((c) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case 25:
                return ((c) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case 26:
                return ((c) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case 27:
                return ((c) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case 28:
                return ((c) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            default:
                return ((c) m((h8.c) obj2, (f9.q) obj)).o(c8.a0.f1343a);
        }
    }

    /* JADX WARN: Type inference failed for: r2v34, types: [j8.i, r8.e] */
    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        int i10 = 2;
        switch (this.T) {
            case 0:
                return new c((f) this.V, (s) this.W, cVar, 0);
            case BuildConfig.VERSION_CODE /* 1 */:
                return new c((b1) this.V, (o) this.W, cVar, 1);
            case Logger.VERBOSE /* 2 */:
                return new c((u) this.V, (b1.f) this.W, cVar, i10);
            case Logger.DEBUG /* 3 */:
                return new c((i7) this.V, (z0) this.W, cVar, 3);
            case Logger.INFO /* 4 */:
                return new c((v0) this.V, this.U, (List) this.W, cVar);
            case 5:
                return new c((z1) this.V, (l1.w) this.W, cVar, 5);
            case 6:
                return new c((h1) this.V, (h1) this.W, cVar, 6);
            case 7:
                c cVar2 = new c(i10, cVar, 7);
                cVar2.W = obj;
                return cVar2;
            case 8:
                return new c((t1) this.W, cVar, 8);
            case j1.d.f4947d /* 9 */:
                c cVar3 = new c((Uri) this.W, cVar, 9);
                cVar3.V = obj;
                return cVar3;
            case j1.d.f4948f /* 10 */:
                return new c((y7.r) this.W, cVar, 10);
            case 11:
                return new c((gj) this.V, (String) this.W, cVar, 11);
            case 12:
                c cVar4 = new c((d3.v) this.W, cVar, 12);
                cVar4.V = obj;
                return cVar4;
            case 13:
                return new c(i10, cVar, 13);
            case 14:
                return new c((r8.c) this.W, cVar, 14);
            case j1.d.f4950h /* 15 */:
                return new c((h1.k) this.V, (h1.h) this.W, cVar, 15);
            case 16:
                return new c((h1.k) this.V, (h1.i) this.W, cVar, 16);
            case 17:
                return new c((TextClassifier) this.V, (r8.e) this.W, cVar);
            case 18:
                return new c((y3.z0) this.V, (i4.g) this.W, cVar, 18);
            case 19:
                return new c((e4.d) this.V, (Runnable) this.W, cVar, 19);
            case 20:
                c cVar5 = new c((f9.g) this.W, cVar, 20);
                cVar5.V = obj;
                return cVar5;
            case 21:
                c cVar6 = new c((d6.a) this.W, cVar, 21);
                cVar6.V = obj;
                return cVar6;
            case 22:
                return new c((q2) this.V, (r8.e) this.W, cVar, 22);
            case 23:
                return new c((f1.v) this.V, (j2) this.W, cVar, 23);
            case 24:
                return new c((b1) this.V, (f1.q1) this.W, cVar, 24);
            case 25:
                c cVar7 = new c((g2.a) this.W, cVar, 25);
                cVar7.V = obj;
                return cVar7;
            case 26:
                return new c((g2.g) this.V, (b1.m) this.W, cVar, 26);
            case 27:
                return new c((h2.l) this.V, (y0) this.W, cVar, 27);
            case 28:
                m6 m6Var = (m6) this.V;
                g1 g1Var = g1.P;
                return new c(m6Var, (e0) this.W, cVar);
            default:
                c cVar8 = new c((g9.c) this.W, cVar, 29);
                cVar8.V = obj;
                return cVar8;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:253:0x03b8, code lost:
    
        if (r1 == r0) goto L223;
     */
    /* JADX WARN: Code restructure failed: missing block: B:365:0x0603, code lost:
    
        if (r2 == r3) goto L331;
     */
    /* JADX WARN: Code restructure failed: missing block: B:367:?, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:372:0x05a7, code lost:
    
        if (r2 == r3) goto L331;
     */
    /* JADX WARN: Code restructure failed: missing block: B:374:0x0595, code lost:
    
        if (d9.z.g(350, r4) == r3) goto L331;
     */
    /* JADX WARN: Code restructure failed: missing block: B:413:0x06d5, code lost:
    
        if (r1 == r2) goto L376;
     */
    /* JADX WARN: Code restructure failed: missing block: B:415:?, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:419:0x06b4, code lost:
    
        if (d9.z.g(150, r4) == r2) goto L376;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00df, code lost:
    
        if (r1 == r0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:514:0x08cf, code lost:
    
        if (d9.z.g(500, r4) == r0) goto L481;
     */
    /* JADX WARN: Code restructure failed: missing block: B:529:0x08a9, code lost:
    
        if (r10 == r0) goto L481;
     */
    /* JADX WARN: Code restructure failed: missing block: B:549:0x0919, code lost:
    
        if (k2.s.t(r2).a(new k2.w0(r1, 0), r4) == r0) goto L497;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x016d, code lost:
    
        if (r1.o(r4) == r0) goto L73;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:238:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0485 A[Catch: all -> 0x0420, TryCatch #0 {all -> 0x0420, blocks: (B:259:0x041a, B:261:0x045c, B:263:0x0460, B:271:0x0474, B:272:0x047f, B:274:0x0485, B:277:0x0496, B:282:0x049a, B:283:0x0437, B:285:0x043d, B:295:0x042c), top: B:255:0x040e }] */
    /* JADX WARN: Removed duplicated region for block: B:285:0x043d A[Catch: all -> 0x0420, TryCatch #0 {all -> 0x0420, blocks: (B:259:0x041a, B:261:0x045c, B:263:0x0460, B:271:0x0474, B:272:0x047f, B:274:0x0485, B:277:0x0496, B:282:0x049a, B:283:0x0437, B:285:0x043d, B:295:0x042c), top: B:255:0x040e }] */
    /* JADX WARN: Removed duplicated region for block: B:511:0x08c3  */
    /* JADX WARN: Type inference failed for: r1v101, types: [int] */
    /* JADX WARN: Type inference failed for: r1v102, types: [d9.b1] */
    /* JADX WARN: Type inference failed for: r1v106, types: [d9.b1] */
    /* JADX WARN: Type inference failed for: r1v148 */
    /* JADX WARN: Type inference failed for: r1v149 */
    /* JADX WARN: Type inference failed for: r2v33, types: [java.lang.Iterable, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v81, types: [j8.i, r8.e] */
    /* JADX WARN: Type inference failed for: r8v0, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v2, types: [int] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:113:0x0254 -> B:103:0x020e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:255:0x0458 -> B:235:0x045c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:461:0x08cf -> B:455:0x08d2). Please report as a decompilation issue!!! */
    @Override // j8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 2424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b2.c.o(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public c(TextClassifier textClassifier, r8.e eVar, h8.c cVar) {
        super(2, cVar);
        this.T = 17;
        this.V = textClassifier;
        this.W = (j8.i) eVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(v0 v0Var, int i10, List list, h8.c cVar) {
        super(2, cVar);
        this.T = 4;
        this.V = v0Var;
        this.U = i10;
        this.W = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(m6 m6Var, e0 e0Var, h8.c cVar) {
        super(2, cVar);
        this.T = 28;
        g1 g1Var = g1.P;
        this.V = m6Var;
        this.W = e0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(Object obj, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.W = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(Object obj, Object obj2, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.V = obj;
        this.W = obj2;
    }
}
