package r3;

import android.view.MotionEvent;
import d2.s1;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final Object f7911a;

    /* renamed from: b, reason: collision with root package name */
    public final s1 f7912b;

    /* renamed from: c, reason: collision with root package name */
    public final int f7913c;

    /* renamed from: d, reason: collision with root package name */
    public final int f7914d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public int f7915f;

    public l(List list, s1 s1Var) {
        int i10;
        int i11;
        int i12;
        this.f7911a = list;
        this.f7912b = s1Var;
        MotionEvent a10 = a();
        int i13 = 0;
        if (a10 != null) {
            i10 = a10.getClassification();
        } else {
            i10 = 0;
        }
        this.f7913c = i10;
        MotionEvent a11 = a();
        if (a11 != null) {
            i11 = a11.getButtonState();
        } else {
            i11 = 0;
        }
        this.f7914d = i11;
        MotionEvent a12 = a();
        if (a12 != null) {
            i12 = a12.getMetaState();
        } else {
            i12 = 0;
        }
        this.e = i12;
        MotionEvent a13 = a();
        if (a13 != null) {
            int actionMasked = a13.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        switch (actionMasked) {
                            case 8:
                                i13 = 6;
                                break;
                            case j1.d.f4947d /* 9 */:
                                i13 = 4;
                                break;
                            case j1.d.f4948f /* 10 */:
                                i13 = 5;
                                break;
                        }
                    }
                    i13 = 3;
                }
                i13 = 2;
            }
            i13 = 1;
        } else {
            int size = list.size();
            while (i13 < size) {
                u uVar = (u) list.get(i13);
                if (t.d(uVar)) {
                    i13 = 2;
                } else if (t.b(uVar)) {
                    i13 = 1;
                } else {
                    i13++;
                }
            }
            i13 = 3;
        }
        this.f7915f = i13;
    }

    public final MotionEvent a() {
        s1 s1Var = this.f7912b;
        if (s1Var != null) {
            return (MotionEvent) ((l0.a) s1Var.S).R;
        }
        return null;
    }
}
