package ys1;

/* loaded from: classes9.dex */
public class n0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f439178d;

    public n0(r0 r0Var) {
        this.f439178d = r0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f439178d.notifyDataSetChanged();
    }
}
