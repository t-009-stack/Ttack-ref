package c2;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import c8.a0;
import d2.f1;
import r3.y;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l implements PointerInputEventHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f1248a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f1249b;

    public l(n nVar, m mVar) {
        this.f1248a = nVar;
        this.f1249b = mVar;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(y yVar, h8.c cVar) {
        Object n9 = f1.n(yVar, this.f1248a, this.f1249b, cVar);
        if (n9 == i8.a.P) {
            return n9;
        }
        return a0.f1343a;
    }
}
