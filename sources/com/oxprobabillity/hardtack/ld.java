package com.oxprobabillity.hardtack;

import android.app.AlertDialog;
import org.maplibre.android.maps.renderer.MapRenderer;
import org.maplibre.android.storage.FileSource;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class ld implements k2.h0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f1905a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ id f1906b;

    public ld(boolean z3, id idVar) {
        this.f1905a = z3;
        this.f1906b = idVar;
    }

    @Override // k2.h0
    public final void a() {
        if (this.f1905a) {
            id idVar = this.f1906b;
            MapRenderer mapRenderer = idVar.f1780h.f7362a0;
            if (mapRenderer != null) {
                mapRenderer.onPause();
            }
            org.maplibre.android.maps.f0 f0Var = idVar.f1780h;
            org.maplibre.android.maps.y yVar = f0Var.V;
            if (yVar != null) {
                ((org.maplibre.android.maps.n0) yVar.R).getClass();
                org.maplibre.android.maps.c cVar = (org.maplibre.android.maps.c) yVar.Q;
                AlertDialog alertDialog = cVar.S;
                if (alertDialog != null && alertDialog.isShowing()) {
                    cVar.S.dismiss();
                }
            }
            if (f0Var.T != null) {
                f0Var.f7369h0.a();
                org.maplibre.android.location.u uVar = f0Var.T.f7464j;
                uVar.d();
                uVar.f7217o = false;
            }
            MapRenderer mapRenderer2 = f0Var.f7362a0;
            if (mapRenderer2 != null) {
                mapRenderer2.onStop();
            }
            if (f0Var.f7371j0) {
                org.maplibre.android.net.b a10 = org.maplibre.android.net.b.a(f0Var.getContext());
                int i10 = a10.f7495c - 1;
                a10.f7495c = i10;
                if (i10 == 0) {
                    a10.f7494b.unregisterReceiver(org.maplibre.android.net.b.e);
                }
                FileSource.b(f0Var.getContext()).deactivate();
                f0Var.f7371j0 = false;
            }
        }
    }
}
