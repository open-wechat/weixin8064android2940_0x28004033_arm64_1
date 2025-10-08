package yg1;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes7.dex */
public class r implements Future {

    /* renamed from: d, reason: collision with root package name */
    public final CountDownLatch f436622d = new CountDownLatch(1);

    /* renamed from: e, reason: collision with root package name */
    public Object f436623e;

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z16) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public Object get() throws InterruptedException {
        this.f436622d.await();
        return this.f436623e;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.f436622d.getCount() == 0;
    }

    @Override // java.util.concurrent.Future
    public Object get(long j16, TimeUnit timeUnit) throws TimeoutException {
        if (this.f436622d.await(j16, timeUnit)) {
            return this.f436623e;
        }
        throw new TimeoutException();
    }
}
