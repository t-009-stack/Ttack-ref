package c0;

import android.util.Range;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c extends a0.b {

    /* renamed from: d, reason: collision with root package name */
    public static final Range f1177d = new Range(30, 30);

    /* renamed from: a, reason: collision with root package name */
    public final int f1178a = 60;

    /* renamed from: b, reason: collision with root package name */
    public final int f1179b = 60;

    /* renamed from: c, reason: collision with root package name */
    public final b f1180c = b.Q;

    @Override // a0.b
    public final b a() {
        return this.f1180c;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FpsRangeFeature(minFps=");
        sb2.append(this.f1178a);
        sb2.append(", maxFps=");
        return a1.a.o(sb2, this.f1179b, ')');
    }
}
