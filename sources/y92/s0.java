package y92;

import android.content.Context;
import com.tencent.mm.live.core.view.LivePreviewView;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import qb2.dd;

/* loaded from: classes3.dex */
public final class s0 implements n92.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x0 f433181a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f433182b;

    public s0(x0 x0Var, Context context) {
        this.f433181a = x0Var;
        this.f433182b = context;
    }

    @Override // n92.c
    public com.tencent.mm.plugin.finder.live.plugin.i a() {
        return this.f433181a.I;
    }

    @Override // n92.c
    public n92.b b() {
        return null;
    }

    @Override // n92.c
    public void c(qb2.m battleData, di5.l lVar) {
        kotlin.jvm.internal.o.g(battleData, "battleData");
    }

    @Override // n92.c
    public LiveRoomController getController(Class modelClass) {
        kotlin.jvm.internal.o.g(modelClass, "modelClass");
        return null;
    }

    @Override // n92.c
    public boolean i() {
        return true;
    }

    @Override // n92.c
    public void j() {
    }

    @Override // n92.c
    public void k(int i16) {
    }

    @Override // n92.c
    public aj0.c l() {
        return this.f433181a.H;
    }

    @Override // n92.c
    public tb2.e m() {
        return ((y62.n2) this.f433181a.f433217J).a();
    }

    @Override // n92.c
    public void n() {
    }

    @Override // n92.c
    public LivePreviewView o() {
        return new LivePreviewView(this.f433182b, null);
    }

    @Override // n92.c
    public dd p() {
        return null;
    }
}
