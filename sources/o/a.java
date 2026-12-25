package o;

import java.util.HashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a extends f {
    public final HashMap T = new HashMap();

    @Override // o.f
    public final c a(Object obj) {
        return (c) this.T.get(obj);
    }

    @Override // o.f
    public final Object b(Object obj) {
        Object b10 = super.b(obj);
        this.T.remove(obj);
        return b10;
    }
}
