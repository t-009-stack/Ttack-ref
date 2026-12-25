package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.UUID;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class de extends j8.i implements r8.e {
    public final /* synthetic */ int T = 1;
    public boolean U;
    public int V;
    public Object W;
    public Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    /* renamed from: a0, reason: collision with root package name */
    public final /* synthetic */ Object f1561a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public de(t3 t3Var, boolean z3, String str, String str2, h8.c cVar) {
        super(2, cVar);
        this.Y = t3Var;
        this.U = z3;
        this.Z = str;
        this.f1561a0 = str2;
    }

    public static final boolean r(y7.g gVar, boolean z3) {
        UUID uuid;
        sd k10;
        y7.g gVar2;
        fe feVar = fe.f1630a;
        sd k11 = fe.k();
        if (k11 != null && (gVar2 = k11.f2174a) != null) {
            uuid = gVar2.f10010a;
        } else {
            uuid = null;
        }
        if (s8.j.b(uuid, gVar.f10010a) && (k10 = fe.k()) != null && k10.f2175b == z3) {
            return true;
        }
        return false;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        d9.x xVar = (d9.x) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.T) {
            case 0:
                return ((de) m(cVar, xVar)).o(c8.a0.f1343a);
            case BuildConfig.VERSION_CODE /* 1 */:
                return ((de) m(cVar, xVar)).o(c8.a0.f1343a);
            default:
                return ((de) m(cVar, xVar)).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                return new de((d9.b1) this.W, (y7.o1) this.X, (y7.a3) this.Y, (y7.g) this.Z, this.U, (y7.i) this.f1561a0, cVar);
            case BuildConfig.VERSION_CODE /* 1 */:
                return new de((b9) this.Y, (t3) this.Z, (String) this.f1561a0, cVar);
            default:
                de deVar = new de((t3) this.Y, this.U, (String) this.Z, (String) this.f1561a0, cVar);
                deVar.X = obj;
                return deVar;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x0327, code lost:
    
        if (r3.v(r22) == r12) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0282, code lost:
    
        if (r0.o(r22) == r12) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0216, code lost:
    
        if (r1 == r3) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:?, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01f5, code lost:
    
        if (d9.z.g(r10, r22) == r3) goto L66;
     */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02d1  */
    @Override // j8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 824
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.de.o(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public de(b9 b9Var, t3 t3Var, String str, h8.c cVar) {
        super(2, cVar);
        this.Y = b9Var;
        this.Z = t3Var;
        this.f1561a0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public de(d9.b1 b1Var, y7.o1 o1Var, y7.a3 a3Var, y7.g gVar, boolean z3, y7.i iVar, h8.c cVar) {
        super(2, cVar);
        this.W = b1Var;
        this.X = o1Var;
        this.Y = a3Var;
        this.Z = gVar;
        this.U = z3;
        this.f1561a0 = iVar;
    }
}
