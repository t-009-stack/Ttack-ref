package m;

import android.graphics.Typeface;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class s extends d5.b {
    public final WeakReference e;

    /* renamed from: f, reason: collision with root package name */
    public final int f6433f;

    /* renamed from: g, reason: collision with root package name */
    public final int f6434g;

    public s(t tVar, int i10, int i11) {
        this.e = new WeakReference(tVar);
        this.f6433f = i10;
        this.f6434g = i11;
    }

    @Override // d5.b
    public final void h(Typeface typeface) {
        boolean z3;
        WeakReference weakReference = this.e;
        t tVar = (t) weakReference.get();
        if (tVar == null) {
            return;
        }
        int i10 = this.f6433f;
        if (i10 != -1) {
            if ((this.f6434g & 2) != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            typeface = Typeface.create(typeface, i10, z3);
        }
        tVar.f6435a.post(new i0.h(7, weakReference, typeface));
    }

    @Override // d5.b
    public final void g(int i10) {
    }
}
