package d1;

import android.graphics.Canvas;
import android.graphics.RenderNode;
import android.widget.EdgeEffect;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p0 extends x3.k implements x3.n {

    /* renamed from: f0, reason: collision with root package name */
    public final /* synthetic */ int f2574f0 = 1;

    /* renamed from: g0, reason: collision with root package name */
    public final i f2575g0;

    /* renamed from: h0, reason: collision with root package name */
    public final k0 f2576h0;

    /* renamed from: i0, reason: collision with root package name */
    public Object f2577i0;

    public p0(r3.l0 l0Var, i iVar, k0 k0Var) {
        this.f2575g0 = iVar;
        this.f2576h0 = k0Var;
        O0(l0Var);
    }

    public static boolean R0(float f10, EdgeEffect edgeEffect, Canvas canvas) {
        if (f10 == 0.0f) {
            return edgeEffect.draw(canvas);
        }
        int save = canvas.save();
        canvas.rotate(f10);
        boolean draw = edgeEffect.draw(canvas);
        canvas.restoreToCount(save);
        return draw;
    }

    public static boolean S0(float f10, long j7, EdgeEffect edgeEffect, Canvas canvas) {
        int save = canvas.save();
        canvas.rotate(f10);
        canvas.translate(Float.intBitsToFloat((int) (j7 >> 32)), Float.intBitsToFloat((int) (j7 & 4294967295L)));
        boolean draw = edgeEffect.draw(canvas);
        canvas.restoreToCount(save);
        return draw;
    }

    public RenderNode T0() {
        RenderNode renderNode = (RenderNode) this.f2577i0;
        if (renderNode == null) {
            RenderNode renderNode2 = new RenderNode("AndroidEdgeEffectOverscrollEffect");
            this.f2577i0 = renderNode2;
            return renderNode2;
        }
        return renderNode;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0281  */
    @Override // x3.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void t(x3.h0 r25) {
        /*
            Method dump skipped, instructions count: 1244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d1.p0.t(x3.h0):void");
    }

    public p0(r3.l0 l0Var, i iVar, k0 k0Var, j1.j1 j1Var) {
        this.f2575g0 = iVar;
        this.f2576h0 = k0Var;
        this.f2577i0 = j1Var;
        O0(l0Var);
    }
}
