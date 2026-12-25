package f0;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class y0 implements i0.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ z4.i Q;

    public /* synthetic */ y0(z4.i iVar, int i10) {
        this.P = i10;
        this.Q = iVar;
    }

    @Override // i0.c
    public final void v(Throwable th) {
        switch (this.P) {
            case 0:
                boolean z3 = th instanceof TimeoutException;
                z4.i iVar = this.Q;
                if (z3) {
                    iVar.b(th);
                    return;
                } else {
                    iVar.a(Collections.EMPTY_LIST);
                    return;
                }
            default:
                this.Q.b(th);
                return;
        }
    }

    @Override // i0.c
    public final void x(Object obj) {
        switch (this.P) {
            case 0:
                List list = (List) obj;
                list.getClass();
                this.Q.a(new ArrayList(list));
                return;
            default:
                z4.i iVar = this.Q;
                try {
                    iVar.a(obj);
                    return;
                } catch (Throwable th) {
                    iVar.b(th);
                    return;
                }
        }
    }
}
