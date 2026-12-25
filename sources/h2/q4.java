package h2;

import android.app.RemoteAction;
import android.graphics.drawable.Drawable;
import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class q4 implements r8.f {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;

    public /* synthetic */ q4(int i10, Object obj) {
        this.P = i10;
        this.Q = obj;
    }

    @Override // r8.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        boolean z3;
        float f10;
        float f11;
        boolean z10;
        int i10;
        boolean z11;
        boolean z12;
        switch (this.P) {
            case 0:
                k2.r rVar = (k2.r) obj2;
                int intValue = ((Number) obj3).intValue();
                if ((intValue & 17) != 16) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar.T(intValue & 1, z3)) {
                    ((r8.e) this.Q).e(rVar, 0);
                } else {
                    rVar.W();
                }
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                y2.r rVar2 = (y2.r) obj;
                k2.r rVar3 = (k2.r) obj2;
                ((Number) obj3).intValue();
                rVar3.c0(-1498516085);
                b1.y0 i11 = g5.i(j2.m.Q, rVar3);
                b1.y0 i12 = g5.i(j2.m.S, rVar3);
                b1.s1 s1Var = (b1.s1) this.Q;
                b1.z1 z1Var = b1.e.f585j;
                Object c10 = s1Var.c();
                k2.j1 j1Var = s1Var.f668d;
                boolean booleanValue = ((Boolean) c10).booleanValue();
                rVar3.c0(-1553362193);
                float f12 = 0.8f;
                float f13 = 1.0f;
                if (booleanValue) {
                    f10 = 1.0f;
                } else {
                    f10 = 0.8f;
                }
                rVar3.q(false);
                Float valueOf = Float.valueOf(f10);
                boolean booleanValue2 = ((Boolean) j1Var.getValue()).booleanValue();
                rVar3.c0(-1553362193);
                if (booleanValue2) {
                    f12 = 1.0f;
                }
                rVar3.q(false);
                Float valueOf2 = Float.valueOf(f12);
                s1Var.f();
                rVar3.c0(386845748);
                rVar3.q(false);
                b1.o1 c11 = b1.x1.c(s1Var, valueOf, valueOf2, i11, z1Var, rVar3, 196608);
                boolean booleanValue3 = ((Boolean) s1Var.c()).booleanValue();
                rVar3.c0(2073045083);
                if (booleanValue3) {
                    f11 = 1.0f;
                } else {
                    f11 = 0.0f;
                }
                rVar3.q(false);
                Float valueOf3 = Float.valueOf(f11);
                boolean booleanValue4 = ((Boolean) j1Var.getValue()).booleanValue();
                rVar3.c0(2073045083);
                if (!booleanValue4) {
                    f13 = 0.0f;
                }
                rVar3.q(false);
                Float valueOf4 = Float.valueOf(f13);
                s1Var.f();
                rVar3.c0(-281714272);
                rVar3.q(false);
                y2.r o10 = f3.y.o(rVar2, ((Number) c11.W.getValue()).floatValue(), ((Number) c11.W.getValue()).floatValue(), ((Number) b1.x1.c(s1Var, valueOf3, valueOf4, i12, z1Var, rVar3, 196608).W.getValue()).floatValue(), 0.0f, null, 131064);
                rVar3.q(false);
                return o10;
            case Logger.VERBOSE /* 2 */:
                long j7 = ((f3.s) obj).f3588a;
                k2.r rVar4 = (k2.r) obj2;
                int intValue2 = ((Number) obj3).intValue();
                if ((intValue2 & 6) == 0) {
                    if (rVar4.f(j7)) {
                        i10 = 4;
                    } else {
                        i10 = 2;
                    }
                    intValue2 |= i10;
                }
                if ((intValue2 & 19) != 18) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (rVar4.T(intValue2 & 1, z10)) {
                    x1.i.b(((v1.d) this.Q).f8987c, j7, rVar4, (intValue2 << 3) & 112);
                } else {
                    rVar4.W();
                }
                return c8.a0.f1343a;
            case Logger.DEBUG /* 3 */:
                long j9 = ((f3.s) obj).f3588a;
                k2.r rVar5 = (k2.r) obj2;
                int intValue3 = ((Number) obj3).intValue();
                if ((intValue3 & 17) != 16) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (rVar5.T(intValue3 & 1, z11)) {
                    x1.m.f9250a.a((Drawable) this.Q, rVar5, 48);
                } else {
                    rVar5.W();
                }
                return c8.a0.f1343a;
            default:
                long j10 = ((f3.s) obj).f3588a;
                k2.r rVar6 = (k2.r) obj2;
                int intValue4 = ((Number) obj3).intValue();
                if ((intValue4 & 17) != 16) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (rVar6.T(intValue4 & 1, z12)) {
                    x1.m.f9250a.b(((RemoteAction) this.Q).getIcon(), rVar6, 48);
                } else {
                    rVar6.W();
                }
                return c8.a0.f1343a;
        }
    }
}
