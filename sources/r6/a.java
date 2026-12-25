package r6;

import java.lang.reflect.Field;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public enum a extends h {
    public a() {
        super("IDENTITY", 0);
    }

    @Override // r6.h
    public final String b(Field field) {
        return field.getName();
    }
}
