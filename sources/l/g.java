package l;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g extends BaseAdapter {
    public final i P;
    public int Q = -1;
    public boolean R;
    public final boolean S;
    public final LayoutInflater T;
    public final int U;

    public g(i iVar, LayoutInflater layoutInflater, boolean z3, int i10) {
        this.S = z3;
        this.T = layoutInflater;
        this.P = iVar;
        this.U = i10;
        a();
    }

    public final void a() {
        i iVar = this.P;
        j jVar = iVar.f5939t;
        if (jVar != null) {
            iVar.i();
            ArrayList arrayList = iVar.f5929j;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (((j) arrayList.get(i10)) == jVar) {
                    this.Q = i10;
                    return;
                }
            }
        }
        this.Q = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final j getItem(int i10) {
        ArrayList k10;
        boolean z3 = this.S;
        i iVar = this.P;
        if (z3) {
            iVar.i();
            k10 = iVar.f5929j;
        } else {
            k10 = iVar.k();
        }
        int i11 = this.Q;
        if (i11 >= 0 && i10 >= i11) {
            i10++;
        }
        return (j) k10.get(i10);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList k10;
        boolean z3 = this.S;
        i iVar = this.P;
        if (z3) {
            iVar.i();
            k10 = iVar.f5929j;
        } else {
            k10 = iVar.k();
        }
        if (this.Q < 0) {
            return k10.size();
        }
        return k10.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i10) {
        return i10;
    }

    @Override // android.widget.Adapter
    public final View getView(int i10, View view, ViewGroup viewGroup) {
        int i11;
        boolean z3 = false;
        if (view == null) {
            view = this.T.inflate(this.U, viewGroup, false);
        }
        int i12 = getItem(i10).f5942b;
        int i13 = i10 - 1;
        if (i13 >= 0) {
            i11 = getItem(i13).f5942b;
        } else {
            i11 = i12;
        }
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.P.l() && i12 != i11) {
            z3 = true;
        }
        listMenuItemView.setGroupDividerEnabled(z3);
        p pVar = (p) view;
        if (this.R) {
            listMenuItemView.setForceShowIcon(true);
        }
        pVar.b(getItem(i10));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
