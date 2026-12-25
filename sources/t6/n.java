package t6;

import a8.i0;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Comparator;
import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n extends AbstractMap implements Serializable {
    public static final i0 X = new i0(5);
    public final boolean Q;
    public m R;
    public final m U;
    public l V;
    public l W;
    public int S = 0;
    public int T = 0;
    public final Comparator P = X;

    public n(boolean z3) {
        this.Q = z3;
        this.U = new m(z3);
    }

    public final m a(Object obj, boolean z3) {
        int i10;
        m mVar;
        Comparable comparable;
        m mVar2;
        m mVar3 = this.R;
        i0 i0Var = X;
        Comparator comparator = this.P;
        if (mVar3 != null) {
            if (comparator == i0Var) {
                comparable = (Comparable) obj;
            } else {
                comparable = null;
            }
            while (true) {
                Object obj2 = mVar3.U;
                if (comparable != null) {
                    i10 = comparable.compareTo(obj2);
                } else {
                    i10 = comparator.compare(obj, obj2);
                }
                if (i10 == 0) {
                    return mVar3;
                }
                if (i10 < 0) {
                    mVar2 = mVar3.Q;
                } else {
                    mVar2 = mVar3.R;
                }
                if (mVar2 == null) {
                    break;
                }
                mVar3 = mVar2;
            }
        } else {
            i10 = 0;
        }
        m mVar4 = mVar3;
        if (!z3) {
            return null;
        }
        m mVar5 = this.U;
        if (mVar4 == null) {
            if (comparator == i0Var && !(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName().concat(" is not Comparable"));
            }
            mVar = new m(this.Q, mVar4, obj, mVar5, mVar5.T);
            this.R = mVar;
        } else {
            mVar = new m(this.Q, mVar4, obj, mVar5, mVar5.T);
            if (i10 < 0) {
                mVar4.Q = mVar;
            } else {
                mVar4.R = mVar;
            }
            b(mVar4, true);
        }
        this.S++;
        this.T++;
        return mVar;
    }

    public final void b(m mVar, boolean z3) {
        int i10;
        int i11;
        int i12;
        int i13;
        while (mVar != null) {
            m mVar2 = mVar.Q;
            m mVar3 = mVar.R;
            int i14 = 0;
            if (mVar2 != null) {
                i10 = mVar2.X;
            } else {
                i10 = 0;
            }
            if (mVar3 != null) {
                i11 = mVar3.X;
            } else {
                i11 = 0;
            }
            int i15 = i10 - i11;
            if (i15 == -2) {
                m mVar4 = mVar3.Q;
                m mVar5 = mVar3.R;
                if (mVar5 != null) {
                    i13 = mVar5.X;
                } else {
                    i13 = 0;
                }
                if (mVar4 != null) {
                    i14 = mVar4.X;
                }
                int i16 = i14 - i13;
                if (i16 != -1 && (i16 != 0 || z3)) {
                    f(mVar3);
                    e(mVar);
                } else {
                    e(mVar);
                }
                if (z3) {
                    return;
                }
            } else if (i15 == 2) {
                m mVar6 = mVar2.Q;
                m mVar7 = mVar2.R;
                if (mVar7 != null) {
                    i12 = mVar7.X;
                } else {
                    i12 = 0;
                }
                if (mVar6 != null) {
                    i14 = mVar6.X;
                }
                int i17 = i14 - i12;
                if (i17 != 1 && (i17 != 0 || z3)) {
                    e(mVar2);
                    f(mVar);
                } else {
                    f(mVar);
                }
                if (z3) {
                    return;
                }
            } else if (i15 == 0) {
                mVar.X = i10 + 1;
                if (z3) {
                    return;
                }
            } else {
                mVar.X = Math.max(i10, i11) + 1;
                if (!z3) {
                    return;
                }
            }
            mVar = mVar.P;
        }
    }

    public final void c(m mVar, boolean z3) {
        m mVar2;
        m mVar3;
        int i10;
        if (z3) {
            m mVar4 = mVar.T;
            mVar4.S = mVar.S;
            mVar.S.T = mVar4;
        }
        m mVar5 = mVar.Q;
        m mVar6 = mVar.R;
        m mVar7 = mVar.P;
        int i11 = 0;
        if (mVar5 != null && mVar6 != null) {
            if (mVar5.X > mVar6.X) {
                m mVar8 = mVar5.R;
                while (true) {
                    m mVar9 = mVar8;
                    mVar3 = mVar5;
                    mVar5 = mVar9;
                    if (mVar5 == null) {
                        break;
                    } else {
                        mVar8 = mVar5.R;
                    }
                }
            } else {
                m mVar10 = mVar6.Q;
                while (true) {
                    mVar2 = mVar6;
                    mVar6 = mVar10;
                    if (mVar6 == null) {
                        break;
                    } else {
                        mVar10 = mVar6.Q;
                    }
                }
                mVar3 = mVar2;
            }
            c(mVar3, false);
            m mVar11 = mVar.Q;
            if (mVar11 != null) {
                i10 = mVar11.X;
                mVar3.Q = mVar11;
                mVar11.P = mVar3;
                mVar.Q = null;
            } else {
                i10 = 0;
            }
            m mVar12 = mVar.R;
            if (mVar12 != null) {
                i11 = mVar12.X;
                mVar3.R = mVar12;
                mVar12.P = mVar3;
                mVar.R = null;
            }
            mVar3.X = Math.max(i10, i11) + 1;
            d(mVar, mVar3);
            return;
        }
        if (mVar5 != null) {
            d(mVar, mVar5);
            mVar.Q = null;
        } else if (mVar6 != null) {
            d(mVar, mVar6);
            mVar.R = null;
        } else {
            d(mVar, null);
        }
        b(mVar7, false);
        this.S--;
        this.T++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.R = null;
        this.S = 0;
        this.T++;
        m mVar = this.U;
        mVar.T = mVar;
        mVar.S = mVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        m mVar = null;
        if (obj != null) {
            try {
                mVar = a(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        if (mVar == null) {
            return false;
        }
        return true;
    }

    public final void d(m mVar, m mVar2) {
        m mVar3 = mVar.P;
        mVar.P = null;
        if (mVar2 != null) {
            mVar2.P = mVar3;
        }
        if (mVar3 != null) {
            if (mVar3.Q == mVar) {
                mVar3.Q = mVar2;
                return;
            } else {
                mVar3.R = mVar2;
                return;
            }
        }
        this.R = mVar2;
    }

    public final void e(m mVar) {
        int i10;
        int i11;
        m mVar2 = mVar.Q;
        m mVar3 = mVar.R;
        m mVar4 = mVar3.Q;
        m mVar5 = mVar3.R;
        mVar.R = mVar4;
        if (mVar4 != null) {
            mVar4.P = mVar;
        }
        d(mVar, mVar3);
        mVar3.Q = mVar;
        mVar.P = mVar3;
        int i12 = 0;
        if (mVar2 != null) {
            i10 = mVar2.X;
        } else {
            i10 = 0;
        }
        if (mVar4 != null) {
            i11 = mVar4.X;
        } else {
            i11 = 0;
        }
        int max = Math.max(i10, i11) + 1;
        mVar.X = max;
        if (mVar5 != null) {
            i12 = mVar5.X;
        }
        mVar3.X = Math.max(max, i12) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        l lVar = this.V;
        if (lVar != null) {
            return lVar;
        }
        l lVar2 = new l(0, this);
        this.V = lVar2;
        return lVar2;
    }

    public final void f(m mVar) {
        int i10;
        int i11;
        m mVar2 = mVar.Q;
        m mVar3 = mVar.R;
        m mVar4 = mVar2.Q;
        m mVar5 = mVar2.R;
        mVar.Q = mVar5;
        if (mVar5 != null) {
            mVar5.P = mVar;
        }
        d(mVar, mVar2);
        mVar2.R = mVar;
        mVar.P = mVar2;
        int i12 = 0;
        if (mVar3 != null) {
            i10 = mVar3.X;
        } else {
            i10 = 0;
        }
        if (mVar5 != null) {
            i11 = mVar5.X;
        } else {
            i11 = 0;
        }
        int max = Math.max(i10, i11) + 1;
        mVar.X = max;
        if (mVar4 != null) {
            i12 = mVar4.X;
        }
        mVar2.X = Math.max(max, i12) + 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x000f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object get(java.lang.Object r3) {
        /*
            r2 = this;
            r0 = 0
            if (r3 == 0) goto L9
            r1 = 0
            t6.m r2 = r2.a(r3, r1)     // Catch: java.lang.ClassCastException -> L9
            goto La
        L9:
            r2 = r0
        La:
            if (r2 == 0) goto Lf
            java.lang.Object r2 = r2.W
            return r2
        Lf:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: t6.n.get(java.lang.Object):java.lang.Object");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        l lVar = this.W;
        if (lVar != null) {
            return lVar;
        }
        l lVar2 = new l(1, this);
        this.W = lVar2;
        return lVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        if (obj != null) {
            if (obj2 == null && !this.Q) {
                throw new NullPointerException("value == null");
            }
            m a10 = a(obj, true);
            Object obj3 = a10.W;
            a10.W = obj2;
            return obj3;
        }
        throw new NullPointerException("key == null");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0015 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0012  */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object remove(java.lang.Object r3) {
        /*
            r2 = this;
            r0 = 0
            if (r3 == 0) goto L9
            r1 = 0
            t6.m r3 = r2.a(r3, r1)     // Catch: java.lang.ClassCastException -> L9
            goto La
        L9:
            r3 = r0
        La:
            if (r3 == 0) goto L10
            r1 = 1
            r2.c(r3, r1)
        L10:
            if (r3 == 0) goto L15
            java.lang.Object r2 = r3.W
            return r2
        L15:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: t6.n.remove(java.lang.Object):java.lang.Object");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.S;
    }
}
