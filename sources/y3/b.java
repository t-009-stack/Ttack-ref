package y3;

import java.text.BreakIterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b extends p7.f {
    public static b e;

    /* renamed from: f, reason: collision with root package name */
    public static b f9672f;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f9673c;

    /* renamed from: d, reason: collision with root package name */
    public BreakIterator f9674d;

    @Override // p7.f
    public final int[] a(int i10) {
        switch (this.f9673c) {
            case 0:
                int length = d().length();
                if (length <= 0 || i10 >= length) {
                    return null;
                }
                if (i10 < 0) {
                    i10 = 0;
                }
                do {
                    BreakIterator breakIterator = this.f9674d;
                    if (breakIterator != null) {
                        if (!breakIterator.isBoundary(i10)) {
                            BreakIterator breakIterator2 = this.f9674d;
                            if (breakIterator2 != null) {
                                i10 = breakIterator2.following(i10);
                            } else {
                                s8.j.k("impl");
                                throw null;
                            }
                        } else {
                            BreakIterator breakIterator3 = this.f9674d;
                            if (breakIterator3 != null) {
                                int following = breakIterator3.following(i10);
                                if (following == -1) {
                                    return null;
                                }
                                return c(i10, following);
                            }
                            s8.j.k("impl");
                            throw null;
                        }
                    } else {
                        s8.j.k("impl");
                        throw null;
                    }
                } while (i10 != -1);
                return null;
            default:
                if (d().length() <= 0 || i10 >= d().length()) {
                    return null;
                }
                if (i10 < 0) {
                    i10 = 0;
                }
                while (!i(i10) && (!i(i10) || (i10 != 0 && i(i10 - 1)))) {
                    BreakIterator breakIterator4 = this.f9674d;
                    if (breakIterator4 != null) {
                        i10 = breakIterator4.following(i10);
                        if (i10 == -1) {
                            return null;
                        }
                    } else {
                        s8.j.k("impl");
                        throw null;
                    }
                }
                BreakIterator breakIterator5 = this.f9674d;
                if (breakIterator5 != null) {
                    int following2 = breakIterator5.following(i10);
                    if (following2 == -1 || !h(following2)) {
                        return null;
                    }
                    return c(i10, following2);
                }
                s8.j.k("impl");
                throw null;
        }
    }

    @Override // p7.f
    public final int[] f(int i10) {
        switch (this.f9673c) {
            case 0:
                int length = d().length();
                if (length <= 0 || i10 <= 0) {
                    return null;
                }
                if (i10 > length) {
                    i10 = length;
                }
                do {
                    BreakIterator breakIterator = this.f9674d;
                    if (breakIterator != null) {
                        if (!breakIterator.isBoundary(i10)) {
                            BreakIterator breakIterator2 = this.f9674d;
                            if (breakIterator2 != null) {
                                i10 = breakIterator2.preceding(i10);
                            } else {
                                s8.j.k("impl");
                                throw null;
                            }
                        } else {
                            BreakIterator breakIterator3 = this.f9674d;
                            if (breakIterator3 != null) {
                                int preceding = breakIterator3.preceding(i10);
                                if (preceding == -1) {
                                    return null;
                                }
                                return c(preceding, i10);
                            }
                            s8.j.k("impl");
                            throw null;
                        }
                    } else {
                        s8.j.k("impl");
                        throw null;
                    }
                } while (i10 != -1);
                return null;
            default:
                int length2 = d().length();
                if (length2 <= 0 || i10 <= 0) {
                    return null;
                }
                if (i10 > length2) {
                    i10 = length2;
                }
                while (i10 > 0 && !i(i10 - 1) && !h(i10)) {
                    BreakIterator breakIterator4 = this.f9674d;
                    if (breakIterator4 != null) {
                        i10 = breakIterator4.preceding(i10);
                        if (i10 == -1) {
                            return null;
                        }
                    } else {
                        s8.j.k("impl");
                        throw null;
                    }
                }
                BreakIterator breakIterator5 = this.f9674d;
                if (breakIterator5 != null) {
                    int preceding2 = breakIterator5.preceding(i10);
                    if (preceding2 == -1 || !i(preceding2)) {
                        return null;
                    }
                    if (preceding2 != 0 && i(preceding2 - 1)) {
                        return null;
                    }
                    return c(preceding2, i10);
                }
                s8.j.k("impl");
                throw null;
        }
    }

    public final void g(String str) {
        switch (this.f9673c) {
            case 0:
                this.f7591a = str;
                BreakIterator breakIterator = this.f9674d;
                if (breakIterator != null) {
                    breakIterator.setText(str);
                    return;
                } else {
                    s8.j.k("impl");
                    throw null;
                }
            default:
                this.f7591a = str;
                BreakIterator breakIterator2 = this.f9674d;
                if (breakIterator2 != null) {
                    breakIterator2.setText(str);
                    return;
                } else {
                    s8.j.k("impl");
                    throw null;
                }
        }
    }

    public boolean h(int i10) {
        if (i10 > 0 && i(i10 - 1)) {
            if (i10 == d().length() || !i(i10)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean i(int i10) {
        if (i10 >= 0 && i10 < d().length()) {
            return Character.isLetterOrDigit(d().codePointAt(i10));
        }
        return false;
    }
}
