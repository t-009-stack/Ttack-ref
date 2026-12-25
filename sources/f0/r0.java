package f0;

import android.util.Range;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r0 {

    /* renamed from: h, reason: collision with root package name */
    public static final g f3268h = new g("camerax.core.captureConfig.rotation", Integer.TYPE, null);

    /* renamed from: i, reason: collision with root package name */
    public static final g f3269i = new g("camerax.core.captureConfig.jpegQuality", Integer.class, null);

    /* renamed from: j, reason: collision with root package name */
    public static final g f3270j = new g("camerax.core.captureConfig.resolvedFrameRate", Range.class, null);

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f3271a;

    /* renamed from: b, reason: collision with root package name */
    public final t1 f3272b;

    /* renamed from: c, reason: collision with root package name */
    public final int f3273c;

    /* renamed from: d, reason: collision with root package name */
    public final List f3274d;
    public final boolean e;

    /* renamed from: f, reason: collision with root package name */
    public final q2 f3275f;

    /* renamed from: g, reason: collision with root package name */
    public final t f3276g;

    public r0(ArrayList arrayList, t1 t1Var, int i10, ArrayList arrayList2, boolean z3, q2 q2Var, t tVar) {
        this.f3271a = arrayList;
        this.f3272b = t1Var;
        this.f3273c = i10;
        this.f3274d = Collections.unmodifiableList(arrayList2);
        this.e = z3;
        this.f3275f = q2Var;
        this.f3276g = tVar;
    }

    public final Range a() {
        Range range = (Range) this.f3272b.i(f3270j, l.f3224h);
        Objects.requireNonNull(range);
        return range;
    }

    public final int b() {
        Integer num = (Integer) this.f3272b.i(u2.E, 0);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    public final int c() {
        Integer num = (Integer) this.f3272b.i(u2.F, 0);
        Objects.requireNonNull(num);
        return num.intValue();
    }
}
