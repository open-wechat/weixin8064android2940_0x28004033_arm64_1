package y83;

import android.view.MotionEvent;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class l implements s83.a {

    /* renamed from: a */
    public final /* synthetic */ m f432906a;

    /* renamed from: b */
    public final /* synthetic */ b93.e f432907b;

    public l(m mVar, b93.e eVar) {
        this.f432906a = mVar;
        this.f432907b = eVar;
    }

    @Override // s83.a
    public void a(MotionEvent event) {
        o.g(event, "event");
        w83.d dVar = this.f432906a.f432910c;
        if (dVar != null) {
            dVar.j(event);
        }
    }

    @Override // s83.a
    public void c(int i16, int i17) {
    }

    @Override // s83.a
    public boolean d(MotionEvent ev5) {
        o.g(ev5, "ev");
        w83.d dVar = this.f432906a.f432910c;
        if (dVar != null) {
            return dVar.p(ev5);
        }
        return false;
    }

    @Override // s83.a
    public int e() {
        w83.d dVar = this.f432906a.f432910c;
        if (dVar != null) {
            return dVar.f389814a;
        }
        return 0;
    }

    @Override // s83.a
    public boolean enableSwipeBack() {
        m mVar = this.f432906a;
        if (mVar.f432914g == -1) {
            mVar.f432915h = ((b93.b) this.f432907b).s();
            mVar.f432914g = 0L;
        }
        return mVar.f432915h;
    }

    @Override // s83.a
    public void f(float f16) {
    }

    @Override // s83.a
    public boolean g() {
        return this.f432907b.d();
    }

    @Override // s83.a
    public int h(boolean z16) {
        return 0;
    }
}
