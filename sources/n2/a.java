package n2;

import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a extends d8.e {
    public final o2.c P;
    public final int Q;
    public final int R;

    public a(o2.c cVar, int i10, int i11) {
        this.P = cVar;
        this.Q = i10;
        f2.c.l(i10, i11, cVar.a());
        this.R = i11 - i10;
    }

    @Override // d8.a
    public final int a() {
        return this.R;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        f2.c.i(i10, this.R);
        return this.P.get(this.Q + i10);
    }

    @Override // d8.e, java.util.List
    public final List subList(int i10, int i11) {
        f2.c.l(i10, i11, this.R);
        int i12 = this.Q;
        return new a(this.P, i10 + i12, i12 + i11);
    }
}
