package org.maplibre.android.maps;

import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d implements r, q {

    /* renamed from: a, reason: collision with root package name */
    public final org.maplibre.android.location.f0 f7331a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f7332b;

    /* renamed from: c, reason: collision with root package name */
    public int f7333c;

    /* renamed from: d, reason: collision with root package name */
    public final CopyOnWriteArrayList f7334d;
    public final CopyOnWriteArrayList e;

    /* renamed from: f, reason: collision with root package name */
    public final CopyOnWriteArrayList f7335f;

    /* renamed from: g, reason: collision with root package name */
    public final CopyOnWriteArrayList f7336g;

    public d() {
        org.maplibre.android.location.f0 f0Var = new org.maplibre.android.location.f0();
        f0Var.f7167b = new WeakReference(this);
        this.f7331a = f0Var;
        this.f7332b = true;
        this.f7334d = new CopyOnWriteArrayList();
        this.e = new CopyOnWriteArrayList();
        this.f7335f = new CopyOnWriteArrayList();
        this.f7336g = new CopyOnWriteArrayList();
    }

    @Override // org.maplibre.android.maps.r
    public final void a() {
        this.f7331a.a(1);
    }

    @Override // org.maplibre.android.maps.q
    public final void b() {
        this.f7331a.a(3);
    }

    public final void c(int i10) {
        this.f7333c = i10;
        this.f7331a.a(0);
    }
}
