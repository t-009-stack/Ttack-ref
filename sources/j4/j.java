package j4;

import a9.n;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final TextPaint f5469a;

    /* renamed from: b, reason: collision with root package name */
    public final TextUtils.TruncateAt f5470b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f5471c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f5472d;
    public b8.b e;

    /* renamed from: f, reason: collision with root package name */
    public final Layout f5473f;

    /* renamed from: g, reason: collision with root package name */
    public final int f5474g;

    /* renamed from: h, reason: collision with root package name */
    public final int f5475h;

    /* renamed from: i, reason: collision with root package name */
    public final int f5476i;

    /* renamed from: j, reason: collision with root package name */
    public final float f5477j;

    /* renamed from: k, reason: collision with root package name */
    public final float f5478k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f5479l;

    /* renamed from: m, reason: collision with root package name */
    public final Paint.FontMetricsInt f5480m;

    /* renamed from: n, reason: collision with root package name */
    public final int f5481n;

    /* renamed from: o, reason: collision with root package name */
    public final l4.h[] f5482o;

    /* renamed from: p, reason: collision with root package name */
    public final Rect f5483p = new Rect();

    /* renamed from: q, reason: collision with root package name */
    public cc.a f5484q;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x017d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x028b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x031d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public j(java.lang.CharSequence r22, float r23, android.text.TextPaint r24, int r25, android.text.TextUtils.TruncateAt r26, int r27, boolean r28, int r29, int r30, int r31, int r32, int r33, int r34, j4.e r35) {
        /*
            Method dump skipped, instructions count: 847
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j4.j.<init>(java.lang.CharSequence, float, android.text.TextPaint, int, android.text.TextUtils$TruncateAt, int, boolean, int, int, int, int, int, int, j4.e):void");
    }

    public final int a() {
        int height;
        boolean z3 = this.f5472d;
        Layout layout = this.f5473f;
        if (z3) {
            height = layout.getLineBottom(this.f5474g - 1);
        } else {
            height = layout.getHeight();
        }
        return height + this.f5475h + this.f5476i + this.f5481n;
    }

    public final float b(int i10) {
        if (i10 == this.f5474g - 1) {
            return this.f5477j + this.f5478k;
        }
        return 0.0f;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, cc.a] */
    public final cc.a c() {
        cc.a aVar = this.f5484q;
        if (aVar == null) {
            ?? obj = new Object();
            obj.f1400a = this.f5473f;
            ArrayList arrayList = new ArrayList();
            int i10 = 0;
            do {
                int e02 = n.e0(((Layout) obj.f1400a).getText(), '\n', i10, 4);
                if (e02 < 0) {
                    i10 = ((Layout) obj.f1400a).getText().length();
                } else {
                    i10 = e02 + 1;
                }
                arrayList.add(Integer.valueOf(i10));
            } while (i10 < ((Layout) obj.f1400a).getText().length());
            obj.f1401b = arrayList;
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList(size);
            for (int i11 = 0; i11 < size; i11++) {
                arrayList2.add(null);
            }
            obj.f1402c = arrayList2;
            obj.f1403d = new boolean[((ArrayList) obj.f1401b).size()];
            ((ArrayList) obj.f1401b).size();
            this.f5484q = obj;
            return obj;
        }
        return aVar;
    }

    public final float d(int i10) {
        float lineBaseline;
        Paint.FontMetricsInt fontMetricsInt;
        float f10 = this.f5475h;
        if (i10 == this.f5474g - 1 && (fontMetricsInt = this.f5480m) != null) {
            lineBaseline = g(i10) - fontMetricsInt.ascent;
        } else {
            lineBaseline = this.f5473f.getLineBaseline(i10);
        }
        return f10 + lineBaseline;
    }

    public final float e(int i10) {
        int i11;
        Paint.FontMetricsInt fontMetricsInt;
        int i12 = this.f5474g;
        int i13 = i12 - 1;
        Layout layout = this.f5473f;
        if (i10 == i13 && (fontMetricsInt = this.f5480m) != null) {
            return layout.getLineBottom(i10 - 1) + fontMetricsInt.bottom;
        }
        float lineBottom = this.f5475h + layout.getLineBottom(i10);
        if (i10 == i12 - 1) {
            i11 = this.f5476i;
        } else {
            i11 = 0;
        }
        return lineBottom + i11;
    }

    public final int f(int i10) {
        ThreadLocal threadLocal = k.f5485a;
        Layout layout = this.f5473f;
        if (layout.getEllipsisCount(i10) > 0 && this.f5470b == TextUtils.TruncateAt.END) {
            return layout.getText().length();
        }
        return layout.getLineEnd(i10);
    }

    public final float g(int i10) {
        int i11;
        float lineTop = this.f5473f.getLineTop(i10);
        if (i10 == 0) {
            i11 = 0;
        } else {
            i11 = this.f5475h;
        }
        return lineTop + i11;
    }

    public final float h(int i10, boolean z3) {
        return b(this.f5473f.getLineForOffset(i10)) + c().r(i10, true, z3);
    }

    public final float i(int i10, boolean z3) {
        return b(this.f5473f.getLineForOffset(i10)) + c().r(i10, false, z3);
    }

    public final b8.b j() {
        b8.b bVar = this.e;
        if (bVar != null) {
            return bVar;
        }
        Layout layout = this.f5473f;
        b8.b bVar2 = new b8.b(layout.getText(), layout.getText().length(), this.f5469a.getTextLocale());
        this.e = bVar2;
        return bVar2;
    }
}
