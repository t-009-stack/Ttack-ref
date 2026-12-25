package l;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class i implements Menu {

    /* renamed from: v, reason: collision with root package name */
    public static final int[] f5920v = {1, 4, 5, 3, 2, 0};

    /* renamed from: a, reason: collision with root package name */
    public final Context f5921a;

    /* renamed from: b, reason: collision with root package name */
    public final Resources f5922b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f5923c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f5924d;
    public h3.c e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f5925f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f5926g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f5927h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f5928i;

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList f5929j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f5930k;

    /* renamed from: l, reason: collision with root package name */
    public CharSequence f5931l;

    /* renamed from: m, reason: collision with root package name */
    public View f5932m;

    /* renamed from: t, reason: collision with root package name */
    public j f5939t;

    /* renamed from: n, reason: collision with root package name */
    public boolean f5933n = false;

    /* renamed from: o, reason: collision with root package name */
    public boolean f5934o = false;

    /* renamed from: p, reason: collision with root package name */
    public boolean f5935p = false;

    /* renamed from: q, reason: collision with root package name */
    public boolean f5936q = false;

    /* renamed from: r, reason: collision with root package name */
    public final ArrayList f5937r = new ArrayList();

    /* renamed from: s, reason: collision with root package name */
    public final CopyOnWriteArrayList f5938s = new CopyOnWriteArrayList();

    /* renamed from: u, reason: collision with root package name */
    public boolean f5940u = false;

    public i(Context context) {
        boolean z3 = false;
        this.f5921a = context;
        Resources resources = context.getResources();
        this.f5922b = resources;
        this.f5925f = new ArrayList();
        this.f5926g = new ArrayList();
        this.f5927h = true;
        this.f5928i = new ArrayList();
        this.f5929j = new ArrayList();
        this.f5930k = true;
        if (resources.getConfiguration().keyboard != 1 && ViewConfiguration.get(context).shouldShowMenuShortcutsWhenKeyboardPresent()) {
            z3 = true;
        }
        this.f5924d = z3;
    }

    public final j a(int i10, int i11, int i12, CharSequence charSequence) {
        int i13;
        int i14 = ((-65536) & i12) >> 16;
        if (i14 >= 0 && i14 < 6) {
            int i15 = (f5920v[i14] << 16) | (65535 & i12);
            j jVar = new j(this, i10, i11, i12, i15, charSequence);
            ArrayList arrayList = this.f5925f;
            int size = arrayList.size() - 1;
            while (true) {
                if (size >= 0) {
                    if (((j) arrayList.get(size)).f5944d <= i15) {
                        i13 = size + 1;
                        break;
                    }
                    size--;
                } else {
                    i13 = 0;
                    break;
                }
            }
            arrayList.add(i13, jVar);
            o(true);
            return jVar;
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i10, int i11, int i12, ComponentName componentName, Intent[] intentArr, Intent intent, int i13, MenuItem[] menuItemArr) {
        int i14;
        Intent intent2;
        int i15;
        PackageManager packageManager = this.f5921a.getPackageManager();
        List<ResolveInfo> queryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        if (queryIntentActivityOptions != null) {
            i14 = queryIntentActivityOptions.size();
        } else {
            i14 = 0;
        }
        if ((i13 & 1) == 0) {
            removeGroup(i10);
        }
        for (int i16 = 0; i16 < i14; i16++) {
            ResolveInfo resolveInfo = queryIntentActivityOptions.get(i16);
            int i17 = resolveInfo.specificIndex;
            if (i17 < 0) {
                intent2 = intent;
            } else {
                intent2 = intentArr[i17];
            }
            Intent intent3 = new Intent(intent2);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent3.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            j a10 = a(i10, i11, i12, resolveInfo.loadLabel(packageManager));
            a10.setIcon(resolveInfo.loadIcon(packageManager));
            a10.f5946g = intent3;
            if (menuItemArr != null && (i15 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i15] = a10;
            }
        }
        return i14;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public final void b(o oVar, Context context) {
        this.f5938s.add(new WeakReference(oVar));
        oVar.g(context, this);
        this.f5930k = true;
    }

    public final void c(boolean z3) {
        if (this.f5936q) {
            return;
        }
        this.f5936q = true;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f5938s;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            o oVar = (o) weakReference.get();
            if (oVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                oVar.a(this, z3);
            }
        }
        this.f5936q = false;
    }

    @Override // android.view.Menu
    public final void clear() {
        j jVar = this.f5939t;
        if (jVar != null) {
            d(jVar);
        }
        this.f5925f.clear();
        o(true);
    }

    public final void clearHeader() {
        this.f5931l = null;
        o(false);
    }

    @Override // android.view.Menu
    public final void close() {
        c(true);
    }

    public boolean d(j jVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f5938s;
        boolean z3 = false;
        if (!copyOnWriteArrayList.isEmpty() && this.f5939t == jVar) {
            s();
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                o oVar = (o) weakReference.get();
                if (oVar == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    z3 = oVar.k(jVar);
                    if (z3) {
                        break;
                    }
                }
            }
            r();
            if (z3) {
                this.f5939t = null;
            }
        }
        return z3;
    }

    public boolean e(i iVar, MenuItem menuItem) {
        m.l lVar;
        h3.c cVar = this.e;
        if (cVar != null && (lVar = ((ActionMenuView) cVar.Q).f346p0) != null) {
            ((Toolbar) ((h3.c) lVar).Q).getClass();
            return false;
        }
        return false;
    }

    public boolean f(j jVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f5938s;
        boolean z3 = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        s();
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            o oVar = (o) weakReference.get();
            if (oVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                z3 = oVar.f(jVar);
                if (z3) {
                    break;
                }
            }
        }
        r();
        if (z3) {
            this.f5939t = jVar;
        }
        return z3;
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i10) {
        MenuItem findItem;
        ArrayList arrayList = this.f5925f;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            j jVar = (j) arrayList.get(i11);
            if (jVar.f5941a == i10) {
                return jVar;
            }
            if (jVar.hasSubMenu() && (findItem = jVar.f5954o.findItem(i10)) != null) {
                return findItem;
            }
        }
        return null;
    }

    public final j g(int i10, KeyEvent keyEvent) {
        char c10;
        ArrayList arrayList = this.f5937r;
        arrayList.clear();
        h(arrayList, i10, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (j) arrayList.get(0);
        }
        boolean m10 = m();
        for (int i11 = 0; i11 < size; i11++) {
            j jVar = (j) arrayList.get(i11);
            if (m10) {
                c10 = jVar.f5949j;
            } else {
                c10 = jVar.f5947h;
            }
            char[] cArr = keyData.meta;
            if ((c10 == cArr[0] && (metaState & 2) == 0) || ((c10 == cArr[2] && (metaState & 2) != 0) || (m10 && c10 == '\b' && i10 == 67))) {
                return jVar;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i10) {
        return (MenuItem) this.f5925f.get(i10);
    }

    public final void h(List list, int i10, KeyEvent keyEvent) {
        char c10;
        int i11;
        boolean m10 = m();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i10 == 67) {
            ArrayList arrayList = this.f5925f;
            int size = arrayList.size();
            for (int i12 = 0; i12 < size; i12++) {
                j jVar = (j) arrayList.get(i12);
                if (jVar.hasSubMenu()) {
                    jVar.f5954o.h(list, i10, keyEvent);
                }
                if (m10) {
                    c10 = jVar.f5949j;
                } else {
                    c10 = jVar.f5947h;
                }
                if (m10) {
                    i11 = jVar.f5950k;
                } else {
                    i11 = jVar.f5948i;
                }
                if ((modifiers & 69647) == (i11 & 69647) && c10 != 0) {
                    char[] cArr = keyData.meta;
                    if ((c10 == cArr[0] || c10 == cArr[2] || (m10 && c10 == '\b' && i10 == 67)) && jVar.isEnabled()) {
                        list.add(jVar);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        ArrayList arrayList = this.f5925f;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((j) arrayList.get(i10)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public final void i() {
        ArrayList k10 = k();
        if (!this.f5930k) {
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.f5938s;
        Iterator it = copyOnWriteArrayList.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            o oVar = (o) weakReference.get();
            if (oVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                z3 |= oVar.h();
            }
        }
        ArrayList arrayList = this.f5928i;
        ArrayList arrayList2 = this.f5929j;
        if (z3) {
            arrayList.clear();
            arrayList2.clear();
            int size = k10.size();
            for (int i10 = 0; i10 < size; i10++) {
                j jVar = (j) k10.get(i10);
                if ((jVar.f5963x & 32) == 32) {
                    arrayList.add(jVar);
                } else {
                    arrayList2.add(jVar);
                }
            }
        } else {
            arrayList.clear();
            arrayList2.clear();
            arrayList2.addAll(k());
        }
        this.f5930k = false;
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i10, KeyEvent keyEvent) {
        if (g(i10, keyEvent) != null) {
            return true;
        }
        return false;
    }

    public final ArrayList k() {
        boolean z3 = this.f5927h;
        ArrayList arrayList = this.f5926g;
        if (!z3) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList arrayList2 = this.f5925f;
        int size = arrayList2.size();
        for (int i10 = 0; i10 < size; i10++) {
            j jVar = (j) arrayList2.get(i10);
            if (jVar.isVisible()) {
                arrayList.add(jVar);
            }
        }
        this.f5927h = false;
        this.f5930k = true;
        return arrayList;
    }

    public boolean l() {
        return this.f5940u;
    }

    public boolean m() {
        return this.f5923c;
    }

    public boolean n() {
        return this.f5924d;
    }

    public final void o(boolean z3) {
        if (!this.f5933n) {
            if (z3) {
                this.f5927h = true;
                this.f5930k = true;
            }
            CopyOnWriteArrayList copyOnWriteArrayList = this.f5938s;
            if (!copyOnWriteArrayList.isEmpty()) {
                s();
                Iterator it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    WeakReference weakReference = (WeakReference) it.next();
                    o oVar = (o) weakReference.get();
                    if (oVar == null) {
                        copyOnWriteArrayList.remove(weakReference);
                    } else {
                        oVar.c();
                    }
                }
                r();
                return;
            }
            return;
        }
        this.f5934o = true;
        if (z3) {
            this.f5935p = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean p(android.view.MenuItem r6, l.k r7, int r8) {
        /*
            r5 = this;
            l.j r6 = (l.j) r6
            r0 = 0
            if (r6 == 0) goto Laf
            boolean r1 = r6.isEnabled()
            if (r1 != 0) goto Ld
            goto Laf
        Ld:
            l.i r1 = r6.f5953n
            android.view.MenuItem$OnMenuItemClickListener r2 = r6.f5955p
            r3 = 1
            if (r2 == 0) goto L1c
            boolean r2 = r2.onMenuItemClick(r6)
            if (r2 == 0) goto L1c
        L1a:
            r1 = r3
            goto L36
        L1c:
            boolean r2 = r1.e(r1, r6)
            if (r2 == 0) goto L23
            goto L1a
        L23:
            android.content.Intent r2 = r6.f5946g
            if (r2 == 0) goto L35
            android.content.Context r1 = r1.f5921a     // Catch: android.content.ActivityNotFoundException -> L2d
            r1.startActivity(r2)     // Catch: android.content.ActivityNotFoundException -> L2d
            goto L1a
        L2d:
            r1 = move-exception
            java.lang.String r2 = "MenuItemImpl"
            java.lang.String r4 = "Can't find activity to handle intent; ignoring"
            android.util.Log.e(r2, r4, r1)
        L35:
            r1 = r0
        L36:
            int r2 = r6.f5964y
            r2 = r2 & 8
            if (r2 == 0) goto L4b
            android.view.View r2 = r6.f5965z
            if (r2 == 0) goto L4b
            boolean r6 = r6.expandActionView()
            r1 = r1 | r6
            if (r1 == 0) goto Lae
            r5.c(r3)
            goto Lae
        L4b:
            boolean r2 = r6.hasSubMenu()
            if (r2 != 0) goto L59
            r6 = r8 & 1
            if (r6 != 0) goto Lae
            r5.c(r3)
            goto Lae
        L59:
            r8 = r8 & 4
            if (r8 != 0) goto L60
            r5.c(r0)
        L60:
            boolean r8 = r6.hasSubMenu()
            if (r8 != 0) goto L74
            l.s r8 = new l.s
            android.content.Context r2 = r5.f5921a
            r8.<init>(r2, r5, r6)
            r6.f5954o = r8
            java.lang.CharSequence r2 = r6.e
            r8.setHeaderTitle(r2)
        L74:
            l.s r6 = r6.f5954o
            java.util.concurrent.CopyOnWriteArrayList r8 = r5.f5938s
            boolean r2 = r8.isEmpty()
            if (r2 == 0) goto L7f
            goto La8
        L7f:
            if (r7 == 0) goto L85
            boolean r0 = r7.i(r6)
        L85:
            java.util.Iterator r7 = r8.iterator()
        L89:
            boolean r2 = r7.hasNext()
            if (r2 == 0) goto La8
            java.lang.Object r2 = r7.next()
            java.lang.ref.WeakReference r2 = (java.lang.ref.WeakReference) r2
            java.lang.Object r4 = r2.get()
            l.o r4 = (l.o) r4
            if (r4 != 0) goto La1
            r8.remove(r2)
            goto L89
        La1:
            if (r0 != 0) goto L89
            boolean r0 = r4.i(r6)
            goto L89
        La8:
            r1 = r1 | r0
            if (r1 != 0) goto Lae
            r5.c(r3)
        Lae:
            return r1
        Laf:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: l.i.p(android.view.MenuItem, l.k, int):boolean");
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i10, int i11) {
        return p(findItem(i10), null, i11);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i10, KeyEvent keyEvent, int i11) {
        boolean z3;
        j g5 = g(i10, keyEvent);
        if (g5 != null) {
            z3 = p(g5, null, i11);
        } else {
            z3 = false;
        }
        if ((i11 & 2) != 0) {
            c(true);
        }
        return z3;
    }

    public final void q(int i10, CharSequence charSequence, int i11, View view) {
        if (view != null) {
            this.f5932m = view;
            this.f5931l = null;
        } else {
            if (i10 > 0) {
                this.f5931l = this.f5922b.getText(i10);
            } else if (charSequence != null) {
                this.f5931l = charSequence;
            }
            if (i11 > 0) {
                this.f5921a.getDrawable(i11);
            }
        }
        o(false);
    }

    public final void r() {
        this.f5933n = false;
        if (this.f5934o) {
            this.f5934o = false;
            o(this.f5935p);
        }
    }

    @Override // android.view.Menu
    public final void removeGroup(int i10) {
        ArrayList arrayList = this.f5925f;
        int size = arrayList.size();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i12 < size) {
                if (((j) arrayList.get(i12)).f5942b == i10) {
                    break;
                } else {
                    i12++;
                }
            } else {
                i12 = -1;
                break;
            }
        }
        if (i12 >= 0) {
            int size2 = arrayList.size() - i12;
            while (true) {
                int i13 = i11 + 1;
                if (i11 >= size2 || ((j) arrayList.get(i12)).f5942b != i10) {
                    break;
                }
                if (i12 >= 0 && i12 < arrayList.size()) {
                    arrayList.remove(i12);
                }
                i11 = i13;
            }
            o(true);
        }
    }

    @Override // android.view.Menu
    public final void removeItem(int i10) {
        ArrayList arrayList = this.f5925f;
        int size = arrayList.size();
        int i11 = 0;
        while (true) {
            if (i11 < size) {
                if (((j) arrayList.get(i11)).f5941a == i10) {
                    break;
                } else {
                    i11++;
                }
            } else {
                i11 = -1;
                break;
            }
        }
        if (i11 >= 0 && i11 < arrayList.size()) {
            arrayList.remove(i11);
            o(true);
        }
    }

    public final void s() {
        if (!this.f5933n) {
            this.f5933n = true;
            this.f5934o = false;
            this.f5935p = false;
        }
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i10, boolean z3, boolean z10) {
        int i11;
        ArrayList arrayList = this.f5925f;
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            j jVar = (j) arrayList.get(i12);
            if (jVar.f5942b == i10) {
                int i13 = jVar.f5963x & (-5);
                if (z10) {
                    i11 = 4;
                } else {
                    i11 = 0;
                }
                jVar.f5963x = i13 | i11;
                jVar.setCheckable(z3);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z3) {
        this.f5940u = z3;
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i10, boolean z3) {
        ArrayList arrayList = this.f5925f;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            j jVar = (j) arrayList.get(i11);
            if (jVar.f5942b == i10) {
                jVar.setEnabled(z3);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i10, boolean z3) {
        int i11;
        ArrayList arrayList = this.f5925f;
        int size = arrayList.size();
        boolean z10 = false;
        for (int i12 = 0; i12 < size; i12++) {
            j jVar = (j) arrayList.get(i12);
            if (jVar.f5942b == i10) {
                int i13 = jVar.f5963x;
                int i14 = i13 & (-9);
                if (z3) {
                    i11 = 0;
                } else {
                    i11 = 8;
                }
                int i15 = i14 | i11;
                jVar.f5963x = i15;
                if (i13 != i15) {
                    z10 = true;
                }
            }
        }
        if (z10) {
            o(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z3) {
        this.f5923c = z3;
        o(false);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f5925f.size();
    }

    @Override // android.view.Menu
    public final MenuItem add(int i10) {
        return a(0, 0, 0, this.f5922b.getString(i10));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i10) {
        return addSubMenu(0, 0, 0, this.f5922b.getString(i10));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i10, int i11, int i12, CharSequence charSequence) {
        return a(i10, i11, i12, charSequence);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i10, int i11, int i12, CharSequence charSequence) {
        j a10 = a(i10, i11, i12, charSequence);
        s sVar = new s(this.f5921a, this, a10);
        a10.f5954o = sVar;
        sVar.setHeaderTitle(a10.e);
        return sVar;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i10, int i11, int i12, int i13) {
        return a(i10, i11, i12, this.f5922b.getString(i13));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i10, int i11, int i12, int i13) {
        return addSubMenu(i10, i11, i12, this.f5922b.getString(i13));
    }

    public i j() {
        return this;
    }
}
