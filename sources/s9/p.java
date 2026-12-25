package s9;

import java.util.Set;
import q9.f1;
import q9.i1;
import q9.l1;
import q9.o1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class p {

    /* renamed from: a, reason: collision with root package name */
    public static final Set f8535a = d8.l.q0(new o9.e[]{i1.f7743b, l1.f7757b, f1.f7727b, o1.f7771b});

    public static final boolean a(o9.e eVar) {
        s8.j.f("<this>", eVar);
        if (eVar.f() && f8535a.contains(eVar)) {
            return true;
        }
        return false;
    }
}
