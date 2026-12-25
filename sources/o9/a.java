package o9;

import d8.v;
import java.util.ArrayList;
import java.util.HashSet;
import r9.o;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f7103a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f7104b;

    /* renamed from: c, reason: collision with root package name */
    public final HashSet f7105c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f7106d;
    public final ArrayList e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f7107f;

    public a(String str) {
        s8.j.f("serialName", str);
        this.f7103a = str;
        this.f7104b = new ArrayList();
        this.f7105c = new HashSet();
        this.f7106d = new ArrayList();
        this.e = new ArrayList();
        this.f7107f = new ArrayList();
    }

    public static void a(a aVar, String str, o oVar) {
        aVar.getClass();
        if (aVar.f7105c.add(str)) {
            aVar.f7104b.add(str);
            aVar.f7106d.add(oVar);
            aVar.e.add(v.P);
            aVar.f7107f.add(false);
            return;
        }
        StringBuilder m10 = e2.a.m("Element with name '", str, "' is already registered in ");
        m10.append(aVar.f7103a);
        throw new IllegalArgumentException(m10.toString().toString());
    }
}
