package m;

import androidx.appcompat.widget.SearchView;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class s0 implements Runnable {
    public final /* synthetic */ int P;
    public final /* synthetic */ SearchView Q;

    public /* synthetic */ s0(SearchView searchView, int i10) {
        this.P = i10;
        this.Q = searchView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.P) {
            case 0:
                this.Q.p();
                return;
            default:
                r5.b bVar = this.Q.G0;
                if (bVar instanceof d1) {
                    bVar.b(null);
                    return;
                }
                return;
        }
    }
}
