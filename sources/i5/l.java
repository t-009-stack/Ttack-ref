package i5;

import android.os.Handler;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l implements Runnable {
    public e P;
    public f Q;
    public Handler R;

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        try {
            obj = this.P.call();
        } catch (Exception unused) {
            obj = null;
        }
        this.R.post(new i0.h(4, this.Q, obj));
    }
}
