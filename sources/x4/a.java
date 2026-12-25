package x4;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import l5.a0;
import l5.h0;
import l5.y0;
import v3.x;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a extends a0 {
    public final /* synthetic */ int R;
    public final /* synthetic */ ViewGroup S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(ViewGroup viewGroup, int i10) {
        super(1);
        this.R = i10;
        this.S = viewGroup;
    }

    @Override // l5.a0
    public final y0 d(y0 y0Var, List list) {
        switch (this.R) {
            case 0:
                return ((w) this.S).m(y0Var);
            default:
                y4.s sVar = (y4.s) this.S;
                if (!sVar.f9895d0) {
                    View childAt = sVar.getChildAt(0);
                    int max = Math.max(0, childAt.getLeft());
                    int max2 = Math.max(0, childAt.getTop());
                    int max3 = Math.max(0, sVar.getWidth() - childAt.getRight());
                    int max4 = Math.max(0, sVar.getHeight() - childAt.getBottom());
                    if (max != 0 || max2 != 0 || max3 != 0 || max4 != 0) {
                        return y0Var.f6240a.n(max, max2, max3, max4);
                    }
                    return y0Var;
                }
                return y0Var;
        }
    }

    @Override // l5.a0
    public final l0.a e(h0 h0Var, l0.a aVar) {
        switch (this.R) {
            case 0:
                x3.s sVar = ((w) this.S).f9470r0.v0.f9444c;
                if (sVar.G0.f9666c0) {
                    long l02 = f2.h.l0(sVar.N(0L));
                    int i10 = (int) (l02 >> 32);
                    int i11 = 0;
                    if (i10 < 0) {
                        i10 = 0;
                    }
                    int i12 = (int) (l02 & 4294967295L);
                    if (i12 < 0) {
                        i12 = 0;
                    }
                    long M = x.h(sVar).M();
                    int i13 = (int) (M >> 32);
                    int i14 = (int) (M & 4294967295L);
                    long j7 = sVar.R;
                    long l03 = f2.h.l0(sVar.N((Float.floatToRawIntBits((int) (j7 >> 32)) << 32) | (Float.floatToRawIntBits((int) (j7 & 4294967295L)) & 4294967295L)));
                    int i15 = i13 - ((int) (l03 >> 32));
                    if (i15 < 0) {
                        i15 = 0;
                    }
                    int i16 = i14 - ((int) (l03 & 4294967295L));
                    if (i16 >= 0) {
                        i11 = i16;
                    }
                    if (i10 != 0 || i12 != 0 || i15 != 0 || i11 != 0) {
                        return new l0.a(2, h.l((e5.b) aVar.Q, i10, i12, i15, i11), h.l((e5.b) aVar.R, i10, i12, i15, i11));
                    }
                    return aVar;
                }
                return aVar;
            default:
                y4.s sVar2 = (y4.s) this.S;
                if (!sVar2.f9895d0) {
                    View childAt = sVar2.getChildAt(0);
                    int max = Math.max(0, childAt.getLeft());
                    int max2 = Math.max(0, childAt.getTop());
                    int max3 = Math.max(0, sVar2.getWidth() - childAt.getRight());
                    int max4 = Math.max(0, sVar2.getHeight() - childAt.getBottom());
                    if (max != 0 || max2 != 0 || max3 != 0 || max4 != 0) {
                        e5.b c10 = e5.b.c(max, max2, max3, max4);
                        int i17 = c10.f3067a;
                        e5.b bVar = (e5.b) aVar.Q;
                        int i18 = c10.f3068b;
                        int i19 = c10.f3069c;
                        int i20 = c10.f3070d;
                        return new l0.a(2, y0.a(bVar, i17, i18, i19, i20), y0.a((e5.b) aVar.R, i17, i18, i19, i20));
                    }
                    return aVar;
                }
                return aVar;
        }
    }
}
