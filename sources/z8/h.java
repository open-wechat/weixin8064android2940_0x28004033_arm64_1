package z8;

import java.util.LinkedList;
import java.util.PriorityQueue;

/* loaded from: classes15.dex */
public abstract class h implements y8.e {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedList f442771a = new LinkedList();

    /* renamed from: b, reason: collision with root package name */
    public final LinkedList f442772b;

    /* renamed from: c, reason: collision with root package name */
    public final PriorityQueue f442773c;

    /* renamed from: d, reason: collision with root package name */
    public y8.i f442774d;

    /* renamed from: e, reason: collision with root package name */
    public long f442775e;

    public h() {
        for (int i16 = 0; i16 < 10; i16++) {
            this.f442771a.add(new y8.i());
        }
        this.f442772b = new LinkedList();
        for (int i17 = 0; i17 < 2; i17++) {
            this.f442772b.add(new i(this));
        }
        this.f442773c = new PriorityQueue();
    }

    @Override // e8.e
    public Object a() {
        j9.a.d(this.f442774d == null);
        LinkedList linkedList = this.f442771a;
        if (linkedList.isEmpty()) {
            return null;
        }
        y8.i iVar = (y8.i) linkedList.pollFirst();
        this.f442774d = iVar;
        return iVar;
    }

    @Override // y8.e
    public void b(long j16) {
        this.f442775e = j16;
    }

    @Override // e8.e
    public void c(Object obj) {
        y8.i iVar = (y8.i) obj;
        j9.a.a(iVar == this.f442774d);
        if (iVar.k()) {
            iVar.l();
            this.f442771a.add(iVar);
        } else {
            this.f442773c.add(iVar);
        }
        this.f442774d = null;
    }

    public abstract y8.d d();

    @Override // e8.e
    public Object dequeueOutputBuffer() {
        LinkedList linkedList = this.f442772b;
        if (!linkedList.isEmpty()) {
            while (true) {
                PriorityQueue priorityQueue = this.f442773c;
                if (priorityQueue.isEmpty() || ((y8.i) priorityQueue.peek()).f219618g > this.f442775e) {
                    break;
                }
                y8.i iVar = (y8.i) priorityQueue.poll();
                boolean zB = iVar.b(4);
                LinkedList linkedList2 = this.f442771a;
                if (zB) {
                    y8.j jVar = (y8.j) linkedList.pollFirst();
                    jVar.f219601d = 4 | jVar.f219601d;
                    iVar.l();
                    linkedList2.add(iVar);
                    return jVar;
                }
                e(iVar);
                if (f()) {
                    y8.d dVarD = d();
                    if (!iVar.k()) {
                        y8.j jVar2 = (y8.j) linkedList.pollFirst();
                        long j16 = iVar.f219618g;
                        jVar2.f219620e = j16;
                        jVar2.f432812f = dVarD;
                        jVar2.f432813g = j16;
                        iVar.l();
                        linkedList2.add(iVar);
                        return jVar2;
                    }
                }
                iVar.l();
                linkedList2.add(iVar);
            }
        }
        return null;
    }

    public abstract void e(y8.i iVar);

    public abstract boolean f();

    @Override // e8.e
    public void flush() {
        LinkedList linkedList;
        this.f442775e = 0L;
        while (true) {
            PriorityQueue priorityQueue = this.f442773c;
            boolean zIsEmpty = priorityQueue.isEmpty();
            linkedList = this.f442771a;
            if (zIsEmpty) {
                break;
            }
            y8.i iVar = (y8.i) priorityQueue.poll();
            iVar.l();
            linkedList.add(iVar);
        }
        y8.i iVar2 = this.f442774d;
        if (iVar2 != null) {
            iVar2.l();
            linkedList.add(iVar2);
            this.f442774d = null;
        }
    }

    @Override // e8.e
    public void release() {
    }
}
