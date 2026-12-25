package org.maplibre.android.location;

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k extends gb.a {

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ l f7178i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, Context context) {
        super(context);
        this.f7178i = lVar;
    }

    @Override // gb.a
    public final boolean e(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 1) {
            this.f7178i.b();
        }
        return super.e(motionEvent);
    }
}
