package j4;

import a9.v;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;
import b2.s;
import java.text.Bidi;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class g {
    public static StaticLayout a(CharSequence charSequence, TextPaint textPaint, int i10, int i11, TextDirectionHeuristic textDirectionHeuristic, Layout.Alignment alignment, int i12, TextUtils.TruncateAt truncateAt, int i13, int i14, boolean z3, int i15, int i16, int i17, int i18) {
        if (i11 < 0) {
            o4.a.a("invalid start value");
        }
        int length = charSequence.length();
        if (i11 < 0 || i11 > length) {
            o4.a.a("invalid end value");
        }
        if (i12 < 0) {
            o4.a.a("invalid maxLines value");
        }
        if (i10 < 0) {
            o4.a.a("invalid width value");
        }
        if (i13 < 0) {
            o4.a.a("invalid ellipsizedWidth value");
        }
        StaticLayout.Builder obtain = StaticLayout.Builder.obtain(charSequence, 0, i11, textPaint, i10);
        obtain.setTextDirection(textDirectionHeuristic);
        obtain.setAlignment(alignment);
        obtain.setMaxLines(i12);
        obtain.setEllipsize(truncateAt);
        obtain.setEllipsizedWidth(i13);
        obtain.setLineSpacing(0.0f, 1.0f);
        obtain.setIncludePad(z3);
        obtain.setBreakStrategy(i15);
        obtain.setHyphenationFrequency(i18);
        obtain.setIndents(null, null);
        int i19 = Build.VERSION.SDK_INT;
        obtain.setJustificationMode(i14);
        obtain.setUseLineSpacingFromFallbacks(true);
        if (i19 >= 33) {
            b.b.v(obtain, b.b.d(b.b.B(b.b.c(b.b.b(), i16), i17)));
        }
        if (i19 >= 35) {
            obtain.setUseBoundsForWidth(false);
        }
        return obtain.build();
    }

    public static final Rect b(TextPaint textPaint, CharSequence charSequence, int i10, int i11) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            if (spanned.nextSpanTransition(i10 - 1, i11, MetricAffectingSpan.class) != i11) {
                Rect rect = new Rect();
                Rect rect2 = new Rect();
                TextPaint textPaint2 = new TextPaint();
                while (i10 < i11) {
                    int nextSpanTransition = spanned.nextSpanTransition(i10, i11, MetricAffectingSpan.class);
                    MetricAffectingSpan[] metricAffectingSpanArr = (MetricAffectingSpan[]) spanned.getSpans(i10, nextSpanTransition, MetricAffectingSpan.class);
                    textPaint2.set(textPaint);
                    for (MetricAffectingSpan metricAffectingSpan : metricAffectingSpanArr) {
                        if (spanned.getSpanStart(metricAffectingSpan) != spanned.getSpanEnd(metricAffectingSpan)) {
                            metricAffectingSpan.updateMeasureState(textPaint2);
                        }
                    }
                    textPaint2.getTextBounds(charSequence, i10, nextSpanTransition, rect2);
                    rect.right = rect2.width() + rect.right;
                    rect.top = Math.min(rect.top, rect2.top);
                    rect.bottom = Math.max(rect.bottom, rect2.bottom);
                    i10 = nextSpanTransition;
                }
                return rect;
            }
        }
        Rect rect3 = new Rect();
        textPaint.getTextBounds(charSequence, i10, i11, rect3);
        return rect3;
    }

    public static final float c(int i10, int i11, float[] fArr) {
        return fArr[((i10 - i11) * 2) + 1];
    }

    public static final int d(Layout layout, int i10, boolean z3) {
        if (i10 <= 0) {
            return 0;
        }
        if (i10 >= layout.getText().length()) {
            return layout.getLineCount() - 1;
        }
        int lineForOffset = layout.getLineForOffset(i10);
        int lineStart = layout.getLineStart(lineForOffset);
        int lineEnd = layout.getLineEnd(lineForOffset);
        if (lineStart == i10 || lineEnd == i10) {
            if (lineStart == i10) {
                if (z3) {
                    return lineForOffset - 1;
                }
            } else if (!z3) {
                return lineForOffset + 1;
            }
        }
        return lineForOffset;
    }

    public static final int e(j jVar, Layout layout, cc.a aVar, int i10, RectF rectF, s sVar, v vVar, boolean z3) {
        boolean z10;
        d[] dVarArr;
        x8.b bVar;
        float f10;
        float c10;
        int i11;
        d[] dVarArr2;
        int i12;
        int t3;
        float f11;
        float c11;
        int i13;
        int i14;
        int z11;
        float f12;
        float c12;
        Bidi createLineBidi;
        boolean z12;
        boolean z13;
        float a10;
        float a11;
        float f13;
        int lineTop = layout.getLineTop(i10);
        int lineBottom = layout.getLineBottom(i10);
        int lineStart = layout.getLineStart(i10);
        int lineEnd = layout.getLineEnd(i10);
        if (lineStart == lineEnd) {
            return -1;
        }
        int i15 = (lineEnd - lineStart) * 2;
        float[] fArr = new float[i15];
        Layout layout2 = jVar.f5473f;
        int lineStart2 = layout2.getLineStart(i10);
        int f14 = jVar.f(i10);
        if (i15 < (f14 - lineStart2) * 2) {
            o4.a.a("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 2");
        }
        e4.g gVar = new e4.g(jVar);
        boolean z14 = false;
        if (layout2.getParagraphDirection(i10) == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        int i16 = 0;
        while (lineStart2 < f14) {
            boolean isRtlCharAt = layout2.isRtlCharAt(lineStart2);
            if (z10 && !isRtlCharAt) {
                a10 = gVar.a(lineStart2, z14, z14, true);
                f13 = gVar.a(lineStart2 + 1, true, true, true);
                z13 = z10;
            } else if (z10 && isRtlCharAt) {
                z13 = z10;
                f13 = gVar.a(lineStart2, false, false, false);
                a10 = gVar.a(lineStart2 + 1, true, true, false);
            } else {
                z13 = z10;
                if (isRtlCharAt) {
                    a11 = gVar.a(lineStart2, false, false, true);
                    a10 = gVar.a(lineStart2 + 1, true, true, true);
                } else {
                    a10 = gVar.a(lineStart2, false, false, false);
                    a11 = gVar.a(lineStart2 + 1, true, true, false);
                }
                f13 = a11;
            }
            fArr[i16] = a10;
            fArr[i16 + 1] = f13;
            i16 += 2;
            lineStart2++;
            z10 = z13;
            z14 = false;
        }
        Layout layout3 = (Layout) aVar.f1400a;
        int lineStart3 = layout3.getLineStart(i10);
        int lineEnd2 = layout3.getLineEnd(i10);
        int s10 = aVar.s(lineStart3, false);
        int t10 = aVar.t(s10);
        int i17 = lineStart3 - t10;
        int i18 = lineEnd2 - t10;
        Bidi i19 = aVar.i(s10);
        if (i19 != null && (createLineBidi = i19.createLineBidi(i17, i18)) != null) {
            int runCount = createLineBidi.getRunCount();
            dVarArr = new d[runCount];
            int i20 = 0;
            while (i20 < runCount) {
                int runStart = createLineBidi.getRunStart(i20) + lineStart3;
                int runLimit = createLineBidi.getRunLimit(i20) + lineStart3;
                int i21 = runCount;
                if (createLineBidi.getRunLevel(i20) % 2 == 1) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                dVarArr[i20] = new d(runStart, runLimit, z12);
                i20++;
                runCount = i21;
            }
        } else {
            dVarArr = new d[]{new d(lineStart3, lineEnd2, layout3.isRtlCharAt(lineStart3))};
        }
        if (z3) {
            bVar = new x8.b(0, dVarArr.length - 1, 1);
        } else {
            bVar = new x8.b(dVarArr.length - 1, 0, -1);
        }
        int i22 = bVar.P;
        int i23 = bVar.Q;
        int i24 = bVar.R;
        if ((i24 <= 0 || i22 > i23) && (i24 >= 0 || i23 > i22)) {
            return -1;
        }
        while (true) {
            d dVar = dVarArr[i22];
            boolean z15 = dVar.f5458c;
            int i25 = dVar.f5456a;
            int i26 = dVar.f5457b;
            if (z15) {
                f10 = fArr[((i26 - 1) - lineStart) * 2];
            } else {
                f10 = fArr[(i25 - lineStart) * 2];
            }
            if (z15) {
                c10 = c(i25, lineStart, fArr);
            } else {
                c10 = c(i26 - 1, lineStart, fArr);
            }
            if (z3) {
                float f15 = rectF.left;
                if (c10 >= f15) {
                    i11 = i24;
                    float f16 = rectF.right;
                    if (f10 <= f16) {
                        if ((!z15 && f15 <= f10) || (z15 && f16 >= c10)) {
                            i14 = i25;
                        } else {
                            int i27 = i26;
                            int i28 = i25;
                            while (true) {
                                i13 = i27;
                                if (i27 - i28 <= 1) {
                                    break;
                                }
                                int i29 = (i13 + i28) / 2;
                                float f17 = fArr[(i29 - lineStart) * 2];
                                if ((!z15 && f17 > rectF.left) || (z15 && f17 < rectF.right)) {
                                    i27 = i29;
                                } else {
                                    i27 = i13;
                                    i28 = i29;
                                }
                            }
                            if (z15) {
                                i14 = i13;
                            } else {
                                i14 = i28;
                            }
                        }
                        int t11 = sVar.t(i14);
                        if (t11 != -1 && (z11 = sVar.z(t11)) < i26) {
                            if (z11 >= i25) {
                                i25 = z11;
                            }
                            if (t11 > i26) {
                                t11 = i26;
                            }
                            dVarArr2 = dVarArr;
                            RectF rectF2 = new RectF(0.0f, lineTop, 0.0f, lineBottom);
                            int i30 = t11;
                            while (true) {
                                if (z15) {
                                    f12 = fArr[((i30 - 1) - lineStart) * 2];
                                } else {
                                    f12 = fArr[(i25 - lineStart) * 2];
                                }
                                rectF2.left = f12;
                                if (z15) {
                                    c12 = c(i25, lineStart, fArr);
                                } else {
                                    c12 = c(i30 - 1, lineStart, fArr);
                                }
                                rectF2.right = c12;
                                if (!((Boolean) vVar.e(rectF2, rectF)).booleanValue()) {
                                    i25 = sVar.u(i25);
                                    if (i25 == -1 || i25 >= i26) {
                                        break;
                                    }
                                    i30 = sVar.t(i25);
                                    if (i30 > i26) {
                                        i30 = i26;
                                    }
                                } else {
                                    break;
                                }
                            }
                            i25 = -1;
                        }
                    }
                } else {
                    i11 = i24;
                }
                dVarArr2 = dVarArr;
                i25 = -1;
            } else {
                i11 = i24;
                dVarArr2 = dVarArr;
                float f18 = rectF.left;
                if (c10 >= f18) {
                    float f19 = rectF.right;
                    if (f10 <= f19) {
                        if ((!z15 && f19 >= c10) || (z15 && f18 <= f10)) {
                            i12 = i26 - 1;
                        } else {
                            int i31 = i26;
                            int i32 = i25;
                            while (i31 - i32 > 1) {
                                int i33 = (i31 + i32) / 2;
                                float f20 = fArr[(i33 - lineStart) * 2];
                                int i34 = i31;
                                if ((!z15 && f20 > rectF.right) || (z15 && f20 < rectF.left)) {
                                    i31 = i33;
                                } else {
                                    i31 = i34;
                                    i32 = i33;
                                }
                            }
                            int i35 = i31;
                            if (z15) {
                                i12 = i35;
                            } else {
                                i12 = i32;
                            }
                        }
                        int z16 = sVar.z(i12 + 1);
                        if (z16 != -1 && (t3 = sVar.t(z16)) > i25) {
                            if (z16 < i25) {
                                z16 = i25;
                            }
                            if (t3 <= i26) {
                                i26 = t3;
                            }
                            RectF rectF3 = new RectF(0.0f, lineTop, 0.0f, lineBottom);
                            int i36 = z16;
                            while (true) {
                                if (z15) {
                                    f11 = fArr[((i26 - 1) - lineStart) * 2];
                                } else {
                                    f11 = fArr[(i36 - lineStart) * 2];
                                }
                                rectF3.left = f11;
                                if (z15) {
                                    c11 = c(i36, lineStart, fArr);
                                } else {
                                    c11 = c(i26 - 1, lineStart, fArr);
                                }
                                rectF3.right = c11;
                                if (!((Boolean) vVar.e(rectF3, rectF)).booleanValue()) {
                                    i26 = sVar.y(i26);
                                    if (i26 == -1 || i26 <= i25) {
                                        break;
                                    }
                                    i36 = sVar.z(i26);
                                    if (i36 < i25) {
                                        i36 = i25;
                                    }
                                } else {
                                    break;
                                }
                            }
                        }
                    }
                }
                i26 = -1;
                i25 = i26;
            }
            if (i25 >= 0) {
                return i25;
            }
            if (i22 == i23) {
                return -1;
            }
            i22 += i11;
            i24 = i11;
            dVarArr = dVarArr2;
        }
    }

    public static final boolean f(Spanned spanned, Class cls) {
        if (spanned.nextSpanTransition(-1, spanned.length(), cls) != spanned.length()) {
            return true;
        }
        return false;
    }
}
