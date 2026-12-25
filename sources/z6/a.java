package z6;

import com.google.gson.JsonPrimitive;
import java.util.Iterator;
import java.util.Map;
import u6.h;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static a f10616a;

    public static void a(b bVar) {
        if (bVar instanceof h) {
            h hVar = (h) bVar;
            hVar.W(5);
            Map.Entry entry = (Map.Entry) ((Iterator) hVar.a0()).next();
            hVar.c0(entry.getValue());
            hVar.c0(new JsonPrimitive((String) entry.getKey()));
            return;
        }
        int i10 = bVar.W;
        if (i10 == 0) {
            i10 = bVar.j();
        }
        if (i10 == 13) {
            bVar.W = 9;
            return;
        }
        if (i10 == 12) {
            bVar.W = 8;
        } else {
            if (i10 == 14) {
                bVar.W = 10;
                return;
            }
            throw new IllegalStateException("Expected a name but was " + e2.a.v(bVar.O()) + bVar.z());
        }
    }
}
