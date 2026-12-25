package l;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class s extends i implements SubMenu {

    /* renamed from: w, reason: collision with root package name */
    public final i f5985w;

    /* renamed from: x, reason: collision with root package name */
    public final j f5986x;

    public s(Context context, i iVar, j jVar) {
        super(context);
        this.f5985w = iVar;
        this.f5986x = jVar;
    }

    @Override // l.i
    public final boolean d(j jVar) {
        return this.f5985w.d(jVar);
    }

    @Override // l.i
    public final boolean e(i iVar, MenuItem menuItem) {
        super.e(iVar, menuItem);
        if (this.f5985w.e(iVar, menuItem)) {
            return true;
        }
        return false;
    }

    @Override // l.i
    public final boolean f(j jVar) {
        return this.f5985w.f(jVar);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.f5986x;
    }

    @Override // l.i
    public final i j() {
        return this.f5985w.j();
    }

    @Override // l.i
    public final boolean l() {
        return this.f5985w.l();
    }

    @Override // l.i
    public final boolean m() {
        return this.f5985w.m();
    }

    @Override // l.i
    public final boolean n() {
        return this.f5985w.n();
    }

    @Override // l.i, android.view.Menu
    public final void setGroupDividerEnabled(boolean z3) {
        this.f5985w.setGroupDividerEnabled(z3);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        q(0, null, 0, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        q(0, charSequence, 0, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        q(0, null, 0, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.f5986x.setIcon(drawable);
        return this;
    }

    @Override // l.i, android.view.Menu
    public final void setQwertyMode(boolean z3) {
        this.f5985w.setQwertyMode(z3);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i10) {
        q(0, null, i10, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i10) {
        q(i10, null, 0, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i10) {
        this.f5986x.setIcon(i10);
        return this;
    }
}
