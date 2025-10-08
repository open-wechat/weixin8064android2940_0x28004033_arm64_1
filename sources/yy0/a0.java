package yy0;

/* loaded from: classes15.dex */
public class a0 implements i6.h {

    /* renamed from: a */
    public final /* synthetic */ d0 f440375a;

    public a0(d0 d0Var) {
        this.f440375a = d0Var;
    }

    @Override // i6.h
    public Object a(i6.m mVar) {
        Object obj;
        f4.a aVar = this.f440375a.f440392b;
        synchronized (mVar.f267161a) {
            obj = mVar.f267163c;
        }
        aVar.accept((String) obj);
        return null;
    }
}
