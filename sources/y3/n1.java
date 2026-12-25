package y3;

import android.content.Context;
import android.view.GestureDetector;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n1 {

    /* renamed from: a, reason: collision with root package name */
    public final o f9766a;

    /* renamed from: b, reason: collision with root package name */
    public int f9767b = 0;

    /* renamed from: c, reason: collision with root package name */
    public boolean f9768c;

    /* renamed from: d, reason: collision with root package name */
    public final GestureDetector f9769d;

    public n1(Context context, o oVar) {
        this.f9766a = oVar;
        this.f9769d = new GestureDetector(context, new m1(this));
    }
}
