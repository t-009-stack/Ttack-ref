package y3;

import android.view.accessibility.AccessibilityEvent;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class y extends s8.k implements r8.c {
    public final /* synthetic */ int Q;
    public final /* synthetic */ z R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y(z zVar, int i10) {
        super(1);
        this.Q = i10;
        this.R = zVar;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        switch (this.Q) {
            case 0:
                z zVar = this.R;
                return Boolean.valueOf(zVar.S.getParent().requestSendAccessibilityEvent(zVar.S, (AccessibilityEvent) obj));
            default:
                c2 c2Var = (c2) obj;
                if (c2Var.Q.contains(c2Var)) {
                    z zVar2 = this.R;
                    x3.o1 snapshotObserver = zVar2.S.getSnapshotObserver();
                    snapshotObserver.f9372a.c(c2Var, zVar2.C0, new c3.b(8, c2Var, zVar2));
                }
                return c8.a0.f1343a;
        }
    }
}
