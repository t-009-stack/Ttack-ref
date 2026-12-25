package b3;

import a1.p1;
import s8.k;
import s8.q;
import x3.z1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e extends k implements r8.c {
    public final /* synthetic */ int Q = 0;
    public final /* synthetic */ q R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(p1 p1Var, f fVar, q qVar) {
        super(1);
        this.R = qVar;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        switch (this.Q) {
            case 0:
                f fVar = (f) obj;
                if (!fVar.f9666c0) {
                    return z1.Q;
                }
                if (fVar.f795e0 != null) {
                    u3.a.b("DragAndDropTarget self reference must be null at the start of a drag and drop session");
                }
                fVar.f795e0 = null;
                q qVar = this.R;
                qVar.P = qVar.P;
                return z1.P;
            default:
                if (((r3.f) obj).f7890f0) {
                    this.R.P = false;
                    return z1.R;
                }
                return z1.P;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(q qVar) {
        super(1);
        this.R = qVar;
    }
}
