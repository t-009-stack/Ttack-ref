package m;

import android.app.SearchableInfo;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.SearchView;
import com.github.luben.zstd.BuildConfig;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d1 extends r5.b implements View.OnClickListener {

    /* renamed from: n0, reason: collision with root package name */
    public static final /* synthetic */ int f6325n0 = 0;
    public final int X;
    public final int Y;
    public final LayoutInflater Z;

    /* renamed from: a0, reason: collision with root package name */
    public final SearchView f6326a0;

    /* renamed from: b0, reason: collision with root package name */
    public final SearchableInfo f6327b0;

    /* renamed from: c0, reason: collision with root package name */
    public final Context f6328c0;

    /* renamed from: d0, reason: collision with root package name */
    public final WeakHashMap f6329d0;

    /* renamed from: e0, reason: collision with root package name */
    public final int f6330e0;

    /* renamed from: f0, reason: collision with root package name */
    public int f6331f0;

    /* renamed from: g0, reason: collision with root package name */
    public ColorStateList f6332g0;

    /* renamed from: h0, reason: collision with root package name */
    public int f6333h0;

    /* renamed from: i0, reason: collision with root package name */
    public int f6334i0;

    /* renamed from: j0, reason: collision with root package name */
    public int f6335j0;

    /* renamed from: k0, reason: collision with root package name */
    public int f6336k0;

    /* renamed from: l0, reason: collision with root package name */
    public int f6337l0;

    /* renamed from: m0, reason: collision with root package name */
    public int f6338m0;

    public d1(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap weakHashMap) {
        int suggestionRowLayout = searchView.getSuggestionRowLayout();
        this.Q = true;
        this.R = null;
        this.P = false;
        this.S = context;
        this.T = -1;
        this.U = new r5.a(this);
        this.V = new h0(1, this);
        this.Y = suggestionRowLayout;
        this.X = suggestionRowLayout;
        this.Z = (LayoutInflater) context.getSystemService("layout_inflater");
        this.f6331f0 = 1;
        this.f6333h0 = -1;
        this.f6334i0 = -1;
        this.f6335j0 = -1;
        this.f6336k0 = -1;
        this.f6337l0 = -1;
        this.f6338m0 = -1;
        this.f6326a0 = searchView;
        this.f6327b0 = searchableInfo;
        this.f6330e0 = searchView.getSuggestionCommitIconResId();
        this.f6328c0 = context;
        this.f6329d0 = weakHashMap;
    }

    public static String h(Cursor cursor, int i10) {
        if (i10 == -1) {
            return null;
        }
        try {
            return cursor.getString(i10);
        } catch (Exception e) {
            Log.e("SuggestionsAdapter", "unexpected error retrieving valid column from cursor, did the remote process die?", e);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0139  */
    @Override // r5.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(android.view.View r21, android.database.Cursor r22) {
        /*
            Method dump skipped, instructions count: 427
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m.d1.a(android.view.View, android.database.Cursor):void");
    }

    @Override // r5.b
    public final void b(Cursor cursor) {
        try {
            super.b(cursor);
            if (cursor != null) {
                this.f6333h0 = cursor.getColumnIndex("suggest_text_1");
                this.f6334i0 = cursor.getColumnIndex("suggest_text_2");
                this.f6335j0 = cursor.getColumnIndex("suggest_text_2_url");
                this.f6336k0 = cursor.getColumnIndex("suggest_icon_1");
                this.f6337l0 = cursor.getColumnIndex("suggest_icon_2");
                this.f6338m0 = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception e) {
            Log.e("SuggestionsAdapter", "error changing cursor and caching columns", e);
        }
    }

    @Override // r5.b
    public final String c(Cursor cursor) {
        String h6;
        String h10;
        if (cursor != null) {
            String h11 = h(cursor, cursor.getColumnIndex("suggest_intent_query"));
            if (h11 != null) {
                return h11;
            }
            SearchableInfo searchableInfo = this.f6327b0;
            if (searchableInfo.shouldRewriteQueryFromData() && (h10 = h(cursor, cursor.getColumnIndex("suggest_intent_data"))) != null) {
                return h10;
            }
            if (searchableInfo.shouldRewriteQueryFromText() && (h6 = h(cursor, cursor.getColumnIndex("suggest_text_1"))) != null) {
                return h6;
            }
            return null;
        }
        return null;
    }

    @Override // r5.b
    public final View d(ViewGroup viewGroup) {
        View inflate = this.Z.inflate(this.X, viewGroup, false);
        inflate.setTag(new c1(inflate));
        ((ImageView) inflate.findViewById(2131296351)).setImageResource(this.f6330e0);
        return inflate;
    }

    public final Drawable e(Uri uri) {
        int parseInt;
        String authority = uri.getAuthority();
        if (!TextUtils.isEmpty(authority)) {
            try {
                Resources resourcesForApplication = this.S.getPackageManager().getResourcesForApplication(authority);
                List<String> pathSegments = uri.getPathSegments();
                if (pathSegments != null) {
                    int size = pathSegments.size();
                    if (size == 1) {
                        try {
                            parseInt = Integer.parseInt(pathSegments.get(0));
                        } catch (NumberFormatException unused) {
                            throw new FileNotFoundException("Single path segment is not a resource ID: " + uri);
                        }
                    } else if (size == 2) {
                        parseInt = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
                    } else {
                        throw new FileNotFoundException("More than two path segments: " + uri);
                    }
                    if (parseInt != 0) {
                        return resourcesForApplication.getDrawable(parseInt);
                    }
                    throw new FileNotFoundException("No resource found for: " + uri);
                }
                throw new FileNotFoundException("No path: " + uri);
            } catch (PackageManager.NameNotFoundException unused2) {
                throw new FileNotFoundException("No package found for authority: " + uri);
            }
        }
        throw new FileNotFoundException("No authority: " + uri);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x010c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.drawable.Drawable f(java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m.d1.f(java.lang.String):android.graphics.drawable.Drawable");
    }

    public final Cursor g(SearchableInfo searchableInfo, String str) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder fragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query(BuildConfig.FLAVOR).fragment(BuildConfig.FLAVOR);
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            fragment.appendEncodedPath(suggestPath);
        }
        fragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            fragment.appendPath(str);
        }
        String[] strArr2 = strArr;
        fragment.appendQueryParameter("limit", String.valueOf(50));
        return this.S.getContentResolver().query(fragment.build(), null, suggestSelection, strArr2, null);
    }

    @Override // r5.b, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public final View getDropDownView(int i10, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i10, view, viewGroup);
        } catch (RuntimeException e) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e);
            View inflate = this.Z.inflate(this.Y, viewGroup, false);
            if (inflate != null) {
                ((c1) inflate.getTag()).f6319a.setText(e.toString());
            }
            return inflate;
        }
    }

    @Override // r5.b, android.widget.Adapter
    public final View getView(int i10, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i10, view, viewGroup);
        } catch (RuntimeException e) {
            Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", e);
            View d10 = this.d(viewGroup);
            ((c1) d10.getTag()).f6319a.setText(e.toString());
            return d10;
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        Bundle bundle;
        super.notifyDataSetChanged();
        Cursor cursor = this.R;
        if (cursor != null) {
            bundle = cursor.getExtras();
        } else {
            bundle = null;
        }
        if (bundle != null) {
            bundle.getBoolean("in_progress");
        }
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetInvalidated() {
        Bundle bundle;
        super.notifyDataSetInvalidated();
        Cursor cursor = this.R;
        if (cursor != null) {
            bundle = cursor.getExtras();
        } else {
            bundle = null;
        }
        if (bundle != null) {
            bundle.getBoolean("in_progress");
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f6326a0.m((CharSequence) tag);
        }
    }
}
