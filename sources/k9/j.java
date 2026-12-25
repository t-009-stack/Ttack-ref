package k9;

import d9.z;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j extends i {
    public final Runnable R;

    public j(Runnable runnable, long j7, boolean z3) {
        super(j7, z3);
        this.R = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.R.run();
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("Task[");
        Runnable runnable = this.R;
        sb2.append(runnable.getClass().getSimpleName());
        sb2.append('@');
        sb2.append(z.k(runnable));
        sb2.append(", ");
        sb2.append(this.P);
        sb2.append(", ");
        if (this.Q) {
            str = "Blocking";
        } else {
            str = "Non-blocking";
        }
        return e2.a.k(sb2, str, ']');
    }
}
