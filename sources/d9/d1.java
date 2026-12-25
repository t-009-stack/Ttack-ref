package d9;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class d1 extends i1 {
    public final boolean R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(b1 b1Var) {
        super(true);
        o oVar;
        o oVar2;
        boolean z3 = true;
        S(b1Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i1.Q;
        n nVar = (n) atomicReferenceFieldUpdater.get(this);
        if (nVar instanceof o) {
            oVar = (o) nVar;
        } else {
            oVar = null;
        }
        if (oVar != null) {
            i1 j7 = oVar.j();
            while (!j7.N()) {
                n nVar2 = (n) atomicReferenceFieldUpdater.get(j7);
                if (nVar2 instanceof o) {
                    oVar2 = (o) nVar2;
                } else {
                    oVar2 = null;
                }
                if (oVar2 != null) {
                    j7 = oVar2.j();
                }
            }
            this.R = z3;
        }
        z3 = false;
        this.R = z3;
    }

    @Override // d9.i1
    public final boolean N() {
        return this.R;
    }

    @Override // d9.i1
    public final boolean O() {
        return true;
    }
}
