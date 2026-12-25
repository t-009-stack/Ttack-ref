package u5;

import android.util.SparseArray;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final SparseArray f8717a;

    /* renamed from: b, reason: collision with root package name */
    public s f8718b;

    public r(int i10) {
        this.f8717a = new SparseArray(i10);
    }

    public final void a(s sVar, int i10, int i11) {
        r rVar;
        int a10 = sVar.a(i10);
        SparseArray sparseArray = this.f8717a;
        if (sparseArray == null) {
            rVar = null;
        } else {
            rVar = (r) sparseArray.get(a10);
        }
        if (rVar == null) {
            rVar = new r(1);
            sparseArray.put(sVar.a(i10), rVar);
        }
        if (i11 > i10) {
            rVar.a(sVar, i10 + 1, i11);
        } else {
            rVar.f8718b = sVar;
        }
    }
}
