package i5;

import a1.p1;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a implements Runnable {
    public final /* synthetic */ int P = 0;
    public final int Q;
    public final Object R;

    public a(p1 p1Var, int i10) {
        this.R = p1Var;
        this.Q = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.P) {
            case 0:
                d5.b bVar = (d5.b) ((p1) this.R).Q;
                if (bVar != null) {
                    bVar.g(this.Q);
                    return;
                }
                return;
            default:
                ArrayList arrayList = (ArrayList) this.R;
                int size = arrayList.size();
                int i10 = 0;
                if (this.Q != 1) {
                    while (i10 < size) {
                        ((q4.f) arrayList.get(i10)).f7678b.Q = q4.i.f7681a;
                        i10++;
                    }
                    return;
                }
                while (i10 < size) {
                    q4.f fVar = (q4.f) arrayList.get(i10);
                    fVar.f7677a.setValue(Boolean.TRUE);
                    fVar.f7678b.Q = new q4.j(true);
                    i10++;
                }
                return;
        }
    }

    public a(List list, int i10, Throwable th) {
        f2.c.j("initCallbacks cannot be null", list);
        this.R = new ArrayList(list);
        this.Q = i10;
    }
}
