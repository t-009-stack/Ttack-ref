package com.oxprobabillity.hardtack;

import android.icu.util.MeasureUnit;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class ef {

    /* renamed from: a, reason: collision with root package name */
    public final String f1590a;

    /* renamed from: b, reason: collision with root package name */
    public final double f1591b;

    /* renamed from: c, reason: collision with root package name */
    public final MeasureUnit f1592c;

    /* renamed from: d, reason: collision with root package name */
    public final double f1593d;

    public ef(String str, double d10, MeasureUnit measureUnit, double d11) {
        this.f1590a = str;
        this.f1591b = d10;
        this.f1592c = measureUnit;
        this.f1593d = d11;
    }

    public /* synthetic */ ef(String str, double d10, MeasureUnit measureUnit, int i10) {
        this(str, d10, (i10 & 4) != 0 ? null : measureUnit, 0.0d);
    }
}
