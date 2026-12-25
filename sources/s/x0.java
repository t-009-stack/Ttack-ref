package s;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Range;
import android.util.Size;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class x0 {
    public static final Range e = new Range(120, 120);

    /* renamed from: a, reason: collision with root package name */
    public final t.b f8274a;

    /* renamed from: b, reason: collision with root package name */
    public final c8.o f8275b;

    /* renamed from: c, reason: collision with root package name */
    public final c8.o f8276c;

    /* renamed from: d, reason: collision with root package name */
    public final c8.o f8277d;

    public x0(t.b bVar) {
        s8.j.f("characteristics", bVar);
        this.f8274a = bVar;
        final int i10 = 0;
        this.f8275b = z.c.I(new r8.a(this) { // from class: s.w0
            public final /* synthetic */ x0 Q;

            {
                this.Q = this;
            }

            @Override // r8.a
            public final Object a() {
                switch (i10) {
                    case 0:
                        int[] iArr = (int[]) this.Q.f8274a.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
                        boolean z3 = false;
                        if (iArr != null) {
                            int length = iArr.length;
                            int i11 = 0;
                            while (true) {
                                if (i11 < length) {
                                    if (iArr[i11] == 9) {
                                        z3 = true;
                                    } else {
                                        i11++;
                                    }
                                }
                            }
                        }
                        return Boolean.valueOf(z3);
                    case BuildConfig.VERSION_CODE /* 1 */:
                        List list = (List) this.Q.f8277d.getValue();
                        if (list.isEmpty()) {
                            list = null;
                        }
                        if (list == null) {
                            return null;
                        }
                        Iterator it = list.iterator();
                        if (it.hasNext()) {
                            Object next = it.next();
                            if (it.hasNext()) {
                                int a10 = m0.a.a((Size) next);
                                do {
                                    Object next2 = it.next();
                                    int a11 = m0.a.a((Size) next2);
                                    if (a10 < a11) {
                                        next = next2;
                                        a10 = a11;
                                    }
                                } while (it.hasNext());
                            }
                            return (Size) next;
                        }
                        throw new NoSuchElementException();
                    default:
                        Size[] highSpeedVideoSizes = ((StreamConfigurationMap) ((r0) this.Q.f8274a.c().R).Q).getHighSpeedVideoSizes();
                        if (highSpeedVideoSizes != null) {
                            return d8.l.f0(highSpeedVideoSizes);
                        }
                        return d8.v.P;
                }
            }
        });
        final int i11 = 1;
        this.f8276c = z.c.I(new r8.a(this) { // from class: s.w0
            public final /* synthetic */ x0 Q;

            {
                this.Q = this;
            }

            @Override // r8.a
            public final Object a() {
                switch (i11) {
                    case 0:
                        int[] iArr = (int[]) this.Q.f8274a.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
                        boolean z3 = false;
                        if (iArr != null) {
                            int length = iArr.length;
                            int i112 = 0;
                            while (true) {
                                if (i112 < length) {
                                    if (iArr[i112] == 9) {
                                        z3 = true;
                                    } else {
                                        i112++;
                                    }
                                }
                            }
                        }
                        return Boolean.valueOf(z3);
                    case BuildConfig.VERSION_CODE /* 1 */:
                        List list = (List) this.Q.f8277d.getValue();
                        if (list.isEmpty()) {
                            list = null;
                        }
                        if (list == null) {
                            return null;
                        }
                        Iterator it = list.iterator();
                        if (it.hasNext()) {
                            Object next = it.next();
                            if (it.hasNext()) {
                                int a10 = m0.a.a((Size) next);
                                do {
                                    Object next2 = it.next();
                                    int a11 = m0.a.a((Size) next2);
                                    if (a10 < a11) {
                                        next = next2;
                                        a10 = a11;
                                    }
                                } while (it.hasNext());
                            }
                            return (Size) next;
                        }
                        throw new NoSuchElementException();
                    default:
                        Size[] highSpeedVideoSizes = ((StreamConfigurationMap) ((r0) this.Q.f8274a.c().R).Q).getHighSpeedVideoSizes();
                        if (highSpeedVideoSizes != null) {
                            return d8.l.f0(highSpeedVideoSizes);
                        }
                        return d8.v.P;
                }
            }
        });
        final int i12 = 2;
        this.f8277d = z.c.I(new r8.a(this) { // from class: s.w0
            public final /* synthetic */ x0 Q;

            {
                this.Q = this;
            }

            @Override // r8.a
            public final Object a() {
                switch (i12) {
                    case 0:
                        int[] iArr = (int[]) this.Q.f8274a.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
                        boolean z3 = false;
                        if (iArr != null) {
                            int length = iArr.length;
                            int i112 = 0;
                            while (true) {
                                if (i112 < length) {
                                    if (iArr[i112] == 9) {
                                        z3 = true;
                                    } else {
                                        i112++;
                                    }
                                }
                            }
                        }
                        return Boolean.valueOf(z3);
                    case BuildConfig.VERSION_CODE /* 1 */:
                        List list = (List) this.Q.f8277d.getValue();
                        if (list.isEmpty()) {
                            list = null;
                        }
                        if (list == null) {
                            return null;
                        }
                        Iterator it = list.iterator();
                        if (it.hasNext()) {
                            Object next = it.next();
                            if (it.hasNext()) {
                                int a10 = m0.a.a((Size) next);
                                do {
                                    Object next2 = it.next();
                                    int a11 = m0.a.a((Size) next2);
                                    if (a10 < a11) {
                                        next = next2;
                                        a10 = a11;
                                    }
                                } while (it.hasNext());
                            }
                            return (Size) next;
                        }
                        throw new NoSuchElementException();
                    default:
                        Size[] highSpeedVideoSizes = ((StreamConfigurationMap) ((r0) this.Q.f8274a.c().R).Q).getHighSpeedVideoSizes();
                        if (highSpeedVideoSizes != null) {
                            return d8.l.f0(highSpeedVideoSizes);
                        }
                        return d8.v.P;
                }
            }
        });
    }

    public static List a(List list) {
        if (list.isEmpty()) {
            return d8.v.P;
        }
        ArrayList I0 = d8.o.I0((Collection) d8.o.h0(list));
        Iterator it = d8.o.f0(list, 1).iterator();
        while (it.hasNext()) {
            I0.retainAll((List) it.next());
        }
        return I0;
    }

    public final Range[] b(List list) {
        s8.j.f("surfaceSizes", list);
        int size = list.size();
        if (1 <= size && size < 3 && d8.o.e0(list).size() == 1) {
            List c10 = c((Size) list.get(0));
            if (c10.isEmpty()) {
                c10 = null;
            }
            if (c10 != null) {
                if (list.size() == 2) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : c10) {
                        Range range = (Range) obj;
                        if (s8.j.b(range.getLower(), range.getUpper())) {
                            arrayList.add(obj);
                        }
                    }
                    c10 = arrayList;
                }
                return (Range[]) c10.toArray(new Range[0]);
            }
        }
        return null;
    }

    public final List c(Size size) {
        Object d10;
        try {
            d10 = ((StreamConfigurationMap) ((r0) this.f8274a.c().R).Q).getHighSpeedVideoFpsRangesFor(size);
        } catch (Throwable th) {
            d10 = za.b.d(th);
        }
        if (d10 instanceof c8.l) {
            d10 = null;
        }
        Range[] rangeArr = (Range[]) d10;
        if (rangeArr != null) {
            return d8.o.H0(d8.l.f0(rangeArr));
        }
        return d8.v.P;
    }
}
