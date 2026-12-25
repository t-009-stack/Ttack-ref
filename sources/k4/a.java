package k4;

import android.text.SegmentFinder;
import b2.s;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a extends SegmentFinder {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f5873a;

    public a(s sVar) {
        this.f5873a = sVar;
    }

    public final int nextEndBoundary(int i10) {
        return this.f5873a.t(i10);
    }

    public final int nextStartBoundary(int i10) {
        return this.f5873a.u(i10);
    }

    public final int previousEndBoundary(int i10) {
        return this.f5873a.y(i10);
    }

    public final int previousStartBoundary(int i10) {
        return this.f5873a.z(i10);
    }
}
