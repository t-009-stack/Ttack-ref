package l;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j implements MenuItem {
    public MenuItem.OnActionExpandListener A;

    /* renamed from: a, reason: collision with root package name */
    public final int f5941a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5942b;

    /* renamed from: c, reason: collision with root package name */
    public final int f5943c;

    /* renamed from: d, reason: collision with root package name */
    public final int f5944d;
    public CharSequence e;

    /* renamed from: f, reason: collision with root package name */
    public CharSequence f5945f;

    /* renamed from: g, reason: collision with root package name */
    public Intent f5946g;

    /* renamed from: h, reason: collision with root package name */
    public char f5947h;

    /* renamed from: j, reason: collision with root package name */
    public char f5949j;

    /* renamed from: l, reason: collision with root package name */
    public Drawable f5951l;

    /* renamed from: n, reason: collision with root package name */
    public final i f5953n;

    /* renamed from: o, reason: collision with root package name */
    public s f5954o;

    /* renamed from: p, reason: collision with root package name */
    public MenuItem.OnMenuItemClickListener f5955p;

    /* renamed from: q, reason: collision with root package name */
    public CharSequence f5956q;

    /* renamed from: r, reason: collision with root package name */
    public CharSequence f5957r;

    /* renamed from: z, reason: collision with root package name */
    public View f5965z;

    /* renamed from: i, reason: collision with root package name */
    public int f5948i = 4096;

    /* renamed from: k, reason: collision with root package name */
    public int f5950k = 4096;

    /* renamed from: m, reason: collision with root package name */
    public int f5952m = 0;

    /* renamed from: s, reason: collision with root package name */
    public ColorStateList f5958s = null;

    /* renamed from: t, reason: collision with root package name */
    public PorterDuff.Mode f5959t = null;

    /* renamed from: u, reason: collision with root package name */
    public boolean f5960u = false;

    /* renamed from: v, reason: collision with root package name */
    public boolean f5961v = false;

    /* renamed from: w, reason: collision with root package name */
    public boolean f5962w = false;

    /* renamed from: x, reason: collision with root package name */
    public int f5963x = 16;
    public boolean B = false;

    /* renamed from: y, reason: collision with root package name */
    public int f5964y = 0;

    public j(i iVar, int i10, int i11, int i12, int i13, CharSequence charSequence) {
        this.f5953n = iVar;
        this.f5941a = i11;
        this.f5942b = i10;
        this.f5943c = i12;
        this.f5944d = i13;
        this.e = charSequence;
    }

    public static void a(StringBuilder sb2, int i10, int i11, String str) {
        if ((i10 & i11) == i11) {
            sb2.append(str);
        }
    }

    public final Drawable b(Drawable drawable) {
        if (drawable != null && this.f5962w && (this.f5960u || this.f5961v)) {
            drawable = drawable.mutate();
            if (this.f5960u) {
                drawable.setTintList(this.f5958s);
            }
            if (this.f5961v) {
                drawable.setTintMode(this.f5959t);
            }
            this.f5962w = false;
        }
        return drawable;
    }

    public final j c(CharSequence charSequence) {
        this.f5956q = charSequence;
        this.f5953n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        if ((this.f5964y & 8) == 0) {
            return false;
        }
        if (this.f5965z == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.A;
        if (onActionExpandListener != null && !onActionExpandListener.onMenuItemActionCollapse(this)) {
            return false;
        }
        return this.f5953n.d(this);
    }

    public final void d(boolean z3) {
        if (z3) {
            this.f5963x |= 32;
        } else {
            this.f5963x &= -33;
        }
    }

    public final j e(CharSequence charSequence) {
        this.f5957r = charSequence;
        this.f5953n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        if ((this.f5964y & 8) != 0 && this.f5965z != null) {
            MenuItem.OnActionExpandListener onActionExpandListener = this.A;
            if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
                return this.f5953n.f(this);
            }
            return false;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        View view = this.f5965z;
        if (view != null) {
            return view;
        }
        return null;
    }

    @Override // android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f5950k;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f5949j;
    }

    @Override // android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f5956q;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.f5942b;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        Drawable drawable = this.f5951l;
        if (drawable != null) {
            return b(drawable);
        }
        int i10 = this.f5952m;
        if (i10 != 0) {
            Drawable a10 = j.a.a(this.f5953n.f5921a, i10);
            this.f5952m = 0;
            this.f5951l = a10;
            return b(a10);
        }
        return null;
    }

    @Override // android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f5958s;
    }

    @Override // android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f5959t;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f5946g;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return this.f5941a;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f5948i;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f5947h;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.f5943c;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return this.f5954o;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.e;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f5945f;
        if (charSequence == null) {
            return this.e;
        }
        return charSequence;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f5957r;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        if (this.f5954o != null) {
            return true;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.B;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        if ((this.f5963x & 1) == 1) {
            return true;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        if ((this.f5963x & 2) == 2) {
            return true;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        if ((this.f5963x & 16) != 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        if ((this.f5963x & 8) == 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        int i10;
        this.f5965z = view;
        if (view != null && view.getId() == -1 && (i10 = this.f5941a) > 0) {
            view.setId(i10);
        }
        i iVar = this.f5953n;
        iVar.f5930k = true;
        iVar.o(true);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c10) {
        if (this.f5949j == c10) {
            return this;
        }
        this.f5949j = Character.toLowerCase(c10);
        this.f5953n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z3) {
        int i10 = this.f5963x;
        int i11 = (z3 ? 1 : 0) | (i10 & (-2));
        this.f5963x = i11;
        if (i10 != i11) {
            this.f5953n.o(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z3) {
        boolean z10;
        int i10;
        int i11 = this.f5963x;
        int i12 = i11 & 4;
        int i13 = 2;
        i iVar = this.f5953n;
        if (i12 != 0) {
            ArrayList arrayList = iVar.f5925f;
            int size = arrayList.size();
            iVar.s();
            for (int i14 = 0; i14 < size; i14++) {
                j jVar = (j) arrayList.get(i14);
                if (jVar.f5942b == this.f5942b && (jVar.f5963x & 4) != 0 && jVar.isCheckable()) {
                    if (jVar == this) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    int i15 = jVar.f5963x;
                    int i16 = i15 & (-3);
                    if (z10) {
                        i10 = 2;
                    } else {
                        i10 = 0;
                    }
                    int i17 = i10 | i16;
                    jVar.f5963x = i17;
                    if (i15 != i17) {
                        jVar.f5953n.o(false);
                    }
                }
            }
            iVar.r();
            return this;
        }
        int i18 = i11 & (-3);
        if (!z3) {
            i13 = 0;
        }
        int i19 = i18 | i13;
        this.f5963x = i19;
        if (i11 != i19) {
            iVar.o(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        c(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z3) {
        if (z3) {
            this.f5963x |= 16;
        } else {
            this.f5963x &= -17;
        }
        this.f5953n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f5952m = 0;
        this.f5951l = drawable;
        this.f5962w = true;
        this.f5953n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f5958s = colorStateList;
        this.f5960u = true;
        this.f5962w = true;
        this.f5953n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f5959t = mode;
        this.f5961v = true;
        this.f5962w = true;
        this.f5953n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f5946g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c10) {
        if (this.f5947h == c10) {
            return this;
        }
        this.f5947h = c10;
        this.f5953n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.A = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f5955p = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c10, char c11) {
        this.f5947h = c10;
        this.f5949j = Character.toLowerCase(c11);
        this.f5953n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i10) {
        int i11 = i10 & 3;
        if (i11 != 0 && i11 != 1 && i11 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f5964y = i10;
        i iVar = this.f5953n;
        iVar.f5930k = true;
        iVar.o(true);
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i10) {
        setShowAsAction(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.e = charSequence;
        this.f5953n.o(false);
        s sVar = this.f5954o;
        if (sVar != null) {
            sVar.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f5945f = charSequence;
        this.f5953n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        e(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z3) {
        int i10;
        int i11 = this.f5963x;
        int i12 = i11 & (-9);
        if (z3) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        int i13 = i10 | i12;
        this.f5963x = i13;
        if (i11 != i13) {
            i iVar = this.f5953n;
            iVar.f5927h = true;
            iVar.o(true);
        }
        return this;
    }

    public final String toString() {
        CharSequence charSequence = this.e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c10, int i10) {
        if (this.f5949j == c10 && this.f5950k == i10) {
            return this;
        }
        this.f5949j = Character.toLowerCase(c10);
        this.f5950k = KeyEvent.normalizeMetaState(i10);
        this.f5953n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c10, int i10) {
        if (this.f5947h == c10 && this.f5948i == i10) {
            return this;
        }
        this.f5947h = c10;
        this.f5948i = KeyEvent.normalizeMetaState(i10);
        this.f5953n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f5947h = c10;
        this.f5948i = KeyEvent.normalizeMetaState(i10);
        this.f5949j = Character.toLowerCase(c11);
        this.f5950k = KeyEvent.normalizeMetaState(i11);
        this.f5953n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i10) {
        this.f5951l = null;
        this.f5952m = i10;
        this.f5962w = true;
        this.f5953n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i10) {
        setTitle(this.f5953n.f5921a.getString(i10));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i10) {
        int i11;
        i iVar = this.f5953n;
        Context context = iVar.f5921a;
        View inflate = LayoutInflater.from(context).inflate(i10, (ViewGroup) new LinearLayout(context), false);
        this.f5965z = inflate;
        if (inflate != null && inflate.getId() == -1 && (i11 = this.f5941a) > 0) {
            inflate.setId(i11);
        }
        iVar.f5930k = true;
        iVar.o(true);
        return this;
    }
}
