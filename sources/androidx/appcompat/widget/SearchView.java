package androidx.appcompat.widget;

import a8.u0;
import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import com.github.luben.zstd.BuildConfig;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import l5.w;
import m.a1;
import m.b1;
import m.d1;
import m.e0;
import m.f0;
import m.m;
import m.r0;
import m.s0;
import m.t0;
import m.v0;
import m.w0;
import m.x0;
import m.y0;
import m.z0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class SearchView extends e0 implements k.a {
    public static final h3.c V0;
    public final Intent A0;
    public final CharSequence B0;
    public View.OnFocusChangeListener C0;
    public View.OnClickListener D0;
    public boolean E0;
    public boolean F0;
    public r5.b G0;
    public boolean H0;
    public CharSequence I0;
    public boolean J0;
    public boolean K0;
    public int L0;
    public boolean M0;
    public CharSequence N0;
    public boolean O0;
    public int P0;
    public SearchableInfo Q0;
    public Bundle R0;
    public final s0 S0;
    public final s0 T0;
    public final WeakHashMap U0;

    /* renamed from: h0, reason: collision with root package name */
    public final SearchAutoComplete f347h0;

    /* renamed from: i0, reason: collision with root package name */
    public final View f348i0;

    /* renamed from: j0, reason: collision with root package name */
    public final View f349j0;

    /* renamed from: k0, reason: collision with root package name */
    public final View f350k0;

    /* renamed from: l0, reason: collision with root package name */
    public final ImageView f351l0;

    /* renamed from: m0, reason: collision with root package name */
    public final ImageView f352m0;

    /* renamed from: n0, reason: collision with root package name */
    public final ImageView f353n0;

    /* renamed from: o0, reason: collision with root package name */
    public final ImageView f354o0;

    /* renamed from: p0, reason: collision with root package name */
    public final View f355p0;

    /* renamed from: q0, reason: collision with root package name */
    public b1 f356q0;

    /* renamed from: r0, reason: collision with root package name */
    public final Rect f357r0;

    /* renamed from: s0, reason: collision with root package name */
    public final Rect f358s0;

    /* renamed from: t0, reason: collision with root package name */
    public final int[] f359t0;

    /* renamed from: u0, reason: collision with root package name */
    public final int[] f360u0;
    public final ImageView v0;

    /* renamed from: w0, reason: collision with root package name */
    public final Drawable f361w0;

    /* renamed from: x0, reason: collision with root package name */
    public final int f362x0;

    /* renamed from: y0, reason: collision with root package name */
    public final int f363y0;

    /* renamed from: z0, reason: collision with root package name */
    public final Intent f364z0;

    static {
        h3.c cVar = new h3.c(17, false);
        try {
            AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", null).setAccessible(true);
        } catch (NoSuchMethodException unused) {
        }
        try {
            AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", null).setAccessible(true);
        } catch (NoSuchMethodException unused2) {
        }
        try {
            Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
            cVar.Q = method;
            method.setAccessible(true);
        } catch (NoSuchMethodException unused3) {
        }
        V0 = cVar;
    }

    public SearchView(Context context) {
        this(context, null);
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(2131099702);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(2131099703);
    }

    private void setQuery(CharSequence charSequence) {
        int length;
        SearchAutoComplete searchAutoComplete = this.f347h0;
        searchAutoComplete.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            length = 0;
        } else {
            length = charSequence.length();
        }
        searchAutoComplete.setSelection(length);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void clearFocus() {
        this.K0 = true;
        super.clearFocus();
        SearchAutoComplete searchAutoComplete = this.f347h0;
        searchAutoComplete.clearFocus();
        searchAutoComplete.setImeVisibility(false);
        this.K0 = false;
    }

    public int getImeOptions() {
        return this.f347h0.getImeOptions();
    }

    public int getInputType() {
        return this.f347h0.getInputType();
    }

    public int getMaxWidth() {
        return this.L0;
    }

    public CharSequence getQuery() {
        return this.f347h0.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.I0;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.Q0;
        if (searchableInfo != null && searchableInfo.getHintId() != 0) {
            return getContext().getText(this.Q0.getHintId());
        }
        return this.B0;
    }

    public int getSuggestionCommitIconResId() {
        return this.f363y0;
    }

    public int getSuggestionRowLayout() {
        return this.f362x0;
    }

    public r5.b getSuggestionsAdapter() {
        return this.G0;
    }

    public final Intent h(String str, Uri uri, String str2, String str3) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.N0);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.R0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        intent.setComponent(this.Q0.getSearchActivity());
        return intent;
    }

    public final Intent i(Intent intent, SearchableInfo searchableInfo) {
        String str;
        String str2;
        String str3;
        int i10;
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1073741824);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.R0;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        if (searchableInfo.getVoiceLanguageModeId() != 0) {
            str = resources.getString(searchableInfo.getVoiceLanguageModeId());
        } else {
            str = "free_form";
        }
        String str4 = null;
        if (searchableInfo.getVoicePromptTextId() != 0) {
            str2 = resources.getString(searchableInfo.getVoicePromptTextId());
        } else {
            str2 = null;
        }
        if (searchableInfo.getVoiceLanguageId() != 0) {
            str3 = resources.getString(searchableInfo.getVoiceLanguageId());
        } else {
            str3 = null;
        }
        if (searchableInfo.getVoiceMaxResults() != 0) {
            i10 = searchableInfo.getVoiceMaxResults();
        } else {
            i10 = 1;
        }
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", str);
        intent3.putExtra("android.speech.extra.PROMPT", str2);
        intent3.putExtra("android.speech.extra.LANGUAGE", str3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", i10);
        if (searchActivity != null) {
            str4 = searchActivity.flattenToShortString();
        }
        intent3.putExtra("calling_package", str4);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    public final void j() {
        SearchAutoComplete searchAutoComplete = this.f347h0;
        if (TextUtils.isEmpty(searchAutoComplete.getText())) {
            if (this.E0) {
                clearFocus();
                t(true);
                return;
            }
            return;
        }
        searchAutoComplete.setText(BuildConfig.FLAVOR);
        searchAutoComplete.requestFocus();
        searchAutoComplete.setImeVisibility(true);
    }

    public final void k(int i10) {
        int i11;
        Uri parse;
        String h6;
        Cursor cursor = this.G0.R;
        if (cursor != null && cursor.moveToPosition(i10)) {
            Intent intent = null;
            try {
                int i12 = d1.f6325n0;
                String h10 = d1.h(cursor, cursor.getColumnIndex("suggest_intent_action"));
                if (h10 == null) {
                    h10 = this.Q0.getSuggestIntentAction();
                }
                if (h10 == null) {
                    h10 = "android.intent.action.SEARCH";
                }
                String h11 = d1.h(cursor, cursor.getColumnIndex("suggest_intent_data"));
                if (h11 == null) {
                    h11 = this.Q0.getSuggestIntentData();
                }
                if (h11 != null && (h6 = d1.h(cursor, cursor.getColumnIndex("suggest_intent_data_id"))) != null) {
                    h11 = h11 + "/" + Uri.encode(h6);
                }
                if (h11 == null) {
                    parse = null;
                } else {
                    parse = Uri.parse(h11);
                }
                intent = h(h10, parse, d1.h(cursor, cursor.getColumnIndex("suggest_intent_extra_data")), d1.h(cursor, cursor.getColumnIndex("suggest_intent_query")));
            } catch (RuntimeException e) {
                try {
                    i11 = cursor.getPosition();
                } catch (RuntimeException unused) {
                    i11 = -1;
                }
                Log.w("SearchView", "Search suggestions cursor at row " + i11 + " returned exception.", e);
            }
            if (intent != null) {
                try {
                    getContext().startActivity(intent);
                } catch (RuntimeException e10) {
                    Log.e("SearchView", "Failed launch activity: " + intent, e10);
                }
            }
        }
        SearchAutoComplete searchAutoComplete = this.f347h0;
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    public final void l(int i10) {
        Editable text = this.f347h0.getText();
        Cursor cursor = this.G0.R;
        if (cursor != null) {
            if (cursor.moveToPosition(i10)) {
                String c10 = this.G0.c(cursor);
                if (c10 != null) {
                    setQuery(c10);
                    return;
                } else {
                    setQuery(text);
                    return;
                }
            }
            setQuery(text);
        }
    }

    public final void m(CharSequence charSequence) {
        setQuery(charSequence);
    }

    public final void n() {
        SearchAutoComplete searchAutoComplete = this.f347h0;
        Editable text = searchAutoComplete.getText();
        if (text != null && TextUtils.getTrimmedLength(text) > 0) {
            if (this.Q0 != null) {
                getContext().startActivity(h("android.intent.action.SEARCH", null, null, text.toString()));
            }
            searchAutoComplete.setImeVisibility(false);
            searchAutoComplete.dismissDropDown();
        }
    }

    public final void o() {
        int i10;
        int[] iArr;
        boolean isEmpty = TextUtils.isEmpty(this.f347h0.getText());
        if (isEmpty && (!this.E0 || this.O0)) {
            i10 = 8;
        } else {
            i10 = 0;
        }
        ImageView imageView = this.f353n0;
        imageView.setVisibility(i10);
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            if (!isEmpty) {
                iArr = ViewGroup.ENABLED_STATE_SET;
            } else {
                iArr = ViewGroup.EMPTY_STATE_SET;
            }
            drawable.setState(iArr);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.S0);
        post(this.T0);
        super.onDetachedFromWindow();
    }

    @Override // m.e0, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i10, int i11, int i12, int i13) {
        super.onLayout(z3, i10, i11, i12, i13);
        if (z3) {
            SearchAutoComplete searchAutoComplete = this.f347h0;
            int[] iArr = this.f359t0;
            searchAutoComplete.getLocationInWindow(iArr);
            int[] iArr2 = this.f360u0;
            getLocationInWindow(iArr2);
            int i14 = iArr[1] - iArr2[1];
            int i15 = iArr[0] - iArr2[0];
            int width = searchAutoComplete.getWidth() + i15;
            int height = searchAutoComplete.getHeight() + i14;
            Rect rect = this.f357r0;
            rect.set(i15, i14, width, height);
            int i16 = rect.left;
            int i17 = rect.right;
            int i18 = i13 - i11;
            Rect rect2 = this.f358s0;
            rect2.set(i16, 0, i17, i18);
            b1 b1Var = this.f356q0;
            if (b1Var == null) {
                b1 b1Var2 = new b1(rect2, rect, searchAutoComplete);
                this.f356q0 = b1Var2;
                setTouchDelegate(b1Var2);
            } else {
                b1Var.f6315b.set(rect2);
                Rect rect3 = b1Var.f6317d;
                rect3.set(rect2);
                int i19 = -b1Var.e;
                rect3.inset(i19, i19);
                b1Var.f6316c.set(rect);
            }
        }
    }

    @Override // m.e0, android.view.View
    public final void onMeasure(int i10, int i11) {
        int i12;
        if (this.F0) {
            super.onMeasure(i10, i11);
            return;
        }
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode == 1073741824 && (i12 = this.L0) > 0) {
                    size = Math.min(i12, size);
                }
            } else {
                size = this.L0;
                if (size <= 0) {
                    size = getPreferredWidth();
                }
            }
        } else {
            int i13 = this.L0;
            size = i13 > 0 ? Math.min(i13, size) : Math.min(getPreferredWidth(), size);
        }
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mode2 != Integer.MIN_VALUE) {
            if (mode2 == 0) {
                size2 = getPreferredHeight();
            }
        } else {
            size2 = Math.min(getPreferredHeight(), size2);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof a1)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        a1 a1Var = (a1) parcelable;
        super.onRestoreInstanceState(a1Var.P);
        t(a1Var.R);
        requestLayout();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [t5.b, m.a1, android.os.Parcelable] */
    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        ?? bVar = new t5.b(super.onSaveInstanceState());
        bVar.R = this.F0;
        return bVar;
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z3) {
        super.onWindowFocusChanged(z3);
        post(this.S0);
    }

    public final void p() {
        int[] iArr;
        if (this.f347h0.hasFocus()) {
            iArr = ViewGroup.FOCUSED_STATE_SET;
        } else {
            iArr = ViewGroup.EMPTY_STATE_SET;
        }
        Drawable background = this.f349j0.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f350k0.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    public final void q() {
        Drawable drawable;
        CharSequence queryHint = getQueryHint();
        if (queryHint == null) {
            queryHint = BuildConfig.FLAVOR;
        }
        boolean z3 = this.E0;
        SearchAutoComplete searchAutoComplete = this.f347h0;
        if (z3 && (drawable = this.f361w0) != null) {
            int textSize = (int) (searchAutoComplete.getTextSize() * 1.25d);
            drawable.setBounds(0, 0, textSize, textSize);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
            spannableStringBuilder.setSpan(new ImageSpan(drawable), 1, 2, 33);
            spannableStringBuilder.append(queryHint);
            queryHint = spannableStringBuilder;
        }
        searchAutoComplete.setHint(queryHint);
    }

    public final void r() {
        int i10;
        if ((this.H0 || this.M0) && !this.F0 && (this.f352m0.getVisibility() == 0 || this.f354o0.getVisibility() == 0)) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        this.f350k0.setVisibility(i10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i10, Rect rect) {
        if (this.K0 || !isFocusable()) {
            return false;
        }
        if (!this.F0) {
            boolean requestFocus = this.f347h0.requestFocus(i10, rect);
            if (requestFocus) {
                t(false);
            }
            return requestFocus;
        }
        return super.requestFocus(i10, rect);
    }

    public final void s(boolean z3) {
        int i10;
        boolean z10 = this.H0;
        if (z10 && ((z10 || this.M0) && !this.F0 && hasFocus() && (z3 || !this.M0))) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        this.f352m0.setVisibility(i10);
    }

    public void setAppSearchData(Bundle bundle) {
        this.R0 = bundle;
    }

    public void setIconified(boolean z3) {
        if (z3) {
            j();
            return;
        }
        t(false);
        SearchAutoComplete searchAutoComplete = this.f347h0;
        searchAutoComplete.requestFocus();
        searchAutoComplete.setImeVisibility(true);
        View.OnClickListener onClickListener = this.D0;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    public void setIconifiedByDefault(boolean z3) {
        if (this.E0 == z3) {
            return;
        }
        this.E0 = z3;
        t(z3);
        q();
    }

    public void setImeOptions(int i10) {
        this.f347h0.setImeOptions(i10);
    }

    public void setInputType(int i10) {
        this.f347h0.setInputType(i10);
    }

    public void setMaxWidth(int i10) {
        this.L0 = i10;
        requestLayout();
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.C0 = onFocusChangeListener;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.D0 = onClickListener;
    }

    public void setQueryHint(CharSequence charSequence) {
        this.I0 = charSequence;
        q();
    }

    public void setQueryRefinementEnabled(boolean z3) {
        int i10;
        this.J0 = z3;
        r5.b bVar = this.G0;
        if (bVar instanceof d1) {
            d1 d1Var = (d1) bVar;
            if (z3) {
                i10 = 2;
            } else {
                i10 = 1;
            }
            d1Var.f6331f0 = i10;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0095, code lost:
    
        if (getContext().getPackageManager().resolveActivity(r0, 65536) != null) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setSearchableInfo(android.app.SearchableInfo r7) {
        /*
            r6 = this;
            r6.Q0 = r7
            r0 = 0
            r1 = 1
            androidx.appcompat.widget.SearchView$SearchAutoComplete r2 = r6.f347h0
            if (r7 == 0) goto L65
            int r7 = r7.getSuggestThreshold()
            r2.setThreshold(r7)
            android.app.SearchableInfo r7 = r6.Q0
            int r7 = r7.getImeOptions()
            r2.setImeOptions(r7)
            android.app.SearchableInfo r7 = r6.Q0
            int r7 = r7.getInputType()
            r3 = r7 & 15
            if (r3 != r1) goto L31
            r3 = -65537(0xfffffffffffeffff, float:NaN)
            r7 = r7 & r3
            android.app.SearchableInfo r3 = r6.Q0
            java.lang.String r3 = r3.getSuggestAuthority()
            if (r3 == 0) goto L31
            r3 = 589824(0x90000, float:8.2652E-40)
            r7 = r7 | r3
        L31:
            r2.setInputType(r7)
            r5.b r7 = r6.G0
            if (r7 == 0) goto L3b
            r7.b(r0)
        L3b:
            android.app.SearchableInfo r7 = r6.Q0
            java.lang.String r7 = r7.getSuggestAuthority()
            if (r7 == 0) goto L62
            m.d1 r7 = new m.d1
            android.content.Context r3 = r6.getContext()
            android.app.SearchableInfo r4 = r6.Q0
            java.util.WeakHashMap r5 = r6.U0
            r7.<init>(r3, r6, r4, r5)
            r6.G0 = r7
            r2.setAdapter(r7)
            r5.b r7 = r6.G0
            m.d1 r7 = (m.d1) r7
            boolean r3 = r6.J0
            if (r3 == 0) goto L5f
            r3 = 2
            goto L60
        L5f:
            r3 = r1
        L60:
            r7.f6331f0 = r3
        L62:
            r6.q()
        L65:
            android.app.SearchableInfo r7 = r6.Q0
            r3 = 0
            if (r7 == 0) goto L98
            boolean r7 = r7.getVoiceSearchEnabled()
            if (r7 == 0) goto L98
            android.app.SearchableInfo r7 = r6.Q0
            boolean r7 = r7.getVoiceSearchLaunchWebSearch()
            if (r7 == 0) goto L7b
            android.content.Intent r0 = r6.f364z0
            goto L85
        L7b:
            android.app.SearchableInfo r7 = r6.Q0
            boolean r7 = r7.getVoiceSearchLaunchRecognizer()
            if (r7 == 0) goto L85
            android.content.Intent r0 = r6.A0
        L85:
            if (r0 == 0) goto L98
            android.content.Context r7 = r6.getContext()
            android.content.pm.PackageManager r7 = r7.getPackageManager()
            r4 = 65536(0x10000, float:9.1835E-41)
            android.content.pm.ResolveInfo r7 = r7.resolveActivity(r0, r4)
            if (r7 == 0) goto L98
            goto L99
        L98:
            r1 = r3
        L99:
            r6.M0 = r1
            if (r1 == 0) goto La2
            java.lang.String r7 = "nm"
            r2.setPrivateImeOptions(r7)
        La2:
            boolean r7 = r6.F0
            r6.t(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SearchView.setSearchableInfo(android.app.SearchableInfo):void");
    }

    public void setSubmitButtonEnabled(boolean z3) {
        this.H0 = z3;
        t(this.F0);
    }

    public void setSuggestionsAdapter(r5.b bVar) {
        this.G0 = bVar;
        this.f347h0.setAdapter(bVar);
    }

    public final void t(boolean z3) {
        int i10;
        int i11;
        int i12;
        this.F0 = z3;
        int i13 = 8;
        if (z3) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        boolean isEmpty = TextUtils.isEmpty(this.f347h0.getText());
        this.f351l0.setVisibility(i10);
        s(!isEmpty);
        if (z3) {
            i11 = 8;
        } else {
            i11 = 0;
        }
        this.f348i0.setVisibility(i11);
        ImageView imageView = this.v0;
        if (imageView.getDrawable() != null && !this.E0) {
            i12 = 0;
        } else {
            i12 = 8;
        }
        imageView.setVisibility(i12);
        o();
        if (this.M0 && !this.F0 && isEmpty) {
            this.f352m0.setVisibility(8);
            i13 = 0;
        }
        this.f354o0.setVisibility(i13);
        r();
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 2130903368);
    }

    public SearchView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f357r0 = new Rect();
        this.f358s0 = new Rect();
        this.f359t0 = new int[2];
        this.f360u0 = new int[2];
        this.S0 = new s0(this, 0);
        this.T0 = new s0(this, 1);
        this.U0 = new WeakHashMap();
        a aVar = new a(this);
        b bVar = new b(this);
        v0 v0Var = new v0(this);
        w0 w0Var = new w0(this);
        f0 f0Var = new f0(1, this);
        r0 r0Var = new r0(this);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.a.f4546q, i10, 0);
        u0 u0Var = new u0(context, obtainStyledAttributes);
        LayoutInflater.from(context).inflate(obtainStyledAttributes.getResourceId(9, 2131492889), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(2131296431);
        this.f347h0 = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.f348i0 = findViewById(2131296427);
        View findViewById = findViewById(2131296430);
        this.f349j0 = findViewById;
        View findViewById2 = findViewById(2131296446);
        this.f350k0 = findViewById2;
        ImageView imageView = (ImageView) findViewById(2131296425);
        this.f351l0 = imageView;
        ImageView imageView2 = (ImageView) findViewById(2131296428);
        this.f352m0 = imageView2;
        ImageView imageView3 = (ImageView) findViewById(2131296426);
        this.f353n0 = imageView3;
        ImageView imageView4 = (ImageView) findViewById(2131296432);
        this.f354o0 = imageView4;
        ImageView imageView5 = (ImageView) findViewById(2131296429);
        this.v0 = imageView5;
        Drawable q8 = u0Var.q(10);
        WeakHashMap weakHashMap = w.f6235a;
        findViewById.setBackground(q8);
        findViewById2.setBackground(u0Var.q(14));
        imageView.setImageDrawable(u0Var.q(13));
        imageView2.setImageDrawable(u0Var.q(7));
        imageView3.setImageDrawable(u0Var.q(4));
        imageView4.setImageDrawable(u0Var.q(16));
        imageView5.setImageDrawable(u0Var.q(13));
        this.f361w0 = u0Var.q(12);
        imageView.setTooltipText(getResources().getString(2131623957));
        this.f362x0 = obtainStyledAttributes.getResourceId(15, 2131492888);
        this.f363y0 = obtainStyledAttributes.getResourceId(5, 0);
        imageView.setOnClickListener(aVar);
        imageView3.setOnClickListener(aVar);
        imageView2.setOnClickListener(aVar);
        imageView4.setOnClickListener(aVar);
        searchAutoComplete.setOnClickListener(aVar);
        searchAutoComplete.addTextChangedListener(r0Var);
        searchAutoComplete.setOnEditorActionListener(v0Var);
        searchAutoComplete.setOnItemClickListener(w0Var);
        searchAutoComplete.setOnItemSelectedListener(f0Var);
        searchAutoComplete.setOnKeyListener(bVar);
        searchAutoComplete.setOnFocusChangeListener(new t0(this));
        setIconifiedByDefault(obtainStyledAttributes.getBoolean(8, true));
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(1, -1);
        if (dimensionPixelSize != -1) {
            setMaxWidth(dimensionPixelSize);
        }
        this.B0 = obtainStyledAttributes.getText(6);
        this.I0 = obtainStyledAttributes.getText(11);
        int i11 = obtainStyledAttributes.getInt(3, -1);
        if (i11 != -1) {
            setImeOptions(i11);
        }
        int i12 = obtainStyledAttributes.getInt(2, -1);
        if (i12 != -1) {
            setInputType(i12);
        }
        setFocusable(obtainStyledAttributes.getBoolean(0, true));
        u0Var.I();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.f364z0 = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.A0 = intent2;
        intent2.addFlags(268435456);
        View findViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.f355p0 = findViewById3;
        if (findViewById3 != null) {
            findViewById3.addOnLayoutChangeListener(new m.u0(this));
        }
        t(this.E0);
        q();
    }

    /* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
    /* loaded from: /content/uploads/extracted_apk/classes.dex */
    public static class SearchAutoComplete extends m {
        public int S;
        public SearchView T;
        public boolean U;
        public final c V;

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.V = new c(this);
            this.S = getThreshold();
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i10 = configuration.screenWidthDp;
            int i11 = configuration.screenHeightDp;
            if (i10 >= 960 && i11 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i10 < 600) {
                if (i10 < 640 || i11 < 480) {
                    return 160;
                }
                return 192;
            }
            return 192;
        }

        @Override // android.widget.AutoCompleteTextView
        public final boolean enoughToFilter() {
            if (this.S > 0 && !super.enoughToFilter()) {
                return false;
            }
            return true;
        }

        @Override // m.m, android.widget.TextView, android.view.View
        public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.U) {
                c cVar = this.V;
                removeCallbacks(cVar);
                post(cVar);
            }
            return onCreateInputConnection;
        }

        @Override // android.view.View
        public final void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onFocusChanged(boolean z3, int i10, Rect rect) {
            super.onFocusChanged(z3, i10, rect);
            SearchView searchView = this.T;
            searchView.t(searchView.F0);
            searchView.post(searchView.S0);
            SearchAutoComplete searchAutoComplete = searchView.f347h0;
            if (searchAutoComplete.hasFocus()) {
                searchAutoComplete.refreshAutoCompleteResults();
            }
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final boolean onKeyPreIme(int i10, KeyEvent keyEvent) {
            if (i10 == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.T.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i10, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onWindowFocusChanged(boolean z3) {
            Method method;
            super.onWindowFocusChanged(z3);
            if (z3 && this.T.hasFocus() && getVisibility() == 0) {
                this.U = true;
                Context context = getContext();
                h3.c cVar = SearchView.V0;
                if (context.getResources().getConfiguration().orientation == 2 && (method = (Method) SearchView.V0.Q) != null) {
                    try {
                        method.invoke(this, Boolean.TRUE);
                    } catch (Exception unused) {
                    }
                }
            }
        }

        public void setImeVisibility(boolean z3) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            c cVar = this.V;
            if (!z3) {
                this.U = false;
                removeCallbacks(cVar);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (inputMethodManager.isActive(this)) {
                    this.U = false;
                    removeCallbacks(cVar);
                    inputMethodManager.showSoftInput(this, 0);
                    return;
                }
                this.U = true;
            }
        }

        public void setSearchView(SearchView searchView) {
            this.T = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i10) {
            super.setThreshold(i10);
            this.S = i10;
        }

        @Override // android.widget.AutoCompleteTextView
        public final void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        public final void replaceText(CharSequence charSequence) {
        }
    }

    public void setOnCloseListener(x0 x0Var) {
    }

    public void setOnQueryTextListener(y0 y0Var) {
    }

    public void setOnSuggestionListener(z0 z0Var) {
    }
}
