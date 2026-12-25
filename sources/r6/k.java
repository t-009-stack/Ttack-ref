package r6;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k extends u {

    /* renamed from: a, reason: collision with root package name */
    public u f7966a;

    @Override // r6.u
    public final Object read(z6.b bVar) {
        u uVar = this.f7966a;
        if (uVar != null) {
            return uVar.read(bVar);
        }
        throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
    }

    @Override // r6.u
    public final void write(z6.c cVar, Object obj) {
        u uVar = this.f7966a;
        if (uVar != null) {
            uVar.write(cVar, obj);
            return;
        }
        throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
    }
}
