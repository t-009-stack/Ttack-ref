package r5;

import android.content.Context;
import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import m.d1;
import m.h0;
import s.y;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class b extends BaseAdapter implements Filterable {
    public boolean P;
    public boolean Q;
    public Cursor R;
    public Context S;
    public int T;
    public a U;
    public h0 V;
    public c W;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.R;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                a aVar = this.U;
                if (aVar != null) {
                    cursor2.unregisterContentObserver(aVar);
                }
                h0 h0Var = this.V;
                if (h0Var != null) {
                    cursor2.unregisterDataSetObserver(h0Var);
                }
            }
            this.R = cursor;
            if (cursor != null) {
                a aVar2 = this.U;
                if (aVar2 != null) {
                    cursor.registerContentObserver(aVar2);
                }
                h0 h0Var2 = this.V;
                if (h0Var2 != null) {
                    cursor.registerDataSetObserver(h0Var2);
                }
                this.T = cursor.getColumnIndexOrThrow("_id");
                this.P = true;
                notifyDataSetChanged();
            } else {
                this.T = -1;
                this.P = false;
                notifyDataSetInvalidated();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }

    public abstract String c(Cursor cursor);

    public abstract View d(ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public final int getCount() {
        Cursor cursor;
        if (this.P && (cursor = this.R) != null) {
            return cursor.getCount();
        }
        return 0;
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i10, View view, ViewGroup viewGroup) {
        if (this.P) {
            this.R.moveToPosition(i10);
            if (view == null) {
                d1 d1Var = (d1) this;
                view = d1Var.Z.inflate(d1Var.Y, viewGroup, false);
            }
            a(view, this.R);
            return view;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.widget.Filter, r5.c] */
    @Override // android.widget.Filterable
    public final Filter getFilter() {
        if (this.W == null) {
            ?? filter = new Filter();
            filter.f7962a = this;
            this.W = filter;
        }
        return this.W;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i10) {
        Cursor cursor;
        if (this.P && (cursor = this.R) != null) {
            cursor.moveToPosition(i10);
            return this.R;
        }
        return null;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i10) {
        Cursor cursor;
        if (!this.P || (cursor = this.R) == null || !cursor.moveToPosition(i10)) {
            return 0L;
        }
        return this.R.getLong(this.T);
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        if (this.P) {
            if (this.R.moveToPosition(i10)) {
                if (view == null) {
                    view = d(viewGroup);
                }
                a(view, this.R);
                return view;
            }
            throw new IllegalStateException(y.c(i10, "couldn't move cursor to position "));
        }
        throw new IllegalStateException("this should only be called when the cursor is valid");
    }
}
