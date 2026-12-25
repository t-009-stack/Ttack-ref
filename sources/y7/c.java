package y7;

import java.io.IOException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c extends e {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(String str, IOException iOException) {
        super(j.o("The map server can’t be reached.", new String[0]), str, iOException);
        s8.j.f("detail", str);
    }
}
