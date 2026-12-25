package v3;

import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public interface p0 extends p {
    o0 Q(int i10, int i11, Map map, r8.c cVar, r8.c cVar2);

    default o0 x0(int i10, int i11, Map map, r8.c cVar) {
        return Q(i10, i11, map, null, cVar);
    }
}
