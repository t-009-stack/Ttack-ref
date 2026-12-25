package y2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public interface p extends r {
    @Override // y2.r
    default Object a(Object obj, r8.e eVar) {
        return eVar.e(obj, this);
    }

    @Override // y2.r
    default boolean b(r8.c cVar) {
        return ((Boolean) cVar.g(this)).booleanValue();
    }
}
