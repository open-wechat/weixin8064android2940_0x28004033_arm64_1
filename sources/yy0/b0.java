package yy0;

/* loaded from: classes15.dex */
public class b0 implements i6.h {

    /* renamed from: a */
    public final /* synthetic */ d0 f440381a;

    public b0(d0 d0Var) {
        this.f440381a = d0Var;
    }

    @Override // i6.h
    public Object a(i6.m mVar) {
        Object obj;
        synchronized (mVar.f267161a) {
            obj = mVar.f267163c;
        }
        if (((Boolean) obj).booleanValue()) {
            return (String) this.f440381a.f440391a.call();
        }
        return null;
    }
}
