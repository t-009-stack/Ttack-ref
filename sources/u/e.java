package u;

import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Collections;
import java.util.Set;
import s.r0;
import z.w;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e implements c {

    /* renamed from: a, reason: collision with root package name */
    public static final r0 f8621a = new r0(14, new Object());

    /* renamed from: b, reason: collision with root package name */
    public static final Set f8622b = Collections.singleton(w.f10565d);

    @Override // u.c
    public final DynamicRangeProfiles a() {
        return null;
    }

    @Override // u.c
    public final Set b(w wVar) {
        f2.c.d("DynamicRange is not supported: " + wVar, w.f10565d.equals(wVar));
        return f8622b;
    }

    @Override // u.c
    public final Set d() {
        return f8622b;
    }
}
