package u5;

import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u implements Spannable {
    public boolean P = false;
    public Spannable Q;

    public u(Spannable spannable) {
        this.Q = spannable;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i10) {
        return this.Q.charAt(i10);
    }

    @Override // java.lang.CharSequence
    public final IntStream chars() {
        return this.Q.chars();
    }

    @Override // java.lang.CharSequence
    public final IntStream codePoints() {
        return this.Q.codePoints();
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.Q.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.Q.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.Q.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public final Object[] getSpans(int i10, int i11, Class cls) {
        return this.Q.getSpans(i10, i11, cls);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.Q.length();
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i10, int i11, Class cls) {
        return this.Q.nextSpanTransition(i10, i11, cls);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        Spannable spannable = this.Q;
        if (!this.P && (spannable instanceof PrecomputedText)) {
            this.Q = new SpannableString(spannable);
        }
        this.P = true;
        this.Q.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i10, int i11, int i12) {
        Spannable spannable = this.Q;
        if (!this.P && (spannable instanceof PrecomputedText)) {
            this.Q = new SpannableString(spannable);
        }
        this.P = true;
        this.Q.setSpan(obj, i10, i11, i12);
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i10, int i11) {
        return this.Q.subSequence(i10, i11);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.Q.toString();
    }
}
