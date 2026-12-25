package b2;

import f3.d0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class d extends s8.h implements r8.c {
    public final /* synthetic */ u W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(u uVar) {
        super(1, s8.i.class, "localToScreen", "startInput$localToScreen(Landroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode;[F)V", 0);
        this.W = uVar;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        float[] fArr = ((d0) obj).f3520a;
        v3.u uVar = (v3.u) this.W.f759g0.getValue();
        if (uVar != null) {
            if (!uVar.F()) {
                uVar = null;
            }
            if (uVar != null) {
                uVar.H(fArr);
            }
        }
        return c8.a0.f1343a;
    }
}
