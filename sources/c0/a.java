package c0;

import f0.a0;
import java.util.List;
import java.util.Set;
import s8.j;
import z.p1;
import z.w;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a extends a0.b {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f1174c = 0;

    /* renamed from: a, reason: collision with root package name */
    public final w f1175a = w.e;

    /* renamed from: b, reason: collision with root package name */
    public final b f1176b = b.P;

    @Override // a0.b
    public final b a() {
        return this.f1176b;
    }

    @Override // a0.b
    public final boolean b(d6.a aVar, a0 a0Var) {
        Set d10 = a0Var.d();
        j.e("getSupportedDynamicRanges(...)", d10);
        f2.c.q("DynamicRangeFeature", "isSupportedIndividually: cameraInfoSupportedDynamicRanges = " + d10 + ", this = " + this);
        w wVar = this.f1175a;
        if (d10.contains(wVar)) {
            for (p1 p1Var : (List) aVar.U) {
                Set j7 = p1Var.j(a0Var);
                f2.c.q("DynamicRangeFeature", "isSupportedIndividually: useCaseSupportedDynamicRanges = " + j7 + ", this = " + this + ", useCases = " + p1Var);
                if (j7 != null && !j7.contains(wVar)) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public final String toString() {
        return "DynamicRangeFeature(dynamicRange=" + this.f1175a + ')';
    }
}
