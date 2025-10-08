package y71;

/* loaded from: classes14.dex */
public class k extends d {

    /* renamed from: i, reason: collision with root package name */
    public j f432711i = j.IDLE;

    @Override // y71.a
    public void a() {
        super.a();
        j jVar = j.START;
        synchronized (this) {
            this.f432711i = jVar;
        }
    }

    @Override // y71.a
    public void b(String str, int i16, int i17) {
        super.b(str, i16, i17);
        j jVar = j.STOP;
        synchronized (this) {
            this.f432711i = jVar;
        }
    }

    @Override // y71.d
    public synchronized x71.c c(g gVar) {
        if (this.f432711i.ordinal() == 0) {
            return super.c(gVar);
        }
        return new x71.c("can not start", new Object[0]);
    }

    @Override // y71.d
    public synchronized x71.c d() {
        int iOrdinal = this.f432711i.ordinal();
        boolean z16 = true;
        if (iOrdinal != 1 && iOrdinal != 2) {
            z16 = false;
        }
        if (z16) {
            return super.d();
        }
        return new x71.c("can not stop", new Object[0]);
    }

    @Override // y71.d
    public synchronized void release() {
        super.release();
        j jVar = j.IDLE;
        synchronized (this) {
            this.f432711i = jVar;
        }
    }
}
