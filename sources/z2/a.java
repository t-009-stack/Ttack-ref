package z2;

import android.graphics.Rect;
import android.view.autofill.AutofillManager;
import c8.a0;
import z.j0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a extends s8.k implements r8.g {
    public final /* synthetic */ c Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar, int i10) {
        super(4);
        this.Q = cVar;
        this.R = i10;
    }

    @Override // r8.g
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        int intValue = ((Number) obj).intValue();
        int intValue2 = ((Number) obj2).intValue();
        int intValue3 = ((Number) obj3).intValue();
        int intValue4 = ((Number) obj4).intValue();
        c cVar = this.Q;
        j0 j0Var = cVar.P;
        ((AutofillManager) j0Var.Q).notifyViewEntered(cVar.R, this.R, new Rect(intValue, intValue2, intValue3, intValue4));
        return a0.f1343a;
    }
}
