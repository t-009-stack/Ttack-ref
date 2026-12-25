package k3;

import android.graphics.PathMeasure;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f extends s8.k implements r8.a {
    public static final f R;
    public static final f S;
    public final /* synthetic */ int Q;

    static {
        int i10 = 0;
        R = new f(i10, 0);
        S = new f(i10, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(int i10, int i11) {
        super(i10);
        this.Q = i11;
    }

    @Override // r8.a
    public final Object a() {
        switch (this.Q) {
            case 0:
                return new f3.k(new PathMeasure());
            default:
                return c8.a0.f1343a;
        }
    }
}
