package a7;

import java.util.EnumMap;
import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final String f149a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f150b;

    /* renamed from: c, reason: collision with root package name */
    public p[] f151c;

    /* renamed from: d, reason: collision with root package name */
    public final a f152d;
    public Map e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public n(String str, byte[] bArr, p[] pVarArr, a aVar) {
        this(str, bArr, pVarArr, aVar, 0);
        System.currentTimeMillis();
    }

    public final void a(Map map) {
        if (map != null) {
            Map map2 = this.e;
            if (map2 == null) {
                this.e = map;
            } else {
                map2.putAll(map);
            }
        }
    }

    public final void b(o oVar, Object obj) {
        if (this.e == null) {
            this.e = new EnumMap(o.class);
        }
        this.e.put(oVar, obj);
    }

    public final String toString() {
        return this.f149a;
    }

    public n(String str, byte[] bArr, p[] pVarArr, a aVar, int i10) {
        this.f149a = str;
        this.f150b = bArr;
        this.f151c = pVarArr;
        this.f152d = aVar;
        this.e = null;
    }
}
