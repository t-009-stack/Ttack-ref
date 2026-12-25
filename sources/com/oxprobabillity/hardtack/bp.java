package com.oxprobabillity.hardtack;

import java.util.UUID;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class bp implements m9.a {

    /* renamed from: a, reason: collision with root package name */
    public static final bp f1501a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final q9.w0 f1502b = f2.g.d("UUID");

    @Override // m9.a
    public final void a(s9.o oVar, Object obj) {
        UUID uuid = (UUID) obj;
        s8.j.f("value", uuid);
        String uuid2 = uuid.toString();
        s8.j.e("toString(...)", uuid2);
        oVar.u(uuid2);
    }

    @Override // m9.a
    public final Object c(p9.b bVar) {
        UUID fromString = UUID.fromString(bVar.u());
        s8.j.e("fromString(...)", fromString);
        return fromString;
    }

    @Override // m9.a
    public final o9.e d() {
        return f1502b;
    }
}
