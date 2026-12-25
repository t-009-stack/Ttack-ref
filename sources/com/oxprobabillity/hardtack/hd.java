package com.oxprobabillity.hardtack;

import java.util.Iterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class hd {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1724a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1725b;

    public /* synthetic */ hd(int i10, Object obj) {
        this.f1724a = i10;
        this.f1725b = obj;
    }

    public final void a(int i10) {
        switch (this.f1724a) {
            case 0:
                return;
            default:
                org.maplibre.android.location.u uVar = (org.maplibre.android.location.u) this.f1725b;
                uVar.f7212j.a(7);
                uVar.f7212j.a(8);
                org.maplibre.android.location.u.a(uVar);
                Iterator it = uVar.f7224v.iterator();
                while (it.hasNext()) {
                    ((hd) it.next()).a(i10);
                }
                return;
        }
    }

    public final void c() {
        switch (this.f1724a) {
            case 0:
                rd rdVar = ((id) this.f1725b).f1774a;
                nd ndVar = nd.P;
                rdVar.getClass();
                rd.f2113c.setValue(ndVar);
                return;
            default:
                Iterator it = ((org.maplibre.android.location.u) this.f1725b).f7224v.iterator();
                while (it.hasNext()) {
                    ((hd) it.next()).c();
                }
                return;
        }
    }

    private final void b(int i10) {
    }
}
