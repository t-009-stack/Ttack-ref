package d1;

import android.view.KeyEvent;
import f1.a3;
import y3.l2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class y extends f {
    public r3.u B0;

    @Override // d1.f
    public final r3.l0 S0() {
        return null;
    }

    @Override // d1.f
    public final boolean a1(KeyEvent keyEvent) {
        return false;
    }

    @Override // d1.f
    public final void b1(KeyEvent keyEvent) {
        this.f2488l0.a();
    }

    @Override // d1.f, x3.r1
    public final void e0() {
        super.e0();
        if (this.B0 != null) {
            this.B0 = null;
            V0(false);
        }
    }

    /* JADX WARN: Type inference failed for: r12v1, types: [java.util.List, java.util.Collection, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.util.List, java.util.Collection, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v8, types: [java.util.List, java.lang.Object] */
    @Override // d1.f, x3.r1
    public final void y(r3.l lVar, r3.m mVar, long j7) {
        super.y(lVar, mVar, j7);
        if (mVar == r3.m.Q) {
            r3.u uVar = this.B0;
            if (uVar == null) {
                if (a3.f(lVar, true, false)) {
                    r3.u uVar2 = (r3.u) lVar.f7911a.get(0);
                    uVar2.a();
                    this.B0 = uVar2;
                    if (this.f2487k0) {
                        X0(uVar2.f7935c, false);
                        return;
                    }
                    return;
                }
                return;
            }
            ?? r12 = lVar.f7911a;
            int size = r12.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (!r3.t.c((r3.u) r12.get(i10))) {
                    long Y = x3.l.v(this).f9305o0.Y(((l2) x3.l.h(this, y3.e1.f9710s)).g());
                    float max = Math.max(0.0f, Float.intBitsToFloat((int) (Y >> 32)) - ((int) (j7 >> 32))) / 2.0f;
                    float max2 = Math.max(0.0f, Float.intBitsToFloat((int) (Y & 4294967295L)) - ((int) (j7 & 4294967295L))) / 2.0f;
                    long floatToRawIntBits = (Float.floatToRawIntBits(max) << 32) | (Float.floatToRawIntBits(max2) & 4294967295L);
                    int size2 = r12.size();
                    for (int i11 = 0; i11 < size2; i11++) {
                        r3.u uVar3 = (r3.u) r12.get(i11);
                        if (uVar3.b() || r3.t.f(uVar3, j7, floatToRawIntBits)) {
                            this.B0 = null;
                            V0(false);
                            return;
                        }
                    }
                    return;
                }
            }
            ((r3.u) r12.get(0)).a();
            if (this.f2487k0) {
                W0(uVar.f7935c, false);
                this.f2488l0.a();
            }
            this.B0 = null;
            return;
        }
        if (mVar == r3.m.R && this.B0 != null) {
            ?? r122 = lVar.f7911a;
            int size3 = r122.size();
            for (int i12 = 0; i12 < size3; i12++) {
                r3.u uVar4 = (r3.u) r122.get(i12);
                if (uVar4.b() && !uVar4.equals(this.B0)) {
                    this.B0 = null;
                    V0(false);
                    return;
                }
            }
        }
    }
}
