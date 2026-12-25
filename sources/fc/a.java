package fc;

import java.util.Arrays;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {
    public static void a(Object... objArr) {
        j.f("args", objArr);
        for (a aVar : b.f3742c) {
            Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
            aVar.getClass();
            a(copyOf);
        }
    }
}
