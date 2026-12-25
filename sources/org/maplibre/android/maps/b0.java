package org.maplibre.android.maps;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b0 implements e0 {

    /* renamed from: a, reason: collision with root package name */
    public int f7327a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f0 f7328b;

    public b0(f0 f0Var) {
        this.f7328b = f0Var;
        f0Var.P.f7344i.add(this);
    }

    @Override // org.maplibre.android.maps.e0
    public final void b() {
        f0 f0Var = this.f7328b;
        v vVar = f0Var.T;
        if (vVar != null && vVar.e() != null && f0Var.T.e().f7392f) {
            int i10 = this.f7327a + 1;
            this.f7327a = i10;
            if (i10 == 3) {
                f0Var.setForeground(null);
                f0Var.P.f7344i.remove(this);
            }
        }
    }
}
