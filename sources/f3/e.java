package f3;

import android.content.Context;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e implements w {

    /* renamed from: a, reason: collision with root package name */
    public final y3.t f3521a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f3522b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public boolean f3523c;

    /* renamed from: d, reason: collision with root package name */
    public final c f3524d;

    public e(y3.t tVar) {
        this.f3521a = tVar;
        c cVar = new c(this);
        this.f3524d = cVar;
        if (tVar.isAttachedToWindow()) {
            Context context = tVar.getContext();
            if (!this.f3523c) {
                context.getApplicationContext().registerComponentCallbacks(cVar);
                this.f3523c = true;
            }
        }
        tVar.addOnAttachStateChangeListener(new d(0, this));
    }

    @Override // f3.w
    public final void a(i3.b bVar) {
        synchronized (this.f3522b) {
            if (!bVar.f4657s) {
                bVar.f4657s = true;
                bVar.b();
            }
        }
    }

    @Override // f3.w
    public final i3.b b() {
        i3.b bVar;
        synchronized (this.f3522b) {
            this.f3521a.getUniqueDrawingId();
            bVar = new i3.b(new i3.c());
        }
        return bVar;
    }
}
