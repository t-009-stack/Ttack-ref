package org.maplibre.android.location;

import org.maplibre.android.camera.CameraPosition;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f7201a;

    public /* synthetic */ r(u uVar) {
        this.f7201a = uVar;
    }

    public void a(int i10) {
        boolean z3;
        u uVar = this.f7201a;
        d dVar = uVar.f7212j;
        CameraPosition b10 = uVar.f7204a.b();
        if (i10 == 36) {
            z3 = true;
        } else {
            z3 = false;
        }
        dVar.h(b10, z3);
    }
}
