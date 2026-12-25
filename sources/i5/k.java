package i5;

import android.os.Process;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k extends Thread {
    public final int P;

    public k(Runnable runnable) {
        super(runnable, "fonts-androidx");
        this.P = 10;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.P);
        super.run();
    }
}
