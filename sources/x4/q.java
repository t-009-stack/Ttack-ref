package x4;

import android.graphics.Rect;
import android.view.View;
import c8.a0;
import d3.c0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class q extends s8.k implements r8.c {
    public final /* synthetic */ int Q;
    public final /* synthetic */ r R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(r rVar, int i10) {
        super(1);
        this.Q = i10;
        this.R = rVar;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        e3.c cVar;
        switch (this.Q) {
            case 0:
                d3.a aVar = (d3.a) obj;
                r rVar = this.R;
                View c10 = j.c(rVar);
                if (!c10.isFocused() && !c10.hasFocus()) {
                    d3.l focusOwner = ((y3.t) x3.l.w(rVar)).getFocusOwner();
                    View x10 = x3.l.x(rVar);
                    Integer c11 = d3.h.c(aVar.f2809a);
                    int[] iArr = new int[2];
                    x10.getLocationOnScreen(iArr);
                    int[] iArr2 = new int[2];
                    c10.getLocationOnScreen(iArr2);
                    c0 f10 = d3.d.f(((d3.p) focusOwner).f2830c);
                    Rect rect = null;
                    if (f10 != null) {
                        cVar = d3.d.i(f10);
                    } else {
                        cVar = null;
                    }
                    if (cVar != null) {
                        int i10 = (int) cVar.f3042a;
                        int i11 = iArr[0];
                        int i12 = iArr2[0];
                        int i13 = (int) cVar.f3043b;
                        int i14 = iArr[1];
                        int i15 = iArr2[1];
                        rect = new Rect((i10 + i11) - i12, (i13 + i14) - i15, (((int) cVar.f3044c) + i11) - i12, (((int) cVar.f3045d) + i14) - i15);
                    }
                    if (!d3.h.b(c10, c11, rect)) {
                        aVar.f2810b = true;
                    }
                }
                return a0.f1343a;
            default:
                j.c(this.R);
                return a0.f1343a;
        }
    }
}
