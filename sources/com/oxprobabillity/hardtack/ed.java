package com.oxprobabillity.hardtack;

import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class ed implements org.maplibre.android.location.b {

    /* renamed from: a, reason: collision with root package name */
    public static final ed f1587a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final ArrayList f1588b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public static float f1589c;

    @Override // org.maplibre.android.location.b
    public final float a() {
        return f1589c;
    }

    @Override // org.maplibre.android.location.b
    public final void b(org.maplibre.android.location.s sVar) {
        s8.j.f("l", sVar);
        f1588b.remove(sVar);
    }

    @Override // org.maplibre.android.location.b
    public final void c(org.maplibre.android.location.s sVar) {
        s8.j.f("l", sVar);
        f1588b.add(sVar);
    }
}
