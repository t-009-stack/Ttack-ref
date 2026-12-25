package a1;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b1 extends s8.k implements r8.c {
    public final /* synthetic */ int Q;
    public final /* synthetic */ d1 R;
    public final /* synthetic */ long S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b1(d1 d1Var, long j7, int i10) {
        super(1);
        this.Q = i10;
        this.R = d1Var;
        this.S = j7;
    }

    /* JADX WARN: Type inference failed for: r8v30, types: [s8.k, r8.c] */
    /* JADX WARN: Type inference failed for: r8v33, types: [s8.k, r8.c] */
    @Override // r8.c
    public final Object g(Object obj) {
        r8.c cVar;
        r8.c cVar2;
        long j7;
        int ordinal;
        long j9;
        long j10;
        switch (this.Q) {
            case 0:
                int ordinal2 = ((s0) obj).ordinal();
                d1 d1Var = this.R;
                long j11 = this.S;
                if (ordinal2 != 0) {
                    if (ordinal2 != 1) {
                        if (ordinal2 == 2) {
                            n0 n0Var = d1Var.f32i0.f43a.f76c;
                            if (n0Var != null && (cVar2 = n0Var.f61b) != null) {
                                j11 = ((u4.l) cVar2.g(new u4.l(j11))).f8678a;
                            }
                        } else {
                            throw new RuntimeException();
                        }
                    }
                } else {
                    n0 n0Var2 = d1Var.f31h0.f40a.f76c;
                    if (n0Var2 != null && (cVar = n0Var2.f61b) != null) {
                        j11 = ((u4.l) cVar.g(new u4.l(j11))).f8678a;
                    }
                }
                return new u4.l(j11);
            case BuildConfig.VERSION_CODE /* 1 */:
                s0 s0Var = (s0) obj;
                d1 d1Var2 = this.R;
                if (d1Var2.f36m0 != null && d1Var2.O0() != null && !s8.j.b(d1Var2.f36m0, d1Var2.O0()) && (ordinal = s0Var.ordinal()) != 0 && ordinal != 1) {
                    if (ordinal == 2) {
                        n0 n0Var3 = d1Var2.f32i0.f43a.f76c;
                        if (n0Var3 != null) {
                            r8.c cVar3 = n0Var3.f61b;
                            long j12 = this.S;
                            long j13 = ((u4.l) cVar3.g(new u4.l(j12))).f8678a;
                            y2.e O0 = d1Var2.O0();
                            s8.j.c(O0);
                            u4.m mVar = u4.m.P;
                            long a10 = O0.a(j12, j13, mVar);
                            y2.e eVar = d1Var2.f36m0;
                            s8.j.c(eVar);
                            j7 = u4.j.b(a10, eVar.a(j12, j13, mVar));
                            return new u4.j(j7);
                        }
                    } else {
                        throw new RuntimeException();
                    }
                }
                j7 = 0;
                return new u4.j(j7);
            default:
                s0 s0Var2 = (s0) obj;
                d1 d1Var3 = this.R;
                o1 o1Var = d1Var3.f31h0.f40a.f75b;
                long j14 = this.S;
                long j15 = 0;
                if (o1Var != null) {
                    j9 = ((u4.j) o1Var.f68a.g(new u4.l(j14))).f8673a;
                } else {
                    j9 = 0;
                }
                o1 o1Var2 = d1Var3.f32i0.f43a.f75b;
                if (o1Var2 != null) {
                    j10 = ((u4.j) o1Var2.f68a.g(new u4.l(j14))).f8673a;
                } else {
                    j10 = 0;
                }
                int ordinal3 = s0Var2.ordinal();
                if (ordinal3 != 0) {
                    if (ordinal3 != 1) {
                        if (ordinal3 == 2) {
                            j15 = j10;
                        } else {
                            throw new RuntimeException();
                        }
                    }
                } else {
                    j15 = j9;
                }
                return new u4.j(j15);
        }
    }
}
