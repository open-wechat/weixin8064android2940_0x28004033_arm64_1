package yo1;

import android.util.SparseArray;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.Closeable;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class b implements Closeable {

    /* renamed from: d, reason: collision with root package name */
    public final SparseArray f438124d = new SparseArray();

    /* renamed from: e, reason: collision with root package name */
    public final SparseArray f438125e = new SparseArray();

    /* renamed from: f, reason: collision with root package name */
    public int f438126f;

    public final void a(byte[] buffer) {
        o.g(buffer, "buffer");
        SparseArray sparseArray = this.f438124d;
        if (sparseArray.indexOfKey(buffer.length) < 0) {
            sparseArray.put(buffer.length, new ConcurrentLinkedDeque());
        }
        ConcurrentLinkedDeque concurrentLinkedDeque = (ConcurrentLinkedDeque) sparseArray.get(buffer.length);
        if (concurrentLinkedDeque != null) {
            concurrentLinkedDeque.add(new WeakReference(buffer));
        }
    }

    public final void b(ByteBuffer buffer) {
        o.g(buffer, "buffer");
        SparseArray sparseArray = this.f438125e;
        if (sparseArray.indexOfKey(buffer.capacity()) < 0) {
            sparseArray.put(buffer.capacity(), new ConcurrentLinkedDeque());
        }
        ConcurrentLinkedDeque concurrentLinkedDeque = (ConcurrentLinkedDeque) sparseArray.get(buffer.capacity());
        if (concurrentLinkedDeque != null) {
            concurrentLinkedDeque.add(new WeakReference(buffer));
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m2.j("MicroMsg.MTR.BufferManager", "close", null);
        this.f438124d.clear();
    }
}
