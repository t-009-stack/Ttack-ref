package com.oxprobabillity.hardtack;

import android.view.Window;
import android.view.WindowManager;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class yk implements k2.h0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Window f2409a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h3.c f2410b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f2411c;

    public yk(Window window, h3.c cVar, float f10) {
        this.f2409a = window;
        this.f2410b = cVar;
        this.f2411c = f10;
    }

    @Override // k2.h0
    public final void a() {
        Window window = this.f2409a;
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.screenBrightness = this.f2411c;
            window.setAttributes(attributes);
            window.clearFlags(128);
        }
        h3.c cVar = this.f2410b;
        if (cVar != null) {
            ((f2.g) cVar.Q).V();
        }
    }
}
