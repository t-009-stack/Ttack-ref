package s9;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d extends e0.i {
    public final boolean R;

    public d(d5.d dVar, boolean z3) {
        super(dVar);
        this.R = z3;
    }

    @Override // e0.i
    public final void l(String str) {
        s8.j.f("value", str);
        if (this.R) {
            super.l(str);
        } else {
            j(str);
        }
    }
}
