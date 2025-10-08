package y8;

/* loaded from: classes15.dex */
public final class c extends j {

    /* renamed from: h */
    public final b f432809h;

    public c(b bVar) {
        this.f432809h = bVar;
    }

    @Override // y8.j
    public final void l() {
        b bVar = this.f432809h;
        synchronized (bVar.f219623b) {
            bVar.e(this);
            if (!bVar.f219624c.isEmpty() && bVar.f219629h > 0) {
                bVar.f219623b.notify();
            }
        }
    }
}
