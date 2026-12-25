package d8;

import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d extends e implements RandomAccess {
    public final /* synthetic */ int P = 0;
    public int Q;
    public int R;
    public final List S;

    public d(e eVar, int i10, int i11) {
        this.S = eVar;
        this.Q = i10;
        h0.j.c(i10, i11, eVar.a());
        this.R = i11 - i10;
    }

    @Override // d8.a
    public final int a() {
        switch (this.P) {
            case 0:
                return this.R;
            default:
                return this.R;
        }
    }

    @Override // java.util.List
    public final Object get(int i10) {
        switch (this.P) {
            case 0:
                int i11 = this.R;
                if (i10 >= 0 && i10 < i11) {
                    return ((e) this.S).get(this.Q + i10);
                }
                throw new IndexOutOfBoundsException(e2.a.g(i10, i11, "index: ", ", size: "));
            default:
                int i12 = this.R;
                if (i10 >= 0 && i10 < i12) {
                    return this.S.get(this.Q + i10);
                }
                throw new IndexOutOfBoundsException(e2.a.g(i10, i12, "index: ", ", size: "));
        }
    }

    @Override // d8.e, java.util.List
    public List subList(int i10, int i11) {
        switch (this.P) {
            case 0:
                h0.j.c(i10, i11, this.R);
                e eVar = (e) this.S;
                int i12 = this.Q;
                return new d(eVar, i10 + i12, i12 + i11);
            default:
                return super.subList(i10, i11);
        }
    }

    public d(List list) {
        s8.j.f("list", list);
        this.S = list;
    }
}
