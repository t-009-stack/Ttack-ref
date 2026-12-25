package o5;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.animation.PathInterpolator;
import s.y;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f7047a;

    /* renamed from: b, reason: collision with root package name */
    public final b f7048b;

    /* renamed from: c, reason: collision with root package name */
    public e5.b f7049c;

    /* renamed from: d, reason: collision with root package name */
    public e5.b f7050d;
    public c e;

    /* renamed from: f, reason: collision with root package name */
    public final ColorDrawable f7051f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f7052g;

    /* renamed from: h, reason: collision with root package name */
    public int f7053h;

    static {
        new PathInterpolator(0.0f, 0.0f, 0.0f, 1.0f);
        new PathInterpolator(0.6f, 0.0f, 1.0f, 1.0f);
        new PathInterpolator(0.0f, 0.0f, 0.2f, 1.0f);
        new PathInterpolator(0.4f, 0.0f, 1.0f, 1.0f);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [o5.b, java.lang.Object] */
    public a(int i10, int i11) {
        ?? obj = new Object();
        obj.f7054a = -1;
        obj.f7055b = -1;
        e5.b bVar = e5.b.e;
        obj.f7056c = bVar;
        obj.f7057d = false;
        obj.e = null;
        obj.f7058f = 0.0f;
        obj.f7059g = 0.0f;
        obj.f7060h = 1.0f;
        this.f7048b = obj;
        this.f7049c = bVar;
        this.f7050d = bVar;
        this.e = null;
        if (i10 != 1 && i10 != 2 && i10 != 4 && i10 != 8) {
            throw new IllegalArgumentException(y.c(i10, "Unexpected side: "));
        }
        this.f7047a = i10;
        ColorDrawable colorDrawable = new ColorDrawable();
        this.f7051f = colorDrawable;
        this.f7053h = 0;
        this.f7052g = true;
        if (i11 != 0) {
            this.f7053h = i11;
            colorDrawable.setColor(i11);
            obj.e = colorDrawable;
            l0.a aVar = obj.f7061i;
            if (aVar != null) {
                ((View) aVar.R).setBackground(colorDrawable);
            }
        }
    }

    public final void a(float f10) {
        float f11 = f10 * 1.0f;
        b bVar = this.f7048b;
        if (bVar.f7060h != f11) {
            bVar.f7060h = f11;
            l0.a aVar = bVar.f7061i;
            if (aVar != null) {
                ((View) aVar.R).setAlpha(f11);
            }
        }
    }

    public final void b(float f10) {
        float f11 = f10 * 1.0f;
        b bVar = this.f7048b;
        int i10 = this.f7047a;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 4) {
                    if (i10 == 8) {
                        float f12 = (1.0f - f11) * bVar.f7055b;
                        if (bVar.f7059g != f12) {
                            bVar.f7059g = f12;
                            l0.a aVar = bVar.f7061i;
                            if (aVar != null) {
                                ((View) aVar.R).setTranslationY(f12);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                float f13 = (1.0f - f11) * bVar.f7054a;
                if (bVar.f7058f != f13) {
                    bVar.f7058f = f13;
                    l0.a aVar2 = bVar.f7061i;
                    if (aVar2 != null) {
                        ((View) aVar2.R).setTranslationX(f13);
                        return;
                    }
                    return;
                }
                return;
            }
            float f14 = (-(1.0f - f11)) * bVar.f7055b;
            if (bVar.f7059g != f14) {
                bVar.f7059g = f14;
                l0.a aVar3 = bVar.f7061i;
                if (aVar3 != null) {
                    ((View) aVar3.R).setTranslationY(f14);
                    return;
                }
                return;
            }
            return;
        }
        float f15 = (-(1.0f - f11)) * bVar.f7054a;
        if (bVar.f7058f != f15) {
            bVar.f7058f = f15;
            l0.a aVar4 = bVar.f7061i;
            if (aVar4 != null) {
                ((View) aVar4.R).setTranslationX(f15);
            }
        }
    }
}
