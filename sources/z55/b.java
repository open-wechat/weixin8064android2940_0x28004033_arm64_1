package z55;

/* loaded from: classes4.dex */
public class b implements c65.a {

    /* renamed from: d, reason: collision with root package name */
    public final a f442008d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f442009e;

    /* renamed from: f, reason: collision with root package name */
    public final int f442010f;

    public b(Object obj, a aVar) {
        nh5.a.d("Callback should not be null!", obj);
        this.f442010f = obj.hashCode();
        this.f442009e = obj;
        this.f442008d = aVar;
    }

    @Override // c65.a
    public void dead() {
        a aVar = this.f442008d;
        nh5.a.d(null, aVar);
        synchronized (aVar) {
            aVar.f442006d.remove(this);
        }
    }

    public boolean equals(Object obj) {
        return obj != null && obj.hashCode() == this.f442010f;
    }

    public int hashCode() {
        return this.f442010f;
    }
}
