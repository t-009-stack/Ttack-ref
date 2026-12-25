package com.github.luben.zstd;

import java.io.Closeable;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
abstract class AutoCloseBase implements Closeable {
    private static final int SHARED_LOCK_CLOSED = -1;
    private static final AtomicIntegerFieldUpdater<AutoCloseBase> SHARED_LOCK_UPDATER = AtomicIntegerFieldUpdater.newUpdater(AutoCloseBase.class, "sharedLock");
    private volatile int sharedLock;

    public void acquireSharedLock() {
        int i10;
        do {
            i10 = this.sharedLock;
            if (i10 >= 0) {
                if (i10 == Integer.MAX_VALUE) {
                    throw new IllegalStateException("Shared lock overflow");
                }
            } else {
                throw new IllegalStateException("Closed");
            }
        } while (!SHARED_LOCK_UPDATER.compareAndSet(this, i10, i10 + 1));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this) {
            try {
                if (this.sharedLock == SHARED_LOCK_CLOSED) {
                    return;
                }
                if (SHARED_LOCK_UPDATER.compareAndSet(this, 0, SHARED_LOCK_CLOSED)) {
                    doClose();
                    return;
                }
                throw new IllegalStateException("Attempt to close while in use");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void doClose();

    public void releaseSharedLock() {
        int i10;
        do {
            i10 = this.sharedLock;
            if (i10 >= 0) {
                if (i10 == 0) {
                    throw new IllegalStateException("Shared lock underflow");
                }
            } else {
                throw new IllegalStateException("Closed");
            }
        } while (!SHARED_LOCK_UPDATER.compareAndSet(this, i10, i10 + SHARED_LOCK_CLOSED));
    }

    public void storeFence() {
        this.sharedLock = 0;
    }
}
