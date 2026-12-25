package j0;

import z.p0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i implements p0 {

    /* renamed from: a, reason: collision with root package name */
    public final p0 f4920a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f4921b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public boolean f4922c;

    public i(p0 p0Var) {
        this.f4920a = p0Var;
    }

    public final void a() {
        synchronized (this.f4921b) {
            try {
                if (this.f4922c) {
                    p0 p0Var = this.f4920a;
                    if (p0Var != null) {
                        p0Var.clear();
                    } else {
                        f2.c.u("ScreenFlashWrapper", "completePendingScreenFlashClear: screenFlash is null!");
                    }
                } else {
                    f2.c.T("ScreenFlashWrapper", "completePendingScreenFlashClear: none pending!");
                }
                this.f4922c = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.f4921b) {
        }
    }

    @Override // z.p0
    public final void clear() {
        a();
    }
}
