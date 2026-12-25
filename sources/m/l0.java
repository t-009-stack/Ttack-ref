package m;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l0 extends a0 {

    /* renamed from: f0, reason: collision with root package name */
    public final int f6381f0;

    /* renamed from: g0, reason: collision with root package name */
    public final int f6382g0;

    /* renamed from: h0, reason: collision with root package name */
    public k0 f6383h0;

    /* renamed from: i0, reason: collision with root package name */
    public l.j f6384i0;

    public l0(Context context, boolean z3) {
        super(context, z3);
        if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
            this.f6381f0 = 21;
            this.f6382g0 = 22;
        } else {
            this.f6381f0 = 22;
            this.f6382g0 = 21;
        }
    }

    @Override // m.a0, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        l.g gVar;
        int i10;
        l.j jVar;
        int pointToPosition;
        int i11;
        if (this.f6383h0 != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i10 = headerViewListAdapter.getHeadersCount();
                gVar = (l.g) headerViewListAdapter.getWrappedAdapter();
            } else {
                gVar = (l.g) adapter;
                i10 = 0;
            }
            if (motionEvent.getAction() != 10 && (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) != -1 && (i11 = pointToPosition - i10) >= 0 && i11 < gVar.getCount()) {
                jVar = gVar.getItem(i11);
            } else {
                jVar = null;
            }
            l.j jVar2 = this.f6384i0;
            if (jVar2 != jVar) {
                l.i iVar = gVar.P;
                if (jVar2 != null) {
                    this.f6383h0.e(iVar, jVar2);
                }
                this.f6384i0 = jVar;
                if (jVar != null) {
                    this.f6383h0.c(iVar, jVar);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i10, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null && i10 == this.f6381f0) {
            if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        }
        if (listMenuItemView != null && i10 == this.f6382g0) {
            setSelection(-1);
            ((l.g) getAdapter()).P.c(false);
            return true;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    public void setHoverListener(k0 k0Var) {
        this.f6383h0 = k0Var;
    }

    @Override // m.a0, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
