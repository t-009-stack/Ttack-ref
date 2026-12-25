package k;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.util.Log;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.lang.reflect.Constructor;
import l.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c {
    public CharSequence A;
    public final /* synthetic */ d D;

    /* renamed from: a, reason: collision with root package name */
    public final Menu f5504a;

    /* renamed from: h, reason: collision with root package name */
    public boolean f5510h;

    /* renamed from: i, reason: collision with root package name */
    public int f5511i;

    /* renamed from: j, reason: collision with root package name */
    public int f5512j;

    /* renamed from: k, reason: collision with root package name */
    public CharSequence f5513k;

    /* renamed from: l, reason: collision with root package name */
    public CharSequence f5514l;

    /* renamed from: m, reason: collision with root package name */
    public int f5515m;

    /* renamed from: n, reason: collision with root package name */
    public char f5516n;

    /* renamed from: o, reason: collision with root package name */
    public int f5517o;

    /* renamed from: p, reason: collision with root package name */
    public char f5518p;

    /* renamed from: q, reason: collision with root package name */
    public int f5519q;

    /* renamed from: r, reason: collision with root package name */
    public int f5520r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f5521s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f5522t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f5523u;

    /* renamed from: v, reason: collision with root package name */
    public int f5524v;

    /* renamed from: w, reason: collision with root package name */
    public int f5525w;

    /* renamed from: x, reason: collision with root package name */
    public String f5526x;

    /* renamed from: y, reason: collision with root package name */
    public String f5527y;

    /* renamed from: z, reason: collision with root package name */
    public CharSequence f5528z;
    public ColorStateList B = null;
    public PorterDuff.Mode C = null;

    /* renamed from: b, reason: collision with root package name */
    public int f5505b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f5506c = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f5507d = 0;
    public int e = 0;

    /* renamed from: f, reason: collision with root package name */
    public boolean f5508f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f5509g = true;

    public c(d dVar, Menu menu) {
        this.D = dVar;
        this.f5504a = menu;
    }

    public final Object a(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.D.f5532c.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception e) {
            Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v24, types: [android.view.MenuItem$OnMenuItemClickListener, java.lang.Object, k.b] */
    public final void b(MenuItem menuItem) {
        boolean z3;
        d dVar = this.D;
        Context context = dVar.f5532c;
        MenuItem enabled = menuItem.setChecked(this.f5521s).setVisible(this.f5522t).setEnabled(this.f5523u);
        boolean z10 = false;
        if (this.f5520r >= 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        enabled.setCheckable(z3).setTitleCondensed(this.f5514l).setIcon(this.f5515m);
        int i10 = this.f5524v;
        if (i10 >= 0) {
            menuItem.setShowAsAction(i10);
        }
        if (this.f5527y != null) {
            if (!context.isRestricted()) {
                if (dVar.f5533d == null) {
                    dVar.f5533d = d.a(context);
                }
                Object obj = dVar.f5533d;
                String str = this.f5527y;
                ?? obj2 = new Object();
                obj2.f5502a = obj;
                Class<?> cls = obj.getClass();
                try {
                    obj2.f5503b = cls.getMethod(str, b.f5501c);
                    menuItem.setOnMenuItemClickListener(obj2);
                } catch (Exception e) {
                    StringBuilder m10 = e2.a.m("Couldn't resolve menu item onClick handler ", str, " in class ");
                    m10.append(cls.getName());
                    InflateException inflateException = new InflateException(m10.toString());
                    inflateException.initCause(e);
                    throw inflateException;
                }
            } else {
                throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
            }
        }
        boolean z11 = menuItem instanceof j;
        if (z11) {
        }
        if (this.f5520r >= 2 && z11) {
            j jVar = (j) menuItem;
            jVar.f5963x = (jVar.f5963x & (-5)) | 4;
        }
        String str2 = this.f5526x;
        if (str2 != null) {
            menuItem.setActionView((View) a(str2, d.e, dVar.f5530a));
            z10 = true;
        }
        int i11 = this.f5525w;
        if (i11 > 0) {
            if (!z10) {
                menuItem.setActionView(i11);
            } else {
                Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
            }
        }
        CharSequence charSequence = this.f5528z;
        boolean z12 = menuItem instanceof j;
        if (z12) {
            ((j) menuItem).c(charSequence);
        } else {
            menuItem.setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.A;
        if (z12) {
            ((j) menuItem).e(charSequence2);
        } else {
            menuItem.setTooltipText(charSequence2);
        }
        char c10 = this.f5516n;
        int i12 = this.f5517o;
        if (z12) {
            ((j) menuItem).setAlphabeticShortcut(c10, i12);
        } else {
            menuItem.setAlphabeticShortcut(c10, i12);
        }
        char c11 = this.f5518p;
        int i13 = this.f5519q;
        if (z12) {
            ((j) menuItem).setNumericShortcut(c11, i13);
        } else {
            menuItem.setNumericShortcut(c11, i13);
        }
        PorterDuff.Mode mode = this.C;
        if (mode != null) {
            if (z12) {
                ((j) menuItem).setIconTintMode(mode);
            } else {
                menuItem.setIconTintMode(mode);
            }
        }
        ColorStateList colorStateList = this.B;
        if (colorStateList != null) {
            if (z12) {
                ((j) menuItem).setIconTintList(colorStateList);
            } else {
                menuItem.setIconTintList(colorStateList);
            }
        }
    }
}
