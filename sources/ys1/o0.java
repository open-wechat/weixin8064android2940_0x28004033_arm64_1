package ys1;

/* loaded from: classes9.dex */
public class o0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f439180d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r0 f439181e;

    public o0(r0 r0Var, int i16) {
        this.f439181e = r0Var;
        this.f439180d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f439181e.notifyItemRemoved(this.f439180d);
    }
}
