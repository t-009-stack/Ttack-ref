package m;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n1 implements x {

    /* renamed from: a, reason: collision with root package name */
    public Toolbar f6402a;

    /* renamed from: b, reason: collision with root package name */
    public int f6403b;

    /* renamed from: c, reason: collision with root package name */
    public View f6404c;

    /* renamed from: d, reason: collision with root package name */
    public Drawable f6405d;
    public Drawable e;

    /* renamed from: f, reason: collision with root package name */
    public Drawable f6406f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f6407g;

    /* renamed from: h, reason: collision with root package name */
    public CharSequence f6408h;

    /* renamed from: i, reason: collision with root package name */
    public CharSequence f6409i;

    /* renamed from: j, reason: collision with root package name */
    public CharSequence f6410j;

    /* renamed from: k, reason: collision with root package name */
    public Window.Callback f6411k;

    /* renamed from: l, reason: collision with root package name */
    public int f6412l;

    /* renamed from: m, reason: collision with root package name */
    public Drawable f6413m;

    public final void a(int i10) {
        View view;
        Toolbar toolbar = this.f6402a;
        int i11 = this.f6403b ^ i10;
        this.f6403b = i10;
        if (i11 != 0) {
            if ((i11 & 4) != 0) {
                if ((i10 & 4) != 0) {
                    b();
                }
                if ((this.f6403b & 4) != 0) {
                    Drawable drawable = this.f6406f;
                    if (drawable == null) {
                        drawable = this.f6413m;
                    }
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            if ((i11 & 3) != 0) {
                c();
            }
            if ((i11 & 8) != 0) {
                if ((i10 & 8) != 0) {
                    toolbar.setTitle(this.f6408h);
                    toolbar.setSubtitle(this.f6409i);
                } else {
                    toolbar.setTitle((CharSequence) null);
                    toolbar.setSubtitle((CharSequence) null);
                }
            }
            if ((i11 & 16) != 0 && (view = this.f6404c) != null) {
                if ((i10 & 16) != 0) {
                    toolbar.addView(view);
                } else {
                    toolbar.removeView(view);
                }
            }
        }
    }

    public final void b() {
        Toolbar toolbar = this.f6402a;
        if ((this.f6403b & 4) != 0) {
            if (TextUtils.isEmpty(this.f6410j)) {
                toolbar.setNavigationContentDescription(this.f6412l);
            } else {
                toolbar.setNavigationContentDescription(this.f6410j);
            }
        }
    }

    public final void c() {
        Drawable drawable;
        int i10 = this.f6403b;
        if ((i10 & 2) != 0) {
            if ((i10 & 1) != 0) {
                drawable = this.e;
                if (drawable == null) {
                    drawable = this.f6405d;
                }
            } else {
                drawable = this.f6405d;
            }
        } else {
            drawable = null;
        }
        this.f6402a.setLogo(drawable);
    }
}
