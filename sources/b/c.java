package b;

import com.oxprobabillity.hardtack.MainActivity;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ int P;
    public final /* synthetic */ MainActivity Q;

    public /* synthetic */ c(MainActivity mainActivity, int i10) {
        this.P = i10;
        this.Q = mainActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.P;
        MainActivity mainActivity = this.Q;
        switch (i10) {
            case 0:
                l.d(mainActivity);
                return;
            default:
                mainActivity.invalidateOptionsMenu();
                return;
        }
    }
}
